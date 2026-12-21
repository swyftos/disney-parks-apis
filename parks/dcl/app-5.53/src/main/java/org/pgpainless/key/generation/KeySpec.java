package org.pgpainless.key.generation;

import org.bouncycastle.openpgp.PGPSignatureSubpacketGenerator;
import org.bouncycastle.openpgp.PGPSignatureSubpacketVector;
import org.pgpainless.key.generation.type.KeyType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class KeySpec {
    private final boolean inheritedSubPackets;
    private final KeyType keyType;
    private final PGPSignatureSubpacketGenerator subpacketGenerator;

    KeySpec(KeyType keyType, PGPSignatureSubpacketGenerator pGPSignatureSubpacketGenerator, boolean z) {
        this.keyType = keyType;
        this.subpacketGenerator = pGPSignatureSubpacketGenerator;
        this.inheritedSubPackets = z;
    }

    KeyType getKeyType() {
        return this.keyType;
    }

    PGPSignatureSubpacketVector getSubpackets() {
        PGPSignatureSubpacketGenerator pGPSignatureSubpacketGenerator = this.subpacketGenerator;
        if (pGPSignatureSubpacketGenerator != null) {
            return pGPSignatureSubpacketGenerator.generate();
        }
        return null;
    }

    boolean isInheritedSubPackets() {
        return this.inheritedSubPackets;
    }

    public static KeySpecBuilder getBuilder(KeyType keyType) {
        return new KeySpecBuilder(keyType);
    }
}
