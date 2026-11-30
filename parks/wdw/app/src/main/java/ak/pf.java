package ak;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSerializationExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializationExtensions.kt\ncom/contentsquare/android/internal/util/SerializationExtensionsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,30:1\n215#2,2:31\n*S KotlinDebug\n*F\n+ 1 SerializationExtensions.kt\ncom/contentsquare/android/internal/util/SerializationExtensionsKt\n*L\n25#1:31,2\n*E\n"})
public final class pf {
    @NotNull
    public static final JsonElement a(@Nullable Object obj) {
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Boolean) {
                return JsonElementKt.JsonPrimitive((Boolean) obj);
            }
            if (obj instanceof Number) {
                return JsonElementKt.JsonPrimitive((Number) obj);
            }
            if (obj instanceof String) {
                return JsonElementKt.JsonPrimitive((String) obj);
            }
            if (obj instanceof Enum) {
                return JsonElementKt.JsonPrimitive(obj.toString());
            }
            throw new IllegalStateException("Can't serialize unknown type: " + obj);
        }
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put(key, a(value));
        }
        return new JsonObject(linkedHashMap);
    }
}
