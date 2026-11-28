import kotlin.test.*

class FilterTest {
  @Test
  fun testFilter() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
      intArrayOf(0, 1, 2, 3, 1, 0, 1, 0, 1, 1, 2)
    )
    val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
    val filteredExpected: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 5, 8, 10, 11),
      intArrayOf(0, 1, 1, 0, 1, 2)
    )
    assertEquals(filteredExpected.formatString(), filteredActual.formatString())
  }

  @Test
  fun testFilterEmptyHierarchy() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(IntArray(0), IntArray(0))
    val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
    assertEquals("[]", filteredActual.formatString())
  }

  @Test
  fun testFilterNothingPasses() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(3, 6, 9, 12),
      intArrayOf(0, 1, 2, 0)
    )
    val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
    assertEquals("[]", filteredActual.formatString())
  }


  @Test
  fun testFilterRemovedSiblings() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 3, 6, 4),
      intArrayOf(0, 1, 1, 1)
    )
    val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
    val filteredExpected: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 4),
      intArrayOf(0, 1)
    )
    assertEquals(filteredExpected.formatString(), filteredActual.formatString())
  }

  @Test
  fun testFilterRemovedSubtreeAtEndOfArray() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 3, 4, 5),
      intArrayOf(0, 0, 1, 2)
    )
    val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
    val filteredExpected: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1),
      intArrayOf(0)
    )
    assertEquals(filteredExpected.formatString(), filteredActual.formatString())
  }

  @Test
  fun testFilterWithDiffPredicate() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
      intArrayOf(0, 1, 2, 3, 1, 0, 0, 0, 1, 1, 2)
    )
    val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 2 != 0 }
    val filteredExpected: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 5, 7),
      intArrayOf(0, 1, 0)
    )
    assertEquals(filteredExpected.formatString(), filteredActual.formatString())
  }
}

