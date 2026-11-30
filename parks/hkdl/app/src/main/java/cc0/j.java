package cc0;

import com.google.crypto.tink.internal.m0;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class j implements ob0.a {
    private final o a;
    private final ob0.s b;
    private final int c;
    private final byte[] d;

    private j(o oVar, ob0.s sVar, int i, byte[] bArr) {
        this.a = oVar;
        this.b = sVar;
        this.c = i;
        this.d = bArr;
    }

    public static ob0.a c(pb0.g gVar) throws GeneralSecurityException {
        return new j(new b(gVar.d().d(ob0.f.a()), gVar.a().f()), new s(new r("HMAC" + gVar.a().d(), new SecretKeySpec(gVar.e().d(ob0.f.a()), "HMAC")), gVar.a().g()), gVar.a().g(), gVar.b().d());
    }

    @Override // ob0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrEncrypt = this.a.encrypt(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return h.a(this.d, bArrEncrypt, this.b.b(h.a(bArr2, bArrEncrypt, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // ob0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.c;
        byte[] bArr3 = this.d;
        if (length < i + bArr3.length) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!m0.e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, this.d.length, bArr.length - this.c);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.b.a(bArrCopyOfRange2, h.a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.a.decrypt(bArrCopyOfRange);
    }
}
