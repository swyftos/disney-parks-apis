package org.bouncycastle.asn1.util;

import java.io.FileInputStream;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class Dump {
    public static void main(String[] strArr) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(strArr[0]);
        ASN1InputStream aSN1InputStream = new ASN1InputStream(fileInputStream);
        while (true) {
            ASN1Primitive object = aSN1InputStream.readObject();
            if (object == null) {
                fileInputStream.close();
                return;
            }
            System.out.println(ASN1Dump.dumpAsString(object));
        }
    }
}
