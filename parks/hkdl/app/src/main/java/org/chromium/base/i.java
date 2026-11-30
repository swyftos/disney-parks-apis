package org.chromium.base;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class i implements EarlyTraceEvent.e {
    i() {
    }

    public static EarlyTraceEvent.e g() {
        return new i();
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void a(String str, long j, int i, long j2) {
        ml0.a.j(str, j, i, j2);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void b(String str, long j, int i, long j2) {
        ml0.a.m(str, j, i, j2);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void c(String str, long j, long j2) {
        ml0.a.h(str, j, j2);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void d(String str, long j, int i, long j2) {
        ml0.a.l(str, j, i, j2);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void e(String str, long j, int i, long j2) {
        ml0.a.k(str, j, i, j2);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void f(long j, long j2) {
        ml0.a.i(j, j2);
    }
}
