package rp0;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;
import wp0.h;
import yp0.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class e extends d {
    public e(Map<String, Object> map) throws g {
        this(map, null);
    }

    @Override // rp0.b
    public String d() {
        return "RSA";
    }

    @Override // rp0.d
    protected void p(Map<String, Object> map) {
        RSAPrivateKey rSAPrivateKeyX = x();
        if (rSAPrivateKeyX != null) {
            v(map, "d", rSAPrivateKeyX.getPrivateExponent());
            if (rSAPrivateKeyX instanceof RSAPrivateCrtKey) {
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKeyX;
                v(map, "p", rSAPrivateCrtKey.getPrimeP());
                v(map, "q", rSAPrivateCrtKey.getPrimeQ());
                v(map, "dp", rSAPrivateCrtKey.getPrimeExponentP());
                v(map, "dq", rSAPrivateCrtKey.getPrimeExponentQ());
                v(map, "qi", rSAPrivateCrtKey.getCrtCoefficient());
            }
        }
    }

    @Override // rp0.d
    protected void q(Map<String, Object> map) {
        RSAPublicKey rSAPublicKeyY = y();
        v(map, "n", rSAPublicKeyY.getModulus());
        v(map, "e", rSAPublicKeyY.getPublicExponent());
    }

    public RSAPrivateKey x() {
        return (RSAPrivateKey) this.h;
    }

    public RSAPublicKey y() {
        return (RSAPublicKey) this.f;
    }

    public e(Map<String, Object> map, String str) throws g {
        super(map, str);
        BigInteger bigIntegerR = r(map, "n", true);
        BigInteger bigIntegerR2 = r(map, "e", true);
        h hVar = new h(str, null);
        this.f = hVar.g(bigIntegerR, bigIntegerR2);
        o();
        if (map.containsKey("d")) {
            BigInteger bigIntegerR3 = r(map, "d", false);
            if (map.containsKey("p")) {
                this.h = hVar.f(bigIntegerR, bigIntegerR2, bigIntegerR3, r(map, "p", false), r(map, "q", false), r(map, "dp", false), r(map, "dq", false), r(map, "qi", false));
            } else {
                this.h = hVar.e(bigIntegerR, bigIntegerR3);
            }
        }
        j("n", "e", "d", "p", "q", "dp", "dq", "qi");
    }
}
