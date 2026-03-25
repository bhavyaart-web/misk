package misk.exceptions

import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.Test

class WebActionExceptionTest {
  @Test
  fun `client error for 4xx status codes`() {
    val exception = WebActionException(400, "bad request")
    assertTrue(exception.isClientError)
    assertFalse(exception.isServerError)
  }

  @Test
  fun `server error for 5xx status codes`() {
    val exception = WebActionException(500, "server error")
    assertFalse(exception.isClientError)
    assertTrue(exception.isServerError)
  }

  @Test
  fun `NotFoundException has 404 status code`() {
    val exception = NotFoundException("not found")
    assertEquals(404, exception.code)
    assertEquals("not found", exception.message)
  }

  @Test
  fun `UnauthenticatedException has 401 status code`() {
    val exception = UnauthenticatedException("unauthenticated")
    assertEquals(401, exception.code)
  }

  @Test
  fun `UnauthorizedException has 403 status code`() {
    val exception = UnauthorizedException("unauthorized")
    assertEquals(403, exception.code)
  }

  @Test
  fun `ResourceUnavailableException has 503 status code and hides message`() {
    val exception = ResourceUnavailableException("internal details")
    assertEquals(503, exception.code)
    assertEquals("RESOURCE_UNAVAILABLE", exception.responseBody)
    assertEquals("internal details", exception.message)
  }

  @Test
  fun `BadRequestException has 400 status code`() {
    val exception = BadRequestException("bad request")
    assertEquals(400, exception.code)
  }

  @Test
  fun `ConflictException has 409 status code`() {
    val exception = ConflictException("conflict")
    assertEquals(409, exception.code)
  }

  @Test
  fun `UnprocessableEntityException has 422 status code`() {
    val exception = UnprocessableEntityException("unprocessable")
    assertEquals(422, exception.code)
  }

  @Test
  fun `TooManyRequestsException has 429 status code`() {
    val exception = TooManyRequestsException("too many")
    assertEquals(429, exception.code)
  }

  @Test
  fun `ClientClosedRequestException has 499 status code`() {
    val exception = ClientClosedRequestException("closed")
    assertEquals(499, exception.code)
  }

  @Test
  fun `BadGatewayException has 502 status code and hides message`() {
    val exception = BadGatewayException("upstream issue")
    assertEquals(502, exception.code)
    assertEquals("BAD_GATEWAY", exception.responseBody)
    assertEquals("upstream issue", exception.message)
  }

  @Test
  fun `GatewayTimeoutException has 504 status code and hides message`() {
    val exception = GatewayTimeoutException("timeout details")
    assertEquals(504, exception.code)
    assertEquals("GATEWAY_TIMEOUT", exception.responseBody)
    assertEquals("timeout details", exception.message)
  }

  @Test
  fun `PayloadTooLargeException has 413 status code`() {
    val exception = PayloadTooLargeException("too large")
    assertEquals(413, exception.code)
  }

  @Test
  fun `UnsupportedMediaTypeException has 415 status code`() {
    val exception = UnsupportedMediaTypeException("unsupported")
    assertEquals(415, exception.code)
  }

  @Test
  fun `exception with cause preserves cause`() {
    val cause = RuntimeException("root cause")
    val exception = BadRequestException("bad", cause)
    assertEquals(cause, exception.cause)
  }

  @Test
  fun `exception default message is empty`() {
    val exception = NotFoundException()
    assertEquals("", exception.message)
  }

  @Test
  fun `requireRequest throws BadRequestException on false`() {
    assertFailsWith<BadRequestException> {
      requireRequest(false) { "check failed" }
    }
  }

  @Test
  fun `requireRequest passes on true`() {
    requireRequest(true) { "should not throw" }
  }
}
