package cc0;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class s implements ob0.s {
    private static final byte[] e = {0};
    private final yb0.a a;
    private final int b;
    private final byte[] c;
    private final byte[] d;

    public s(yb0.a aVar, int i) throws GeneralSecurityException {
        this.a = aVar;
        this.b = i;
        this.c = new byte[0];
        this.d = new byte[0];
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.a(new byte[0], i);
    }

    public static ob0.s c(wb0.a aVar) throws GeneralSecurityException {
        return new s(aVar);
    }

    public static ob0.s d(wb0.i iVar) throws GeneralSecurityException {
        return new s(iVar);
    }

    @Override // ob0.s
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!h.b(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // ob0.s
    public byte[] b(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = this.d;
        return bArr2.length > 0 ? h.a(this.c, this.a.a(h.a(bArr, bArr2), this.b)) : h.a(this.c, this.a.a(bArr, this.b));
    }

    private s(wb0.a aVar) throws GeneralSecurityException {
        this.a = new q(aVar.d().d(ob0.f.a()));
        this.b = aVar.a().c();
        this.c = aVar.b().d();
        if (aVar.a().f().equals(wb0.f.c.d)) {
            byte[] bArr = e;
            this.d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.d = new byte[0];
        }
    }

    private s(wb0.i iVar) throws GeneralSecurityException {
        this.a = new r("HMAC" + iVar.a().d(), new SecretKeySpec(iVar.e().d(ob0.f.a()), "HMAC"));
        this.b = iVar.a().c();
        this.c = iVar.b().d();
        if (iVar.a().g().equals(wb0.n.d.d)) {
            byte[] bArr = e;
            this.d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.d = new byte[0];
        }
    }
}
