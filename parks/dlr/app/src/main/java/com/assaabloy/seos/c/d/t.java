package com.assaabloy.seos.c.d;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyWrapProvider;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final /* synthetic */ class t implements SymmetricKeyWrapProvider {
    public final /* synthetic */ com.assaabloy.seos.c.c.a a;

    public /* synthetic */ t(com.assaabloy.seos.c.c.a aVar) {
        this.a = aVar;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKeyWrapProvider
    public final SymmetricKey wrap(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
        return this.a.e(encryptionAlgorithm, bArr);
    }
}
