---
mode: agent
agent: maven-builder
description: Створює GitHub Actions workflow із матрицею трьох ОС (skill actions-matrix).
---

# Command: create-actions

## Передумови
Виконано `create-build` (існують `ci.sh` і `ci.bat`).

## Дії
Виконай skill **actions-matrix** з параметрами `branches=develop,master`, `java_version=17`.

## Очікувані файли
`.github/workflows/ci.yml`.

## Перевірка
`python3 -c "import yaml; yaml.safe_load(open('.github/workflows/ci.yml'))"`; файл містить `ubuntu-latest`, `windows-latest`, `macos-` і виклики `ci.sh`, `ci.bat`; немає `secrets.`.

## При помилці
Зупинись із повідомленням `create-actions: <яка перевірка не пройшла>`.
