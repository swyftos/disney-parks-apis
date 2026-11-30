package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public class MlDsaPrivateKey extends SignaturePrivateKey {
    private static final int MLDSA_SEED_BYTES = 32;
    private final SecretBytes privateSeed;
    private final MlDsaPublicKey publicKey;

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters getParameters() {
        return super.getParameters();
    }

    private MlDsaPrivateKey(MlDsaPublicKey publicKey, SecretBytes privateSeed) {
        this.publicKey = publicKey;
        this.privateSeed = privateSeed;
    }

    public static MlDsaPrivateKey createWithoutVerification(MlDsaPublicKey mlDsaPublicKey, SecretBytes privateSeed) throws GeneralSecurityException {
        if (privateSeed.size() != 32) {
            throw new GeneralSecurityException("Incorrect private seed size for ML-DSA");
        }
        if (((MlDsaParameters) mlDsaPublicKey.getParameters()).getMlDsaInstance() != MlDsaParameters.MlDsaInstance.ML_DSA_65) {
            throw new GeneralSecurityException("Unknown ML-DSA instance; only ML-DSA-65 is currently supported");
        }
        return new MlDsaPrivateKey(mlDsaPublicKey, privateSeed);
    }

    public SecretBytes getPrivateSeed() {
        return this.privateSeed;
    }

    @Override // com.google.crypto.tink.Key
    public boolean equalsKey(Key o) {
        if (!(o instanceof MlDsaPrivateKey)) {
            return false;
        }
        MlDsaPrivateKey mlDsaPrivateKey = (MlDsaPrivateKey) o;
        return mlDsaPrivateKey.publicKey.equalsKey(this.publicKey) && this.privateSeed.equalsSecretBytes(mlDsaPrivateKey.privateSeed);
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.PrivateKey
    public MlDsaPublicKey getPublicKey() {
        return this.publicKey;
    }
}
