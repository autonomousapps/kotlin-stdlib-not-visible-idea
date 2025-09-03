package org.example.app

import org.example.utilities.StringUtils

fun main() {
  val tokens = StringUtils.split(MessageUtils.getMessage())
  val result = StringUtils.join(tokens)
}
