package op0;

import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import vp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends b {
    private byte[] g;

    public c(Map<String, Object> map) throws g {
        super(map);
        this.g = new fp0.b().a(b.g(map, "k"));
        this.f = new SecretKeySpec(this.g, "AES");
        j("k");
    }

    private String o() {
        return fp0.b.g(this.g);
    }

    @Override // op0.b
    protected void a(Map<String, Object> map, b.EnumC0081b enumC0081b) {
        if (b.EnumC0081b.INCLUDE_SYMMETRIC.compareTo(enumC0081b) >= 0) {
            map.put("k", o());
        }
    }

    @Override // op0.b
    public String d() {
        return "oct";
    }
}
