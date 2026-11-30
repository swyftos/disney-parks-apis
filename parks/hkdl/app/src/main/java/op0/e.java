package op0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;
import tp0.h;
import vp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e extends d {
    public e(Map<String, Object> map) throws g {
        this(map, null);
    }

    @Override // op0.b
    public String d() {
        return Constants.RSA_ALGORITHM;
    }

    @Override // op0.d
    protected void p(Map<String, Object> map) {
        RSAPrivateKey rSAPrivateKeyW = w();
        if (rSAPrivateKeyW != null) {
            u(map, "d", rSAPrivateKeyW.getPrivateExponent());
            if (rSAPrivateKeyW instanceof RSAPrivateCrtKey) {
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKeyW;
                u(map, "p", rSAPrivateCrtKey.getPrimeP());
                u(map, "q", rSAPrivateCrtKey.getPrimeQ());
                u(map, "dp", rSAPrivateCrtKey.getPrimeExponentP());
                u(map, "dq", rSAPrivateCrtKey.getPrimeExponentQ());
                u(map, "qi", rSAPrivateCrtKey.getCrtCoefficient());
            }
        }
    }

    @Override // op0.d
    protected void q(Map<String, Object> map) {
        RSAPublicKey rSAPublicKeyX = x();
        u(map, "n", rSAPublicKeyX.getModulus());
        u(map, "e", rSAPublicKeyX.getPublicExponent());
    }

    public RSAPrivateKey w() {
        return (RSAPrivateKey) this.h;
    }

    public RSAPublicKey x() {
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
