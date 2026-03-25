package misk.clustering

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ClusterChangesTest {
  private val self = Cluster.Member("self", "10.0.0.1")
  private val memberA = Cluster.Member("a", "10.0.0.2")
  private val memberB = Cluster.Member("b", "10.0.0.3")

  @Test
  fun `hasDiffs is true when members are added`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self, memberA),
      resourceMapper = HashRingClusterResourceMapper(setOf(self, memberA)),
    )
    val changes = Cluster.Changes(snapshot, added = setOf(memberA))
    assertThat(changes.hasDiffs).isTrue()
  }

  @Test
  fun `hasDiffs is true when members are removed`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self),
      resourceMapper = HashRingClusterResourceMapper(setOf(self)),
    )
    val changes = Cluster.Changes(snapshot, removed = setOf(memberA))
    assertThat(changes.hasDiffs).isTrue()
  }

  @Test
  fun `hasDiffs is false when no added or removed`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self),
      resourceMapper = HashRingClusterResourceMapper(setOf(self)),
    )
    val changes = Cluster.Changes(snapshot)
    assertThat(changes.hasDiffs).isFalse()
  }

  @Test
  fun `hasDiffs is true when both added and removed`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self, memberB),
      resourceMapper = HashRingClusterResourceMapper(setOf(self, memberB)),
    )
    val changes = Cluster.Changes(snapshot, added = setOf(memberB), removed = setOf(memberA))
    assertThat(changes.hasDiffs).isTrue()
  }
}
