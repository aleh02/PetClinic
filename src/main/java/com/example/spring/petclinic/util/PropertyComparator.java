package com.example.spring.petclinic.util;

import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;

public final class PropertyComparator {

    private PropertyComparator() {
    }

    public static <T> void sort(List<T> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        list.sort(Comparator.comparing(PropertyComparator::safeName,
                Comparator.nullsLast(String::compareToIgnoreCase)));
    }

    private static String safeName(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Method getter = obj.getClass().getMethod("getName");
            Object value = getter.invoke(obj);
            return value == null ? null : value.toString();
        } catch (ReflectiveOperationException ex) {
            return null;
        }
    }
}
