# Докази перевірки

Середовище: macOS 14.8 (Apple M1), JDK 21 (Oracle), Apache Maven 3.9.9, Python 3.13.

## 1. Локальне складання й тест
```
$ ./ci.sh
[INFO] Running ua.lpnu.hello.MathLibTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.038 s -- in ua.lpnu.hello.MathLibTest
[INFO] Building jar: .../target/hello.jar
[INFO] BUILD SUCCESS
Hello, World!
2 + 3 = 5
```

## 2. Детермінована перевірка агента
```
$ bash scripts/check.sh
...
RESULT: PASS (51/51)
```

## 3. Захист: чи реагує `check` на зламані дані
Експерименти виконано на копіях репозиторію, основний код не змінювався.

| Експеримент | Зміна | Результат `check` |
|---|---|---|
| А | у `MathLib.add` замінено `a + b` на `a - b` | `RESULT: FAIL (47/51 passed, 4 failed)` — не збирається (тест `BasicAddition` падає), немає `hello.jar`, немає виводу програми |
| Б | з `ci.yml` вилучено матрицю ОС (залишився лише `ubuntu-latest`) | `RESULT: FAIL (49/51 passed, 2 failed)` — відсутні `windows-latest` і macOS |

Висновок: перевірка справді виявляє і зламаний код, і зламану конфігурацію CI.
