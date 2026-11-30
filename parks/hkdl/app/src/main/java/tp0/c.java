package tp0;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends f {
    public c() {
        this(null, null);
    }

    @Override // tp0.f
    String a() {
        return "EC";
    }

    @Override // tp0.f
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    public ECPrivateKey d(BigInteger bigInteger, ECParameterSpec eCParameterSpec) throws vp0.g {
        try {
            return (ECPrivateKey) b().generatePrivate(new ECPrivateKeySpec(bigInteger, eCParameterSpec));
        } catch (InvalidKeySpecException e) {
            throw new vp0.g("Invalid key spec: " + e, e);
        }
    }

    public ECPublicKey e(BigInteger bigInteger, BigInteger bigInteger2, ECParameterSpec eCParameterSpec) throws vp0.g {
        try {
            return (ECPublicKey) b().generatePublic(new ECPublicKeySpec(new ECPoint(bigInteger, bigInteger2), eCParameterSpec));
        } catch (InvalidKeySpecException e) {
            throw new vp0.g("Invalid key spec: " + e, e);
        }
    }

    public c(String str, SecureRandom secureRandom) {
        super(str, secureRandom);
    }
}
