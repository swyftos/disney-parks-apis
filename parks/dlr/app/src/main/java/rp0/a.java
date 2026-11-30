package rp0;

import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Map;
import yp0.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class a extends d {
    private String n;

    public a(Map<String, Object> map) throws g {
        this(map, null);
    }

    private int x() {
        return (int) Math.ceil(((double) wp0.d.c(y()).getCurve().getField().getFieldSize()) / 8.0d);
    }

    public ECPrivateKey A() {
        return (ECPrivateKey) this.h;
    }

    @Override // rp0.b
    public String d() {
        return "EC";
    }

    @Override // rp0.d
    protected void p(Map<String, Object> map) {
        ECPrivateKey eCPrivateKeyA = A();
        if (eCPrivateKeyA != null) {
            w(map, "d", eCPrivateKeyA.getS(), x());
        }
    }

    @Override // rp0.d
    protected void q(Map<String, Object> map) {
        ECPoint w = z().getW();
        int iX = x();
        w(map, "x", w.getAffineX(), iX);
        w(map, "y", w.getAffineY(), iX);
        map.put("crv", y());
    }

    public String y() {
        return this.n;
    }

    public ECPublicKey z() {
        return (ECPublicKey) this.f;
    }

    public a(Map<String, Object> map, String str) throws g {
        super(map, str);
        String strF = b.f(map, "crv", true);
        this.n = strF;
        ECParameterSpec eCParameterSpecC = wp0.d.c(strF);
        BigInteger bigIntegerR = r(map, "x", true);
        BigInteger bigIntegerR2 = r(map, "y", true);
        wp0.c cVar = new wp0.c(str, null);
        this.f = cVar.e(bigIntegerR, bigIntegerR2, eCParameterSpecC);
        o();
        if (map.containsKey("d")) {
            this.h = cVar.d(r(map, "d", false), eCParameterSpecC);
        }
        j("crv", "x", "y", "d");
    }
}
