package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b {
    public static o d(SessionEstablishmentResult sessionEstablishmentResult) {
        return new n(sessionEstablishmentResult.encryptionAlgorithm(), sessionEstablishmentResult.derivationResult().encryptionKey(), sessionEstablishmentResult.derivationResult().macKey(), sessionEstablishmentResult.derivationResult().kekEncryptionKey(), sessionEstablishmentResult.derivationResult().kekMacKey(), sessionEstablishmentResult.sendSequenceCounter());
    }
}
