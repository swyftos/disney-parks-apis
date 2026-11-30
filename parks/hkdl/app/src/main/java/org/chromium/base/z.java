package org.chromium.base;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class z implements TraceEvent.e {
    z() {
    }

    public static TraceEvent.e n() {
        return new z();
    }

    @Override // org.chromium.base.TraceEvent.e
    public boolean a() {
        return ml0.a.D();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void b(String str) {
        ml0.a.t(str);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void c() {
        ml0.a.z();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void d() {
        ml0.a.v();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void e(long j, long j2) {
        ml0.a.B(j, j2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void f(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
        ml0.a.r(i, i2, z, z2, str, str2, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void g(String str, long j) {
        ml0.a.u(str, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void h(long j, Object obj) {
        ml0.a.x(j, obj);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void i(String str, String str2) {
        ml0.a.s(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void j(long j) {
        ml0.a.w(j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void k(String str, String str2) {
        ml0.a.y(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public long l(String str, long j) {
        return ml0.a.A(str, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void m(long j, long j2, int i) {
        ml0.a.C(j, j2, i);
    }
}
