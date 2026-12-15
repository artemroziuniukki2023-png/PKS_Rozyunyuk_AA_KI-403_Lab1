# Інструкція запуску

## 1. Запуск AI-агента (GitHub Copilot, VS Code)
1. Відкрийте папку репозиторію у VS Code, увійдіть у GitHub Copilot (потрібні розширення Copilot і Copilot Chat).
2. У Copilot Chat виберіть режим **Agent** і агента **maven-builder** (береться з `.github/agents`).
3. Введіть `/init` — Copilot виконає `git-init`, `create-project`, `create-build`, `create-actions`, `check` і виведе підсумкову таблицю.
4. Для окремих кроків використовуйте `/git-init`, `/create-project`, `/create-build`, `/create-actions`, `/check`.
5. Якщо крок завершився помилкою, агент зупиняється й описує її — виправте причину та повторіть `/init` (він безпечний для повторного запуску).

## 2. Збірка та запуск самого проєкту
Потрібні **JDK 17+** і **Maven 3.6+**.
```bash
./ci.sh                         # Linux / macOS: mvn verify, потім java -jar target/hello.jar
ci.bat                          # Windows
```
Очікуваний вивід наприкінці:
```
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
Hello, World!
2 + 3 = 5
```

## 3. Локальна перевірка
```bash
bash scripts/check.sh           # RESULT: PASS (51/51)
```

## 4. Перевірка в GitHub Actions
Після `push` або Pull Request у гілки `develop`/`master` на вкладці **Actions** запускається workflow CI із трьома job
(ubuntu-latest, windows-latest, macos-15). JAR-файл `hello.jar` зберігається як артефакт запуску.
