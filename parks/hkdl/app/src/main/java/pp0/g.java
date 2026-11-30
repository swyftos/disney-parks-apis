package pp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.security.PublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class g extends pp0.a implements pp0.e {

    public static class a extends g {
        public a() {
            super("PS256", "SHA256withRSAandMGF1");
            MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
            r(new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 32, 1));
        }
    }

    public static class b extends g {
        public b() {
            super("PS384", "SHA384withRSAandMGF1");
            MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
            r(new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 48, 1));
        }
    }

    public static class c extends g {
        public c() {
            super("PS512", "SHA512withRSAandMGF1");
            MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
            r(new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 64, 1));
        }
    }

    public static class d extends g {
        public d() {
            super("RS256", "SHA256withRSA");
        }
    }

    public static class e extends g {
        public e() {
            super("RS384", "SHA384withRSA");
        }
    }

    public static class f extends g {
        public f() {
            super("RS512", "SHA512withRSA");
        }
    }

    public g(String str, String str2) {
        super(str, str2, Constants.RSA_ALGORITHM);
    }

    @Override // pp0.a
    public void s(PublicKey publicKey) throws vp0.f {
        sp0.d.b(publicKey);
    }
}
