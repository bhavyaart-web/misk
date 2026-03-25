package misk

import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junit.jupiter.api.Test

class MiskCallerTest {
  @Test
  fun `service caller has service as principal`() {
    val caller = MiskCaller(service = "my-service")
    assertEquals("my-service", caller.principal)
  }

  @Test
  fun `user caller has user as principal`() {
    val caller = MiskCaller(user = "alice")
    assertEquals("alice", caller.principal)
  }

  @Test
  fun `requires either service or user`() {
    assertFailsWith<IllegalArgumentException> {
      MiskCaller()
    }
  }

  @Test
  fun `does not allow both service and user`() {
    assertFailsWith<IllegalArgumentException> {
      MiskCaller(service = "svc", user = "alice")
    }
  }

  @Test
  fun `toString for service caller shows service`() {
    val caller = MiskCaller(service = "my-service")
    assertEquals("service=my-service", caller.toString())
  }

  @Test
  fun `toString for user caller redacts username`() {
    val caller = MiskCaller(user = "alice", capabilities = setOf("admin"))
    val result = caller.toString()
    assertTrue(result.contains("user=a"))
    assertTrue(result.contains("capabilities=[admin]"))
    assertFalse(result.contains("alice"))
  }

  @Test
  fun `toString for user caller with empty username`() {
    val caller = MiskCaller(user = "a")
    val result = caller.toString()
    assertTrue(result.startsWith("user="))
  }

  @Test
  fun `hasCapability returns true when caller has matching capability`() {
    val caller = MiskCaller(user = "alice", capabilities = setOf("admin", "user"))
    assertTrue(caller.hasCapability(setOf("admin")))
  }

  @Test
  fun `hasCapability returns false when no matching capability`() {
    val caller = MiskCaller(user = "alice", capabilities = setOf("user"))
    assertFalse(caller.hasCapability(setOf("admin")))
  }

  @Test
  fun `hasCapability returns false for empty allowed capabilities`() {
    val caller = MiskCaller(user = "alice", capabilities = setOf("admin"))
    assertFalse(caller.hasCapability(setOf()))
  }

  @Test
  fun `isService returns true when service matches`() {
    val caller = MiskCaller(service = "payments")
    assertTrue(caller.isService(setOf("payments", "users")))
  }

  @Test
  fun `isService returns false for user caller`() {
    val caller = MiskCaller(user = "alice")
    assertFalse(caller.isService(setOf("payments")))
  }

  @Test
  fun `isService returns false when service not in allowed set`() {
    val caller = MiskCaller(service = "payments")
    assertFalse(caller.isService(setOf("users")))
  }

  @Suppress("DEPRECATION")
  @Test
  fun `isAllowed returns true when no requirements`() {
    val caller = MiskCaller(service = "payments")
    assertTrue(caller.isAllowed(setOf(), setOf()))
  }

  @Suppress("DEPRECATION")
  @Test
  fun `isAllowed returns true when service matches`() {
    val caller = MiskCaller(service = "payments")
    assertTrue(caller.isAllowed(setOf(), setOf("payments")))
  }

  @Suppress("DEPRECATION")
  @Test
  fun `isAllowed returns true when capability matches`() {
    val caller = MiskCaller(user = "alice", capabilities = setOf("admin"))
    assertTrue(caller.isAllowed(setOf("admin"), setOf()))
  }

  @Suppress("DEPRECATION")
  @Test
  fun `isAllowed returns false when no match`() {
    val caller = MiskCaller(user = "alice", capabilities = setOf("user"))
    assertFalse(caller.isAllowed(setOf("admin"), setOf("payments")))
  }

  @Test
  fun `allowAll defaults to false`() {
    val caller = MiskCaller(service = "svc")
    assertFalse(caller.allowAll)
  }

  @Test
  fun `allowAll can be set to true`() {
    val caller = MiskCaller(service = "svc", allowAll = true)
    assertTrue(caller.allowAll)
  }
}
