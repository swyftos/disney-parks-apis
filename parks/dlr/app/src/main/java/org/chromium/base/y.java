package org.chromium.base;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class y implements TraceEvent.e {
    y() {
    }

    public static TraceEvent.e n() {
        return new y();
    }

    @Override // org.chromium.base.TraceEvent.e
    public boolean a() {
        return dl0.a.D();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void b(String str) {
        dl0.a.t(str);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void c() {
        dl0.a.z();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void d() {
        dl0.a.v();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void e(long j, long j2) {
        dl0.a.B(j, j2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void f(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
        dl0.a.r(i, i2, z, z2, str, str2, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void g(String str, long j) {
        dl0.a.u(str, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void h(long j, Object obj) {
        dl0.a.x(j, obj);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void i(String str, String str2) {
        dl0.a.s(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void j(long j) {
        dl0.a.w(j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void k(String str, String str2) {
        dl0.a.y(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public long l(String str, long j) {
        return dl0.a.A(str, j);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void m(long j, long j2, int i) {
        dl0.a.C(j, j2, i);
    }
}
