package misk.web

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class DispatchMechanismTest {
  @Test
  fun `GET method returns GET`() {
    assertThat(DispatchMechanism.GET.method).isEqualTo("GET")
  }

  @Test
  fun `POST method returns POST`() {
    assertThat(DispatchMechanism.POST.method).isEqualTo("POST")
  }

  @Test
  fun `PATCH method returns PATCH`() {
    assertThat(DispatchMechanism.PATCH.method).isEqualTo("PATCH")
  }

  @Test
  fun `PUT method returns PUT`() {
    assertThat(DispatchMechanism.PUT.method).isEqualTo("PUT")
  }

  @Test
  fun `DELETE method returns DELETE`() {
    assertThat(DispatchMechanism.DELETE.method).isEqualTo("DELETE")
  }

  @Test
  fun `GRPC method returns POST`() {
    assertThat(DispatchMechanism.GRPC.method).isEqualTo("POST")
  }

  @Test
  fun `WEBSOCKET method returns GET`() {
    assertThat(DispatchMechanism.WEBSOCKET.method).isEqualTo("GET")
  }

  @Test
  fun `all enum values have a method`() {
    for (mechanism in DispatchMechanism.entries) {
      assertThat(mechanism.method).isNotEmpty()
    }
  }
}
