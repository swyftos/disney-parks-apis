package p144kotlin.reflect.jvm.internal.impl.utils;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: exceptionUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ExceptionUtilsKt {
    public static final boolean isProcessCanceledException(Throwable th) {
        C4448t.f(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!C4448t.a(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final RuntimeException rethrow(Throwable e10) throws Throwable {
        C4448t.f(e10, "e");
        throw e10;
    }
}
