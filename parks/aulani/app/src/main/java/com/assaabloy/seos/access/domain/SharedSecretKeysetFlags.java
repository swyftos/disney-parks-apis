package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.BitOperation;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SharedSecretKeysetFlags extends KeysetFlags {

    private static class Builder extends KeysetFlags.Builder<Builder> {
        private Builder() {
        }

        public SharedSecretKeysetFlags build() {
            withContact(false);
            withContactless(false);
            return new SharedSecretKeysetFlags(new byte[]{(byte) BitOperation.setBit(commonFlags(KeysetFlags.KeyType.SHARED_SECRET), 4, true), (byte) BitOperation.setBit(0, 5, true)});
        }
    }

    SharedSecretKeysetFlags(byte[] bArr) {
        super(bArr);
    }

    public static SharedSecretKeysetFlags build() {
        return new Builder().build();
    }

    static KeysetFlags fromKeysetData(byte[] bArr) {
        return new KeysetFlags(Arrays.copyOf(bArr, 2));
    }
}
