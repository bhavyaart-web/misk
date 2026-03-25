package misk.exceptions

import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junit.jupiter.api.Test

class WebActionExceptionTest {
  @Test
  fun `NotFoundException has 404 status code`() {
    val ex = NotFoundException("not here")
    assertEquals(404, ex.code)
    assertEquals("not here", ex.message)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `UnauthenticatedException has 401 status code`() {
    val ex = UnauthenticatedException("bad credentials")
    assertEquals(401, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `UnauthorizedException has 403 status code`() {
    val ex = UnauthorizedException("forbidden")
    assertEquals(403, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `BadRequestException has 400 status code`() {
    val ex = BadRequestException("bad input")
    assertEquals(400, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `ConflictException has 409 status code`() {
    val ex = ConflictException("conflict")
    assertEquals(409, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `UnprocessableEntityException has 422 status code`() {
    val ex = UnprocessableEntityException("unprocessable")
    assertEquals(422, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `TooManyRequestsException has 429 status code`() {
    val ex = TooManyRequestsException("slow down")
    assertEquals(429, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `ClientClosedRequestException has 499 status code`() {
    val ex = ClientClosedRequestException("client gone")
    assertEquals(499, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `ResourceUnavailableException has 503 status code and masked response body`() {
    val ex = ResourceUnavailableException("db is down")
    assertEquals(503, ex.code)
    assertEquals("RESOURCE_UNAVAILABLE", ex.responseBody)
    assertEquals("db is down", ex.message)
    assertFalse(ex.isClientError)
    assertTrue(ex.isServerError)
  }

  @Test
  fun `BadGatewayException has 502 status code and masked response body`() {
    val ex = BadGatewayException("upstream failed")
    assertEquals(502, ex.code)
    assertEquals("BAD_GATEWAY", ex.responseBody)
    assertEquals("upstream failed", ex.message)
    assertFalse(ex.isClientError)
    assertTrue(ex.isServerError)
  }

  @Test
  fun `GatewayTimeoutException has 504 status code and masked response body`() {
    val ex = GatewayTimeoutException("timed out")
    assertEquals(504, ex.code)
    assertEquals("GATEWAY_TIMEOUT", ex.responseBody)
    assertEquals("timed out", ex.message)
    assertFalse(ex.isClientError)
    assertTrue(ex.isServerError)
  }

  @Test
  fun `PayloadTooLargeException has 413 status code`() {
    val ex = PayloadTooLargeException("too big")
    assertEquals(413, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `UnsupportedMediaTypeException has 415 status code`() {
    val ex = UnsupportedMediaTypeException("wrong type")
    assertEquals(415, ex.code)
    assertTrue(ex.isClientError)
    assertFalse(ex.isServerError)
  }

  @Test
  fun `exception with cause preserves it`() {
    val cause = RuntimeException("root cause")
    val ex = NotFoundException("not here", cause)
    assertEquals(cause, ex.cause)
  }

  @Test
  fun `default message is empty string`() {
    val ex = NotFoundException()
    assertEquals("", ex.message)
  }

  @Test
  fun `requireRequest throws BadRequestException when check fails`() {
    val ex = assertFailsWith<BadRequestException> {
      requireRequest(false) { "validation failed" }
    }
    assertEquals("validation failed", ex.message)
  }

  @Test
  fun `requireRequest does not throw when check passes`() {
    requireRequest(true) { "should not throw" }
  }
}
