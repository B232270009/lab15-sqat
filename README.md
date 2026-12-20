# Лаборатори 15 — Git workflow, PR review ба CI

**F.CSA313 · Программ хангамжийн чанарын баталгаа ба тест · 2026**

| Оролцогч | GitHub |
|---|---|
| Оюутны код | [B232270009](https://github.com/B232270009) |
| Хамтрагч · Tuguldur Natsagdorj | [Guestono](https://github.com/Guestono) |

## Ажиллуулсан орчин

[`java -version` болон `mvn -version` командын гаралт](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /home/guestono/Documents/University/csa313/lab15/.tools/jdk17
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.12.121+deb13-amd64", arch: "amd64", family: "unix"
```

Төслийн үндсэн хавтсанд `mvn -B verify` ажиллуулж шалгалтыг давтана. [GitHub Actions](.github/workflows/ci.yml) PR нээх, шинэчлэх болон `main` руу өөрчлөлт орох бүрд ижил командыг ажиллуулдаг. [Эхний шалгалтаар](results/mvn-verify-start.txt) нэмэх, хасах үйлдлийн 4 тест бүгд тэнцсэн.

## 1. Үндсэн салбарын хамгаалалт

[`Protect main` дүрэм](https://github.com/B232270009/lab15-sqat/rules?ref=refs%2Fheads%2Fmain) үндсэн салбар болох `main` дээр идэвхтэй.

- Өөрчлөлт бүр PR-аар орж, дор хаяж нэг хүн зөвшөөрнө.
- `build` шалгалт амжилттай дууссан, PR-ын салбар `main`-ийн сүүлийн өөрчлөлтийг агуулсан байх ёстой.
- Force push болон салбар устгахыг хориглосон. Дүрмийг алгасах эрхтэй хэрэглэгч, баг, апп байхгүй.

README-д түр өөрчлөлт оруулж `main` руу шууд push хийхэд GitHub [хүсэлтийг татгалзсан](results/direct-push-rejected.txt). Үүний дараа туршилтын локал commit-ыг буцаасан.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2. Үржүүлэх, хуваах үйлдэл ба кодын хяналт

[PR #1](https://github.com/B232270009/lab15-sqat/pull/1)-ээр `multiply`, `divide` болон 7 тест нэмсэн. Жишээлбэл, `divide(-7, 2)` нь бутархай хэсгийг хасаж `-3` буцаана. Хуваагч тэг үед `assertThrows` ашиглан `IllegalArgumentException` шидэж буйг шалгаж, алдааны мессежийг тусад нь тулгасан. [Локал шалгалтаар](results/mvn-verify-pr1.txt) 11 тест тэнцэж, [CI](https://github.com/B232270009/lab15-sqat/actions/runs/50638519544) амжилттай дууссан.

### Хамтрагчийн санал ба хариу

| Санал, эх сурвалж | [Checklist](review-checklist.md)-ийн чиглэл | Хариу, үндэслэл |
|---|---|---|
| [PR #1, Calculator.java-ийн хуучин 7-р мөр](https://github.com/B232270009/lab15-sqat/pull/1#discussion_r4993468418) дээр “boljiin” гэж үнэлсэн. | Уншигдах байдал | Ангийн тайлбарыг дөрвөн үйлдэлд тааруулж шинэчилснээ [тайлбарласан](https://github.com/B232270009/lab15-sqat/pull/1#discussion_r4993472390). Тодорхой засвар заагаагүй тул нэмэлт өөрчлөлт хийгээгүй. |
| [PR #2-ын үнэлгээ](https://github.com/B232270009/lab15-sqat/pull/2#pullrequestreview-6430798113) дээр сайжруулалтыг илүү ойлгомжтой тайлбарлах санал өгсөн. | Процесс | Саналыг хүлээн авч, доорх хүснэгтэд өөрчлөлт бүрийг шалгалтын үр дүн, логтой нь холбосон. |

Guestono [PR #1-ийг зөвшөөрсөн](https://github.com/B232270009/lab15-sqat/pull/1#pullrequestreview-6430762430). Хоёр PR-ыг энгийн merge commit-оор нэгтгэсэн. PR #1 дээр кодын мөрөнд бичсэн нэг ерөнхий үнэлгээ байсан тул хоёр тодорхой олдвор баримтжуулах шаардлага дутуу үлдсэн.

## 3. Хувь тооцох үйлдэл ба CI-ийн гурван шалгалт

[PR #2](https://github.com/B232270009/lab15-sqat/pull/2)-д `percentOf(a, b)` нь `a` тоо `b`-ийн хэдэн хувь болохыг тооцно. Лабын нөхцөлөөр `b == 0` үед энэ метод `0.0` буцаана.

| Commit ба GitHub Actions | Тухайн алхмын өөрчлөлт | Үр дүн, локал лог |
|---|---|---|
| [51410ca](https://github.com/B232270009/lab15-sqat/actions/runs/50639467087) | `Percent_Of` нэртэй, `if`-ийн хаалт болон операторын зай дутуу хувилбарыг тестгүй нэмсэн. | [Checkstyle 6 зөрчил илрүүлсэн](results/pr2-1-checkstyle.txt) |
| [1849cc9](https://github.com/B232270009/lab15-sqat/actions/runs/50639589646) | Нэрийг `percentOf` болгож, хаалт болон зайг зассан. Тест нэмээгүй. | [11 тест тэнцсэн ч JaCoCo 70%](results/pr2-2-coverage.txt) |
| [ade4a56](https://github.com/B232270009/lab15-sqat/actions/runs/50639662021) | `percentOf(1, 8) == 12.5`, `percentOf(5, 0) == 0.0` тохиолдлыг шалгасан. | [13 тест тэнцэж, бүх шалгалт амжилттай дууссан](results/pr2-3-green.txt) |

### Эхний commit дээр JaCoCo яагаад ажиллаагүй вэ?

[`pom.xml`](pom.xml)-д Checkstyle-ийг Maven-ийн `validate` шатанд холбосон. Нэршил, хаалт тус бүр нэг, хоёр операторын хоёр талын зай нийт дөрвөн зөрчил үүсгэсэн. Maven энэ шатанд зогссон тул Surefire-ийн `test` болон JaCoCo-ийн хамралт шалгах `verify` шатанд хүрээгүй.

```text
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[33,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[35,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[35,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[35,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[35,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
```

### Хоёр дахь commit дээр бүх тест тэнцсэн ч build яагаад унасан бэ?

Өмнөх 11 тест шинэ методыг дуудаагүй тул 10 мөрөөс 7 нь ажилласан. Хамралт 70% болж, төслийн 80%-ийн босгыг даваагүй.

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

### Хоёр тест нэмсний дараах үр дүн

Эхний тест нь бүхэл тоон хуваалтаас болж бутархай хэсэг алдагдах эсэхийг шалгасан. Хоёр дахь тестээр хуваагч тэг байх салааг ажиллуулсан. Ингэснээр 10 мөр, 4 салаа бүгд тестэд хамрагдсан.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

## Дүгнэлт

Хамтрагч PR #2 дээр сайжруулалтыг илүү ойлгомжтой тайлбарлахыг санал болгосон.
CI тайлбарын ойлгомжтой байдлыг шалгадаггүй тул тайланд commit бүрийг үр дүнтэй нь зэрэгцүүлэв.
Checkstyle хоёр операторын эргэн тойрон дахь дөрвөн зайг тус бүрд нь зөрчил гэж илрүүлсэн.
Шинэ методыг нэг ч удаа дуудаагүй байхад өмнөх 11 тест бүгд тэнцсэн нь зөвхөн тестийн тоогоор чанарыг дүгнэхэд хангалтгүйг харууллаа.
JaCoCo тестэд хамрагдаагүй гурван мөрийн нөлөөг хэмжиж, хамралт босгоос 10 нэгж хувиар доогуур байгааг илрүүлсэн.
PR #2-т өөрчлөлтөө гурван жижиг commit болгон салгаснаар аль засвар ямар шалгалтад нөлөөлснийг шууд харьцуулж чадсан.
Курсын төсөлдөө жижиг PR нээж, нэгтгэхийн өмнө мөр тус бүрийн саналыг хэлэлцэж, автомат шалгалтыг заавал ажиллуулна.
