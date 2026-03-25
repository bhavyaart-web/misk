package misk.scope

import kotlin.test.assertEquals
import kotlin.test.assertNull
import org.junit.jupiter.api.Test

class ActionScopedTest {
  @Test
  fun `of returns a fixed value`() {
    val scoped = ActionScoped.of("hello")
    assertEquals("hello", scoped.get())
  }

  @Test
  fun `of returns null value`() {
    val scoped = ActionScoped.of(null)
    assertNull(scoped.get())
  }

  @Test
  fun `of with integer`() {
    val scoped = ActionScoped.of(42)
    assertEquals(42, scoped.get())
  }

  @Test
  fun `getIfInScope delegates to get by default`() {
    val scoped = ActionScoped.of("test")
    assertEquals("test", scoped.getIfInScope())
  }
}
