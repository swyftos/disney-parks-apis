package org.chromium.net;

/* JADX INFO: loaded from: classes10.dex */
class s implements NetworkChangeNotifier.c {
    s() {
    }

    public static NetworkChangeNotifier.c h() {
        return new s();
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void a(long j, long j2) {
        tm0.a.O(j, j2);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void b(long j, long[] jArr) {
        tm0.a.P(j, jArr);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void c(long j, long j2) {
        tm0.a.N(j, j2);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void d(long j, int i, long j2) {
        tm0.a.L(j, i, j2);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void e(long j, int i) {
        tm0.a.K(j, i);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void f(long j, long j2, int i) {
        tm0.a.M(j, j2, i);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void g(long j, int i) {
        tm0.a.J(j, i);
    }
}
