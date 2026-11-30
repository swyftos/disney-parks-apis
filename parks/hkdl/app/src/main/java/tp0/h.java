package tp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class h extends f {
    public h(String str, SecureRandom secureRandom) {
        super(str, secureRandom);
    }

    @Override // tp0.f
    String a() {
        return Constants.RSA_ALGORITHM;
    }

    public RSAPrivateKey d(RSAPrivateKeySpec rSAPrivateKeySpec) throws vp0.g {
        try {
            return (RSAPrivateKey) b().generatePrivate(rSAPrivateKeySpec);
        } catch (InvalidKeySpecException e) {
            throw new vp0.g("Invalid key spec: " + e, e);
        }
    }

    public RSAPrivateKey e(BigInteger bigInteger, BigInteger bigInteger2) throws vp0.g {
        return d(new RSAPrivateKeySpec(bigInteger, bigInteger2));
    }

    public RSAPrivateKey f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) throws vp0.g {
        return d(new RSAPrivateCrtKeySpec(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, bigInteger6, bigInteger7, bigInteger8));
    }

    public RSAPublicKey g(BigInteger bigInteger, BigInteger bigInteger2) throws vp0.g {
        try {
            return (RSAPublicKey) b().generatePublic(new RSAPublicKeySpec(bigInteger, bigInteger2));
        } catch (InvalidKeySpecException e) {
            throw new vp0.g("Invalid key spec: " + e, e);
        }
    }
}
