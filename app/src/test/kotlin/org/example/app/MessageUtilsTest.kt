package org.example.app

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

internal class MessageUtilsTest {
  @Test fun testGetMessage() {
    assertEquals("Hello World!", MessageUtils.getMessage())
  }
}
