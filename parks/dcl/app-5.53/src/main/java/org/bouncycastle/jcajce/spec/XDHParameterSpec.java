package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XDHParameterSpec implements AlgorithmParameterSpec {
    public static final String X25519 = "X25519";
    public static final String X448 = "X448";
    private final String curveName;

    public XDHParameterSpec(String str) {
        if (str.equalsIgnoreCase(X25519)) {
            this.curveName = X25519;
            return;
        }
        if (str.equalsIgnoreCase(X448)) {
            this.curveName = X448;
            return;
        }
        if (str.equals(EdECObjectIdentifiers.id_X25519.getId())) {
            this.curveName = X25519;
        } else {
            if (str.equals(EdECObjectIdentifiers.id_X448.getId())) {
                this.curveName = X448;
                return;
            }
            throw new IllegalArgumentException("unrecognized curve name: " + str);
        }
    }

    public String getCurveName() {
        return this.curveName;
    }
}
