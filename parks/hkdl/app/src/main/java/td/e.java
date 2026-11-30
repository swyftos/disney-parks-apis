package td;

import ed.t;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class e {
    private static final Set<Class<?>> a;

    private enum a {
        ImmutableContainer,
        MutableContainer
    }

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        hashSet.add(Boolean.class);
        hashSet.add(Byte.class);
        hashSet.add(Short.class);
        hashSet.add(Integer.class);
        hashSet.add(Long.class);
        hashSet.add(Float.class);
        hashSet.add(Double.class);
        hashSet.add(BigDecimal.class);
        hashSet.add(BigInteger.class);
        hashSet.add(Character.class);
        hashSet.add(String.class);
        hashSet.add(UUID.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map<String, Object> a(Map<?, ?> map) {
        if (map == 0) {
            return null;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!(((Map.Entry) it.next()).getKey() instanceof String)) {
                return null;
            }
        }
        return map;
    }

    public static Map<String, Object> b(Map<String, ?> map) throws td.a {
        return e(map, a.MutableContainer, 0);
    }

    private static Collection<Object> c(Object obj, a aVar, int i) throws td.a {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = Array.getLength(obj);
        for (int i2 = 0; i2 < length; i2++) {
            try {
                arrayList.add(f(Array.get(obj, i2), aVar, i + 1));
            } catch (td.a e) {
                if (e.a() != td.a.EnumC0097a.UNSUPPORTED_TYPE) {
                    throw e;
                }
                t.e("MobileCore", "EventDataUtils", "cloneArray - Skipped cloning element due to %s", e.getMessage());
            }
        }
        return aVar == a.ImmutableContainer ? Collections.unmodifiableList(arrayList) : arrayList;
    }

    private static Collection<Object> d(Collection<?> collection, a aVar, int i) throws td.a {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(f(it.next(), aVar, i + 1));
            } catch (td.a e) {
                if (e.a() != td.a.EnumC0097a.UNSUPPORTED_TYPE) {
                    throw e;
                }
                t.e("MobileCore", "EventDataUtils", "cloneCollection - Skipped cloning element due to %s", e.getMessage());
            }
        }
        return aVar == a.ImmutableContainer ? Collections.unmodifiableList(arrayList) : arrayList;
    }

    private static Map<String, Object> e(Map<?, ?> map, a aVar, int i) throws td.a {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key instanceof String) {
                try {
                    map2.put(key.toString(), f(entry.getValue(), aVar, i + 1));
                } catch (td.a e) {
                    if (e.a() != td.a.EnumC0097a.UNSUPPORTED_TYPE) {
                        throw e;
                    }
                    t.e("MobileCore", "EventDataUtils", "cloneMap - Skipped cloning key %s due to %s", key, e.getMessage());
                }
            }
        }
        return aVar == a.ImmutableContainer ? Collections.unmodifiableMap(map2) : map2;
    }

    private static Object f(Object obj, a aVar, int i) throws td.a {
        if (obj == null) {
            return null;
        }
        if (i > 256) {
            throw new td.a(td.a.EnumC0097a.MAX_DEPTH_REACHED);
        }
        Class<?> cls = obj.getClass();
        if (a.contains(cls)) {
            return obj;
        }
        if (obj instanceof Map) {
            return e((Map) obj, aVar, i);
        }
        if (obj instanceof Collection) {
            return d((Collection) obj, aVar, i);
        }
        if (obj.getClass().isArray()) {
            return c(obj, aVar, i);
        }
        t.e("MobileCore", "EventDataUtils", "Cannot clone object of type: %s", cls.getSimpleName());
        throw new td.a(td.a.EnumC0097a.UNSUPPORTED_TYPE);
    }

    public static Map<String, Object> g(Map<String, ?> map) throws td.a {
        return e(map, a.ImmutableContainer, 0);
    }
}
