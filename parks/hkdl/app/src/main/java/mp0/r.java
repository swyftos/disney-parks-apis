package mp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.security.Key;
import java.security.PrivateKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class r extends t implements p {

    public static class a extends r implements p {
        public a() {
            super("RSA/ECB/PKCS1Padding", "RSA1_5");
        }
    }

    public static class b extends r implements p {
        public b() {
            super("RSA/ECB/OAEPWithSHA-256AndMGF1Padding", "RSA-OAEP-256");
            q(new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
        }

        @Override // mp0.r, lp0.a
        public boolean isAvailable() {
            b bVar;
            try {
                bVar = this;
                try {
                    return bVar.p(op0.b.a.a("{\"kty\":\"RSA\",\"n\":\"sXchDaQebHnPiGvyDOAT4saGEUetSyo9MKLOoWFsueri23bOdgWp4Dy1WlUzewbgBHod5pcM9H95GQRV3JDXboIRROSBigeC5yjU1hGzHHyXss8UDprecbAYxknTcQkhslANGRUZmdTOQ5qTRsLAt6BTYuyvVRdhS8exSZEy_c4gs_7svlJJQ4H9_NxsiIoLwAEk7-Q3UXERGYw_75IDrGA84-lA_-Ct4eTlXHBIY2EaV7t7LjJaynVJCpkv4LKjTTAumiGUIuQhrNhZLuF_RJLqHpM2kgWFLU7-VTdL1VbC2tejvcI2BlMkEpk1BzBZI0KQB0GaDWFLN-aEAw3vRw\",\"e\":\"AQAB\"}").b(), new i(16, "AES"), null, null, new hp0.a()) != null;
                } catch (vp0.g e) {
                    e = e;
                    vp0.g gVar = e;
                    bVar.f.debug(bVar.f() + " is not available due to " + vp0.b.a(gVar));
                    return false;
                }
            } catch (vp0.g e2) {
                e = e2;
                bVar = this;
            }
        }
    }

    public static class c extends r implements p {
        public c() {
            super("RSA/ECB/OAEPWithSHA-1AndMGF1Padding", "RSA-OAEP");
        }
    }

    public r(String str, String str2) {
        super(str, str2);
        m(Constants.RSA_ALGORITHM);
        l(tp0.g.ASYMMETRIC);
    }

    @Override // mp0.p
    public void g(Key key, g gVar) throws vp0.f {
        sp0.d.b((PrivateKey) sp0.d.a(key, RSAPrivateKey.class));
    }

    @Override // lp0.a
    public boolean isAvailable() {
        try {
            return f.a(i(), null) != null;
        } catch (vp0.g unused) {
        }
    }
}
