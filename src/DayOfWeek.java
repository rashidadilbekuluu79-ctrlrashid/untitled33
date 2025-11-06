public enum DayOfWeek {

    MONDAY("Дуйшомбу"),
    TUESDAY("Шейшемби"),
    WEDNESDAY("Шаршемби"),
    THURSDAY("Бейшемби"),
    FRIDAY("Жума"),
    SATURDAY("Ишемби"),
    SUNDAY("Жекшемби");

    private final String KyrgyzName;

    DayOfWeek(String kyrgyzName) {
        KyrgyzName = kyrgyzName;
    }

    public String getKyrgyzName() {
        return KyrgyzName;
    }

}
