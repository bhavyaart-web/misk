package misk

import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junit.jupiter.api.Test

class MiskCallerTest {
  @Test
  fun `service caller has correct principal`() {
    val caller = MiskCaller(service = "my-service")
    assertEquals("my-service", caller.principal)
  }

  @Test
  fun `user caller has correct principal`() {
    val caller = MiskCaller(user = "jane")
    assertEquals("jane", caller.principal)
  }

  @Test
  fun `requires at least one of service or user`() {
    assertFailsWith<IllegalArgumentException> {
      MiskCaller()
    }
  }

  @Test
  fun `cannot set both service and user`() {
    assertFailsWith<IllegalArgumentException> {
      MiskCaller(service = "svc", user = "usr")
    }
  }

  @Test
  fun `toString for service caller shows service`() {
    val caller = MiskCaller(service = "payment-service")
    assertEquals("service=payment-service", caller.toString())
  }

  @Test
  fun `toString for user caller redacts username`() {
    val caller = MiskCaller(user = "jane", capabilities = setOf("admin"))
    val str = caller.toString()
    assertTrue(str.contains("user="))
    assertTrue(str.contains("███████"))
    assertTrue(str.contains("capabilities=[admin]"))
    assertFalse(str.contains("jane"))
  }

  @Test
  fun `toString for user caller with empty username`() {
    val caller = MiskCaller(user = "")
    val str = caller.toString()
    assertTrue(str.contains("user="))
  }

  @Test
  fun `hasCapability returns true when caller has matching capability`() {
    val caller = MiskCaller(user = "jane", capabilities = setOf("admin", "viewer"))
    assertTrue(caller.hasCapability(setOf("admin")))
  }

  @Test
  fun `hasCapability returns false when no matching capability`() {
    val caller = MiskCaller(user = "jane", capabilities = setOf("viewer"))
    assertFalse(caller.hasCapability(setOf("admin")))
  }

  @Test
  fun `hasCapability returns false with empty capabilities`() {
    val caller = MiskCaller(user = "jane")
    assertFalse(caller.hasCapability(setOf("admin")))
  }

  @Test
  fun `hasCapability returns false with empty allowed set`() {
    val caller = MiskCaller(user = "jane", capabilities = setOf("admin"))
    assertFalse(caller.hasCapability(emptySet()))
  }

  @Test
  fun `isService returns true when service matches`() {
    val caller = MiskCaller(service = "payment-service")
    assertTrue(caller.isService(setOf("payment-service", "other-service")))
  }

  @Test
  fun `isService returns false when service does not match`() {
    val caller = MiskCaller(service = "payment-service")
    assertFalse(caller.isService(setOf("other-service")))
  }

  @Test
  fun `isService returns false for user callers`() {
    val caller = MiskCaller(user = "jane")
    assertFalse(caller.isService(setOf("any-service")))
  }

  @Test
  @Suppress("DEPRECATION")
  fun `isAllowed with empty allowed sets returns true`() {
    val caller = MiskCaller(service = "svc")
    assertTrue(caller.isAllowed(emptySet(), emptySet()))
  }

  @Test
  @Suppress("DEPRECATION")
  fun `isAllowed with matching service returns true`() {
    val caller = MiskCaller(service = "svc")
    assertTrue(caller.isAllowed(emptySet(), setOf("svc")))
  }

  @Test
  @Suppress("DEPRECATION")
  fun `isAllowed with matching capability returns true`() {
    val caller = MiskCaller(user = "jane", capabilities = setOf("admin"))
    assertTrue(caller.isAllowed(setOf("admin"), emptySet()))
  }

  @Test
  @Suppress("DEPRECATION")
  fun `isAllowed with no match returns false`() {
    val caller = MiskCaller(user = "jane", capabilities = setOf("viewer"))
    assertFalse(caller.isAllowed(setOf("admin"), setOf("other-svc")))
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
