package qb0;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import pb0.l1;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class m0 implements ob0.a {
    private final byte[] a;
    private final int b;
    private final yb0.a c;

    private m0(byte[] bArr, dc0.a aVar, int i) throws GeneralSecurityException {
        this.c = new cc0.q(bArr);
        this.a = aVar.d();
        this.b = i;
    }

    public static ob0.a c(l1 l1Var) throws GeneralSecurityException {
        if (l1Var.a().c() < 8 || l1Var.a().c() > 12) {
            throw new GeneralSecurityException("invalid salt size");
        }
        return new m0(l1Var.e().d(ob0.f.a()), l1Var.b(), l1Var.a().c());
    }

    private byte[] d(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (bArr.length > 12 || bArr.length < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        System.arraycopy(bArr, 0, bArr3, 4, bArr.length);
        byte[] bArr4 = new byte[32];
        System.arraycopy(this.c.a(bArr2, 16), 0, bArr4, 0, 16);
        System.arraycopy(this.c.a(bArr3, 16), 0, bArr4, 16, 16);
        return bArr4;
    }

    @Override // ob0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrA = cc0.t.a(this.b + 12);
        byte[] bArrCopyOf = Arrays.copyOf(bArrA, this.b);
        int i = this.b;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, i, i + 12);
        byte[] bArrB = new d0(d(bArrCopyOf)).b(bArrCopyOfRange, bArr, this.a.length + this.b + bArrCopyOfRange.length, bArr2);
        byte[] bArr3 = this.a;
        System.arraycopy(bArr3, 0, bArrB, 0, bArr3.length);
        System.arraycopy(bArrA, 0, bArrB, this.a.length, bArrA.length);
        return bArrB;
    }

    @Override // ob0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.a;
        if (length < bArr3.length + this.b + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.m0.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int length2 = this.a.length + this.b;
        d0 d0Var = new d0(d(Arrays.copyOfRange(bArr, this.a.length, length2)));
        int i = length2 + 12;
        return d0Var.a(Arrays.copyOfRange(bArr, length2, i), bArr, i, bArr2);
    }
}
