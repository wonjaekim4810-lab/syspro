package kr.ac.linkguard.data

import kr.ac.linkguard.BuildConfig
import kr.ac.linkguard.core.UrlTools
import java.net.URI

internal object AiServerAddress {
    private const val EMULATOR_AUTHORITY = "10.0.2.2:8765"
    private const val EMULATOR_ADDRESS = "http://$EMULATOR_AUTHORITY"

    val addressHint: String
        get() = if (BuildConfig.DEBUG) EMULATOR_ADDRESS else "https://api.your-domain.com"

    fun normalize(value: String): String {
        val normalized = UrlTools.normalize(value.trim())
        val uri = URI(normalized)
        require(uri.rawUserInfo == null && uri.rawQuery == null && uri.rawFragment == null) {
            "사용자 정보·쿼리·프래그먼트가 없는 AI 서버 기본 주소를 입력해 주세요."
        }
        val emulatorHttp = BuildConfig.DEBUG &&
            uri.scheme == "http" &&
            uri.rawAuthority == EMULATOR_AUTHORITY &&
            (uri.rawPath.isNullOrEmpty() || uri.rawPath == "/")
        require(uri.scheme == "https" || emulatorHttp) {
            if (BuildConfig.DEBUG) "HTTPS 또는 $EMULATOR_ADDRESS 주소를 입력해 주세요."
            else "HTTPS 서버 주소를 입력해 주세요."
        }
        return normalized.trimEnd('/')
    }
}
