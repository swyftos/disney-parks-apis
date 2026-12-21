package org.pgpainless.encryption_signing;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPPublicKey;
import org.bouncycastle.openpgp.PGPPublicKeyRing;
import org.bouncycastle.openpgp.PGPPublicKeyRingCollection;
import org.bouncycastle.openpgp.PGPSecretKey;
import org.bouncycastle.openpgp.PGPSecretKeyRing;
import org.pgpainless.algorithm.CompressionAlgorithm;
import org.pgpainless.algorithm.HashAlgorithm;
import org.pgpainless.algorithm.SymmetricKeyAlgorithm;
import org.pgpainless.key.OpenPgpV4Fingerprint;
import org.pgpainless.key.protection.SecretKeyRingProtector;
import org.pgpainless.key.selection.key.PublicKeySelectionStrategy;
import org.pgpainless.key.selection.key.SecretKeySelectionStrategy;
import org.pgpainless.key.selection.key.impl.EncryptionKeySelectionStrategy;
import org.pgpainless.key.selection.key.impl.NoRevocation$PubKeySelectionStrategy;
import org.pgpainless.key.selection.key.impl.SignatureKeySelectionStrategy;
import org.pgpainless.key.selection.key.util.And$PubKeySelectionStrategy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EncryptionBuilder {
    private OutputStream outputStream;
    private SecretKeyRingProtector signingKeysDecryptor;
    private final Set<PGPPublicKey> encryptionKeys = new HashSet();
    private boolean detachedSignature = false;
    private final Set<PGPSecretKey> signingKeys = new HashSet();
    private SymmetricKeyAlgorithm symmetricKeyAlgorithm = SymmetricKeyAlgorithm.AES_128;
    private HashAlgorithm hashAlgorithm = HashAlgorithm.SHA256;
    private CompressionAlgorithm compressionAlgorithm = CompressionAlgorithm.UNCOMPRESSED;
    private boolean asciiArmor = false;

    public EncryptionBuilderInterface$ToRecipients onOutputStream(OutputStream outputStream) {
        this.outputStream = outputStream;
        return new ToRecipientsImpl();
    }

    class ToRecipientsImpl implements EncryptionBuilderInterface$ToRecipients {
        ToRecipientsImpl() {
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$ToRecipients
        public EncryptionBuilderInterface$WithAlgorithms toRecipients(PGPPublicKeyRingCollection... pGPPublicKeyRingCollectionArr) {
            for (PGPPublicKeyRingCollection pGPPublicKeyRingCollection : pGPPublicKeyRingCollectionArr) {
                Iterator it = pGPPublicKeyRingCollection.iterator();
                while (it.hasNext()) {
                    for (PGPPublicKey pGPPublicKey : (PGPPublicKeyRing) it.next()) {
                        if (EncryptionBuilder.this.encryptionKeySelector().accept(null, pGPPublicKey)) {
                            EncryptionBuilder.this.encryptionKeys.add(pGPPublicKey);
                        }
                    }
                }
            }
            if (EncryptionBuilder.this.encryptionKeys.isEmpty()) {
                throw new IllegalStateException("No valid encryption keys found!");
            }
            return EncryptionBuilder.this.new WithAlgorithmsImpl();
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$ToRecipients
        public EncryptionBuilderInterface$DetachedSign doNotEncrypt() {
            return EncryptionBuilder.this.new DetachedSignImpl();
        }
    }

    class WithAlgorithmsImpl implements EncryptionBuilderInterface$WithAlgorithms {
        WithAlgorithmsImpl() {
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$WithAlgorithms
        public EncryptionBuilderInterface$WithAlgorithms andToSelf(PGPPublicKeyRingCollection pGPPublicKeyRingCollection) {
            Iterator it = pGPPublicKeyRingCollection.iterator();
            while (it.hasNext()) {
                Iterator publicKeys = ((PGPPublicKeyRing) it.next()).getPublicKeys();
                while (publicKeys.hasNext()) {
                    PGPPublicKey pGPPublicKey = (PGPPublicKey) publicKeys.next();
                    if (EncryptionBuilder.this.encryptionKeySelector().accept(null, pGPPublicKey)) {
                        EncryptionBuilder.this.encryptionKeys.add(pGPPublicKey);
                    }
                }
            }
            return this;
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$WithAlgorithms
        public EncryptionBuilderInterface$DetachedSign usingSecureAlgorithms() {
            EncryptionBuilder.this.symmetricKeyAlgorithm = SymmetricKeyAlgorithm.AES_256;
            EncryptionBuilder.this.hashAlgorithm = HashAlgorithm.SHA512;
            EncryptionBuilder.this.compressionAlgorithm = CompressionAlgorithm.UNCOMPRESSED;
            return EncryptionBuilder.this.new DetachedSignImpl();
        }
    }

    class DetachedSignImpl implements EncryptionBuilderInterface$DetachedSign {
        DetachedSignImpl() {
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$DetachedSign
        public EncryptionBuilderInterface$Armor doNotSign() {
            return EncryptionBuilder.this.new ArmorImpl();
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$SignWith
        public EncryptionBuilderInterface$Armor signWith(SecretKeyRingProtector secretKeyRingProtector, PGPSecretKeyRing... pGPSecretKeyRingArr) {
            return EncryptionBuilder.this.new SignWithImpl().signWith(secretKeyRingProtector, pGPSecretKeyRingArr);
        }
    }

    class SignWithImpl implements EncryptionBuilderInterface$SignWith {
        SignWithImpl() {
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$SignWith
        public EncryptionBuilderInterface$Armor signWith(SecretKeyRingProtector secretKeyRingProtector, PGPSecretKeyRing... pGPSecretKeyRingArr) {
            if (pGPSecretKeyRingArr.length == 0) {
                throw new IllegalArgumentException("Recipient list MUST NOT be empty.");
            }
            for (PGPSecretKeyRing pGPSecretKeyRing : pGPSecretKeyRingArr) {
                Iterator secretKeys = pGPSecretKeyRing.getSecretKeys();
                while (secretKeys.hasNext()) {
                    PGPSecretKey pGPSecretKey = (PGPSecretKey) secretKeys.next();
                    if (EncryptionBuilder.this.signingKeySelector().accept(null, pGPSecretKey)) {
                        EncryptionBuilder.this.signingKeys.add(pGPSecretKey);
                    }
                }
            }
            EncryptionBuilder.this.signingKeysDecryptor = secretKeyRingProtector;
            return EncryptionBuilder.this.new ArmorImpl();
        }
    }

    class ArmorImpl implements EncryptionBuilderInterface$Armor {
        ArmorImpl() {
        }

        @Override // org.pgpainless.encryption_signing.EncryptionBuilderInterface$Armor
        public EncryptionStream noArmor() throws IOException, PGPException {
            EncryptionBuilder.this.asciiArmor = false;
            return build();
        }

        private EncryptionStream build() throws IOException, PGPException {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (PGPSecretKey pGPSecretKey : EncryptionBuilder.this.signingKeys) {
                concurrentHashMap.put(new OpenPgpV4Fingerprint(pGPSecretKey), pGPSecretKey.extractPrivateKey(EncryptionBuilder.this.signingKeysDecryptor.getDecryptor(Long.valueOf(pGPSecretKey.getKeyID()))));
            }
            return new EncryptionStream(EncryptionBuilder.this.outputStream, EncryptionBuilder.this.encryptionKeys, EncryptionBuilder.this.detachedSignature, concurrentHashMap, EncryptionBuilder.this.symmetricKeyAlgorithm, EncryptionBuilder.this.hashAlgorithm, EncryptionBuilder.this.compressionAlgorithm, EncryptionBuilder.this.asciiArmor);
        }
    }

    <O> PublicKeySelectionStrategy<O> encryptionKeySelector() {
        return new And$PubKeySelectionStrategy(new NoRevocation$PubKeySelectionStrategy(), new EncryptionKeySelectionStrategy());
    }

    <O> SecretKeySelectionStrategy<O> signingKeySelector() {
        final SecretKeySelectionStrategy<O> secretKeySelectionStrategy = new SecretKeySelectionStrategy<O>() { // from class: org.pgpainless.key.selection.key.impl.NoRevocation$SecKeySelectionStrategy
            @Override // org.pgpainless.key.selection.key.KeySelectionStrategy
            public boolean accept(O o, PGPSecretKey pGPSecretKey) {
                return !pGPSecretKey.getPublicKey().hasRevocation();
            }
        };
        final SignatureKeySelectionStrategy signatureKeySelectionStrategy = new SignatureKeySelectionStrategy();
        return new SecretKeySelectionStrategy<O>(secretKeySelectionStrategy, signatureKeySelectionStrategy) { // from class: org.pgpainless.key.selection.key.util.And$SecKeySelectionStrategy
            private final SecretKeySelectionStrategy<O> left;
            private final SecretKeySelectionStrategy<O> right;

            {
                this.left = secretKeySelectionStrategy;
                this.right = signatureKeySelectionStrategy;
            }

            @Override // org.pgpainless.key.selection.key.KeySelectionStrategy
            public boolean accept(O o, PGPSecretKey pGPSecretKey) {
                return this.left.accept(o, pGPSecretKey) && this.right.accept(o, pGPSecretKey);
            }
        };
    }
}
