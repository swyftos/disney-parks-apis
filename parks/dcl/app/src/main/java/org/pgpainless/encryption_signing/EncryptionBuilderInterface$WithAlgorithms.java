package org.pgpainless.encryption_signing;

import org.bouncycastle.openpgp.PGPPublicKeyRingCollection;

/* JADX INFO: loaded from: classes3.dex */
public interface EncryptionBuilderInterface$WithAlgorithms {
    EncryptionBuilderInterface$WithAlgorithms andToSelf(PGPPublicKeyRingCollection pGPPublicKeyRingCollection);

    EncryptionBuilderInterface$DetachedSign usingSecureAlgorithms();
}
