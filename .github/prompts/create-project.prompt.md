---
mode: agent
agent: maven-builder
description: Створює каркас Hello World проєкту на Java (skill java-scaffold).
---

# Command: create-project

## Передумови
Виконано `git-init` (існує `.gitignore`).

## Дії
Виконай skill **java-scaffold** з параметрами `package=ua.lpnu.hello`, `artifact=hello`.
Наявні файли не перезаписуй — лише доповнюй відсутнє.

## Очікувані файли
`src/main/java/ua/lpnu/hello/Main.java`, `src/main/java/ua/lpnu/hello/MathLib.java`, `README.md`.

## Перевірка
`test -f src/main/java/ua/lpnu/hello/Main.java && grep -q "static void main" src/main/java/ua/lpnu/hello/Main.java`; `grep -q "^target/" .gitignore`.

## При помилці
Повідом, який файл не створено, і зупинись: `create-project: <файл> not created`.
