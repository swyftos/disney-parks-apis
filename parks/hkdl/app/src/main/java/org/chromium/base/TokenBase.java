package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class TokenBase {
    protected final long a;
    protected final long b;

    protected TokenBase(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @CalledByNative
    private long getHighForSerialization() {
        return this.a;
    }

    @CalledByNative
    private long getLowForSerialization() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TokenBase)) {
            return false;
        }
        TokenBase tokenBase = (TokenBase) obj;
        return tokenBase.a == this.a && tokenBase.b == this.b;
    }

    public int hashCode() {
        long j = this.b;
        long j2 = this.a;
        return (((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }
}
