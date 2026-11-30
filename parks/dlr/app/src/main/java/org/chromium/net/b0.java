package org.chromium.net;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class b0 implements ProxyChangeListener.a {
    b0() {
    }

    public static ProxyChangeListener.a c() {
        return new b0();
    }

    @Override // org.chromium.net.ProxyChangeListener.a
    public void a(long j) {
        dl0.a.Q(j);
    }

    @Override // org.chromium.net.ProxyChangeListener.a
    public void b(long j, String str, int i, String str2, String[] strArr) {
        dl0.a.R(j, str, i, str2, strArr);
    }
}
