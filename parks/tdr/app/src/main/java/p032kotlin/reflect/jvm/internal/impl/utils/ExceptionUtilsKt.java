package p032kotlin.reflect.jvm.internal.impl.utils;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: exceptionUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ExceptionUtilsKt {
    public static final boolean isProcessCanceledException(Throwable th) {
        C1346t.f(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!C1346t.a(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final RuntimeException rethrow(Throwable e) throws Throwable {
        C1346t.f(e, "e");
        throw e;
    }
}
