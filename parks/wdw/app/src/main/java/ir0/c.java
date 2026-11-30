package ir0;

import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: loaded from: classes10.dex */
public class c extends er0.f implements e {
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

    /* JADX INFO: renamed from: ir0.c$c, reason: collision with other inner class name */
    public static class C0020c extends c {
        public C0020c() {
            super("HS512", "HmacSHA512", 512);
        }
    }

    public c(String str, String str2, int i) {
        j(str);
        k(str2);
        l(mr0.g.SYMMETRIC);
        m("oct");
        this.f = i;
    }

    private Mac n(Key key, ar0.a aVar) throws or0.g {
        return pr0.a.a(i(), key, aVar.b().d());
    }

    @Override // ir0.e
    public void b(Key key) throws or0.f {
        o(key);
    }

    @Override // ir0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, ar0.a aVar) throws or0.g {
        if (key instanceof SecretKey) {
            return or0.a.m(bArr, n(key, aVar).doFinal(bArr2));
        }
        throw new or0.f(key.getClass() + " cannot be used for HMAC verification.");
    }

    @Override // er0.a
    public boolean isAvailable() {
        return er0.b.a("Mac", i());
    }

    void o(Key key) throws or0.f {
        int iB;
        if (key == null) {
            throw new or0.f("key is null");
        }
        if (key.getEncoded() == null || (iB = or0.a.b(key.getEncoded())) >= this.f) {
            return;
        }
        throw new or0.f("A key of the same size as the hash output (i.e. " + this.f + " bits for " + f() + ") or larger MUST be used with the HMAC SHA algorithms but this key is only " + iB + " bits");
    }
}
