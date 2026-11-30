package op0;

import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Map;
import vp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a extends d {
    private String n;

    public a(Map<String, Object> map) throws g {
        this(map, null);
    }

    private int w() {
        return (int) Math.ceil(((double) tp0.d.c(x()).getCurve().getField().getFieldSize()) / 8.0d);
    }

    @Override // op0.b
    public String d() {
        return "EC";
    }

    @Override // op0.d
    protected void p(Map<String, Object> map) {
        ECPrivateKey eCPrivateKeyZ = z();
        if (eCPrivateKeyZ != null) {
            v(map, "d", eCPrivateKeyZ.getS(), w());
        }
    }

    @Override // op0.d
    protected void q(Map<String, Object> map) {
        ECPoint w = y().getW();
        int iW = w();
        v(map, "x", w.getAffineX(), iW);
        v(map, "y", w.getAffineY(), iW);
        map.put("crv", x());
    }

    public String x() {
        return this.n;
    }

    public ECPublicKey y() {
        return (ECPublicKey) this.f;
    }

    public ECPrivateKey z() {
        return (ECPrivateKey) this.h;
    }

    public a(Map<String, Object> map, String str) throws g {
        super(map, str);
        String strF = b.f(map, "crv", true);
        this.n = strF;
        ECParameterSpec eCParameterSpecC = tp0.d.c(strF);
        BigInteger bigIntegerR = r(map, "x", true);
        BigInteger bigIntegerR2 = r(map, "y", true);
        tp0.c cVar = new tp0.c(str, null);
        this.f = cVar.e(bigIntegerR, bigIntegerR2, eCParameterSpecC);
        o();
        if (map.containsKey("d")) {
            this.h = cVar.d(r(map, "d", false), eCParameterSpecC);
        }
        j("crv", "x", "y", "d");
    }
}
