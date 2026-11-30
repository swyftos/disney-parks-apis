package jc0;

import com.google.crypto.tink.internal.m0;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes35.dex */
public final class e implements vb0.a {
    public static final com.google.crypto.tink.config.internal.b.b c = com.google.crypto.tink.config.internal.b.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final SecretKey a;
    private final byte[] b;

    private e(byte[] bArr, kc0.a aVar) throws GeneralSecurityException {
        if (!c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.a = xb0.k.c(bArr);
        this.b = aVar.d();
    }

    public static vb0.a c(wb0.r rVar) throws GeneralSecurityException {
        if (rVar.f().c() != 12) {
            throw new GeneralSecurityException("Expected IV Size 12, got " + rVar.f().c());
        }
        if (rVar.f().e() == 16) {
            return new e(rVar.e().d(vb0.f.a()), rVar.b());
        }
        throw new GeneralSecurityException("Expected tag Size 16, got " + rVar.f().e());
    }

    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrA = t.a(12);
        AlgorithmParameterSpec algorithmParameterSpecA = xb0.k.a(bArrA);
        Cipher cipherD = xb0.k.d();
        cipherD.init(1, this.a, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipherD.updateAAD(bArr2);
        }
        int outputSize = cipherD.getOutputSize(bArr.length);
        byte[] bArr3 = this.b;
        if (outputSize > 2147483635 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + outputSize);
        System.arraycopy(bArrA, 0, bArrCopyOf, this.b.length, 12);
        if (cipherD.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.b.length + 12) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.b;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!m0.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec algorithmParameterSpecB = xb0.k.b(bArr, this.b.length, 12);
        Cipher cipherD = xb0.k.d();
        cipherD.init(2, this.a, algorithmParameterSpecB);
        if (bArr2 != null && bArr2.length != 0) {
            cipherD.updateAAD(bArr2);
        }
        byte[] bArr4 = this.b;
        return cipherD.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
    }
}
