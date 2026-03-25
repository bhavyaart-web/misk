package misk.clustering

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class NoMembersAvailableExceptionTest {
  @Test
  fun `message includes resource id`() {
    val exception = NoMembersAvailableException("my-resource")
    assertThat(exception.message).isEqualTo("no members available for my-resource")
  }

  @Test
  fun `resourceId is accessible`() {
    val exception = NoMembersAvailableException("my-resource")
    assertThat(exception.resourceId).isEqualTo("my-resource")
  }

  @Test
  fun `is an Exception`() {
    val exception = NoMembersAvailableException("test")
    assertThat(exception).isInstanceOf(Exception::class.java)
  }
}
