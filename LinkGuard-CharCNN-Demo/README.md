# LinkGuard CharCNN Demo

- `android/`에는 기존 Kotlin 앱과 Gradle 프로젝트를 담았습니다.
- `server/`에는 CharCNN 추론과 WDM·RWDM·MAM URL 특징 분석을 담았습니다. 실행 전 보유한 `charcnn.pt`를 `server/models/charcnn.pt`에 복사하세요. 공개 저장소에는 소스와 실행 안내를 제공합니다.

Windows에서는 [서버 README의 CharCNN 시연 실행 절차](server/README.md#charcnn-시연-실행-windows-powershell)를 따르세요. 명령은 `server/` 폴더에서 실행합니다. 먼저 `/health`가 `ready`인지 확인하세요.

Android Studio에서 `android/`를 열 수 있습니다. 실기기에서는 기기에서 접근 가능한 HTTPS 서버 주소를 앱 설정에 저장하고 원격 분석을 켭니다. 서버의 PC 로컬 확인에는 README에 적힌 루프백 HTTP 주소를 사용합니다.

CharCNN은 위험 점수를 계산합니다. 자체 특징 추출기는 관찰한 URL 특징을 같은 응답에 표시합니다. 예측 API와 기존 Kotlin 응답 파서는 로컬에서 검증했습니다.
