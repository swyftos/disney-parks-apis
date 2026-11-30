package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
final class JniCallbackImpl<T> implements Callback, Runnable {
    private final ho0.a a = ho0.a.b(this);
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
        l.b().a(this.c, this.b, t);
        if (this.c) {
            return;
        }
        this.b = 0L;
        ho0.a.c(this.a);
    }

    @Override // java.lang.Runnable
    public void run() {
        onResult(null);
    }
}
