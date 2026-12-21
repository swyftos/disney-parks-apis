package org.pgpainless.key.generation.type;

import org.pgpainless.algorithm.PublicKeyAlgorithm;
import org.pgpainless.key.generation.type.curve.EllipticCurve;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ECDSA extends ECDH {
    ECDSA(EllipticCurve ellipticCurve) {
        super(ellipticCurve);
    }

    public static ECDSA fromCurve(EllipticCurve ellipticCurve) {
        return new ECDSA(ellipticCurve);
    }

    @Override // org.pgpainless.key.generation.type.ECDH, org.pgpainless.key.generation.type.KeyType
    public String getName() {
        return "ECDSA";
    }

    @Override // org.pgpainless.key.generation.type.ECDH, org.pgpainless.key.generation.type.KeyType
    public PublicKeyAlgorithm getAlgorithm() {
        return PublicKeyAlgorithm.ECDSA;
    }
}
