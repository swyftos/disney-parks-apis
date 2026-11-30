package org.pgpainless.decryption_verification;

import org.bouncycastle.openpgp.PGPPublicKey;

/* JADX INFO: loaded from: classes3.dex */
public interface MissingPublicKeyCallback {
    PGPPublicKey onMissingPublicKeyEncountered(Long l);
}
