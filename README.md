# ЛР1 — AI-агент для автоматизації складання (Java / Maven / JUnit 5)

| | |
|---|---|
| Студент | Розюнюк Артем Анатолійович, група КІ-403 |
| Номер у списку | 17 → варіант 5 (17 mod 6 = 5) |
| Варіант | 5: мова **Java**, система складання **Maven**, тестування **JUnit** |
| Викладач / ревюер | `andrii-s-spitzer-lpnu-ua` |

## Що це
Агент `maven-builder` (формат GitHub Copilot: `.github/agents`, `.github/skills`, `.github/prompts`) відтворювано створює
мінімальний кросплатформний проєкт Hello World з юніт-тестом і CI для Windows, Linux та macOS.

## Структура
```
.github/agents/maven-builder.agent.md   manifest агента (роль, межі, заборони, критерії)
.github/skills/                          java-scaffold, maven-test, actions-matrix
.github/prompts/                         commands: git-init, create-project, create-build, create-actions, check, init
.github/workflows/ci.yml                 CI: матриця ubuntu / windows / macOS
scripts/check.sh                         детермінована локальна перевірка (команда check)
src/main/java/ua/lpnu/hello/             Main.java, MathLib.java
src/test/java/ua/lpnu/hello/             MathLibTest.java (тест BasicAddition)
pom.xml, ci.sh, ci.bat                   складання та скрипти для CI
docs/                                    architecture, usage, ai-log, verification
```

## Запуск агента
У VS Code з GitHub Copilot Chat (режим Agent) виберіть агента `maven-builder` і виконайте команду `/init`
(оркестратор). Кроки: `git-init` → `create-project` → `create-build` → `create-actions` → `check`.
Окремі кроки запускаються командами `/git-init`, `/create-project`, `/create-build`, `/create-actions`, `/check`.

## Запуск проєкту
Потрібні JDK 17+ та Maven 3.6+.
```bash
./ci.sh          # Linux / macOS: mvn verify + запуск target/hello.jar
ci.bat           # Windows
bash scripts/check.sh   # повна перевірка (RESULT: PASS)
```

## Git-процес
`master` → `develop` (агент + інструкції) → `feature/hello-world` (повний проєкт) → Pull Request `lab1/finish` у `develop`.
