public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        int variableInt = 5000;
        byte variableByte = 127;
        short variableShort = 128;
        long variableLong = 123456789L;
        float variableFloat = 3.14f;
        double variableDouble = 3.14159265358979323846;
        System.out.println();
        System.out.println("Задача 1");
        System.out.println("Значение переменной variableInt с типом int равно " + variableInt);
        System.out.println("Значение переменной variableByte с типом byte равно " + variableByte);
        System.out.println("Значение переменной variableShort с типом short равно " + variableShort);
        System.out.println("Значение переменной variableLong с типом long равно " + variableLong);
        System.out.println("Значение переменной variableFloat с типом float равно " + variableFloat);
        System.out.println("Значение переменной variableDouble с типом double равно " + variableDouble);

        float a1 = 27.12f;
        long b1 = 987678965549L;
        double c1 = 2.786;
        int d1 = 569;
        short f1 = -159;
        int g1 = 27897;
        byte h1 = 67;
        System.out.println();
        System.out.println("Задача 2");
        System.out.println("Значение float " + a1);
        System.out.println("Значение long " + b1);
        System.out.println("Значение double " + c1);
        System.out.println("Значение int " + d1);
        System.out.println("Значение short " + f1);
        System.out.println("Значение int " + g1);
        System.out.println("Значение byte " + h1);

        int teacher1 = 23;
        int teacher2 = 27;
        int teacher3 = 30;
        int totalStudents = teacher1 + teacher2 + teacher3;
        int totalPaper = 480;
        int paperPerStudent =totalPaper/totalStudents; // листов на одного ученика
        System.out.println();
        System.out.println("Задача 3");
        System.out.println("На каждого ученика рассчитано " + paperPerStudent + " листов бумаги");

        int bottlesInTwoMin = 16;
        int bottlesPerMinute = bottlesInTwoMin / 2; //производительность в 1 мин
        int bottlesIn20Min = bottlesPerMinute * 20; //производительность в 20 мин
        System.out.println();
        System.out.println("Задача 4");
        System.out.println("За 20 минут машина произвела " + bottlesIn20Min + " штук бутылок");

        int minutesInDay = 24 * 60; //за сутки
        int bottlesInDay = bottlesPerMinute * minutesInDay;
        System.out.println("За сутки машина произвела " + bottlesInDay + " штук бутылок");

        int bottlesIn3Days = bottlesInDay * 3;// за 3 дня
        System.out.println("За 3 дня машина произвела " + bottlesIn3Days + " штук бутылок");

        int bottlesInMonth = bottlesInDay * 30;//за 1 мес
        System.out.println("За 1 месяц машина произвела " + bottlesInMonth + " штук бутылок");

        short totalPaintBanks =120;
        byte whitePaintOneClass = 2;
        byte brownPaintOneClass = 4;
        int totalPaintPerClass = whitePaintOneClass + brownPaintOneClass;//всего красок уходит на 1 класс
        int totalClasses = totalPaintBanks/totalPaintPerClass;//всего классов в школе
        int totalWhitePaint =totalClasses*whitePaintOneClass;
        int totalBrownPaint =totalClasses*brownPaintOneClass;
        System.out.println();
        System.out.println("Задача 5");
        System.out.println("В школе, где " + totalClasses + " классов, нужно " + totalWhitePaint + " банок белой краски и " + totalBrownPaint + " банок коричневой краски");

        int bananasCount = 5;
        int bananaWeight = 80;
        int bananasTotalWeight = bananasCount * bananaWeight;

        int milkVolume = 200;
        int weightPer100Ml = 105;
        int milkTotalWeight = (milkVolume / 100) * weightPer100Ml;

        int iceCreamCount = 2;
        int iceCreamWeight = 100;
        int iceCreamTotalWeight = iceCreamCount * iceCreamWeight;

        int eggsCount = 4;
        int eggWeight = 70;
        int eggsTotalWeight = eggsCount * eggWeight;

        int totalGrams = bananasTotalWeight + milkTotalWeight + iceCreamTotalWeight + eggsTotalWeight;
        double totalKilograms = totalGrams / 1000.0;

        System.out.println();
        System.out.println("Задача 6");
        System.out.println("Общий вес спортзавтрака в граммах: " + totalGrams);
        System.out.println("Общий вес спортзавтрака в килограммах: " + totalKilograms);

        int totalWeightKg= 7;
        int totalWeightGram = totalWeightKg*1000;
        int diet1Gram = 250;
        int diet2Gram  = 500;
        int weightLossDay1 = totalWeightGram/diet1Gram;
        int weightLossDay2 = totalWeightGram/diet2Gram;
        double averageDays = (double)(weightLossDay1 + weightLossDay2) / 2;
        System.out.println();
        System.out.println("Задача 7");
        System.out.println("Если худеть по 250 грамм в день, уйдет " + weightLossDay1);
        System.out.println("Если худеть по 500 грамм в день, уйдет "+ weightLossDay2);
        System.out.println("В среднем на похудение потребуется "+ averageDays);

        int mashaSalary  = 67760;
        int denisSalary = 83690;
        int kristinaSalary = 76230;
        double indexBonus = 1.1; //10%

        double mashaNewSalary = mashaSalary*indexBonus;
        double denisNewSalary = denisSalary*indexBonus;
        double kristinaNewSalary = kristinaSalary*indexBonus;

        int mashaYearSalaryOld = mashaSalary * 12;
        int denisYearSalaryOld = denisSalary * 12;
        int kristinaYearSalaryOld = kristinaSalary * 12;
        double mashaYearSalaryNew = mashaNewSalary * 12;
        double denisYearSalaryNew = denisNewSalary * 12;
        double kristinaYearSalaryNew = kristinaNewSalary * 12;

        double mashaYearDiff = mashaYearSalaryNew - mashaYearSalaryOld;
        double denisYearDiff = denisYearSalaryNew - denisYearSalaryOld;
        double kristinaYearDiff = kristinaYearSalaryNew - kristinaYearSalaryOld;

        System.out.println();
        System.out.println("Задача 8");
        System.out.println("Маша теперь получает " + mashaNewSalary + " рублей. Годовой доход вырос на " + mashaYearDiff + " рублей.");
        System.out.println("Денис теперь получает " + denisNewSalary + " рублей. Годовой доход вырос на " + denisYearDiff + " рублей.");
        System.out.println("Кристина теперь получает " + kristinaNewSalary + " рублей. Годовой доход вырос на " + kristinaYearDiff + " рублей.");

    }
}