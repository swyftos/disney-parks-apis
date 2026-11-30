package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class Token extends TokenBase {
    @CalledByNative
    public Token(long j, long j2) {
        super(j, j2);
    }

    public String toString() {
        return String.format("%016X%016X", Long.valueOf(this.a), Long.valueOf(this.b));
    }
}
