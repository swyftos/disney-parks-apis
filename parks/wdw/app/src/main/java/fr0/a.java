package fr0;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes10.dex */
public class a extends er0.f implements g {
    private final String f;
    private final int g;
    private final i h;

    /* JADX INFO: renamed from: fr0.a$a, reason: collision with other inner class name */
    public static class C0014a extends a implements g {
        public C0014a() {
            super("A128CBC-HS256", 32, "HmacSHA256", 16);
        }
    }

    public static class b extends a implements g {
        public b() {
            super("A192CBC-HS384", 48, "HmacSHA384", 24);
        }
    }

    public static class c extends a implements g {
        public c() {
            super("A256CBC-HS512", 64, "HmacSHA512", 32);
        }
    }

    public a(String str, int i, String str2, int i2) {
        j(str);
        this.h = new i(i, "AES");
        this.f = str2;
        this.g = i2;
        k("AES/CBC/PKCS5Padding");
        l(mr0.g.SYMMETRIC);
        m("AES");
    }

    private byte[] n(byte[] bArr) {
        return or0.a.g(or0.a.b(bArr));
    }

    @Override // fr0.g
    public byte[] a(k kVar, byte[] bArr, byte[] bArr2, lr0.b bVar, ar0.a aVar) throws or0.g {
        String strB = h.b(bVar, aVar);
        String strC = h.c(bVar, aVar);
        byte[] bArrC = kVar.c();
        byte[] bArrB = kVar.b();
        byte[] bArrA = kVar.a();
        byte[] bArrN = or0.a.n(pr0.a.a(o(), new mr0.e(or0.a.i(bArr2)), strC).doFinal(or0.a.d(bArr, bArrC, bArrB, n(bArr))), 0, p());
        if (!or0.a.m(bArrA, bArrN)) {
            yq0.b bVar2 = new yq0.b();
            throw new or0.d("Authentication tag check failed. Message=" + bVar2.e(bArrA) + " calculated=" + bVar2.e(bArrN));
        }
        mr0.a aVar2 = new mr0.a(or0.a.l(bArr2));
        Cipher cipherA = f.a(i(), strB);
        try {
            cipherA.init(2, aVar2, new IvParameterSpec(bArrC));
            try {
                return cipherA.doFinal(bArrB);
            } catch (BadPaddingException | IllegalBlockSizeException e) {
                throw new or0.g(e.toString(), e);
            }
        } catch (InvalidAlgorithmParameterException e2) {
            throw new or0.g(e2.toString(), e2);
        } catch (InvalidKeyException e3) {
            throw new or0.g("Invalid key for " + i(), e3);
        }
    }

    @Override // fr0.g
    public i c() {
        return this.h;
    }

    @Override // er0.a
    public boolean isAvailable() {
        return e.a(i(), c().b() / 2);
    }

    public String o() {
        return this.f;
    }

    public int p() {
        return this.g;
    }
}
