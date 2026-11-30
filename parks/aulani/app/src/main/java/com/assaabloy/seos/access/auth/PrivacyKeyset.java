package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface PrivacyKeyset {
    byte keyReference();

    SymmetricKeyPair privacyKeys(EncryptionAlgorithm encryptionAlgorithm);
}
