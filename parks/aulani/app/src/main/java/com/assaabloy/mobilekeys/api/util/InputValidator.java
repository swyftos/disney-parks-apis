package com.assaabloy.mobilekeys.api.util;

import com.android.tools.r8.GeneratedOutlineSupport;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " must not be empty"));
        }
    }

    public static void validateNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " must not be null"));
        }
    }
}
