# MSA 과정 실습

LG CNS 7기 MSA 과정 실습 모음. 쇼핑몰(회원·상품·주문)을 하나로 된 앱(모놀리식)에서 여러 서비스(MSA)로 나눠 가며 배운다.

- 날마다 새 시작 폴더(`dayNN-start`)를 받아 그 폴더에서 실습함
- 전날 내 코드를 이어 쓰지 않음. 전날 완성본이 다음 날 폴더에 들어 있음
- 그날 할 일은 각 폴더의 `README.md`에 있음

## 폴더

```
msa/
├─ README.md          ← 이 파일 (매일 시작할 때 보는 체크리스트)
├─ day01-start/       ← 1일차: 모놀리식 쇼핑몰, 주문 기능 TODO
└─ day02-start/ ...   ← 받는 대로 추가
```

## 준비물 (한 번만)

| 무엇 | 어디 / 이름 |
|---|---|
| JDK 21 | `C:\java\jdk-21.0.13.1+2` (Temurin 21) |
| Docker Desktop | 2일차부터 씀 |
| VS Code 확장 | Extension Pack for Java (Microsoft), Spring Boot Extension Pack (VMware), REST Client (Huachao Mao), Todo Tree, Error Lens, Docker (Microsoft) |

> 컴퓨터 기본 자바는 JDK 17(`C:\Program Files\Eclipse Adoptium\jdk-17...`)이다. 이 과정은 **21**이 필요하니 아래 설정을 꼭 한다.

## JDK 21 설정

### 확인

```powershell
java -version        # openjdk version "21..." 이 나와야 함
```

### 방법 1. 터미널마다 잠깐 바꾸기 (터미널을 닫으면 원래대로)

PowerShell (VS Code 기본 터미널):

```powershell
$env:JAVA_HOME="C:\java\jdk-21.0.13.1+2"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
java -version
```

Git Bash:

```bash
export JAVA_HOME="/c/java/jdk-21.0.13.1+2"
export PATH="$JAVA_HOME/bin:$PATH"
java -version
```

### 방법 2. 아예 바꾸기 (한 번만 하면 됨)

1. 윈도우 검색 → "시스템 환경 변수 편집" → 환경 변수
2. `JAVA_HOME` 새로 만들기 → 값 `C:\java\jdk-21.0.13.1+2`
3. `Path` 편집 → `%JAVA_HOME%\bin` 추가 → **맨 위로** 올리기 (JDK 17보다 위)
4. VS Code를 **완전히 껐다 켜기** (Reload Window로는 새 환경 변수를 못 읽음)

### VS Code가 21을 쓰게 하기

`Ctrl+Shift+P` → "Preferences: Open User Settings (JSON)" → 아래 추가

```json
"java.configuration.runtimes": [
  { "name": "JavaSE-21", "path": "C:\\java\\jdk-21.0.13.1+2", "default": true }
],
"java.import.gradle.java.home": "C:\\java\\jdk-21.0.13.1+2"
```

바꾼 뒤 `Ctrl+Shift+P` → "Java: Clean Java Language Server Workspace" (또는 "Developer: Reload Window")

## 매일 실습 시작 순서

1. 받은 압축을 `msa/dayNN-start`로 풀기
2. 받은 그대로 먼저 저장 (Git Bash, `msa`에서)
   ```bash
   git add dayNN-start
   git commit -m "study: dayNN-start 받은 그대로"
   ```
3. VS Code → File → Open Folder → **`dayNN-start` 폴더**를 연다 (`msa` 통째로 열지 않기)
4. 터미널에서 JDK 21 확인 (`java -version`, 17이면 위 방법 1)
5. 실행
   ```powershell
   .\gradlew.bat bootRun          # Git Bash: ./gradlew bootRun
   ```
6. 브라우저로 확인 — 주소는 그날 README에 있음 (1일차: http://localhost:8080/products)
7. `requests.http` 열기 → 요청 위의 **Send Request** 눌러 API 확인
8. 왼쪽 Todo Tree로 오늘 채울 `TODO` 자리 찾기
9. 끄기: 서버가 돌고 있는 터미널에서 `Ctrl+C`
10. 끝나면 저장
    ```bash
    git add .
    git commit -m "study: dayNN 실습"
    git push
    ```

## 자주 쓰는 명령

| 하고 싶은 것 | 명령 |
|---|---|
| 서버 켜기 | `.\gradlew.bat bootRun` |
| 다른 포트로 하나 더 켜기 | `.\gradlew.bat bootRun --args='--server.port=8090'` |
| 깨끗이 다시 빌드 | `.\gradlew.bat clean build` |
| 부하 스크립트 (1일차 A-3) | `.\scripts\load-orders.ps1` / `.\scripts\measure-products.ps1` |
| 도커 설치 확인 | `docker version`, `docker compose version` |
| 8080 쓰는 프로그램 찾기 | `netstat -ano \| findstr :8080` |
| 그 프로그램 끄기 | `taskkill /PID 번호 /F` |

## 안 될 때

| 증상 | 해결 |
|---|---|
| `java -version`이 17 | JDK 21 설정 방법 1 또는 2 → 터미널 새로 열기 |
| `Cannot find a Java installation ... languageVersion=21` | Gradle이 `C:\java`의 JDK 21을 못 찾은 것 → PowerShell에서 `Add-Content -Path "$env:USERPROFILE\.gradle\gradle.properties" -Value "org.gradle.java.installations.paths=C:/java/jdk-21.0.13.1+2"` 한 번 실행 → Clean Java Language Server Workspace |
| VS Code에서 빨간 줄·빌드 실패 | User Settings(JSON) 확인 → Clean Java Language Server Workspace |
| `Port 8080 was already in use` | 다른 터미널의 서버를 `Ctrl+C`로 끄거나, 위 netstat → taskkill |
| `.ps1` 실행이 막힘 | `powershell -ExecutionPolicy Bypass -File scripts\load-orders.ps1` |
| docker 명령 오류 | Docker Desktop을 켜고 고래 아이콘이 멈출 때까지 기다리기 |
| `git commit`에 "nothing added to commit" | `git add`를 먼저 안 한 것 → `git add .` 후 다시 commit |
| `embedded git repository` 경고 | `msa` 안에 `.git`이 있는 다른 레포를 넣은 것 → 그 폴더는 `msa` 밖으로 옮기기 |

## 커밋 규칙

- 실습 코드는 `study: ...` (예: `study: day01 주문 기능`)
- `build/`, `.gradle/`, `bin/`, `.vscode/` 등은 각 day 폴더의 `.gitignore`가 빼 줌
