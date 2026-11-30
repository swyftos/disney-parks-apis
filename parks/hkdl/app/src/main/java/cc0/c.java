package cc0;

import com.google.crypto.tink.internal.m0;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c implements ob0.a {
    public static final com.google.crypto.tink.config.internal.b.EnumC0027b e = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS;
    private static final ThreadLocal<Cipher> f = new a();
    private final byte[] a;
    private final yb0.a b;
    private final SecretKeySpec c;
    private final int d;

    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return k.b.a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private c(byte[] bArr, int i, byte[] bArr2) throws GeneralSecurityException {
        if (!e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i != 12 && i != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.d = i;
        z.a(bArr.length);
        this.c = new SecretKeySpec(bArr, "AES");
        this.b = d(bArr);
        this.a = bArr2;
    }

    public static ob0.a c(pb0.m mVar) throws GeneralSecurityException {
        if (!e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (mVar.a().e() == 16) {
            return new c(mVar.e().d(ob0.f.a()), mVar.a().c(), mVar.b().d());
        }
        throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + mVar.a().e());
    }

    private static yb0.a d(byte[] bArr) throws GeneralSecurityException {
        return new q(bArr);
    }

    private byte[] e(int i, byte[] bArr, int i2, int i3) throws GeneralSecurityException {
        byte[] bArr2 = new byte[i3 + 16];
        bArr2[15] = (byte) i;
        System.arraycopy(bArr, i2, bArr2, 16, i3);
        return this.b.a(bArr2, 16);
    }

    @Override // ob0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.a;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i = this.d;
        if (length > (length2 - i) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i + bArr.length + 16);
        byte[] bArrA = t.a(this.d);
        System.arraycopy(bArrA, 0, bArrCopyOf, this.a.length, this.d);
        byte[] bArrE = e(0, bArrA, 0, bArrA.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrE2 = e(1, bArr2, 0, bArr2.length);
        Cipher cipher = f.get();
        cipher.init(1, this.c, new IvParameterSpec(bArrE));
        cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.a.length + this.d);
        byte[] bArrE3 = e(2, bArrCopyOf, this.a.length + this.d, bArr.length);
        int length3 = this.a.length + bArr.length + this.d;
        for (int i2 = 0; i2 < 16; i2++) {
            bArrCopyOf[length3 + i2] = (byte) ((bArrE2[i2] ^ bArrE[i2]) ^ bArrE3[i2]);
        }
        return bArrCopyOf;
    }

    @Override // ob0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.a;
        int length2 = ((length - bArr3.length) - this.d) - 16;
        if (length2 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!m0.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrE = e(0, bArr, this.a.length, this.d);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrE2 = e(1, bArr2, 0, bArr2.length);
        byte[] bArrE3 = e(2, bArr, this.a.length + this.d, length2);
        int length3 = bArr.length - 16;
        byte b = 0;
        for (int i = 0; i < 16; i++) {
            b = (byte) (b | (((bArr[length3 + i] ^ bArrE2[i]) ^ bArrE[i]) ^ bArrE3[i]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = f.get();
        cipher.init(1, this.c, new IvParameterSpec(bArrE));
        return cipher.doFinal(bArr, this.a.length + this.d, length2);
    }
}
