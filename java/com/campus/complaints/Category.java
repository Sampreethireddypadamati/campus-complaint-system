package com.campus.complaints;

public enum Category {
    HOSTEL,
    ACADEMIC,
    TRANSPORT,
    WIFI,
    INFRASTRUCTURE,
    FOOD,
    CLEANLINESS,
    OTHERS;

    public static Category fromString(String value) {
        for (Category c : Category.values()) {
            if (c.name().equalsIgnoreCase(value)) {
                return c;
            }
        }
        throw new RuntimeException("Invalid category: " + value);
    }
}