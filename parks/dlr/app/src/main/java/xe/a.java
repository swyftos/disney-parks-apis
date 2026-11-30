package xe;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a {
    private final String a;
    private final String b;

    private a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static a c(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new a((String) map.get("name"), (String) map.get("defType"));
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
