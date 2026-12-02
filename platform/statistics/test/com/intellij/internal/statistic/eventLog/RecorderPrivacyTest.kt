// Copyright 2000-2026 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
package com.intellij.internal.statistic.eventLog

import com.intellij.internal.statistic.utils.StatisticsUploadAssistant
import com.intellij.testFramework.junit5.TestApplication
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

@TestApplication
class RecorderPrivacyTest {
  @Test fun `collect stays off when no external setting forces it`() {
    assertFalse(StatisticsUploadAssistant.isCollectAllowedOrForced())
  }

  @Test fun `no registered recorder records or sends`() {
    val providers = StatisticsEventLoggerProvider.EP_NAME.extensionList
    assertTrue(providers.isNotEmpty(), "no recorder was found, so the check would prove nothing")
    for (provider in providers) {
      assertFalse(provider.isRecordEnabled(), "${provider.recorderId} records")
      assertFalse(provider.isSendEnabled(), "${provider.recorderId} sends")
    }
  }
}
