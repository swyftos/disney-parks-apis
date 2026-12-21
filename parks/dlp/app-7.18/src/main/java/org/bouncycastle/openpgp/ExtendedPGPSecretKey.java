package org.bouncycastle.openpgp;

import java.util.Collections;
import java.util.List;
import org.bouncycastle.bcpg.SecretKeyPacket;
import org.bouncycastle.openpgp.operator.PBESecretKeyEncryptor;
import org.bouncycastle.openpgp.operator.PGPContentSignerBuilder;
import org.bouncycastle.openpgp.operator.PGPDigestCalculator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class ExtendedPGPSecretKey extends PGPSecretKey {
    private final List attributes;
    private final List headers;

    public ExtendedPGPSecretKey(List<PGPExtendedKeyHeader> list, List<PGPExtendedKeyAttribute> list2, int i, PGPKeyPair pGPKeyPair, String str, PGPSignatureSubpacketVector pGPSignatureSubpacketVector, PGPSignatureSubpacketVector pGPSignatureSubpacketVector2, PGPContentSignerBuilder pGPContentSignerBuilder, PBESecretKeyEncryptor pBESecretKeyEncryptor) throws PGPException {
        super(i, pGPKeyPair, str, pGPSignatureSubpacketVector, pGPSignatureSubpacketVector2, pGPContentSignerBuilder, pBESecretKeyEncryptor);
        this.headers = Collections.unmodifiableList(list);
        this.attributes = Collections.unmodifiableList(list2);
    }

    public ExtendedPGPSecretKey(List<PGPExtendedKeyHeader> list, List<PGPExtendedKeyAttribute> list2, int i, PGPKeyPair pGPKeyPair, String str, PGPDigestCalculator pGPDigestCalculator, PGPSignatureSubpacketVector pGPSignatureSubpacketVector, PGPSignatureSubpacketVector pGPSignatureSubpacketVector2, PGPContentSignerBuilder pGPContentSignerBuilder, PBESecretKeyEncryptor pBESecretKeyEncryptor) throws PGPException {
        super(i, pGPKeyPair, str, pGPDigestCalculator, pGPSignatureSubpacketVector, pGPSignatureSubpacketVector2, pGPContentSignerBuilder, pBESecretKeyEncryptor);
        this.headers = Collections.unmodifiableList(list);
        this.attributes = Collections.unmodifiableList(list2);
    }

    public ExtendedPGPSecretKey(List<PGPExtendedKeyHeader> list, List<PGPExtendedKeyAttribute> list2, SecretKeyPacket secretKeyPacket, PGPPublicKey pGPPublicKey) {
        super(secretKeyPacket, pGPPublicKey);
        this.headers = Collections.unmodifiableList(list);
        this.attributes = Collections.unmodifiableList(list2);
    }

    public ExtendedPGPSecretKey(List<PGPExtendedKeyHeader> list, List<PGPExtendedKeyAttribute> list2, PGPKeyPair pGPKeyPair, PGPKeyPair pGPKeyPair2, PGPDigestCalculator pGPDigestCalculator, PGPSignatureSubpacketVector pGPSignatureSubpacketVector, PGPSignatureSubpacketVector pGPSignatureSubpacketVector2, PGPContentSignerBuilder pGPContentSignerBuilder, PBESecretKeyEncryptor pBESecretKeyEncryptor) throws PGPException {
        super(pGPKeyPair, pGPKeyPair2, pGPDigestCalculator, pGPSignatureSubpacketVector, pGPSignatureSubpacketVector2, pGPContentSignerBuilder, pBESecretKeyEncryptor);
        this.headers = Collections.unmodifiableList(list);
        this.attributes = Collections.unmodifiableList(list2);
    }

    public ExtendedPGPSecretKey(List<PGPExtendedKeyHeader> list, List<PGPExtendedKeyAttribute> list2, PGPKeyPair pGPKeyPair, PGPKeyPair pGPKeyPair2, PGPDigestCalculator pGPDigestCalculator, PGPContentSignerBuilder pGPContentSignerBuilder, PBESecretKeyEncryptor pBESecretKeyEncryptor) throws PGPException {
        super(pGPKeyPair, pGPKeyPair2, pGPDigestCalculator, pGPContentSignerBuilder, pBESecretKeyEncryptor);
        this.headers = Collections.unmodifiableList(list);
        this.attributes = Collections.unmodifiableList(list2);
    }

    public ExtendedPGPSecretKey(List<PGPExtendedKeyHeader> list, List<PGPExtendedKeyAttribute> list2, PGPPrivateKey pGPPrivateKey, PGPPublicKey pGPPublicKey, PGPDigestCalculator pGPDigestCalculator, boolean z, PBESecretKeyEncryptor pBESecretKeyEncryptor) throws PGPException {
        super(pGPPrivateKey, pGPPublicKey, pGPDigestCalculator, z, pBESecretKeyEncryptor);
        this.headers = Collections.unmodifiableList(list);
        this.attributes = Collections.unmodifiableList(list2);
    }

    public List<PGPExtendedKeyAttribute> getAttributes() {
        return this.attributes;
    }

    public List<PGPExtendedKeyHeader> getHeaders() {
        return this.headers;
    }
}
