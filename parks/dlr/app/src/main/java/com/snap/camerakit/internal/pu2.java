package com.snap.camerakit.internal;

import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pu2 extends z22 {
    public final MessageDigest a;
    public final int b;
    public boolean c;

    public pu2(MessageDigest messageDigest, int i) {
        this.a = messageDigest;
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.w23
    public final oi2 a() {
        gt0.f("Cannot re-use a Hasher after calling hash() on it", !this.c);
        this.c = true;
        if (this.b == this.a.getDigestLength()) {
            byte[] bArrDigest = this.a.digest();
            char[] cArr = zs2.a;
            return new oi2(bArrDigest);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.a.digest(), this.b);
        char[] cArr2 = zs2.a;
        return new oi2(bArrCopyOf);
    }
}
