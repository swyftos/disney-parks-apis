package org.chromium.base;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class i implements JavaExceptionReporter.a {
    i() {
    }

    public static JavaExceptionReporter.a b() {
        return new i();
    }

    @Override // org.chromium.base.JavaExceptionReporter.a
    public void a(boolean z, Throwable th) {
        dl0.a.n(z, th);
    }
}
