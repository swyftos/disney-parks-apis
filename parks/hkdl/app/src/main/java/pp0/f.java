package pp0;

import java.security.Key;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class f extends lp0.f implements e {
    public f() {
        j("none");
        l(tp0.g.NONE);
    }

    private void n(Key key) throws vp0.f {
        if (key != null) {
            throw new vp0.f("JWS Plaintext (alg=none) must not use a key.");
        }
    }

    @Override // pp0.e
    public void a(Key key) throws vp0.f {
        n(key);
    }

    @Override // pp0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, hp0.a aVar) throws vp0.g {
        n(key);
        return bArr.length == 0;
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return true;
    }
}
