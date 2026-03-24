public class RunBottle {
    public static void main(String[] args) {

        // สร้างขวด 7 ลิตร และ 10 ลิตร (เริ่มต้นน้ำ = 0)
        Bottle b7 = new Bottle(7, 0);
        Bottle b10 = new Bottle(10, 0);

        System.out.println("เริ่มต้น");
        b7.showInfo();
        b10.showInfo();
        System.out.println("----------------------");

        // ขั้นตอนที่ 1
        System.out.println("1. เติมน้ำเต็มขวด 10 ลิตร");
        showBeforeAfter(() -> b10.filled(), b7, b10);

        // ขั้นตอนที่ 2
        System.out.println("2. เทน้ำจากขวด 10 ลิตร ลงขวด 7 ลิตรจนเต็ม");
        showBeforeAfter(() -> b10.pourUntilFull(b7), b7, b10);

        // ขั้นตอนที่ 3
        System.out.println("3. เทน้ำจากขวด 7 ลิตรทิ้ง");
        showBeforeAfter(() -> b7.pourAll(), b7, b10);

        // ขั้นตอนที่ 4
        System.out.println("4. เทน้ำจากขวด 10 ลิตร ลงขวด 7 ลิตรให้หมด");
        showBeforeAfter(() -> b10.pourAll(b7), b7, b10);

        // ขั้นตอนที่ 5
        System.out.println("5. เติมน้ำเต็มขวด 10 ลิตร");
        showBeforeAfter(() -> b10.filled(), b7, b10);

        // ขั้นตอนที่ 6
        System.out.println("6. เทน้ำจากขวด 10 ลิตร ลงขวด 7 ลิตรจนเต็ม");
        showBeforeAfter(() -> b10.pourUntilFull(b7), b7, b10);

        // ผลลัพธ์สุดท้าย
        System.out.println("ผลลัพธ์สุดท้าย:");
        b7.showInfo();
        b10.showInfo();
        System.out.println("=> ขวด 10 ลิตร เหลือ 6 ลิตร ✅");
    }

    // เมธอดช่วยแสดง ก่อน-หลัง
    public static void showBeforeAfter(Runnable action, Bottle b7, Bottle b10) {
        System.out.println("ก่อน:");
        b7.showInfo();
        b10.showInfo();

        action.run(); // ทำขั้นตอน

        System.out.println("หลัง:");
        b7.showInfo();
        b10.showInfo();
        System.out.println("----------------------");
    }
}