package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeysetFlags;
import com.assaabloy.seos.access.internal.util.DataValidator;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class KeysetObject<T extends KeysetFlags> extends WritableSeosObjectBase {
    protected static final int KEY_SIZE = 16;
    private static int b = 0;
    private static int e = 1;
    private EncryptionAlgorithm encryptionAlgorithm;
    private final T flags;
    private SymmetricKeyPair kekWrappingKeys;
    private final KeyNumber keyNumber;

    protected KeysetObject(KeyNumber keyNumber, T t) {
        super(keyNumber != null ? keyNumber.seosTag() : null, new byte[0], false, AmrObjectPriority.KEYS_PRIORITY);
        DataValidator.notNull(keyNumber, "keyNumber");
        DataValidator.notNull(t, "flags");
        this.keyNumber = keyNumber;
        this.flags = t;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        int i = b;
        int i2 = i & 97;
        e = (((i | 97) & (~i2)) + (i2 << 1)) % 128;
        AmrObjectPriority amrObjectPriority = super.amrObjectPriority();
        int i3 = e;
        int i4 = i3 & 95;
        b = (((i3 | 95) & (~i4)) + (i4 << 1)) % 128;
        return amrObjectPriority;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        int i = e;
        int i2 = (((i | 60) << 1) - (i ^ 60)) - 1;
        b = i2 % 128;
        int i3 = i2 % 2;
        boolean zEquals = super.equals(obj);
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return zEquals;
    }

    public T getKeyFlags() {
        int i = e + 79;
        b = i % 128;
        if (i % 2 == 0) {
            return this.flags;
        }
        throw null;
    }

    public KeyNumber getKeyNumber() {
        int i = e;
        int i2 = ((((i | 68) << 1) - (i ^ 68)) - 1) % 128;
        b = i2;
        KeyNumber keyNumber = this.keyNumber;
        int i3 = (((i2 & (-6)) | ((~i2) & 5)) - (~(-(-((i2 & 5) << 1))))) - 1;
        e = i3 % 128;
        if (i3 % 2 != 0) {
            return keyNumber;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        int i = b;
        int i2 = i & 105;
        int i3 = (i | 105) & (~i2);
        int i4 = -(-(i2 << 1));
        int i5 = (i3 & i4) + (i3 | i4);
        e = i5 % 128;
        if (i5 % 2 != 0) {
            return super.hashCode();
        }
        super.hashCode();
        throw null;
    }

    public void protectWithKek(SymmetricKeyPair symmetricKeyPair) {
        int i = e;
        int i2 = i & 5;
        int i3 = ((((i ^ 5) | i2) << 1) - (~(-((i | 5) & (~i2))))) - 1;
        b = i3 % 128;
        if (i3 % 2 != 0) {
            DataValidator.notNull(symmetricKeyPair, "kekKeyPair");
            this.kekWrappingKeys = symmetricKeyPair;
            throw null;
        }
        DataValidator.notNull(symmetricKeyPair, "kekKeyPair");
        this.kekWrappingKeys = symmetricKeyPair;
        int i4 = (-2) - ((b + 84) ^ (-1));
        e = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        int i = e;
        int i2 = (-2) - (((i & 60) + (i | 60)) ^ (-1));
        b = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrSeosData = super.seosData();
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        int i5 = e;
        b = (((i5 ^ 40) + ((i5 & 40) << 1)) - 1) % 128;
        return bArrSeosData;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        int i = b;
        e = ((((i | 46) << 1) - (i ^ 46)) - 1) % 128;
        SeosTag seosTag = super.seosTag();
        int i2 = e;
        int i3 = i2 & 55;
        int i4 = (i3 - (~(-(-((i2 ^ 55) | i3))))) - 1;
        b = i4 % 128;
        if (i4 % 2 == 0) {
            return seosTag;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        int i = e;
        int i2 = i & 95;
        int i3 = -(-(i | 95));
        b = ((i2 & i3) + (i3 | i2)) % 128;
        byte[] bArrTlvEncode = super.tlvEncode();
        e = (b + 35) % 128;
        return bArrTlvEncode;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ String toString() {
        int i = e;
        int i2 = (i ^ 29) + ((i & 29) << 1);
        b = i2 % 128;
        if (i2 % 2 == 0) {
            return super.toString();
        }
        super.toString();
        throw null;
    }

    SymmetricKeyPair wrappingKeys() {
        int i = e;
        int i2 = ((i ^ 81) | (i & 81)) << 1;
        int i3 = -(((~i) & 81) | (i & (-82)));
        int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
        b = i4 % 128;
        if (i4 % 2 == 0) {
            return this.kekWrappingKeys;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        int i = e + 49;
        b = i % 128;
        int i2 = i % 2;
        boolean zWriteEmpty = super.writeEmpty();
        if (i2 != 0) {
            int i3 = 81 / 0;
        }
        int i4 = b;
        int i5 = i4 & 87;
        e = ((((i4 ^ 87) | i5) << 1) - ((i4 | 87) & (~i5))) % 128;
        return zWriteEmpty;
    }
}
