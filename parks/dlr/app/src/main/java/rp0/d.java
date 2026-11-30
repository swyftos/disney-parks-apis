package rp0;

import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wp0.i;
import yp0.g;
import yp0.h;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public abstract class d extends b {
    protected boolean g;
    protected PrivateKey h;
    protected String i;
    private List<X509Certificate> j;
    private String k;
    private String l;
    private String m;

    public static class a {
        public static d a(Map<String, Object> map, String str) throws g {
            String strG = b.g(map, "kty");
            strG.getClass();
            if (strG.equals("EC")) {
                return new rp0.a(map, str);
            }
            if (strG.equals("RSA")) {
                return new e(map, str);
            }
            throw new g("Unknown key type (for public keys): '" + strG + "'");
        }
    }

    protected d(Map<String, Object> map, String str) throws g {
        super(map);
        this.i = str;
        if (map.containsKey("x5c")) {
            List<String> listC = h.c(map, "x5c");
            this.j = new ArrayList(listC.size());
            i iVarB = i.b(str);
            Iterator<String> it = listC.iterator();
            while (it.hasNext()) {
                this.j.add(iVarB.a(it.next()));
            }
        }
        this.k = b.e(map, "x5t");
        this.l = b.e(map, "x5t#S256");
        this.m = b.e(map, "x5u");
        j("x5c", "x5t#S256", "x5t", "x5u");
    }

    @Override // rp0.b
    protected void a(Map<String, Object> map, b.EnumC0079b enumC0079b) {
        q(map);
        if (this.j != null) {
            i iVar = new i();
            ArrayList arrayList = new ArrayList(this.j.size());
            Iterator<X509Certificate> it = this.j.iterator();
            while (it.hasNext()) {
                arrayList.add(iVar.c(it.next()));
            }
            map.put("x5c", arrayList);
        }
        i("x5t", this.k, map);
        i("x5t#S256", this.l, map);
        i("x5u", this.m, map);
        if (this.g || enumC0079b == b.EnumC0079b.INCLUDE_PRIVATE) {
            p(map);
        }
    }

    void o() {
        X509Certificate x509CertificateS = s();
        if (x509CertificateS == null || x509CertificateS.getPublicKey().equals(t())) {
            return;
        }
        throw new IllegalArgumentException("The key in the first certificate MUST match the bare public key represented by other members of the JWK. Public key = " + t() + " cert = " + x509CertificateS);
    }

    protected abstract void p(Map<String, Object> map);

    protected abstract void q(Map<String, Object> map);

    BigInteger r(Map<String, Object> map, String str, boolean z) throws g {
        return wp0.b.a(b.f(map, str, z));
    }

    public X509Certificate s() {
        List<X509Certificate> list = this.j;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.j.get(0);
    }

    public PublicKey t() {
        return (PublicKey) this.f;
    }

    void v(Map<String, Object> map, String str, BigInteger bigInteger) {
        map.put(str, wp0.b.c(bigInteger));
    }

    void w(Map<String, Object> map, String str, BigInteger bigInteger, int i) {
        map.put(str, wp0.b.d(bigInteger, i));
    }
}
