package org.pgpainless.decryption_verification;

import org.bouncycastle.openpgp.PGPSecretKeyRingCollection;
import org.pgpainless.key.protection.SecretKeyRingProtector;

/* JADX INFO: loaded from: classes3.dex */
public interface DecryptionBuilderInterface$DecryptWith {
    DecryptionBuilderInterface$Verify decryptWith(SecretKeyRingProtector secretKeyRingProtector, PGPSecretKeyRingCollection pGPSecretKeyRingCollection);
}
