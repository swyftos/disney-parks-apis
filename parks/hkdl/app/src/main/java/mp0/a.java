package mp0;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a extends lp0.f implements g {
    private final String f;
    private final int g;
    private final i h;

    /* JADX INFO: renamed from: mp0.a$a, reason: collision with other inner class name */
    public static class C0070a extends a implements g {
        public C0070a() {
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
        l(tp0.g.SYMMETRIC);
        m("AES");
    }

    private byte[] n(byte[] bArr) {
        return vp0.a.g(vp0.a.b(bArr));
    }

    @Override // mp0.g
    public i b() {
        return this.h;
    }

    @Override // mp0.g
    public byte[] e(k kVar, byte[] bArr, byte[] bArr2, sp0.b bVar, hp0.a aVar) throws vp0.g {
        String strB = h.b(bVar, aVar);
        String strC = h.c(bVar, aVar);
        byte[] bArrC = kVar.c();
        byte[] bArrB = kVar.b();
        byte[] bArrA = kVar.a();
        byte[] bArrN = vp0.a.n(wp0.a.a(o(), new tp0.e(vp0.a.i(bArr2)), strC).doFinal(vp0.a.d(bArr, bArrC, bArrB, n(bArr))), 0, p());
        if (!vp0.a.m(bArrA, bArrN)) {
            fp0.b bVar2 = new fp0.b();
            throw new vp0.d("Authentication tag check failed. Message=" + bVar2.e(bArrA) + " calculated=" + bVar2.e(bArrN));
        }
        tp0.a aVar2 = new tp0.a(vp0.a.l(bArr2));
        Cipher cipherA = f.a(i(), strB);
        try {
            cipherA.init(2, aVar2, new IvParameterSpec(bArrC));
            try {
                return cipherA.doFinal(bArrB);
            } catch (BadPaddingException | IllegalBlockSizeException e) {
                throw new vp0.g(e.toString(), e);
            }
        } catch (InvalidAlgorithmParameterException e2) {
            throw new vp0.g(e2.toString(), e2);
        } catch (InvalidKeyException e3) {
            throw new vp0.g("Invalid key for " + i(), e3);
        }
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return e.a(i(), b().b() / 2);
    }

    public String o() {
        return this.f;
    }

    public int p() {
        return this.g;
    }
}
