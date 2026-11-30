package org.pgpainless.key.protection;

import org.bouncycastle.openpgp.operator.PBESecretKeyDecryptor;

/* JADX INFO: loaded from: classes3.dex */
public interface SecretKeyRingProtector {
    PBESecretKeyDecryptor getDecryptor(Long l);
}
