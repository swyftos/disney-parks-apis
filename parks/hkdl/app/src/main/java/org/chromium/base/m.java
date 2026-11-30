package org.chromium.base;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class m implements JniCallbackImpl.a {
    m() {
    }

    public static JniCallbackImpl.a b() {
        return new m();
    }

    @Override // org.chromium.base.JniCallbackImpl.a
    public void a(boolean z, long j, Object obj) {
        ml0.a.q(z, j, obj);
    }
}
