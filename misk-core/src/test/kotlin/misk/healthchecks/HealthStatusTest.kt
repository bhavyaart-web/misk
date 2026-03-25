package misk.healthchecks

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class HealthStatusTest {
  @Test
  fun `healthy with no messages`() {
    val status = HealthStatus.healthy()
    assertThat(status.isHealthy).isTrue()
    assertThat(status.messages).isEmpty()
  }

  @Test
  fun `healthy with messages`() {
    val status = HealthStatus.healthy("all good", "db connected")
    assertThat(status.isHealthy).isTrue()
    assertThat(status.messages).containsExactly("all good", "db connected")
  }

  @Test
  fun `unhealthy with no messages`() {
    val status = HealthStatus.unhealthy()
    assertThat(status.isHealthy).isFalse()
    assertThat(status.messages).isEmpty()
  }

  @Test
  fun `unhealthy with messages`() {
    val status = HealthStatus.unhealthy("db down", "timeout")
    assertThat(status.isHealthy).isFalse()
    assertThat(status.messages).containsExactly("db down", "timeout")
  }

  @Test
  fun `data class equality`() {
    val status1 = HealthStatus.healthy("ok")
    val status2 = HealthStatus(true, listOf("ok"))
    assertThat(status1).isEqualTo(status2)
  }
}
