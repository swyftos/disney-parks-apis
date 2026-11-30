package cc0;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class q implements yb0.a {
    public static final com.google.crypto.tink.config.internal.b.EnumC0027b d = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS;
    private static final ThreadLocal<Cipher> e = new a();
    private final SecretKey a;
    private byte[] b;
    private byte[] c;

    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return k.b.a("AES/ECB/NoPadding");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public q(byte[] bArr) throws GeneralSecurityException {
        z.a(bArr.length);
        this.a = new SecretKeySpec(bArr, "AES");
        c();
    }

    static int b(int i) {
        if (i == 0) {
            return 1;
        }
        return ((i - 1) / 16) + 1;
    }

    private void c() throws GeneralSecurityException {
        Cipher cipherD = d();
        cipherD.init(1, this.a);
        byte[] bArrB = xb0.f.b(cipherD.doFinal(new byte[16]));
        this.b = bArrB;
        this.c = xb0.f.b(bArrB);
    }

    private static Cipher d() throws GeneralSecurityException {
        if (d.isCompatible()) {
            return e.get();
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    private static void e(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        for (int i2 = 0; i2 < 16; i2++) {
            bArr3[i2] = (byte) (bArr[i2] ^ bArr2[i2 + i]);
        }
    }

    @Override // yb0.a
    public byte[] a(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherD = d();
        cipherD.init(1, this.a);
        int iB = b(bArr.length);
        byte[] bArrD = iB * 16 == bArr.length ? h.d(bArr, (iB - 1) * 16, this.b, 0, 16) : h.e(xb0.f.a(Arrays.copyOfRange(bArr, (iB - 1) * 16, bArr.length)), this.c);
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i2 = 0; i2 < iB - 1; i2++) {
            e(bArr2, bArr, i2 * 16, bArr3);
            if (cipherD.doFinal(bArr3, 0, 16, bArr2) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        e(bArr2, bArrD, 0, bArr3);
        if (cipherD.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return 16 == i ? bArr2 : Arrays.copyOf(bArr2, i);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }
}
