# Лаб 16 — Тест дизайны баримтжуулалт

Тестийн хүлээгдэх үр дүнг TicketPricing.java-ийн Javadoc спецификациас тооцсон. Хэрэгжүүлэлтийн кодыг тестийн oracle болгон ашиглаагүй.

## 1. Equivalence Partitioning

### basePrice(age)

| ID | Ангилал | Муж | Хүлээгдэх үр дүн |
|---|---|---:|---|
| E1 | Хүчингүй бага нас | age < 0 | IllegalArgumentException |
| E2 | Бага насны хүүхэд | 0 <= age <= 5 | 0 төгрөг |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 төгрөг |
| E4 | Том хүн | 18 <= age <= 64 | 10000 төгрөг |
| E5 | Ахмад | 65 <= age <= 120 | 4000 төгрөг |
| E6 | Хүчингүй их нас | age > 120 | IllegalArgumentException |

### finalPrice(age, weekend, groupSize)

| ID | Ангилал | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Буруу бүлгийн хэмжээ | groupSize < 1 | IllegalArgumentException |
| F2 | Жижиг бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F3 | Том бүлэг | groupSize >= 10 | Нэмэгдлийн дараах үнээс 15 хувь хасна |
| F4 | Энгийн өдөр | weekend = false | Нэмэгдэлгүй |
| F5 | Амралтын өдөр | weekend = true | Суурь үнэд 20 хувь нэмнэ |

## 2. Boundary Value Analysis

| Зааг | Тестлэх утгууд | Шалтгаан |
|---|---|---|
| Хүчингүй / үнэгүй | -1, 0 | Доод насны зөвшөөрөгдөх зааг |
| Үнэгүй / хүүхэд | 5, 6 | Үнэгүй ангийн сүүлийн ба дараагийн нас |
| Хүүхэд / том хүн | 17, 18 | Үнэ өөрчлөгдөх нас |
| Том хүн / ахмад | 64, 65 | Ахмадын үнэ эхлэх нас |
| Ахмад / хүчингүй | 120, 121 | Дээд зөвшөөрөгдөх нас |
| Бүлгийн хэмжээ | 0, 1, 9, 10, 11 | Хүчингүй, хамгийн бага, босгын өмнөх/эхлэх/дараах утгууд |

## 3. Тестийн төлөвлөгөө

| Тест | Оролт | Хүлээгдэх үр дүн | EP/BVA |
|---|---|---|---|
| basePriceMatchesAgeBoundaries | 0, 5 | 0 төгрөг | E2 |
| basePriceMatchesAgeBoundaries | 6, 17 | 5000 төгрөг | E3 |
| basePriceMatchesAgeBoundaries | 18, 64 | 10000 төгрөг | E4 |
| basePriceMatchesAgeBoundaries | 65, 120 | 4000 төгрөг | E5 |
| basePriceRejectsInvalidAge | -1, 121 | Exception | E1, E6 |
| groupDiscountStartsAtTen | 9, 10, 11 | 10000, 8500, 8500 | F2, F3 |
| weekendAddsTwentyPercent | 30, true, 1 | 12000 төгрөг | F5 |
| weekendAndGroupDiscountAreAppliedInOrder | 30, true, 10 | 10200 төгрөг | F3, F5 |
| rejectsInvalidGroupSize | 0, -1 | Exception | F1 |

## 4. Илэрсэн зөрүү

| Байршил | Эхний хэрэгжүүлэлт | Спецификаци | Засвар |
|---|---|---|---|
| basePrice | age <= 6 үнэгүй | 0-5 үнэгүй | 6 насыг хүүхдийн ангилалд оруулсан |
| basePrice | age > 65 ахмад | 65-120 ахмад | 65 насыг ахмадын ангилалд оруулсан |
| finalPrice | price / 20 нэмэгдэл | 20 хувийн нэмэгдэл | /20 нь 5 хувь; /5 болгосон |

## 5. Ажиллуулах

- Бүх шалгалт: mvn -B verify
- PIT mutation test: mvn test-compile org.pitest:pitest-maven:mutationCoverage
- JaCoCo тайлан: target/site/jacoco/index.html
- PIT тайлан: target/pit-reports/index.html

## 6. CI-ийн улаан → ногоон нотолгоо

- Улаан үе: [Actions run 50645846189](https://github.com/WinniePooh1-bit/lab16/actions/runs/50645846189) — 19 тестээс 4 нь унасан. Нас 6-ын үнэ 0 гарсан, weekend үнэ 10500 гарсан, weekend + бүлгийн нийлмэл үнэ 8925 гарсан; нас 65-ын зааг мөн буруу ангилагдсан.
- Засвар: `age <= 5`, `age >= 65` болгож насны заагийг зассан. Амралтын өдрийн 20 хувийн нэмэгдлийг `price / 5`-аар тооцсон.
- Ногоон үе: [Actions run 50645864914](https://github.com/WinniePooh1-bit/lab16/actions/runs/50645864914) — 19 тест, 0 failure, 0 error. Checkstyle, JaCoCo coverage gate болон `mvn -B verify` амжилттай дууссан.
