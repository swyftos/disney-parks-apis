package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class PduFunctionType extends ASN1Integer {
    public static final PduFunctionType tlsHandshake = new PduFunctionType(1);
    public static final PduFunctionType iso21177ExtendedAuth = new PduFunctionType(2);

    public PduFunctionType(long j) {
        super(j);
    }

    public PduFunctionType(BigInteger bigInteger) {
        super(bigInteger);
    }

    public PduFunctionType(byte[] bArr) {
        super(bArr);
    }

    public static PduFunctionType getInstance(Object obj) {
        if (obj instanceof PduFunctionType) {
            return (PduFunctionType) obj;
        }
        return obj instanceof ASN1Integer ? new PduFunctionType(((ASN1Integer) obj).getValue()) : getInstance((Object) ASN1Integer.getInstance(obj));
    }
}
