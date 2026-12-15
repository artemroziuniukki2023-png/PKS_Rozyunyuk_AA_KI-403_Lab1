---
name: maven-test
description: Створює pom.xml (Java 17, JUnit 5, jar з Main-Class), тест BasicAddition та скрипти складання ci.sh / ci.bat. Використовуй для налаштування Maven-складання й автоматичного тестування.
---

# maven-test

## Призначення
Налаштувати складання **Maven** та автоматичні юніт-тести **JUnit 5**, а також кросплатформні скрипти для CI.

## Коли застосовувати
Команда `create-build` або відповідний крок `init`.

## Входи
| Параметр | За замовчуванням | Опис |
|---|---|---|
| `java_release` | `17` | цільова версія Java (`maven.compiler.release`) |
| `junit_version` | `5.10.2` | версія JUnit Jupiter |

## Дії
1. `pom.xml`: `groupId=ua.lpnu.ki403`, `artifactId=hello`, UTF-8, `maven.compiler.release=17`,
   залежність `junit-jupiter` (scope `test`), `maven-surefire-plugin`, `maven-jar-plugin` із `Main-Class`,
   `finalName=hello`.
2. `MathLibTest.java`: тест з `@DisplayName("BasicAddition")` перевіряє `add(2, 3) == 5`, `add(-1, 1) == 0`,
   `add(0, 0) == 0`.
3. `ci.sh` (Linux/macOS): `mvn -B -ntp verify`, потім `java -jar target/hello.jar`.
4. `ci.bat` (Windows): те саме з перевіркою `if errorlevel 1 exit /b 1`.
5. Скрипти завершуються з ненульовим кодом при будь-якій помилці (`set -euo pipefail`).

## Виходи (файли)
`pom.xml`, `src/test/java/ua/lpnu/hello/MathLibTest.java`, `ci.sh`, `ci.bat`.

## Перевірки
- `./ci.sh` завершується з кодом 0;
- створено `target/hello.jar`;
- у виводі Maven є `Tests run: 3, Failures: 0, Errors: 0` для `MathLibTest` та `BUILD SUCCESS`.

## Приклад
Вхід: `java_release=17` → після `./ci.sh` у консолі `BUILD SUCCESS` і рядок `Hello, World!`.

## Типові помилки
- `mvn` не знайдено → зупинись і повідом, що потрібен Maven ≥ 3.6 та JDK ≥ 17.
- Немає мережі для завантаження залежностей → повідом; не підставляй вигадані локальні репозиторії.
- Тест не проходить → не змінюй очікувані значення; виправ код або повідом про помилку.
