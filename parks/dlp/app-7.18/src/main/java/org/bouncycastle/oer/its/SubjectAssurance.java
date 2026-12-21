package org.bouncycastle.oer.its;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DEROctetString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class SubjectAssurance extends DEROctetString {
    public SubjectAssurance(ASN1Encodable aSN1Encodable) throws IOException {
        super(aSN1Encodable);
    }

    public SubjectAssurance(byte[] bArr) {
        super(bArr);
    }

    public static SubjectAssurance getInstance(Object obj) {
        return obj instanceof SubjectAssurance ? (SubjectAssurance) obj : new SubjectAssurance(ASN1OctetString.getInstance(obj).getOctets());
    }
}
