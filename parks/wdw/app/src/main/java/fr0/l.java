package fr0;

import java.security.Key;

/* JADX INFO: loaded from: classes10.dex */
public class l extends er0.f implements p {
    public l() {
        j("dir");
        l(mr0.g.SYMMETRIC);
        m("oct");
    }

    private void n(Key key, g gVar) throws or0.f {
        int length;
        int iB;
        lr0.d.c(key);
        if (key.getEncoded() == null || (iB = gVar.c().b()) == (length = key.getEncoded().length)) {
            return;
        }
        throw new or0.f("Invalid key for " + f() + " with " + gVar.f() + ", expected a " + or0.a.a(iB) + " bit key but a " + or0.a.a(length) + " bit key was provided.");
    }

    @Override // fr0.p
    public Key e(Key key, byte[] bArr, i iVar, lr0.b bVar, ar0.a aVar) throws or0.g {
        if (bArr.length == 0) {
            return key;
        }
        throw new or0.f("An empty octet sequence is to be used as the JWE Encrypted Key value when utilizing direct encryption but this JWE has " + bArr.length + " octets in the encrypted key part.");
    }

    @Override // fr0.p
    public void g(Key key, g gVar) throws or0.f {
        n(key, gVar);
    }

    @Override // er0.a
    public boolean isAvailable() {
        return true;
    }
}
