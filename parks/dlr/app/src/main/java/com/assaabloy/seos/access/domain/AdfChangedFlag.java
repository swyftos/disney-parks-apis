package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.DataValidator;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class AdfChangedFlag extends WritableSeosObjectBase {
    public static final SeosTag ADF_CHANGED_FLAG = new SeosTag(57161);
    private boolean changed;

    static class Parser implements Parsable<AdfChangedFlag> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(AdfChangedFlag.ADF_CHANGED_FLAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public AdfChangedFlag parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            DataValidator.length(bArr, 1, "Data");
            return new AdfChangedFlag(bArr[0] != 0);
        }
    }

    public AdfChangedFlag() {
        this(false);
    }

    private static byte[] booleanToBytes(boolean z) {
        return z ? new byte[]{-1} : new byte[1];
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public final boolean isChanged() {
        return this.changed;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }

    AdfChangedFlag(boolean z) {
        super(ADF_CHANGED_FLAG, booleanToBytes(z), false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
        this.changed = z;
    }
}
