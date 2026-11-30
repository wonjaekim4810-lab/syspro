# LinkGuard CharCNN Demo

- `android/`에는 기존 Kotlin 앱과 Gradle 프로젝트를 담았습니다.
- `server/`에는 CharCNN 추론과 WDM·RWDM·MAM URL 특징 분석을 담았습니다. 실행 전 보유한 `charcnn.pt`를 `server/models/charcnn.pt`에 복사하세요. 공개 저장소에는 소스와 실행 안내를 제공합니다.

Windows에서는 [서버 README의 CharCNN 시연 실행 절차](server/README.md#charcnn-시연-실행-windows-powershell)를 따르세요. 명령은 `server/` 폴더에서 실행합니다. 먼저 `/health`가 `ready`인지 확인하세요.

## Android 에뮬레이터에서 연결

1. PC의 서버가 `127.0.0.1:8765`에서 실행 중이고 `/health`가 `ready`인지 확인합니다. 이미 실행 중인 서버는 그대로 사용합니다.
2. Android Studio에서 `android/`를 열고 Gradle JDK 21로 Sync합니다. Build Variants에서 `debug`를 빌드하고 에뮬레이터에서 실행합니다.
3. 앱에서 **설정 → 분석 엔진**으로 이동합니다. AI 서버 기본 주소에 `http://10.0.2.2:8765`를 입력해 저장한 뒤 **AI 서버 사용**을 켭니다.
4. 수동 URL 검사에 `https://www.example.com`과 `http://secure1login.example/verify?account=1`을 입력하여 PC의 `/predict` 응답과 비교합니다.

`10.0.2.2`는 Android Emulator에서 호스트 PC의 루프백에 접근하는 주소입니다. Windows PowerShell에서는 `http://127.0.0.1:8765/health`로 확인합니다. 앱 설정에는 `/health`나 `/predict`를 붙이지 않습니다. Release 빌드나 실기기에서는 기기에서 접근할 수 있는 HTTPS 서버 주소를 사용합니다.

빌드와 단위 테스트는 `android/`의 PowerShell에서 실행합니다.

```powershell
.\gradlew.bat :app:assembleDebug :app:assembleRelease :app:testDebugUnitTest :app:testReleaseUnitTest
```

CharCNN은 위험 점수를 계산합니다. 자체 특징 추출기는 관찰한 URL 특징을 같은 응답에 표시합니다. 예측 API와 기존 Kotlin 응답 파서는 로컬에서 검증했습니다.
