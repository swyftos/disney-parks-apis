package com.snap.camerakit.internal;

import com.looksery.sdk.listener.CryptographyDelegate;
import java.security.SecureRandom;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class du5 implements CryptographyDelegate {
    public final hc a = hk5.b;

    public final byte[] generateSecureRandomBytes(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) this.a.a()).nextBytes(bArr);
        return bArr;
    }
}
