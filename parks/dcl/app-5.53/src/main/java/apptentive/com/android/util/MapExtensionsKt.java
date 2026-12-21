package apptentive.com.android.util;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: mapExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a%\u0010\u0003\u001a\u00020\u0001*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\t\u001a\u00020\b*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\f\u001a\u00020\u000b*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u0000*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aK\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0000*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u0003\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0013*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "", "key", "getString", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "optString", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "optInt", "(Ljava/util/Map;Ljava/lang/String;I)I", "", "optBoolean", "(Ljava/util/Map;Ljava/lang/String;Z)Z", "getMap", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "", "optMap", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "", "getList", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;", "optList", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "apptentive-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MapExtensionsKt {
    public static final String getString(Map<String, ?> map, String str) throws MissingKeyException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        String strOptString$default = optString$default(map, str, null, 2, null);
        if (strOptString$default != null) {
            return strOptString$default;
        }
        throw new MissingKeyException(str);
    }

    public static /* synthetic */ String optString$default(Map map, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return optString(map, str, str2);
    }

    public static final String optString(Map<String, ?> map, String str, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = map.get(str);
        return (obj == null || (string = obj.toString()) == null) ? str2 : string;
    }

    public static final int optInt(Map<String, ?> map, String str, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = map.get(str);
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        return obj instanceof Double ? (int) ((Number) obj).doubleValue() : i;
    }

    public static /* synthetic */ boolean optBoolean$default(Map map, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return optBoolean(map, str, z);
    }

    public static final boolean optBoolean(Map<String, ?> map, String str, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = map.get(str);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return bool != null ? bool.booleanValue() : z;
    }

    public static final Map<String, ?> getMap(Map<String, ?> map, String str) throws MissingKeyException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Map<String, ?> mapOptMap$default = optMap$default(map, str, null, 2, null);
        if (mapOptMap$default != null) {
            return mapOptMap$default;
        }
        throw new MissingKeyException(str);
    }

    public static /* synthetic */ Map optMap$default(Map map, String str, Map map2, int i, Object obj) {
        if ((i & 2) != 0) {
            map2 = null;
        }
        return optMap(map, str, map2);
    }

    public static final Map<String, Object> optMap(Map<String, ?> map, String str, Map<String, ?> map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = map.get(str);
        Map<String, Object> map3 = obj instanceof Map ? (Map) obj : null;
        return map3 == null ? map2 : map3;
    }

    public static final List<?> getList(Map<String, ?> map, String str) throws MissingKeyException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        List<?> listOptList$default = optList$default(map, str, null, 2, null);
        if (listOptList$default != null) {
            return listOptList$default;
        }
        throw new MissingKeyException(str);
    }

    public static /* synthetic */ List optList$default(Map map, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return optList(map, str, list);
    }

    public static final List<Object> optList(Map<String, ?> map, String str, List<?> list) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = map.get(str);
        List<Object> list2 = obj instanceof List ? (List) obj : null;
        return list2 == null ? list : list2;
    }
}
