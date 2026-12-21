package org.bouncycastle.openpgp.operator;

import org.bouncycastle.openpgp.PGPException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public abstract class PGPSecretKeyDecryptorWithAAD extends PBESecretKeyDecryptor {
    public PGPSecretKeyDecryptorWithAAD(char[] cArr, PGPDigestCalculatorProvider pGPDigestCalculatorProvider) {
        super(cArr, pGPDigestCalculatorProvider);
    }

    @Override // org.bouncycastle.openpgp.operator.PBESecretKeyDecryptor
    public byte[] recoverKeyData(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, int i3) throws PGPException {
        return recoverKeyData(i, bArr, bArr2, null, bArr3, i2, i3);
    }

    public abstract byte[] recoverKeyData(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i2, int i3) throws PGPException;
}
