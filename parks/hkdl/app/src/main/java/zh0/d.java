package zh0;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR&\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00060\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lzh0/d;", "", "<init>", "()V", "", "data", "", "b", "(Ljava/lang/String;)Ljava/util/Map;", "map", "a", "(Ljava/util/Map;)Ljava/lang/String;", "Lcom/squareup/moshi/q;", "Lcom/squareup/moshi/q;", "moshi", "Lcom/squareup/moshi/JsonAdapter;", "c", "Lcom/squareup/moshi/JsonAdapter;", "mapOfStringsAdapter", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final q moshi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final JsonAdapter<Map<String, String>> mapOfStringsAdapter;

    static {
        q qVarE = new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).e();
        Intrinsics.checkNotNullExpressionValue(qVarE, "build(...)");
        moshi = qVarE;
        JsonAdapter<Map<String, String>> jsonAdapterD = qVarE.d(s.j(Map.class, new Type[]{String.class, String.class}));
        Intrinsics.checkNotNullExpressionValue(jsonAdapterD, "adapter(...)");
        mapOfStringsAdapter = jsonAdapterD;
    }

    private d() {
    }

    @JvmStatic
    public static final String a(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String json = mapOfStringsAdapter.toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final Map<String, String> b(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, String> map = (Map) mapOfStringsAdapter.fromJson(data);
        return map == null ? MapsKt.emptyMap() : map;
    }
}
