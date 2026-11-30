package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.BitOperation;
import com.assaabloy.seos.access.internal.util.DataValidator;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class KeysetFlags {
    protected static final int AKE_KEY_BIT = 1;
    protected static final int CONTACTLESS_FLAG_BIT = 2;
    protected static final int CONTACT_FLAG_BIT = 1;
    protected static final int DISABLED_BIT = 6;
    protected static final int KEY_TYPE_BIT = 0;
    protected static final int SECRET_KEY_FLAG = 5;
    protected static final int TWO_OCTET_FLAGS_BIT = 4;
    protected final byte[] flags;

    public static class Builder<T extends Builder> {
        protected Boolean contact;
        protected Boolean contactless;
        protected boolean keyDisabled = false;

        Builder() {
        }

        int commonFlags(KeyType keyType) {
            DataValidator.notNull(this.contact, "contact");
            DataValidator.notNull(this.contactless, "contactless");
            return BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(0, 0, keyType.keyTypeFlag), 1, this.contact.booleanValue()), 2, this.contactless.booleanValue()), 6, this.keyDisabled);
        }

        public T withContact(boolean z) {
            this.contact = Boolean.valueOf(z);
            return this;
        }

        public T withContactless(boolean z) {
            this.contactless = Boolean.valueOf(z);
            return this;
        }

        public T withKeyDisabled() {
            this.keyDisabled = true;
            return this;
        }
    }

    protected enum KeyType {
        PRIVACY_KEY(1),
        AUTHENTICATION_KEY(0),
        AUTHENTICATION_KEY_AKE(0),
        SHARED_SECRET(0);

        final int keyTypeFlag;

        KeyType(int i) {
            this.keyTypeFlag = i;
        }
    }

    KeysetFlags(byte[] bArr) {
        this.flags = ArrayUtils.copy(bArr);
    }

    protected static KeyType getKeyType(byte[] bArr) {
        if (BitOperation.isBitSet(bArr[0], 0)) {
            return KeyType.PRIVACY_KEY;
        }
        if (isSetInSecondByte(bArr, 1)) {
            return KeyType.AUTHENTICATION_KEY_AKE;
        }
        return isSetInSecondByte(bArr, 5) ? KeyType.SHARED_SECRET : KeyType.AUTHENTICATION_KEY;
    }

    static boolean isSetInSecondByte(byte[] bArr, int i) {
        return BitOperation.isBitSet(bArr[0], 4) && BitOperation.isBitSet(bArr[1], i);
    }

    byte[] encode() {
        return ArrayUtils.copy(this.flags);
    }

    public int getFlagSize() {
        return this.flags.length;
    }

    KeyType getKeyType() {
        return getKeyType(this.flags);
    }

    public boolean isContactEnabled() {
        return BitOperation.isBitSet(this.flags[0], 1);
    }

    public boolean isContactlessEnabled() {
        return BitOperation.isBitSet(this.flags[0], 2);
    }

    public boolean isKeyDisabled() {
        return BitOperation.isBitSet(this.flags[0], 6);
    }

    boolean isSetInSecondByte(int i) {
        return isSetInSecondByte(this.flags, i);
    }
}
