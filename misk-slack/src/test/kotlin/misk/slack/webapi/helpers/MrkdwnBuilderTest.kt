package misk.slack.webapi.helpers

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class MrkdwnBuilderTest {
  @Test
  fun `plain text is appended as-is`() {
    val result = buildMrkdwn { append("hello world") }
    assertThat(result).isEqualTo("hello world")
  }

  @Test
  fun `ampersand is escaped`() {
    val result = buildMrkdwn { append("a & b") }
    assertThat(result).isEqualTo("a &amp; b")
  }

  @Test
  fun `less than is escaped`() {
    val result = buildMrkdwn { append("a < b") }
    assertThat(result).isEqualTo("a &lt; b")
  }

  @Test
  fun `greater than is escaped`() {
    val result = buildMrkdwn { append("a > b") }
    assertThat(result).isEqualTo("a &gt; b")
  }

  @Test
  fun `backtick is replaced with single quote`() {
    val result = buildMrkdwn { append("use `code` here") }
    assertThat(result).isEqualTo("use 'code' here")
  }

  @Test
  fun `hash is followed by zero-width space`() {
    val result = buildMrkdwn { append("#channel") }
    assertThat(result).isEqualTo("#${zwsp}channel")
  }

  @Test
  fun `at sign is followed by zero-width space`() {
    val result = buildMrkdwn { append("@user") }
    assertThat(result).isEqualTo("@${zwsp}user")
  }

  @Test
  fun `colon is followed by zero-width space`() {
    val result = buildMrkdwn { append("Notice:") }
    assertThat(result).isEqualTo("Notice:${zwsp}")
  }

  @Test
  fun `asterisk is wrapped in zero-width spaces and backticks`() {
    val result = buildMrkdwn { append("*bold*") }
    assertThat(result).isEqualTo("${zwsp}`*`${zwsp}bold${zwsp}`*`${zwsp}")
  }

  @Test
  fun `underscore is wrapped in zero-width spaces and backticks`() {
    val result = buildMrkdwn { append("_italic_") }
    assertThat(result).isEqualTo("${zwsp}`_`${zwsp}italic${zwsp}`_`${zwsp}")
  }

  @Test
  fun `tilde is wrapped in zero-width spaces and backticks`() {
    val result = buildMrkdwn { append("~strike~") }
    assertThat(result).isEqualTo("${zwsp}`~`${zwsp}strike${zwsp}`~`${zwsp}")
  }

  @Test
  fun `appendLink formats correctly`() {
    val builder = MrkdwnBuilder()
    builder.appendLink("https://example.com", "Example")
    assertThat(builder.build()).isEqualTo("<https://example.com|Example>")
  }

  @Test
  fun `appendLink escapes label characters`() {
    val builder = MrkdwnBuilder()
    builder.appendLink("https://example.com", "A & B")
    assertThat(builder.build()).isEqualTo("<https://example.com|A &amp; B>")
  }

  @Test
  fun `appendLink rejects url with pipe`() {
    val builder = MrkdwnBuilder()
    assertThatThrownBy {
      builder.appendLink("https://example.com|bad", "label")
    }.isInstanceOf(IllegalArgumentException::class.java)
  }

  @Test
  fun `appendLink rejects url with greater than`() {
    val builder = MrkdwnBuilder()
    assertThatThrownBy {
      builder.appendLink("https://example.com>bad", "label")
    }.isInstanceOf(IllegalArgumentException::class.java)
  }

  @Test
  fun `appendBlockquotePrefix adds prefix`() {
    val builder = MrkdwnBuilder()
    builder.appendBlockquotePrefix()
    builder.append("quoted text")
    assertThat(builder.build()).isEqualTo("> quoted text")
  }

  @Test
  fun `empty builder returns empty string`() {
    val result = buildMrkdwn { }
    assertThat(result).isEqualTo("")
  }

  @Test
  fun `multiple appends are concatenated`() {
    val builder = MrkdwnBuilder()
    builder.append("hello ")
    builder.append("world")
    assertThat(builder.build()).isEqualTo("hello world")
  }
}
