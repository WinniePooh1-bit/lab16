# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

Энэ ажилд кино театрын тасалбарын үнийн жижиг логик дээр тестийн загварчлал, code review болон CI шалгалтыг нэгтгэв. Гол зорилго нь тест ногоон болохоос гадна заагийн утгууд дээрх бодит алдааг барих юм.

## Төслийн бүтэц

- TicketPricing.java — нас, амралтын өдөр, бүлгийн хэмжээгээр үнэ бодно.
- TicketPricingTest.java — JUnit 5 параметртэй тестүүд.
- test-design.md — EP болон BVA хүснэгт, тестийн төлөвлөгөө, илэрсэн зөрүү.
- review-checklist.md — PR шалгах хуудас.
- checkstyle.xml — кодын хэв маягийн дүрэм.
- .github/workflows/ci.yml — PR болон main push үед ажиллах CI.

## Үнийн дүрэм

| Нас | Суурь үнэ |
|---|---:|
| 0–5 | 0 төгрөг |
| 6–17 | 5000 төгрөг |
| 18–64 | 10000 төгрөг |
| 65–120 | 4000 төгрөг |

Насны муж зөрчвөл IllegalArgumentException. Амралтын өдөр суурь үнэд 20 хувийн нэмэгдэл тооцно. 10 ба түүнээс олон хүний бүлэгт нэмэгдлийн дараах үнээс 15 хувийн хөнгөлөлт үзүүлнэ.

## CI-ийн гурван шалгалт

mvn -B verify командыг GitHub Actions дээр ажиллуулна.

1. Checkstyle — кодын хэв маяг.
2. Surefire / JUnit 5 — нэгжийн тестүүд.
3. JaCoCo — line coverage 80 хувиас багагүй.

## PIT mutation testing

mvn test-compile org.pitest:pitest-maven:mutationCoverage

Тайланг target/pit-reports/index.html-оос үзнэ. Mutation score нь тестүүд өөрчлөгдсөн логикийг барьж байгаа эсэхийг үнэлнэ.

## Өөрийн машин дээр шалгах

Java 17 болон Maven суулгасан орчинд:

mvn -B clean verify
mvn test-compile org.pitest:pitest-maven:mutationCoverage

Энэ репогийн CI үр дүнг GitHub Actions табаас, coverage болон mutation тайланг дээрх замаас шалгана.

## CI-ийн баталгаажуулалт

- [Улаан тестийн run](https://github.com/WinniePooh1-bit/lab16/actions/runs/50645846189): 19 тестээс 4 failure. Энэ run нь насны зааг болон weekend surcharge-ийн алдааг илрүүлсэн.
- [Засварын дараах ногоон run](https://github.com/WinniePooh1-bit/lab16/actions/runs/50645864914): 19 тест бүгд амжилттай; Checkstyle болон JaCoCo coverage gate давсан.

