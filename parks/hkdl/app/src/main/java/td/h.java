package td;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class h {
    public static boolean a(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static void b(Map<String, Object> map, String str, Object obj) {
        boolean zIsEmpty;
        if (map == null || str == null || obj == null) {
            return;
        }
        if (obj instanceof String) {
            zIsEmpty = ((String) obj).isEmpty();
        } else if (obj instanceof Map) {
            zIsEmpty = ((Map) obj).isEmpty();
        } else {
            zIsEmpty = obj instanceof Collection ? ((Collection) obj).isEmpty() : false;
        }
        if (zIsEmpty) {
            return;
        }
        map.put(str, obj);
    }
}
