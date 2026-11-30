package qb0;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class q implements ob0.a {
    private static final byte[] d = cc0.m.a("7a806c");
    private static final byte[] e = cc0.m.a("46bb91c3c5");
    private static final byte[] f = cc0.m.a("36864200e0eaf5284d884a0e77d31646");
    private static final byte[] g = cc0.m.a("bae8e37fc83441b16034566b");
    private static final byte[] h = cc0.m.a("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    private final a<Cipher> a;
    private final SecretKey b;
    private final byte[] c;

    public interface a<T> {
        T get() throws GeneralSecurityException;
    }

    private q(byte[] bArr, byte[] bArr2, a<Cipher> aVar) throws GeneralSecurityException {
        this.c = bArr2;
        cc0.z.a(bArr.length);
        this.b = new SecretKeySpec(bArr, "AES");
        this.a = aVar;
    }

    public static ob0.a c(pb0.w wVar, a<Cipher> aVar) throws GeneralSecurityException {
        if (f(aVar.get())) {
            return new q(wVar.e().d(ob0.f.a()), wVar.b().d(), aVar);
        }
        throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
    }

    private static AlgorithmParameterSpec d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    private static AlgorithmParameterSpec e(byte[] bArr, int i, int i2) {
        return new GCMParameterSpec(128, bArr, i, i2);
    }

    public static boolean f(Cipher cipher) {
        try {
            cipher.init(2, new SecretKeySpec(f, "AES"), d(g));
            cipher.updateAAD(e);
            byte[] bArr = h;
            return cc0.h.b(cipher.doFinal(bArr, 0, bArr.length), d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // ob0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipher = this.a.get();
        int length = bArr.length;
        byte[] bArr3 = this.c;
        if (length > 2147483619 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + bArr.length + 16);
        byte[] bArrA = cc0.t.a(12);
        System.arraycopy(bArrA, 0, bArrCopyOf, this.c.length, 12);
        cipher.init(1, this.b, d(bArrA));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int iDoFinal = cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.c.length + 12);
        if (iDoFinal == bArr.length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(String.format("encryption failed; AES-GCM-SIV tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }

    @Override // ob0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.c;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.m0.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = this.a.get();
        cipher.init(2, this.b, e(bArr, this.c.length, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        byte[] bArr4 = this.c;
        return cipher.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
    }
}
