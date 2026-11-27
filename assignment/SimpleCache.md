## Code Review

You are reviewing the following code submitted as part of a task to implement an item cache in a highly concurrent application. The anticipated load includes: thousands of reads per second, hundreds of writes per second, tens of concurrent threads.
Your objective is to identify and explain the issues in the implementation that must be addressed before deploying the code to production. Please provide a clear explanation of each issue and its potential impact on production behaviour.

```kotlin
import java.util.concurrent.ConcurrentHashMap

// REVIEW: K/V nullable - ConcurrentHashMap throws NPE on null key. also get() returns null for both
// "not found" and "cached null", caller can't distinguish. -> <K : Any, V : Any>
class SimpleCache<K, V> {
    // REVIEW: no max size, no eviction - nothing limits the number of entries, every new key is
    // more memory. one traffic spike and we're out of heap
    // no remove/invalidate either - can't drop a key explicitly, only overwrite it or wait for ttl
    private val cache = ConcurrentHashMap<K, CacheEntry<V>>()

    // REVIEW: hardcoded ttl, pass via constructor (+ clock), otherwise can't really test expiry
    private val ttlMs = 60000 // 1 minute
    
    data class CacheEntry<V>(val value: V, val timestamp: Long)
    
    fun put(key: K, value: V) {
        // REVIEW: better use System.nanoTime(), currentTimeMillis can jump on NTP sync (same in get)
        cache[key] = CacheEntry(value, System.currentTimeMillis())
    }
    
    fun get(key: K): V? {
        val entry = cache[key] //REVIEW potential NPE if key null
        if (entry != null) {
            if (System.currentTimeMillis() - entry.timestamp < ttlMs) {
                return entry.value
            }
        }
        return null
    }
    
    // REVIEW: counts expired entries too, so metrics based on it are wrong (and hide the leak)
    fun size(): Int {
        return cache.size
    }
}
```

### Summary

ConcurrentHashMap itself is a good choice for this read-heavy load (lock-free reads, writes lock at most one bin), so no need
for RW locks or synchronized. Main problems are expired entries never removed and no size limit - memory
only grows, that's a blocker for prod.

Unless there's a strong reason to write our own, I'd just use Caffeine, it covers all of the above:

```
val cache = Caffeine.newBuilder()
    .maximumSize(10_000) //env variable
    .expireAfterWrite(Duration.ofMinutes(1)) //env variable
    .recordStats()
    .build<K, V>()
```
