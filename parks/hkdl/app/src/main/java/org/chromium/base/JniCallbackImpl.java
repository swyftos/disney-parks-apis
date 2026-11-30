package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class JniCallbackImpl<T> implements Callback, Runnable {
    private final eo0.a a = eo0.a.b(this);
    private long b;
    private final boolean c;

    interface a {
        void a(boolean z, long j, Object obj);
    }

    @CalledByNative
    private JniCallbackImpl(boolean z, long j) {
        this.c = z;
        this.b = j;
    }

    @Override // org.chromium.base.Callback
    public void onResult(T t) {
        if (this.b == 0) {
            throw null;
        }
        m.b().a(this.c, this.b, t);
        if (this.c) {
            return;
        }
        this.b = 0L;
        eo0.a.c(this.a);
    }

    @Override // java.lang.Runnable
    public void run() {
        onResult(null);
    }
}
