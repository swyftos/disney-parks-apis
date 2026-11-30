package pp0;

import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends lp0.f implements e {
    private int f;

    public static class a extends c {
        public a() {
            super("HS256", "HmacSHA256", 256);
        }
    }

    public static class b extends c {
        public b() {
            super("HS384", "HmacSHA384", 384);
        }
    }

    /* JADX INFO: renamed from: pp0.c$c, reason: collision with other inner class name */
    public static class C0094c extends c {
        public C0094c() {
            super("HS512", "HmacSHA512", ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public c(String str, String str2, int i) {
        j(str);
        k(str2);
        l(tp0.g.SYMMETRIC);
        m("oct");
        this.f = i;
    }

    private Mac n(Key key, hp0.a aVar) throws vp0.g {
        return wp0.a.a(i(), key, aVar.b().d());
    }

    @Override // pp0.e
    public void a(Key key) throws vp0.f {
        o(key);
    }

    @Override // pp0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, hp0.a aVar) throws vp0.g {
        if (key instanceof SecretKey) {
            return vp0.a.m(bArr, n(key, aVar).doFinal(bArr2));
        }
        throw new vp0.f(key.getClass() + " cannot be used for HMAC verification.");
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return lp0.b.a("Mac", i());
    }

    void o(Key key) throws vp0.f {
        int iB;
        if (key == null) {
            throw new vp0.f("key is null");
        }
        if (key.getEncoded() == null || (iB = vp0.a.b(key.getEncoded())) >= this.f) {
            return;
        }
        throw new vp0.f("A key of the same size as the hash output (i.e. " + this.f + " bits for " + f() + ") or larger MUST be used with the HMAC SHA algorithms but this key is only " + iB + " bits");
    }
}
