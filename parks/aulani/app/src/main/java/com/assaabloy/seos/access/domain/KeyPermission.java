package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.BitOperation;
import com.assaabloy.seos.access.internal.util.DataValidator;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class KeyPermission implements Permission {
    private static final byte FIVE_BIT_FILTER = 31;
    private static final int GLOBAL_FLAG = 7;
    private static final int OPTIONAL_FLAG = 6;
    private final boolean globalKey;
    private final KeyNumber keyNumber;
    private final boolean optional;

    public KeyPermission(KeyNumber keyNumber, boolean z, boolean z2) {
        DataValidator.notNull(keyNumber, "keyNumber");
        this.keyNumber = keyNumber;
        this.globalKey = z;
        this.optional = z2;
    }

    static KeyPermission fromData(byte b) {
        boolean zIsBitSet = BitOperation.isBitSet(b, 6);
        return new KeyPermission(KeyNumber.fromKeyRef((byte) (b & FIVE_BIT_FILTER)), BitOperation.isBitSet(b, 7), zIsBitSet);
    }

    @Override // com.assaabloy.seos.access.domain.Permission
    public byte dataReferenceQualifier() {
        return BitOperation.setBit(this.keyNumber.keyReference(this.globalKey), 6, this.optional);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && KeyPermission.class == obj.getClass()) {
            KeyPermission keyPermission = (KeyPermission) obj;
            if (this.globalKey == keyPermission.globalKey && this.optional == keyPermission.optional && this.keyNumber == keyPermission.keyNumber) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.keyNumber.hashCode() * 31) + (this.globalKey ? 1 : 0)) * 31) + (this.optional ? 1 : 0);
    }

    public boolean isGlobalKey() {
        return this.globalKey;
    }

    public boolean isOptional() {
        return this.optional;
    }

    public KeyNumber keyNumber() {
        return this.keyNumber;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("KeyPermission{keyNumber=").append(this.keyNumber).append(", globalKey=").append(this.globalKey).append(", optional=").append(this.optional).append('}').toString();
    }
}
