package com.assaabloy.seos.access.crypto;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import νεββρλνλοϕγώγθθ.ήςήςςςς;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SessionEstablishmentResult {
    private final KeyDerivationResult derivationResult;
    private final EncryptionAlgorithm encryptionAlgorithm;
    private final byte[] sendSequenceCounter;

    public SessionEstablishmentResult(EncryptionAlgorithm encryptionAlgorithm, KeyDerivationResult keyDerivationResult, byte[] bArr) {
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.derivationResult = keyDerivationResult;
        this.sendSequenceCounter = ArrayUtils.copy(bArr);
    }

    public boolean containsKekKeys() {
        return this.derivationResult.kekEncryptionKey() != null;
    }

    public KeyDerivationResult derivationResult() {
        return this.derivationResult;
    }

    public EncryptionAlgorithm encryptionAlgorithm() {
        return this.encryptionAlgorithm;
    }

    public SymmetricKeyPair kekKeyPair() {
        if (containsKekKeys()) {
            return new SymmetricKeyPair(this.derivationResult.kekEncryptionKey(), this.derivationResult.kekMacKey());
        }
        return null;
    }

    public byte[] sendSequenceCounter() {
        return ArrayUtils.copy(this.sendSequenceCounter);
    }

    public ψψϕψϕψψ sessionCrypto() {
        return ήςήςςςς.Ѽ047CѼѼ047C047C047C(this);
    }
}
