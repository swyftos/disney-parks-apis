package io.realm.internal;

import io.realm.AbstractC3465c0;
import io.realm.Z;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f34815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f34816b;

    public static void a(String str) {
        if (new p061e7.a().a()) {
            throw new IllegalStateException(str);
        }
    }

    public static void b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException("Nonnull '" + str + "' required.");
    }

    public static Class<? extends Z> c(Class<? extends Z> cls) {
        if (cls.equals(Z.class) || cls.equals(AbstractC3465c0.class)) {
            throw new IllegalArgumentException("RealmModel or RealmObject was passed as an argument. Only subclasses of these can be used as arguments to methods that accept a Realm model class.");
        }
        Class superclass = cls.getSuperclass();
        return (superclass.equals(Object.class) || superclass.equals(AbstractC3465c0.class)) ? cls : superclass;
    }

    public static String d() {
        return nativeGetTablePrefix();
    }

    public static synchronized boolean e() {
        if (f34816b == null) {
            try {
                f34816b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f34816b = Boolean.FALSE;
            }
        }
        return f34816b.booleanValue();
    }

    public static boolean f(String str) {
        return str == null || str.length() == 0;
    }

    public static synchronized boolean g() {
        if (f34815a == null) {
            try {
                Class.forName("io.reactivex.Flowable");
                f34815a = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f34815a = Boolean.FALSE;
            }
        }
        return f34815a.booleanValue();
    }

    public static <T> Set<T> h(T... tArr) {
        if (tArr == null) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T t10 : tArr) {
            if (t10 != null) {
                linkedHashSet.add(t10);
            }
        }
        return linkedHashSet;
    }

    static native String nativeGetTablePrefix();
}
