package org.chromium.net.impl;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class s0 implements CronetLibraryLoader.a {
    s0() {
    }

    public static CronetLibraryLoader.a e() {
        return new s0();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void a(int i) {
        ml0.a.X(i);
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void b(boolean z) {
        ml0.a.Z(z);
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public String c() {
        return (String) ml0.a.Y();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void d(int i) {
        ml0.a.a0(i);
    }
}
