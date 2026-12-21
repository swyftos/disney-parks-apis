package org.pgpainless.key.generation;

import org.bouncycastle.openpgp.PGPSignatureSubpacketGenerator;
import org.pgpainless.algorithm.AlgorithmSuite;
import org.pgpainless.algorithm.KeyFlag;
import org.pgpainless.key.generation.type.KeyType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class KeySpecBuilder {
    private PGPSignatureSubpacketGenerator hashedSubPackets = new PGPSignatureSubpacketGenerator();
    private KeyType type;

    KeySpecBuilder(KeyType keyType) {
        this.type = keyType;
    }

    public KeySpecBuilderInterface$WithDetailedConfiguration withKeyFlags(KeyFlag... keyFlagArr) {
        this.hashedSubPackets.setKeyFlags(false, KeyFlag.toBitmask(keyFlagArr));
        return new WithDetailedConfigurationImpl();
    }

    class WithDetailedConfigurationImpl implements KeySpecBuilderInterface$WithDetailedConfiguration {
        WithDetailedConfigurationImpl() {
        }

        @Override // org.pgpainless.key.generation.KeySpecBuilderInterface$WithDetailedConfiguration
        public KeySpec withDefaultAlgorithms() {
            AlgorithmSuite defaultAlgorithmSuite = AlgorithmSuite.getDefaultAlgorithmSuite();
            KeySpecBuilder.this.hashedSubPackets.setPreferredCompressionAlgorithms(false, defaultAlgorithmSuite.getCompressionAlgorithmIds());
            KeySpecBuilder.this.hashedSubPackets.setPreferredSymmetricAlgorithms(false, defaultAlgorithmSuite.getSymmetricKeyAlgorithmIds());
            KeySpecBuilder.this.hashedSubPackets.setPreferredHashAlgorithms(false, defaultAlgorithmSuite.getHashAlgorithmIds());
            KeySpecBuilder.this.hashedSubPackets.setFeature(false, (byte) 1);
            return new KeySpec(KeySpecBuilder.this.type, KeySpecBuilder.this.hashedSubPackets, false);
        }
    }
}
