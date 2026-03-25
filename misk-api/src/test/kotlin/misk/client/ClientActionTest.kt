package misk.client

import kotlin.reflect.typeOf
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class ClientActionTest {

  interface SampleClient {
    fun doSomething(name: String, count: Int): String
  }

  @Test
  fun `primary constructor sets all fields`() {
    val method = SampleClient::doSomething
    val action = ClientAction(
      name = "MyClient.doSomething",
      function = method,
      parameterTypes = listOf(typeOf<String>(), typeOf<Int>()),
      returnType = typeOf<String>(),
    )
    assertEquals("MyClient.doSomething", action.name)
    assertEquals(method, action.function)
    assertEquals(2, action.parameterTypes.size)
    assertEquals(typeOf<String>(), action.returnType)
  }

  @Test
  fun `data class equality works for primary constructor`() {
    val method = SampleClient::doSomething
    val action1 = ClientAction(
      name = "MyClient.doSomething",
      function = method,
      parameterTypes = listOf(typeOf<String>(), typeOf<Int>()),
      returnType = typeOf<String>(),
    )
    val action2 = ClientAction(
      name = "MyClient.doSomething",
      function = method,
      parameterTypes = listOf(typeOf<String>(), typeOf<Int>()),
      returnType = typeOf<String>(),
    )
    assertEquals(action1, action2)
  }

  @Test
  fun `data class copy works`() {
    val method = SampleClient::doSomething
    val action = ClientAction(
      name = "MyClient.doSomething",
      function = method,
      parameterTypes = listOf(typeOf<String>(), typeOf<Int>()),
      returnType = typeOf<String>(),
    )
    val copied = action.copy(name = "OtherClient.doSomething")
    assertEquals("OtherClient.doSomething", copied.name)
    assertEquals(action.function, copied.function)
    assertEquals(action.parameterTypes, copied.parameterTypes)
    assertEquals(action.returnType, copied.returnType)
  }
}
