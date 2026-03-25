package misk.web

import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class DispatchMechanismTest {
  @Test
  fun `GET method returns GET`() {
    assertEquals("GET", DispatchMechanism.GET.method)
  }

  @Test
  fun `POST method returns POST`() {
    assertEquals("POST", DispatchMechanism.POST.method)
  }

  @Test
  fun `PATCH method returns PATCH`() {
    assertEquals("PATCH", DispatchMechanism.PATCH.method)
  }

  @Test
  fun `PUT method returns PUT`() {
    assertEquals("PUT", DispatchMechanism.PUT.method)
  }

  @Test
  fun `DELETE method returns DELETE`() {
    assertEquals("DELETE", DispatchMechanism.DELETE.method)
  }

  @Test
  fun `GRPC method returns POST`() {
    assertEquals("POST", DispatchMechanism.GRPC.method)
  }

  @Test
  fun `WEBSOCKET method returns GET`() {
    assertEquals("GET", DispatchMechanism.WEBSOCKET.method)
  }

  @Test
  fun `all enum values are accounted for`() {
    assertEquals(7, DispatchMechanism.entries.size)
  }
}
