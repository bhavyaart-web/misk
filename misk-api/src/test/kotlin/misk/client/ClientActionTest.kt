package misk.client

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ClientActionTest {
  @Suppress("unused")
  interface SampleClient {
    fun doSomething(name: String, count: Int): String
    fun noArgs(): String
  }

  @Test
  fun `secondary constructor builds name from client and method`() {
    val method = SampleClient::doSomething
    val action = ClientAction("MyClient", method)
    assertThat(action.name).isEqualTo("MyClient.doSomething")
  }

  @Test
  fun `secondary constructor extracts parameter types dropping this`() {
    val method = SampleClient::doSomething
    val action = ClientAction("MyClient", method)
    assertThat(action.parameterTypes).hasSize(2)
  }

  @Test
  fun `secondary constructor extracts return type`() {
    val method = SampleClient::doSomething
    val action = ClientAction("MyClient", method)
    assertThat(action.returnType.toString()).contains("String")
  }

  @Test
  fun `secondary constructor with no-arg method has empty parameter types`() {
    val method = SampleClient::noArgs
    val action = ClientAction("SvcName", method)
    assertThat(action.name).isEqualTo("SvcName.noArgs")
    assertThat(action.parameterTypes).isEmpty()
  }

  @Test
  fun `data class equality`() {
    val method = SampleClient::doSomething
    val action1 = ClientAction("Svc", method)
    val action2 = ClientAction("Svc", method)
    assertThat(action1).isEqualTo(action2)
  }
}
