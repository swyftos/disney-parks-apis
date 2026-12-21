package apptentive.com.android.serialization.json;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/serialization/json/JsonConverter;", "", "<init>", "()V", "", "json", "Ljava/lang/Class;", "type", "fromJson", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "obj", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "Lorg/json/JSONObject;", "toJsonObject", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "getGson", "()Lcom/google/gson/Gson;", "gson", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class JsonConverter {
    public static final JsonConverter INSTANCE = new JsonConverter();

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private static final Lazy gson = LazyKt.lazy(new Function0<Gson>() { // from class: apptentive.com.android.serialization.json.JsonConverter$gson$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Gson m223invoke() {
            return new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
        }
    });

    private JsonConverter() {
    }

    private final Gson getGson() {
        Object value = gson.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gson>(...)");
        return (Gson) value;
    }

    public final Object fromJson(String json, Class<?> type) throws JsonException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (StringsKt.isBlank(json)) {
                json = "{}";
            }
            Gson gson2 = getGson();
            Object objFromJson = gson2 == null ? gson2.fromJson(json, type) : GsonInstrumentation.fromJson(gson2, json, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(fixedJson, type)");
            return objFromJson;
        } catch (Exception e) {
            throw new JsonException(e);
        }
    }

    public final String toJson(Object obj) throws JsonException {
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            Gson gson2 = getGson();
            String json = gson2 == null ? gson2.toJson(obj) : GsonInstrumentation.toJson(gson2, obj);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            return json;
        } catch (Exception e) {
            throw new JsonException(e);
        }
    }

    public final JSONObject toJsonObject(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return new JSONObject(toJson(obj));
    }
}
