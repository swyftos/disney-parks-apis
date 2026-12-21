package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.ASN1OctetString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class PreSharedKeyRecipientInfo extends HashedId {
    public PreSharedKeyRecipientInfo(byte[] bArr) {
        super(bArr);
    }

    public static PreSharedKeyRecipientInfo getInstance(Object obj) {
        return obj instanceof PreSharedKeyRecipientInfo ? (PreSharedKeyRecipientInfo) obj : new PreSharedKeyRecipientInfo(ASN1OctetString.getInstance(obj).getOctets());
    }
}
