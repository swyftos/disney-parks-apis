package cc0;

import com.google.crypto.tink.internal.m0;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class f implements ob0.e {
    public static final com.google.crypto.tink.config.internal.b.EnumC0027b d = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS;
    private static final Collection<Integer> e = Arrays.asList(64);
    private static final byte[] f = new byte[16];
    private static final byte[] g = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
    private static final ThreadLocal<Cipher> h = new a();
    private final q a;
    private final byte[] b;
    private final byte[] c;

    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return k.b.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private f(byte[] bArr, dc0.a aVar) throws GeneralSecurityException {
        if (!d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (e.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.a = new q(bArrCopyOfRange);
            this.c = aVar.d();
            return;
        }
        throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
    }

    public static ob0.e c(tb0.a aVar) throws GeneralSecurityException {
        return new f(aVar.e().d(ob0.f.a()), aVar.b());
    }

    private byte[] d(byte[]... bArr) throws GeneralSecurityException {
        if (bArr.length == 0) {
            return this.a.a(g, 16);
        }
        byte[] bArrA = this.a.a(f, 16);
        for (int i = 0; i < bArr.length - 1; i++) {
            byte[] bArr2 = bArr[i];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrA = h.e(xb0.f.b(bArrA), this.a.a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.a.a(bArr3.length >= 16 ? h.f(bArr3, bArrA) : h.e(xb0.f.a(bArr3), xb0.f.b(bArrA)), 16);
    }

    @Override // ob0.e
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.c;
        if (length < bArr3.length + 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        if (!m0.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = h.get();
        byte[] bArr4 = this.c;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr4.length, bArr4.length + 16);
        byte[] bArr5 = (byte[]) bArrCopyOfRange.clone();
        bArr5[8] = (byte) (bArr5[8] & 127);
        bArr5[12] = (byte) (bArr5[12] & 127);
        cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(bArr5));
        int length2 = this.c.length + 16;
        int length3 = bArr.length - length2;
        byte[] bArrDoFinal = cipher.doFinal(bArr, length2, length3);
        if (length3 == 0 && bArrDoFinal == null && y.a()) {
            bArrDoFinal = new byte[0];
        }
        if (h.b(bArrCopyOfRange, d(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    @Override // ob0.e
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631 - this.c.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = h.get();
        byte[] bArrD = d(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrD.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipher.init(1, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArr4 = this.c;
        byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + bArrD.length + bArr.length);
        System.arraycopy(bArrD, 0, bArrCopyOf, this.c.length, bArrD.length);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.c.length + bArrD.length) == bArr.length) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }
}
