package hr0;

import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import or0.g;

/* JADX INFO: loaded from: classes10.dex */
public class c extends b {
    private byte[] g;

    public c(Map<String, Object> map) throws g {
        super(map);
        this.g = new yq0.b().a(b.g(map, "k"));
        this.f = new SecretKeySpec(this.g, "AES");
        j("k");
    }

    private String o() {
        return yq0.b.g(this.g);
    }

    @Override // hr0.b
    protected void a(Map<String, Object> map, b.EnumC0017b enumC0017b) {
        if (b.EnumC0017b.INCLUDE_SYMMETRIC.compareTo(enumC0017b) >= 0) {
            map.put("k", o());
        }
    }

    @Override // hr0.b
    public String d() {
        return "oct";
    }
}
