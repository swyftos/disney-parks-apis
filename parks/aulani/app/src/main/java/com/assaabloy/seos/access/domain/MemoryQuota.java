package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.ByteUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class MemoryQuota extends WritableSeosObjectBase {
    public static final SeosTag MEMORY_QUOTA_TAG = new SeosTag(57197);
    private static final int UNSIGNED_SHORT_MAX_VALUE = 65535;
    private int size;

    static class Parser implements Parsable<MemoryQuota> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(MemoryQuota.MEMORY_QUOTA_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public MemoryQuota parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new MemoryQuota(ByteBuffer.wrap(ByteUtils.join(new byte[4 - bArr.length], bArr)).getInt());
        }
    }

    public MemoryQuota(int i) {
        super(MEMORY_QUOTA_TAG, ByteUtils.shortToByteArray((short) i), false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
        DataValidator.between(i, 0, UNSIGNED_SHORT_MAX_VALUE, "Size");
        this.size = i;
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

    public int size() {
        return this.size;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public String toString() {
        return GeneratedOutlineSupport.outline1("MemoryQuota{size=").append(this.size).append('}').toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }
}
