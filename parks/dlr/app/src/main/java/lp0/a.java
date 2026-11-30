package lp0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mp0.e;
import np0.c;
import yp0.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class a {
    private static final np0.a a = new C0062a();

    /* JADX INFO: renamed from: lp0.a$a, reason: collision with other inner class name */
    static class C0062a implements np0.a {
        C0062a() {
        }

        @Override // np0.a
        public Map a() {
            return new b();
        }

        @Override // np0.a
        public List b() {
            return new ArrayList();
        }
    }

    static class b extends LinkedHashMap<String, Object> {
        b() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object put(String str, Object obj) {
            if (!containsKey(str)) {
                return super.put(str, obj);
            }
            throw new IllegalArgumentException("An entry for '" + str + "' already exists. Names must be unique.");
        }
    }

    public static Map<String, Object> a(String str) throws g {
        try {
            return (b) new np0.b().g(str, a);
        } catch (IllegalArgumentException | c e) {
            throw new g("Parsing error: " + e, e);
        }
    }

    public static String b(Map<String, ?> map) {
        return e.c(map);
    }
}
