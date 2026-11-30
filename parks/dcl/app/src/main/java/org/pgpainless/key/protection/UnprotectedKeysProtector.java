package org.pgpainless.key.protection;

import org.bouncycastle.openpgp.operator.PBESecretKeyDecryptor;

/* JADX INFO: loaded from: classes3.dex */
public class UnprotectedKeysProtector implements SecretKeyRingProtector {
    @Override // org.pgpainless.key.protection.SecretKeyRingProtector
    public PBESecretKeyDecryptor getDecryptor(Long l) {
        return null;
    }
}
