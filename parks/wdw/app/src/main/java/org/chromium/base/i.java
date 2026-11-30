package org.chromium.base;

/* JADX INFO: loaded from: classes10.dex */
class i implements JavaExceptionReporter.a {
    i() {
    }

    public static JavaExceptionReporter.a b() {
        return new i();
    }

    @Override // org.chromium.base.JavaExceptionReporter.a
    public void a(boolean z, Throwable th) {
        tm0.a.n(z, th);
    }
}
