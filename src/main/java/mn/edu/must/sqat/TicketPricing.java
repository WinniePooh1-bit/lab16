package mn.edu.must.sqat;

/**
 * Кино театрын тасалбарын үнийн тооцоолол.
 *
 * <p>Суурь үнэ: 0-5 нас үнэгүй; 6-17 нас 5000; 18-64 нас
 * 10000; 65-120 нас 4000 төгрөг. Нас эдгээр хязгаараас
 * гарвал IllegalArgumentException үүсгэнэ.</p>
 *
 * <p>Амралтын өдөр суурь үнэд 20 хувийн нэмэгдэл тооцно.
 * 10 ба түүнээс олон хүний бүлэгт нэмэгдэл тооцсоны дараах
 * үнээс 15 хувийн хөнгөлөлт үзүүлнэ. Тооцоолол int байна.</p>
 */
public final class TicketPricing {

    /** Насанд тохирох суурь үнийг буцаана. */
    public int basePrice(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("нас 0-120 хооронд байх ёстой");
        }
        if (age <= 5) {
            return 0;
        }
        if (age <= 17) {
            return 5000;
        }
        if (age >= 65) {
            return 4000;
        }
        return 10000;
    }

    /** Нэмэгдэл болон бүлгийн хөнгөлөлтийг дарааллаар тооцно. */
    public int finalPrice(int age, boolean weekend, int groupSize) {
        if (groupSize < 1) {
            throw new IllegalArgumentException("groupSize 1-ээс багагүй байх ёстой");
        }
        int price = basePrice(age);
        if (weekend) {
            price = price + price / 5;
        }
        if (groupSize >= 10) {
            price = price * 85 / 100;
        }
        return price;
    }
}
