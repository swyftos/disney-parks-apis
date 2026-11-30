package org.chromium.net;

/* JADX INFO: loaded from: classes10.dex */
class b0 implements ProxyChangeListener.a {
    b0() {
    }

    public static ProxyChangeListener.a c() {
        return new b0();
    }

    @Override // org.chromium.net.ProxyChangeListener.a
    public void a(long j) {
        tm0.a.Q(j);
    }

    @Override // org.chromium.net.ProxyChangeListener.a
    public void b(long j, String str, int i, String str2, String[] strArr) {
        tm0.a.R(j, str, i, str2, strArr);
    }
}
