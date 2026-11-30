package sp0;

import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class c extends op0.f implements e {
    private int f;

    public static class a extends c {
        public a() {
            super("HS256", "HmacSHA256", 256);
        }
    }

    public static class b extends c {
        public b() {
            super("HS384", "HmacSHA384", KyberEngine.KyberPolyBytes);
        }
    }

    /* JADX INFO: renamed from: sp0.c$c, reason: collision with other inner class name */
    public static class C0084c extends c {
        public C0084c() {
            super("HS512", "HmacSHA512", 512);
        }
    }

    public c(String str, String str2, int i) {
        j(str);
        k(str2);
        l(wp0.g.SYMMETRIC);
        m("oct");
        this.f = i;
    }

    private Mac n(Key key, kp0.a aVar) throws yp0.g {
        return zp0.a.a(i(), key, aVar.b().d());
    }

    @Override // sp0.e
    public void b(Key key) throws yp0.f {
        o(key);
    }

    @Override // sp0.e
    public boolean d(byte[] bArr, Key key, byte[] bArr2, kp0.a aVar) throws yp0.g {
        if (key instanceof SecretKey) {
            return yp0.a.m(bArr, n(key, aVar).doFinal(bArr2));
        }
        throw new yp0.f(key.getClass() + " cannot be used for HMAC verification.");
    }

    @Override // op0.a
    public boolean isAvailable() {
        return op0.b.a("Mac", i());
    }

    void o(Key key) throws yp0.f {
        int iB;
        if (key == null) {
            throw new yp0.f("key is null");
        }
        if (key.getEncoded() == null || (iB = yp0.a.b(key.getEncoded())) >= this.f) {
            return;
        }
        throw new yp0.f("A key of the same size as the hash output (i.e. " + this.f + " bits for " + h() + ") or larger MUST be used with the HMAC SHA algorithms but this key is only " + iB + " bits");
    }
}
