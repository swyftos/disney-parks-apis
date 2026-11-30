package org.chromium.base;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class j implements JavaExceptionReporter.a {
    j() {
    }

    public static JavaExceptionReporter.a b() {
        return new j();
    }

    @Override // org.chromium.base.JavaExceptionReporter.a
    public void a(boolean z, Throwable th) {
        ml0.a.n(z, th);
    }
}
