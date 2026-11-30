package rp0;

import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import yp0.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class c extends b {
    private byte[] g;

    public c(Map<String, Object> map) throws g {
        super(map);
        this.g = new ip0.b().a(b.g(map, "k"));
        this.f = new SecretKeySpec(this.g, "AES");
        j("k");
    }

    private String o() {
        return ip0.b.g(this.g);
    }

    @Override // rp0.b
    protected void a(Map<String, Object> map, b.EnumC0079b enumC0079b) {
        if (b.EnumC0079b.INCLUDE_SYMMETRIC.compareTo(enumC0079b) >= 0) {
            map.put("k", o());
        }
    }

    @Override // rp0.b
    public String d() {
        return "oct";
    }
}
