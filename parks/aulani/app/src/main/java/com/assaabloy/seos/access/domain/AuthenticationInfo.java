package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AuthenticationInfo extends SeosObjectBase {
    public static final SeosTag AUTHENTICATION_INFO_TAG = new SeosTag(65344);
    private int authenticationCounter;
    private boolean changedFlag;
    private Oid lastAuthenticatedOid;

    static class Parser implements Parsable<AuthenticationInfo> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(AuthenticationInfo.AUTHENTICATION_INFO_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public AuthenticationInfo parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new AuthenticationInfo(bArr);
        }
    }

    AuthenticationInfo(byte[] bArr) {
        super(AUTHENTICATION_INFO_TAG, bArr);
        try {
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            SeosObject object = seosInputStream.readObject();
            if (object instanceof Oid) {
                this.lastAuthenticatedOid = (Oid) object;
                object = seosInputStream.readObject();
            }
            this.authenticationCounter = new BigInteger(object.seosData()).intValue();
            SeosObject object2 = seosInputStream.readObject();
            if (object2 instanceof AdfChangedFlag) {
                this.changedFlag = ((AdfChangedFlag) object2).isChanged();
            }
        } catch (IOException e) {
            throw new SeosException(GeneratedOutlineSupport.outline1("Failed to read authentication info from stream, data: ").append(HexUtils.toHex(bArr)).toString(), e);
        }
    }

    public int authenticationCounter() {
        return this.authenticationCounter;
    }

    public boolean dataChangedFlag() {
        return this.changedFlag;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public Oid lastAuthenticatedOid() {
        return this.lastAuthenticatedOid;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
