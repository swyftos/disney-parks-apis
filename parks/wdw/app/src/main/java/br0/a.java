package br0;

import cr0.e;
import dr0.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import or0.g;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static final dr0.a a = new C0001a();

    /* JADX INFO: renamed from: br0.a$a, reason: collision with other inner class name */
    static class C0001a implements dr0.a {
        C0001a() {
        }

        @Override // dr0.a
        public Map a() {
            return new b();
        }

        @Override // dr0.a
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
            return (b) new dr0.b().g(str, a);
        } catch (c | IllegalArgumentException e) {
            throw new g("Parsing error: " + e, e);
        }
    }

    public static String b(Map<String, ?> map) {
        return e.c(map);
    }
}
