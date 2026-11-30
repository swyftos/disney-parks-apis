package com.google.common.base;

import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class h {
    private static final Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> a = new WeakHashMap();

    static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> a(Class<T> cls) {
        Map<String, WeakReference<? extends Enum<?>>> mapC;
        Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> map = a;
        synchronized (map) {
            try {
                mapC = map.get(cls);
                if (mapC == null) {
                    mapC = c(cls);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapC;
    }

    public static <T extends Enum<T>> p<T> b(Class<T> cls, String str) {
        s.s(cls);
        s.s(str);
        return r.c(cls, str);
    }

    private static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> c(Class<T> cls) {
        HashMap map = new HashMap();
        for (Enum r2 : EnumSet.allOf(cls)) {
            map.put(r2.name(), new WeakReference(r2));
        }
        a.put(cls, map);
        return map;
    }
}
