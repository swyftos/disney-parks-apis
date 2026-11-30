package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class GenericKeysetObject extends SymmetricKeysetObject {
    private List<SymmetricKey> keys;

    GenericKeysetObject(KeyNumber keyNumber, KeysetFlags keysetFlags, List<SymmetricKey> list) {
        super(keyNumber, keysetFlags);
        this.keys = list;
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        return this.keys;
    }
}
