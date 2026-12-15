# Журнал взаємодії з AI

> AI-інструмент у цьому журналі: **AI-асистент**. Журнал фіксує запити, важливі відповіді, помилки й прийняті рішення.
> Фактичний запуск `/init` у GitHub Copilot Chat (VS Code) студент виконує самостійно й додає його записи нижче окремим розділом.

| № | Запит студента | Відповідь / дія AI | Результат та рішення |
|---|---|---|---|
| 1 | Виконати ЛР1 за методичкою (task1.pdf): AI-агент, skills, commands, orchestrator, проєкт, CI, документація | Прочитано вимоги; складено план: manifest → skills → commands → проєкт → CI → перевірка → документація | План підтверджено |
| 2 | Номер у списку — 17, варіантів 6 | 17 mod 6 = 5 → за таблицею методички **варіант 5: Java, Maven, JUnit** | У README зафіксовано варіант; skills і commands написано під Java/Maven |
| 3 | Створити manifest, 3 skills, 6 commands | Створено `.github/agents/maven-builder.agent.md`, skills `java-scaffold`, `maven-test`, `actions-matrix`, commands `git-init`, `create-project`, `create-build`, `create-actions`, `check`, `init` | Кожен skill має розділи «Призначення», «Входи», «Виходи», «Перевірки», «Типові помилки» |
| 4 | Створити проєкт, pom.xml, тест, CI | `Main.java`, `MathLib.java`, `MathLibTest.java` (тест `BasicAddition`), `pom.xml` (Java 17, JUnit 5.10.2), `ci.sh`, `ci.bat`, `ci.yml` | Логіка складання лише в `ci.sh`/`ci.bat`, workflow тільки викликає їх |
| 5 | Налаштувати Maven на комп’ютері | `brew install maven` завершився помилкою (див. «Помилка 1»); Maven 3.9.9 встановлено з офіційного архіву Apache | `mvn -v` працює, ci.sh проходить |
| 6 | Локальна перевірка | `./ci.sh`: BUILD SUCCESS, `Tests run: 3, Failures: 0`; `bash scripts/check.sh`: **PASS (51/51)** | Докази — у `docs/verification.md` |
| 7 | Навмисно зламати перевірку | На копіях: `a + b` → `a - b`; з `ci.yml` вилучено матрицю ОС | `check` дав `RESULT: FAIL` (47/51 та 49/51) — захист працює |

## Помилки та їх виправлення

### Помилка 1 — Maven не встановлюється через Homebrew
- **Що сталося:** `brew install maven` зупинився: залежність `openjdk` потребує повного Xcode.app, а macOS 14 для Homebrew має
  статус Tier 3 (бінарні пакети не збираються).
- **Як виявлено:** повідомлення «A full installation of Xcode.app is required» і «This is a Tier 3 configuration».
- **Виправлення:** завантажено офіційний архів `apache-maven-3.9.9-bin.tar.gz` з archive.apache.org, перевірено контрольну суму
  SHA-512 (збіглась), розпаковано в `~/tools/`, додано `bin/` до `PATH`. JDK 21 вже був у системі.
- **Рішення:** залежності для складання перевіряти до написання скриптів; у `ci.sh` використовувати лише `mvn` і `java` з `PATH`,
  без прив’язки до шляху встановлення.

## Відомі обмеження (чесно)
- Workflow `ci.yml` у цьому журналі перевірено локально лише **синтаксично**; запуск на Windows/Linux/macOS виконується на GitHub
  після `push` (результати додаються окремо).
- Локально складання перевірялось на macOS (arm64). Windows-скрипт `ci.bat` локально не запускався.
- Фактичне виконання команд агента в Copilot Chat — окремий крок студента.
