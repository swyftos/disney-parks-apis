package td;

import ed.t;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class o {
    private boolean a = true;
    private String b = "";
    private String d = "";
    private String c = "";

    public enum a {
        NONE(1),
        ENCODE(2);


        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f28id;

        a(int i) {
            this.f28id = i;
        }
    }

    public o a(String str) {
        if (str != null && str.length() != 0) {
            this.b += "/" + p.b(str);
        }
        return this;
    }

    public o b(String str, a aVar) {
        if (str != null && str.length() != 0) {
            if (aVar == a.ENCODE) {
                str = p.b(str);
            }
            String str2 = this.d;
            if (str2 != null && str2.length() != 0) {
                this.d += "&" + str;
                return this;
            }
            this.d = str;
        }
        return this;
    }

    public o c(String str, String str2) {
        if (m.a(str) || m.a(str2)) {
            return this;
        }
        return b(p.b(str) + "=" + p.b(str2), a.NONE);
    }

    public o d(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    public String e() {
        if (m.a(this.c)) {
            t.b("URLBuilder", "Failed to generate the URL for (server:%s,  path:%s, query:%s)", this.c, this.b, this.d);
            return null;
        }
        String str = this.d;
        String str2 = String.format("%s://%s%s%s%s", this.a ? "https" : "http", this.c, this.b, str != null && str.length() > 0 ? "?" : "", this.d);
        try {
            new URL(str2).toURI();
            return str2;
        } catch (Exception e) {
            t.b("MobileCore", "URLBuilder", "Failed to generate the URL for (server:%s,  path:%s, query:%s) (%s)", this.c, this.b, this.d, e);
            return null;
        }
    }

    public o f(boolean z) {
        this.a = z;
        return this;
    }

    public o g(String str) {
        this.c = str;
        return this;
    }
}
