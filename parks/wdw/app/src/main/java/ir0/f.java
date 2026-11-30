package ir0;

import java.security.Key;

/* JADX INFO: loaded from: classes10.dex */
public class f extends er0.f implements e {
    public f() {
        j("none");
        l(mr0.g.NONE);
    }

    private void n(Key key) throws or0.f {
        if (key != null) {
            throw new or0.f("JWS Plaintext (alg=none) must not use a key.");
        }
    }

    @Override // ir0.e
    public void b(Key key) throws or0.f {
        n(key);
    }

    @Override // ir0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, ar0.a aVar) throws or0.g {
        n(key);
        return bArr.length == 0;
    }

    @Override // er0.a
    public boolean isAvailable() {
        return true;
    }
}
