package jc0;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes35.dex */
public class s implements vb0.s {
    private static final byte[] e = {0};
    private final fc0.a a;
    private final int b;
    private final byte[] c;
    private final byte[] d;

    public s(fc0.a aVar, int i) throws GeneralSecurityException {
        this.a = aVar;
        this.b = i;
        this.c = new byte[0];
        this.d = new byte[0];
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.a(new byte[0], i);
    }

    public static vb0.s c(dc0.a aVar) throws GeneralSecurityException {
        return new s(aVar);
    }

    public static vb0.s d(dc0.i iVar) throws GeneralSecurityException {
        return new s(iVar);
    }

    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!h.b(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    public byte[] b(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = this.d;
        return bArr2.length > 0 ? h.a(this.c, this.a.a(h.a(bArr, bArr2), this.b)) : h.a(this.c, this.a.a(bArr, this.b));
    }

    private s(dc0.a aVar) throws GeneralSecurityException {
        this.a = new q(aVar.d().d(vb0.f.a()));
        this.b = aVar.f().c();
        this.c = aVar.b().d();
        if (aVar.f().f().equals(dc0.f.c.d)) {
            byte[] bArr = e;
            this.d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.d = new byte[0];
        }
    }

    private s(dc0.i iVar) throws GeneralSecurityException {
        this.a = new r("HMAC" + iVar.f().d(), new SecretKeySpec(iVar.e().d(vb0.f.a()), "HMAC"));
        this.b = iVar.f().c();
        this.c = iVar.b().d();
        if (iVar.f().g().equals(dc0.n.d.d)) {
            byte[] bArr = e;
            this.d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.d = new byte[0];
        }
    }
}
