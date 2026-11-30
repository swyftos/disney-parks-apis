package org.pgpainless.encryption_signing;

import org.bouncycastle.openpgp.PGPPublicKeyRingCollection;

/* JADX INFO: loaded from: classes3.dex */
public interface EncryptionBuilderInterface$ToRecipients {
    EncryptionBuilderInterface$DetachedSign doNotEncrypt();

    EncryptionBuilderInterface$WithAlgorithms toRecipients(PGPPublicKeyRingCollection... pGPPublicKeyRingCollectionArr);
}
