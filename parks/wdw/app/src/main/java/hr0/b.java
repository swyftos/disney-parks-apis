package hr0;

import java.io.Serializable;
import java.security.Key;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import or0.g;
import or0.h;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b implements Serializable {
    private String a;
    private String b;
    private String c;
    private List<String> d;
    protected Map<String, Object> e;
    protected Key f;

    public static class a {
        public static b a(String str) throws g {
            return b(br0.a.a(str));
        }

        public static b b(Map<String, Object> map) throws g {
            String strG = b.g(map, "kty");
            strG.getClass();
            switch (strG) {
                case "EC":
                    return new hr0.a(map);
                case "RSA":
                    return new e(map);
                case "oct":
                    return new c(map);
                default:
                    throw new g("Unknown key type algorithm: '" + strG + "'");
            }
        }
    }

    /* JADX INFO: renamed from: hr0.b$b, reason: collision with other inner class name */
    public enum EnumC0017b {
        INCLUDE_PRIVATE,
        INCLUDE_SYMMETRIC,
        PUBLIC_ONLY
    }

    protected b(Map<String, Object> map) throws g {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.e = linkedHashMap;
        linkedHashMap.putAll(map);
        j("kty", "use", "kid", "alg", "key_ops");
        m(e(map, "use"));
        l(e(map, "kid"));
        k(e(map, "alg"));
        if (map.containsKey("key_ops")) {
            this.d = h.c(map, "key_ops");
        }
    }

    protected static String e(Map<String, Object> map, String str) throws g {
        return h.d(map, str);
    }

    protected static String f(Map<String, Object> map, String str, boolean z) throws g {
        String strE = e(map, str);
        if (strE != null || !z) {
            return strE;
        }
        throw new g("Missing required '" + str + "' parameter.");
    }

    protected static String g(Map<String, Object> map, String str) throws g {
        return f(map, str, true);
    }

    protected abstract void a(Map<String, Object> map, EnumC0017b enumC0017b);

    public Key b() {
        return this.f;
    }

    public String c() {
        return this.b;
    }

    public abstract String d();

    public String getAlgorithm() {
        return this.c;
    }

    public String h() {
        return this.a;
    }

    protected void i(String str, Object obj, Map<String, Object> map) {
        if (obj != null) {
            map.put(str, obj);
        }
    }

    protected void j(String... strArr) {
        for (String str : strArr) {
            this.e.remove(str);
        }
    }

    public void k(String str) {
        this.c = str;
    }

    public void l(String str) {
        this.b = str;
    }

    public void m(String str) {
        this.a = str;
    }

    public Map<String, Object> n(EnumC0017b enumC0017b) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("kty", d());
        i("kid", c(), linkedHashMap);
        i("use", h(), linkedHashMap);
        i("key_ops", this.d, linkedHashMap);
        i("alg", getAlgorithm(), linkedHashMap);
        a(linkedHashMap, enumC0017b);
        linkedHashMap.putAll(this.e);
        return linkedHashMap;
    }

    public String toString() {
        return getClass().getName() + n(EnumC0017b.PUBLIC_ONLY);
    }
}
