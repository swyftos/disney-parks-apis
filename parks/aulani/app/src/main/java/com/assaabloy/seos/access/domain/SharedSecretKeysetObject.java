package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SharedSecretKeysetObject extends SymmetricKeysetObject<SharedSecretKeysetFlags> {
    private final SymmetricKey sharedSecret;

    public SharedSecretKeysetObject(KeyNumber keyNumber, SymmetricKey symmetricKey) {
        super(keyNumber, SharedSecretKeysetFlags.build());
        this.sharedSecret = symmetricKey;
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        return Collections.singletonList(this.sharedSecret);
    }
}
