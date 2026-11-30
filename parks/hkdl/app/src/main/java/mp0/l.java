package mp0;

import java.security.Key;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class l extends lp0.f implements p {
    public l() {
        j("dir");
        l(tp0.g.SYMMETRIC);
        m("oct");
    }

    private void n(Key key, g gVar) throws vp0.f {
        int length;
        int iB;
        sp0.d.c(key);
        if (key.getEncoded() == null || (iB = gVar.b().b()) == (length = key.getEncoded().length)) {
            return;
        }
        throw new vp0.f("Invalid key for " + f() + " with " + gVar.f() + ", expected a " + vp0.a.a(iB) + " bit key but a " + vp0.a.a(length) + " bit key was provided.");
    }

    @Override // mp0.p
    public Key c(Key key, byte[] bArr, i iVar, sp0.b bVar, hp0.a aVar) throws vp0.g {
        if (bArr.length == 0) {
            return key;
        }
        throw new vp0.f("An empty octet sequence is to be used as the JWE Encrypted Key value when utilizing direct encryption but this JWE has " + bArr.length + " octets in the encrypted key part.");
    }

    @Override // mp0.p
    public void g(Key key, g gVar) throws vp0.f {
        n(key, gVar);
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return true;
    }
}
