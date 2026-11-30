package d6;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class o implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f11980c = new o(Collections.EMPTY_MAP);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, byte[]> f11982b;

    public o() {
        this(Collections.EMPTY_MAP);
    }

    private static void d(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            map.put(entry.getKey(), h(entry.getValue()));
        }
    }

    private static Map<String, byte[]> e(Map<String, byte[]> map, n nVar) {
        HashMap map2 = new HashMap(map);
        j(map2, nVar.c());
        d(map2, nVar.b());
        return map2;
    }

    private static byte[] h(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(StandardCharsets.UTF_8);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean i(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void j(HashMap<String, byte[]> map, List<String> list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            map.remove(list.get(i6));
        }
    }

    @Override // d6.m
    public final long a(String str, long j6) {
        byte[] bArr = this.f11982b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        return i(this.f11982b, ((o) obj).f11982b);
    }

    public o f(n nVar) {
        Map<String, byte[]> mapE = e(this.f11982b, nVar);
        return i(this.f11982b, mapE) ? this : new o(mapE);
    }

    public Set<Map.Entry<String, byte[]>> g() {
        return this.f11982b.entrySet();
    }

    @Override // d6.m
    public final String get(String str, String str2) {
        byte[] bArr = this.f11982b.get(str);
        return bArr != null ? new String(bArr, StandardCharsets.UTF_8) : str2;
    }

    public int hashCode() {
        if (this.f11981a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f11982b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f11981a = iHashCode;
        }
        return this.f11981a;
    }

    public o(Map<String, byte[]> map) {
        this.f11982b = Collections.unmodifiableMap(map);
    }
}
