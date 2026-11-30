package eb;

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
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Leb/a;", "", "<init>", "()V", "", "json", "Ljava/lang/Class;", "type", "a", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "obj", "c", "(Ljava/lang/Object;)Ljava/lang/String;", "Lorg/json/JSONObject;", "d", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "Lcom/google/gson/Gson;", "b", "Lkotlin/Lazy;", "()Lcom/google/gson/Gson;", "gson", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Lazy gson = LazyKt.lazy(C0036a.l);

    /* JADX INFO: renamed from: eb.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "f", "()Lcom/google/gson/Gson;"}, k = 3, mv = {1, 7, 1})
    static final class C0036a extends Lambda implements Function0<Gson> {
        public static final C0036a l = new C0036a();

        C0036a() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Gson invoke() {
            return new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
        }
    }

    private a() {
    }

    private final Gson b() {
        Object value = gson.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gson>(...)");
        return (Gson) value;
    }

    @NotNull
    public final Object a(@NotNull String json, @NotNull Class<?> type) throws b {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (StringsKt.isBlank(json)) {
                json = "{}";
            }
            Gson gsonB = b();
            Object objFromJson = gsonB == null ? gsonB.fromJson(json, type) : GsonInstrumentation.fromJson(gsonB, json, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(fixedJson, type)");
            return objFromJson;
        } catch (Exception e) {
            throw new b(e);
        }
    }

    @NotNull
    public final String c(@NotNull Object obj) throws b {
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            Gson gsonB = b();
            String json = gsonB == null ? gsonB.toJson(obj) : GsonInstrumentation.toJson(gsonB, obj);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            return json;
        } catch (Exception e) {
            throw new b(e);
        }
    }

    @NotNull
    public final JSONObject d(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return new JSONObject(c(obj));
    }
}
