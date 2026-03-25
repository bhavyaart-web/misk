package misk.clustering.weights

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ActiveClusterWeightTest {
  @Test
  fun `always returns 100`() {
    val weight = ActiveClusterWeight()
    assertThat(weight.get()).isEqualTo(100)
  }

  @Test
  fun `returns 100 on multiple calls`() {
    val weight = ActiveClusterWeight()
    assertThat(weight.get()).isEqualTo(100)
    assertThat(weight.get()).isEqualTo(100)
  }
}
