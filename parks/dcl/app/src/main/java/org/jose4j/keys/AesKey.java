package org.jose4j.keys;

import apptentive.com.android.encryption.KeyResolver23;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes7.dex */
public class AesKey extends SecretKeySpec {
    public AesKey(byte[] bArr) {
        super(bArr, KeyResolver23.ALGORITHM);
    }

    public String toString() {
        return ByteUtil.bitLength(getEncoded().length) + " bit " + KeyResolver23.ALGORITHM + " key";
    }
}
