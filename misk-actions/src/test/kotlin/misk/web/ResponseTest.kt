package misk.web

import kotlin.test.assertEquals
import kotlin.test.assertNull
import okhttp3.Headers.Companion.headersOf
import org.junit.jupiter.api.Test

class ResponseTest {
  @Test
  fun `default status code is 200`() {
    val response = Response(body = "ok")
    assertEquals(200, response.statusCode)
  }

  @Test
  fun `default headers are empty`() {
    val response = Response(body = "ok")
    assertEquals(0, response.headers.size)
  }

  @Test
  fun `default trailers returns null`() {
    val response = Response(body = "ok")
    assertNull(response.trailers())
  }

  @Test
  fun `custom status code`() {
    val response = Response(body = "created", statusCode = 201)
    assertEquals(201, response.statusCode)
  }

  @Test
  fun `custom headers`() {
    val headers = headersOf("Content-Type", "application/json")
    val response = Response(body = "ok", headers = headers)
    assertEquals("application/json", response.headers["Content-Type"])
  }

  @Test
  fun `toString includes body and status code`() {
    val response = Response(body = "hello", statusCode = 200)
    assertEquals("body=hello, statusCode=200", response.toString())
  }

  @Test
  fun `data class equality`() {
    val response1 = Response(body = "ok", statusCode = 200)
    val response2 = Response(body = "ok", statusCode = 200)
    assertEquals(response1, response2)
  }
}
