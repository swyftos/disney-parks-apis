package org.bouncycastle.gpg.keybox.jcajce;

import java.io.InputStream;
import org.bouncycastle.gpg.keybox.BlobVerifier;
import org.bouncycastle.gpg.keybox.KeyBox;
import org.bouncycastle.openpgp.operator.KeyFingerPrintCalculator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class JcaKeyBox extends KeyBox {
    JcaKeyBox(InputStream inputStream, KeyFingerPrintCalculator keyFingerPrintCalculator, BlobVerifier blobVerifier) {
        super(inputStream, keyFingerPrintCalculator, blobVerifier);
    }

    JcaKeyBox(byte[] bArr, KeyFingerPrintCalculator keyFingerPrintCalculator, BlobVerifier blobVerifier) {
        super(bArr, keyFingerPrintCalculator, blobVerifier);
    }
}
