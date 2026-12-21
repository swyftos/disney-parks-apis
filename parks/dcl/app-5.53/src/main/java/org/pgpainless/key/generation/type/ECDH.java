package org.pgpainless.key.generation.type;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveGenParameterSpec;
import org.pgpainless.algorithm.PublicKeyAlgorithm;
import org.pgpainless.key.generation.type.curve.EllipticCurve;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ECDH implements KeyType {
    private final EllipticCurve curve;

    ECDH(EllipticCurve ellipticCurve) {
        this.curve = ellipticCurve;
    }

    public static ECDH fromCurve(EllipticCurve ellipticCurve) {
        return new ECDH(ellipticCurve);
    }

    @Override // org.pgpainless.key.generation.type.KeyType
    public String getName() {
        return "ECDH";
    }

    @Override // org.pgpainless.key.generation.type.KeyType
    public PublicKeyAlgorithm getAlgorithm() {
        return PublicKeyAlgorithm.ECDH;
    }

    @Override // org.pgpainless.key.generation.type.KeyType
    public AlgorithmParameterSpec getAlgorithmSpec() {
        return new ECNamedCurveGenParameterSpec(this.curve.getName());
    }
}
