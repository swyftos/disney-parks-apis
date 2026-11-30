package org.chromium.net;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class b0 implements ProxyChangeListener.a {
    b0() {
    }

    public static ProxyChangeListener.a c() {
        return new b0();
    }

    @Override // org.chromium.net.ProxyChangeListener.a
    public void a(long j) {
        ml0.a.Q(j);
    }

    @Override // org.chromium.net.ProxyChangeListener.a
    public void b(long j, String str, int i, String str2, String[] strArr) {
        ml0.a.R(j, str, i, str2, strArr);
    }
}
