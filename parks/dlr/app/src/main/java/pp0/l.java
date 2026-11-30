package pp0;

import java.security.Key;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class l extends op0.f implements p {
    public l() {
        j("dir");
        l(wp0.g.SYMMETRIC);
        m("oct");
    }

    private void n(Key key, g gVar) throws yp0.f {
        int length;
        int iB;
        vp0.d.c(key);
        if (key.getEncoded() == null || (iB = gVar.c().b()) == (length = key.getEncoded().length)) {
            return;
        }
        throw new yp0.f("Invalid key for " + h() + " with " + gVar.h() + ", expected a " + yp0.a.a(iB) + " bit key but a " + yp0.a.a(length) + " bit key was provided.");
    }

    @Override // pp0.p
    public void a(Key key, g gVar) throws yp0.f {
        n(key, gVar);
    }

    @Override // pp0.p
    public Key g(Key key, byte[] bArr, i iVar, vp0.b bVar, kp0.a aVar) throws yp0.g {
        if (bArr.length == 0) {
            return key;
        }
        throw new yp0.f("An empty octet sequence is to be used as the JWE Encrypted Key value when utilizing direct encryption but this JWE has " + bArr.length + " octets in the encrypted key part.");
    }

    @Override // op0.a
    public boolean isAvailable() {
        return true;
    }
}
