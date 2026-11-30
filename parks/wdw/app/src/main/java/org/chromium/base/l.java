package org.chromium.base;

/* JADX INFO: loaded from: classes10.dex */
class l implements JniCallbackImpl.a {
    l() {
    }

    public static JniCallbackImpl.a b() {
        return new l();
    }

    @Override // org.chromium.base.JniCallbackImpl.a
    public void a(boolean z, long j, Object obj) {
        tm0.a.q(z, j, obj);
    }
}
