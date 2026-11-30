package org.chromium.net.impl;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class ProxyCallbackRequestImpl extends org.chromium.net.w {
    private final long a;
    private boolean b;

    interface a {
        void a(long j);
    }

    @CalledByNative
    ProxyCallbackRequestImpl(long j) {
        this.a = j;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.b) {
            return;
        }
        q1.b().a(this.a);
        this.b = true;
    }
}
