package org.chromium.net.impl;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class s0 implements CronetLibraryLoader.a {
    s0() {
    }

    public static CronetLibraryLoader.a e() {
        return new s0();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void a(int i) {
        dl0.a.X(i);
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void b(boolean z) {
        dl0.a.Z(z);
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public String c() {
        return (String) dl0.a.Y();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void d(int i) {
        dl0.a.a0(i);
    }
}
