package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.id.android.Guest;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Diversifier extends WritableSeosObjectBase {
    public static final SeosTag DIVERSIFIER_TAG = new SeosTag(207);
    private static final int MAX_DIVERSIFIER_DATA_SIZE = 14;

    static class Parser implements Parsable<Diversifier> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(Diversifier.DIVERSIFIER_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public Diversifier parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new Diversifier(bArr);
        }
    }

    public Diversifier(byte[] bArr) {
        super(DIVERSIFIER_TAG, bArr, true, AmrObjectPriority.DIVERSIFIER_PRIORITY);
        DataValidator.length(bArr, 0, 14, Guest.DATA);
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public String toString() {
        return GeneratedOutlineSupport.outline1("Diversifier{data=").append(HexUtils.toHex(seosData())).append("}").toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }
}
