package misk.clustering

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ClusterSnapshotTest {
  private val self = Cluster.Member("self", "10.0.0.1")
  private val memberA = Cluster.Member("a", "10.0.0.2")
  private val memberB = Cluster.Member("b", "10.0.0.3")

  @Test
  fun `selfReady is true when self is in ready members`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self, memberA),
      resourceMapper = HashRingClusterResourceMapper(setOf(self, memberA)),
    )
    assertThat(snapshot.selfReady).isTrue()
  }

  @Test
  fun `selfReady is false when self is not in ready members`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(memberA),
      resourceMapper = HashRingClusterResourceMapper(setOf(memberA)),
    )
    assertThat(snapshot.selfReady).isFalse()
  }

  @Test
  fun `readyPeers excludes self`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self, memberA, memberB),
      resourceMapper = HashRingClusterResourceMapper(setOf(self, memberA, memberB)),
    )
    assertThat(snapshot.readyPeers).containsExactlyInAnyOrder(memberA, memberB)
  }

  @Test
  fun `readyPeers is empty when self is only member`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(self),
      resourceMapper = HashRingClusterResourceMapper(setOf(self)),
    )
    assertThat(snapshot.readyPeers).isEmpty()
  }

  @Test
  fun `readyPeers is empty when no ready members`() {
    val snapshot = Cluster.Snapshot(
      self = self,
      readyMembers = setOf(),
      resourceMapper = HashRingClusterResourceMapper(setOf()),
    )
    assertThat(snapshot.readyPeers).isEmpty()
  }
}
