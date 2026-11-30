package wp0;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class h extends f {
    public h(String str, SecureRandom secureRandom) {
        super(str, secureRandom);
    }

    @Override // wp0.f
    String a() {
        return "RSA";
    }

    public RSAPrivateKey d(RSAPrivateKeySpec rSAPrivateKeySpec) throws yp0.g {
        try {
            return (RSAPrivateKey) b().generatePrivate(rSAPrivateKeySpec);
        } catch (InvalidKeySpecException e) {
            throw new yp0.g("Invalid key spec: " + e, e);
        }
    }

    public RSAPrivateKey e(BigInteger bigInteger, BigInteger bigInteger2) throws yp0.g {
        return d(new RSAPrivateKeySpec(bigInteger, bigInteger2));
    }

    public RSAPrivateKey f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) throws yp0.g {
        return d(new RSAPrivateCrtKeySpec(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, bigInteger6, bigInteger7, bigInteger8));
    }

    public RSAPublicKey g(BigInteger bigInteger, BigInteger bigInteger2) throws yp0.g {
        try {
            return (RSAPublicKey) b().generatePublic(new RSAPublicKeySpec(bigInteger, bigInteger2));
        } catch (InvalidKeySpecException e) {
            throw new yp0.g("Invalid key spec: " + e, e);
        }
    }
}
