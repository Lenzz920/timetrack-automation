enum Categories {
    STUDY("Study"),
    WORK("Work"),
    MEETING("Meeting"),
    BASKETBALL("basketball");

    private final String categoryName;

    Categories(String categoryName) {
        this.categoryName = categoryName;
    }

    String getCategoryName() {
        return categoryName;
    }
}