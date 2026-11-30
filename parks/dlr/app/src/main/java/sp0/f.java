package sp0;

import java.security.Key;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class f extends op0.f implements e {
    public f() {
        j("none");
        l(wp0.g.NONE);
    }

    private void n(Key key) throws yp0.f {
        if (key != null) {
            throw new yp0.f("JWS Plaintext (alg=none) must not use a key.");
        }
    }

    @Override // sp0.e
    public void b(Key key) throws yp0.f {
        n(key);
    }

    @Override // sp0.e
    public boolean d(byte[] bArr, Key key, byte[] bArr2, kp0.a aVar) throws yp0.g {
        n(key);
        return bArr.length == 0;
    }

    @Override // op0.a
    public boolean isAvailable() {
        return true;
    }
}
