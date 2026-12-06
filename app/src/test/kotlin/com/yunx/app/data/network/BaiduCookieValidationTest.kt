package com.yunx.app.data.network

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BaiduCookieValidationTest {
    @Test fun requiresBothNonEmptyCookieFields() {
        assertFalse(BaiduConstants.isValidCookie(null))
        assertFalse(BaiduConstants.isValidCookie("BDUSS=token"))
        assertFalse(BaiduConstants.isValidCookie("BDUSS=token; STOKEN="))
        assertFalse(BaiduConstants.isValidCookie("NOTBDUSS=token; STOKEN=token"))
        assertTrue(BaiduConstants.isValidCookie("BDUSS=token; STOKEN=token"))
        assertTrue(BaiduConstants.isValidCookie("STOKEN=token; BDUSS=token"))
    }
}
