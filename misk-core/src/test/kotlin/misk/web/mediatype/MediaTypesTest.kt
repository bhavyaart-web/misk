package misk.web.mediatype

import okhttp3.MediaType.Companion.toMediaType
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class MediaTypesTest {
  @Test
  fun `fromFileExtension returns correct type for css`() {
    assertThat(MediaTypes.fromFileExtension("css")).isEqualTo(MediaTypes.TEXT_CSS_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for html`() {
    assertThat(MediaTypes.fromFileExtension("html")).isEqualTo(MediaTypes.TEXT_HTML_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for htm`() {
    assertThat(MediaTypes.fromFileExtension("htm")).isEqualTo(MediaTypes.TEXT_HTML_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for gif`() {
    assertThat(MediaTypes.fromFileExtension("gif")).isEqualTo(MediaTypes.IMAGE_GIF_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for ico`() {
    assertThat(MediaTypes.fromFileExtension("ico")).isEqualTo(MediaTypes.IMAGE_ICO_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for jpeg`() {
    assertThat(MediaTypes.fromFileExtension("jpeg")).isEqualTo(MediaTypes.IMAGE_JPEG_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for jpg`() {
    assertThat(MediaTypes.fromFileExtension("jpg")).isEqualTo(MediaTypes.IMAGE_JPEG_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for js`() {
    assertThat(MediaTypes.fromFileExtension("js")).isEqualTo(MediaTypes.APPLICATION_JAVASCRIPT_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for json`() {
    assertThat(MediaTypes.fromFileExtension("json")).isEqualTo(MediaTypes.APPLICATION_JSON_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for png`() {
    assertThat(MediaTypes.fromFileExtension("png")).isEqualTo(MediaTypes.IMAGE_PNG_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for svg`() {
    assertThat(MediaTypes.fromFileExtension("svg")).isEqualTo(MediaTypes.IMAGE_SVG_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for tiff`() {
    assertThat(MediaTypes.fromFileExtension("tiff")).isEqualTo(MediaTypes.IMAGE_TIFF_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for txt`() {
    assertThat(MediaTypes.fromFileExtension("txt")).isEqualTo(MediaTypes.TEXT_PLAIN_UTF8_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for xml`() {
    assertThat(MediaTypes.fromFileExtension("xml")).isEqualTo(MediaTypes.APPLICATION_XML_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for zip`() {
    assertThat(MediaTypes.fromFileExtension("zip")).isEqualTo(MediaTypes.APPLICATION_ZIP_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for jwt`() {
    assertThat(MediaTypes.fromFileExtension("jwt")).isEqualTo(MediaTypes.APPLICATION_JWT_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns correct type for form-data`() {
    assertThat(MediaTypes.fromFileExtension("form-data")).isEqualTo(MediaTypes.FORM_DATA_MEDIA_TYPE)
  }

  @Test
  fun `fromFileExtension returns octet-stream for unknown extension`() {
    assertThat(MediaTypes.fromFileExtension("xyz")).isEqualTo(MediaTypes.APPLICATION_OCTETSTREAM_MEDIA_TYPE)
    assertThat(MediaTypes.fromFileExtension("unknown")).isEqualTo(MediaTypes.APPLICATION_OCTETSTREAM_MEDIA_TYPE)
  }

  @Test
  fun `asMediaType extension parses valid media type`() {
    val mediaType = "application/json".asMediaType()
    assertThat(mediaType.type).isEqualTo("application")
    assertThat(mediaType.subtype).isEqualTo("json")
  }

  @Test
  fun `asMediaRange extension parses valid media range`() {
    val range = "text/html".asMediaRange()
    assertThat(range.type).isEqualTo("text")
    assertThat(range.subtype).isEqualTo("html")
  }

  @Test
  fun `wildcardCount is 2 for wildcard type`() {
    val mediaType = "*/*".toMediaType()
    assertThat(mediaType.wildcardCount).isEqualTo(2)
  }

  @Test
  fun `wildcardCount is 1 for wildcard subtype`() {
    val mediaType = "text/*".toMediaType()
    assertThat(mediaType.wildcardCount).isEqualTo(1)
  }

  @Test
  fun `wildcardCount is 0 for specific type`() {
    val mediaType = "text/html".toMediaType()
    assertThat(mediaType.wildcardCount).isEqualTo(0)
  }

  @Test
  fun `compareTo orders by wildcard count`() {
    val all = "*/*".toMediaType()
    val textWild = "text/*".toMediaType()
    val textHtml = "text/html".toMediaType()

    assertThat(all.compareTo(textHtml)).isGreaterThan(0)
    assertThat(textHtml.compareTo(all)).isLessThan(0)
    assertThat(textWild.compareTo(textHtml)).isGreaterThan(0)
    assertThat(textHtml.compareTo(textWild)).isLessThan(0)
    assertThat(textHtml.compareTo(textHtml)).isEqualTo(0)
  }
}
