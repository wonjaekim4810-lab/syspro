package kr.ac.linkguard.data

import kr.ac.linkguard.BuildConfig
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class AiServerAddressTest {
    @Test
    fun allowsHttpsAndPreservesBasePath() {
        assertEquals("https://api.example.com:8443/base", AiServerAddress.normalize("HTTPS://API.Example.com:8443/base/"))
        assertEquals("https://api.example.com", AiServerAddress.normalize("api.example.com"))
    }

    @Test
    fun emulatorHttpWorksOnlyInDebug() {
        for (url in listOf("http://10.0.2.2:8765", "http://10.0.2.2:8765/")) {
            if (BuildConfig.BUILD_TYPE == "debug") {
                assertEquals("http://10.0.2.2:8765", AiServerAddress.normalize(url))
            } else {
                assertThrows(IllegalArgumentException::class.java) { AiServerAddress.normalize(url) }
            }
        }
    }

    @Test
    fun rejectsOtherHttpDestinationsAndNonBaseUrls() {
        for (url in listOf(
            "http://127.0.0.1:8765",
            "http://10.0.2.20:8765",
            "http://10.0.2.2",
            "http://10.0.2.2:8766",
            "http://10.0.2.2:8765/predict",
            "http://10.0.2.2:8765/?debug",
            "http://10.0.2.2:8765/#health",
            "https://api.example.com?query=1",
            "https://api.example.com#fragment",
            "https://user@api.example.com"
        )) {
            assertThrows(url, IllegalArgumentException::class.java) { AiServerAddress.normalize(url) }
        }
    }
}
