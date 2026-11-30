package org.chromium.net.impl;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class CompletionOnceCallback implements AutoCloseable {
    private final long a;
    private boolean b;

    interface a {
        void a(long j, int i);
    }

    @CalledByNative
    CompletionOnceCallback(long j) {
        this.a = j;
    }

    public void a(int i) {
        if (this.b) {
            throw new IllegalStateException("This callback can only be run once");
        }
        a0.b().a(this.a, i);
        this.b = true;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (!this.b) {
            throw new AssertionError("run should always be called prior to close");
        }
    }
}
