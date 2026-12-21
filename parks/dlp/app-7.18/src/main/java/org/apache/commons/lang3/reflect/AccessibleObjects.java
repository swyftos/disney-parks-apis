package org.apache.commons.lang3.reflect;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
abstract class AccessibleObjects {
    static boolean isAccessible(AccessibleObject accessibleObject) {
        return accessibleObject == null || accessibleObject.isAccessible();
    }

    static boolean setAccessible(AccessibleObject accessibleObject) {
        if (isAccessible(accessibleObject)) {
            return false;
        }
        accessibleObject.setAccessible(true);
        return true;
    }
}
