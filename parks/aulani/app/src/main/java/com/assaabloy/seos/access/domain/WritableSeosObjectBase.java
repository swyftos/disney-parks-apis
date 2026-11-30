package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.DataValidator;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class WritableSeosObjectBase extends SeosObjectBase implements WritableSeosObject {
    private final AmrObjectPriority amrObjectPriority;
    private final boolean writeEmpty;

    WritableSeosObjectBase(SeosTag seosTag, byte[] bArr, boolean z, AmrObjectPriority amrObjectPriority) {
        super(seosTag, bArr);
        DataValidator.notNull(amrObjectPriority, "amrObjectPriority");
        this.writeEmpty = z;
        this.amrObjectPriority = amrObjectPriority;
    }

    public AmrObjectPriority amrObjectPriority() {
        return this.amrObjectPriority;
    }

    public byte[] tlvEncode() {
        SeosOutputStream seosOutputStream = new SeosOutputStream();
        seosOutputStream.writeSeosObject(this);
        return seosOutputStream.toByteArray();
    }

    public boolean writeEmpty() {
        return this.writeEmpty;
    }
}
