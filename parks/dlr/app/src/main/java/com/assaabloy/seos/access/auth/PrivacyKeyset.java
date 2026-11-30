package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface PrivacyKeyset {
    byte keyReference();

    SymmetricKeyPair privacyKeys(EncryptionAlgorithm encryptionAlgorithm);
}
