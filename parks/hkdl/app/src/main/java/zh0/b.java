package zh0;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0007j\u0002`\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001a\u00020\u00042\u001e\u0010\u000b\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0007j\u0002`\b\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0011\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u001c\u0010\u0015\u001a\n \u000f*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\n \u000f*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R0\u0010\u001d\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0007j\u0002`\b0\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lzh0/b;", "", "<init>", "()V", "", "data", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "b", "(Ljava/lang/String;)Ljava/util/List;", "values", "a", "(Ljava/util/List;)Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "Lcom/squareup/moshi/q;", "c", "Lcom/squareup/moshi/q;", "moshi", "Ljava/lang/reflect/ParameterizedType;", "d", "Ljava/lang/reflect/ParameterizedType;", "mapListType", "Lcom/squareup/moshi/JsonAdapter;", "e", "Lcom/squareup/moshi/JsonAdapter;", "adapter", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Logger logger = Logger.getLogger("MapListConverter");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final q moshi;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ParameterizedType mapListType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final JsonAdapter<List<Map<String, Object>>> adapter;

    static {
        q qVarE = new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).e();
        moshi = qVarE;
        ParameterizedType parameterizedTypeJ = s.j(List.class, new Type[]{s.j(Map.class, new Type[]{String.class, Object.class})});
        mapListType = parameterizedTypeJ;
        JsonAdapter<List<Map<String, Object>>> jsonAdapterD = qVarE.d(parameterizedTypeJ);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterD, "adapter(...)");
        adapter = jsonAdapterD;
    }

    private b() {
    }

    @JvmStatic
    public static final String a(List<? extends Map<String, ? extends Object>> values) {
        List<? extends Map<String, ? extends Object>> list = values;
        if (list != null && !list.isEmpty()) {
            try {
                String json = adapter.toJson(values);
                return json == null ? "[]" : json;
            } catch (Exception e) {
                logger.log(Level.WARNING, "Error converting maps to string", (Throwable) e);
            }
        }
        return "[]";
    }

    @JvmStatic
    public static final List<Map<String, Object>> b(String data) {
        if (data == null || data.length() == 0) {
            return CollectionsKt.emptyList();
        }
        try {
            List<Map<String, Object>> list = (List) adapter.fromJson(data);
            return list == null ? CollectionsKt.emptyList() : list;
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error converting string to maps", (Throwable) e);
            return CollectionsKt.emptyList();
        }
    }
}
