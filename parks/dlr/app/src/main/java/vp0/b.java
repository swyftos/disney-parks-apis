package vp0;

import java.util.LinkedHashMap;
import java.util.Map;
import yp0.g;
import yp0.h;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b {
    protected ip0.b a = new ip0.b();
    private Map<String, Object> b = new LinkedHashMap();
    private String c;
    private String d;

    public String a() {
        if (this.d == null) {
            this.d = this.a.f(b());
        }
        return this.d;
    }

    public String b() {
        if (this.c == null) {
            this.c = lp0.a.b(this.b);
        }
        return this.c;
    }

    public Long c(String str) {
        return h.a(this.b, str);
    }

    public Object d(String str) {
        return this.b.get(str);
    }

    public rp0.d e(String str, String str2) throws g {
        return rp0.d.a.a((Map) d(str), str2);
    }

    public String f(String str) {
        return h.b(this.b, str);
    }

    void g(String str) throws g {
        this.d = str;
        String strC = this.a.c(str);
        this.c = strC;
        this.b = lp0.a.a(strC);
    }
}
