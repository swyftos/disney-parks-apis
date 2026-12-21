package org.pgpainless.decryption_verification;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPPublicKeyRing;
import org.bouncycastle.openpgp.PGPPublicKeyRingCollection;
import org.bouncycastle.openpgp.PGPSecretKeyRingCollection;
import org.bouncycastle.openpgp.PGPSignature;
import org.bouncycastle.openpgp.operator.KeyFingerPrintCalculator;
import org.bouncycastle.openpgp.operator.bc.BcKeyFingerprintCalculator;
import org.pgpainless.key.protection.SecretKeyRingProtector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DecryptionBuilder {
    private SecretKeyRingProtector decryptionKeyDecryptor;
    private PGPSecretKeyRingCollection decryptionKeys;
    private List<PGPSignature> detachedSignatures;
    private InputStream inputStream;
    private Set<PGPPublicKeyRing> verificationKeys = new HashSet();
    private MissingPublicKeyCallback missingPublicKeyCallback = null;
    private final KeyFingerPrintCalculator keyFingerPrintCalculator = new BcKeyFingerprintCalculator();

    public DecryptionBuilderInterface$DecryptWith onInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
        return new DecryptWithImpl();
    }

    class DecryptWithImpl implements DecryptionBuilderInterface$DecryptWith {
        DecryptWithImpl() {
        }

        @Override // org.pgpainless.decryption_verification.DecryptionBuilderInterface$DecryptWith
        public DecryptionBuilderInterface$Verify decryptWith(SecretKeyRingProtector secretKeyRingProtector, PGPSecretKeyRingCollection pGPSecretKeyRingCollection) {
            DecryptionBuilder.this.decryptionKeys = pGPSecretKeyRingCollection;
            DecryptionBuilder.this.decryptionKeyDecryptor = secretKeyRingProtector;
            return DecryptionBuilder.this.new VerifyImpl();
        }
    }

    class VerifyImpl implements DecryptionBuilderInterface$Verify {
        VerifyImpl() {
        }

        @Override // org.pgpainless.decryption_verification.DecryptionBuilderInterface$Verify
        public DecryptionBuilderInterface$HandleMissingPublicKeys verifyWith(PGPPublicKeyRingCollection pGPPublicKeyRingCollection) {
            return DecryptionBuilder.this.new VerifyWithImpl().verifyWith(pGPPublicKeyRingCollection);
        }
    }

    class VerifyWithImpl {
        VerifyWithImpl() {
        }

        public DecryptionBuilderInterface$HandleMissingPublicKeys verifyWith(PGPPublicKeyRingCollection pGPPublicKeyRingCollection) {
            HashSet hashSet = new HashSet();
            Iterator keyRings = pGPPublicKeyRingCollection.getKeyRings();
            while (keyRings.hasNext()) {
                hashSet.add((PGPPublicKeyRing) keyRings.next());
            }
            return verifyWith(hashSet);
        }

        public DecryptionBuilderInterface$HandleMissingPublicKeys verifyWith(Set<PGPPublicKeyRing> set) {
            DecryptionBuilder.this.verificationKeys = set;
            return DecryptionBuilder.this.new HandleMissingPublicKeysImpl();
        }
    }

    class HandleMissingPublicKeysImpl implements DecryptionBuilderInterface$HandleMissingPublicKeys {
        HandleMissingPublicKeysImpl() {
        }

        @Override // org.pgpainless.decryption_verification.DecryptionBuilderInterface$HandleMissingPublicKeys
        public DecryptionBuilderInterface$Build handleMissingPublicKeysWith(MissingPublicKeyCallback missingPublicKeyCallback) {
            DecryptionBuilder.this.missingPublicKeyCallback = missingPublicKeyCallback;
            return DecryptionBuilder.this.new BuildImpl();
        }
    }

    class BuildImpl implements DecryptionBuilderInterface$Build {
        BuildImpl() {
        }

        @Override // org.pgpainless.decryption_verification.DecryptionBuilderInterface$Build
        public DecryptionStream build() throws IOException, PGPException {
            return DecryptionStreamFactory.create(DecryptionBuilder.this.inputStream, DecryptionBuilder.this.decryptionKeys, DecryptionBuilder.this.decryptionKeyDecryptor, DecryptionBuilder.this.detachedSignatures, DecryptionBuilder.this.verificationKeys, DecryptionBuilder.this.missingPublicKeyCallback);
        }
    }
}
