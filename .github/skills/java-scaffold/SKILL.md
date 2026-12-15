---
name: java-scaffold
description: Створює каркас Java-проєкту Hello World (пакет ua.lpnu.hello, класи Main і MathLib, README.md, .gitignore). Використовуй для початкового створення структури проєкту.
---

# java-scaffold

## Призначення
Підготувати початкову структуру Maven-проєкту: каталоги стандартної розкладки, клас із точкою входу,
допоміжну бібліотечну функцію, README та `.gitignore`.

## Коли застосовувати
Команда `create-project` або перший крок `init`, коли `src/main/java/.../Main.java` ще не існує.

## Входи
| Параметр | За замовчуванням | Опис |
|---|---|---|
| `package` | `ua.lpnu.hello` | Java-пакет проєкту |
| `artifact` | `hello` | назва артефакту (`target/hello.jar`) |

## Дії
1. Створи каталоги `src/main/java/ua/lpnu/hello`, `src/test/java/ua/lpnu/hello`, `docs`, `scripts` (якщо відсутні).
2. Створи `MathLib.java` — клас із методом `static int add(int a, int b)`.
3. Створи `Main.java`, який друкує `Hello, World!` та результат `MathLib.add(2, 3)`.
4. Створи або **доповни** `README.md` (ПІП, група, варіант, опис, запуск агента, запуск проєкту).
5. Створи або **доповни** `.gitignore`: `target/`, `*.class`, `*.jar`, `*.log`, `.env`, `.idea/`, `.vscode/`, `.DS_Store`.

## Виходи (файли)
`src/main/java/ua/lpnu/hello/Main.java`, `src/main/java/ua/lpnu/hello/MathLib.java`, `README.md`, `.gitignore`.

## Перевірки
- `Main.java` існує й містить `public static void main`;
- `.gitignore` містить рядок `target/`;
- `README.md` містить команду запуску проєкту.

## Приклад
Вхід: `package=ua.lpnu.hello` → вихід: клас `ua.lpnu.hello.Main`, що друкує `Hello, World!`.

## Типові помилки
- Файл уже існує й відрізняється від шаблону → не перезаписуй, доповни лише відсутнє та повідом.
- Пакет не збігається з каталогом → виправ розташування файла, а не оголошення пакета.
