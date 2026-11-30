package org.chromium.base;

/* JADX INFO: loaded from: classes10.dex */
class y implements TraceEvent.e {
    y() {
    }

    public static TraceEvent.e n() {
        return new y();
    }

    @Override // org.chromium.base.TraceEvent.e
    public boolean a() {
        return tm0.a.D();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void b(String str) {
        tm0.a.t(str);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void c() {
        tm0.a.z();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void d() {
        tm0.a.v();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void e(long j, long j2) {
        tm0.a.B(j, j2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void f(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
        tm0.a.r(i, i2, z, z2, str, str2, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void g(String str, long j) {
        tm0.a.u(str, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void h(long j, Object obj) {
        tm0.a.x(j, obj);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void i(String str, String str2) {
        tm0.a.s(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void j(long j) {
        tm0.a.w(j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void k(String str, String str2) {
        tm0.a.y(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public long l(String str, long j) {
        return tm0.a.A(str, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void m(long j, long j2, int i) {
        tm0.a.C(j, j2, i);
    }
}
