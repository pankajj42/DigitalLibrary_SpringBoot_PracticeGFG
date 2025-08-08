package org.geeksforgeeks.digitallibrary.commons;

public class Pick {
    public static <T> T notNull(T newVal, T oldVal) {
        return newVal == null ? oldVal : newVal;
    }
}
