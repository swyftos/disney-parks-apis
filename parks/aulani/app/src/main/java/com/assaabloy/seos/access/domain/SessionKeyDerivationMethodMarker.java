package com.assaabloy.seos.access.domain;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SessionKeyDerivationMethodMarker extends WritableSeosObjectBase {
    public static final SeosTag SESSION_KEY_DERIVATION_TAG = new SeosTag(57184);
    private final Method method;

    public enum Method {
        NIST_SP_800_56A,
        NIST_SP_800_108
    }

    static class Parser implements Parsable<SessionKeyDerivationMethodMarker> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return SessionKeyDerivationMethodMarker.SESSION_KEY_DERIVATION_TAG.equals(seosTag);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public SessionKeyDerivationMethodMarker parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new SessionKeyDerivationMethodMarker(Method.NIST_SP_800_108);
        }
    }

    public SessionKeyDerivationMethodMarker(Method method) {
        super(SESSION_KEY_DERIVATION_TAG, new byte[0], method == Method.NIST_SP_800_108, AmrObjectPriority.ACCESS_LIST_PRIORITY);
        this.method = method;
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

    public Method method() {
        return this.method;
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
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }
}
