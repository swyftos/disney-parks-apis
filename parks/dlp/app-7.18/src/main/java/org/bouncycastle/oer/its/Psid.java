package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class Psid extends ASN1Integer {
    public Psid(long j) {
        super(j);
        validate();
    }

    public Psid(BigInteger bigInteger) {
        super(bigInteger);
        validate();
    }

    public Psid(byte[] bArr) {
        super(bArr);
        validate();
    }

    public static Psid getInstance(Object obj) {
        return obj instanceof Psid ? (Psid) obj : new Psid(ASN1Integer.getInstance(obj).getValue());
    }

    private void validate() {
        if (BigInteger.ZERO.compareTo(getValue()) >= 0) {
            throw new IllegalStateException("psid must be greater than zero");
        }
    }
}
