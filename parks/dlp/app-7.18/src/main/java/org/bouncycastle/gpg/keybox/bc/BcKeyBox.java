package org.bouncycastle.gpg.keybox.bc;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.gpg.keybox.KeyBox;
import org.bouncycastle.openpgp.operator.bc.BcKeyFingerprintCalculator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class BcKeyBox extends KeyBox {
    public BcKeyBox(InputStream inputStream) throws IOException {
        super(inputStream, new BcKeyFingerprintCalculator(), new BcBlobVerifier());
    }

    public BcKeyBox(byte[] bArr) throws IOException {
        super(bArr, new BcKeyFingerprintCalculator(), new BcBlobVerifier());
    }
}
