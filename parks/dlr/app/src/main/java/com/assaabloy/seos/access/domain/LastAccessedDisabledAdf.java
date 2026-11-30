package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class LastAccessedDisabledAdf extends SeosObjectBase {
    public static final SeosTag LAST_ACCESSED_DISABLED_ADF_TAG = new SeosTag(65349);
    private final Oid lastAccessedDisabledOid;

    static class Parser implements Parsable<LastAccessedDisabledAdf> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(LastAccessedDisabledAdf.LAST_ACCESSED_DISABLED_ADF_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public LastAccessedDisabledAdf parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            if (bArr == null) {
                return new LastAccessedDisabledAdf(null);
            }
            try {
                return new LastAccessedDisabledAdf((Oid) new SeosInputStream(bArr).readObject());
            } catch (IOException e) {
                throw new SeosException("Failed to parse OID", e);
            }
        }
    }

    LastAccessedDisabledAdf(Oid oid) {
        super(LAST_ACCESSED_DISABLED_ADF_TAG, oid != null ? oid.tlvEncode() : new byte[0]);
        this.lastAccessedDisabledOid = oid;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public final Oid lastAccessedDisabledOid() {
        return this.lastAccessedDisabledOid;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final String toString() {
        StringBuilder sb = new StringBuilder("LastAccessedDisabledAdf{lastAccessedDisabledOid=");
        sb.append(this.lastAccessedDisabledOid);
        sb.append('}');
        return sb.toString();
    }
}
