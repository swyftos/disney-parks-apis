package com.assaabloy.mobilekeys.api.util;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class InputValidator {
    private InputValidator() {
    }

    public static String nullSafeToString(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public static <T> void validateNotEmpty(List<T> list, String str) {
        if (list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" must not be empty");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static void validateNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" must not be null");
        throw new IllegalArgumentException(sb.toString());
    }
}
