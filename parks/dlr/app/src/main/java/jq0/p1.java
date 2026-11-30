package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.inmobile.sse.models.IApplicationObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import rrdmyaixwdidvtq.C0075;
import rrdmyaixwdidvtq.C0078;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\f\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/inmobile/sse/serialization/JsonSerializationService;", "", "<init>", "()V", "input", "Lkotlinx/serialization/json/JsonArray;", "asJsonArray", "(Ljava/lang/Object;)Lkotlinx/serialization/json/JsonArray;", "Lkotlinx/serialization/json/JsonObject;", "asJsonObject", "(Ljava/lang/Object;)Lkotlinx/serialization/json/JsonObject;", "T", "", "json", "Ljava/lang/reflect/Type;", ServicesConstants.TYPE, "deserialize", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "obj", "serialize", "(Ljava/lang/Object;)Ljava/lang/String;", "Lkotlinx/serialization/json/Json;", "kotlinxJson", "Lkotlinx/serialization/json/Json;", "getKotlinxJson", "()Lkotlinx/serialization/json/Json;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nJsonSerializationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonSerializationService.kt\ncom/inmobile/sse/serialization/JsonSerializationService\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 4 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n123#2:83\n123#2:89\n123#2:92\n123#2:96\n123#2:99\n123#2:102\n32#3:84\n32#3:90\n32#3:93\n32#3:97\n32#3:100\n32#3:103\n80#4:85\n80#4:91\n80#4:94\n80#4:98\n80#4:101\n80#4:104\n1549#5:86\n1620#5,2:87\n1622#5:95\n*S KotlinDebug\n*F\n+ 1 JsonSerializationService.kt\ncom/inmobile/sse/serialization/JsonSerializationService\n*L\n47#1:83\n54#1:89\n56#1:92\n61#1:96\n71#1:99\n74#1:102\n47#1:84\n54#1:90\n56#1:93\n61#1:97\n71#1:100\n74#1:103\n47#1:85\n54#1:91\n56#1:94\n61#1:98\n71#1:101\n74#1:104\n49#1:86\n49#1:87,2\n49#1:95\n*E\n"})
public final class p1 {

    @NotNull
    public static final a b = new a(null);

    @NotNull
    private static final Gson c;
    public static int d = 84;
    public static int e = 0;
    public static int f = 1;
    public static int g = 2;

    @NotNull
    private final Json a = Json.Default;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/serialization/JsonSerializationService$Companion;", "", "<init>", "()V", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        GsonBuilder gsonBuilderDisableHtmlEscaping = new GsonBuilder().disableHtmlEscaping();
        int i = d;
        int i2 = f;
        int i3 = i * (i + i2);
        int i4 = g;
        if (i3 % i4 != 0) {
            d = 22;
            e = 21;
        }
        int i5 = d;
        if (((i2 + i5) * i5) % i4 != e) {
            d = a();
            e = 58;
        }
        Gson gsonCreate = gsonBuilderDisableHtmlEscaping.serializeNulls().registerTypeAdapter(IApplicationObject.class, new C0078()).registerTypeAdapter(JsonElement.class, new C0075()).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "GsonBuilder()\n          …  )\n            .create()");
        c = gsonCreate;
    }

    public static int a() {
        return 43;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 1;
    }

    @NotNull
    public final Json d() {
        int i = d;
        int i2 = f;
        if (((i + i2) * i) % g != e) {
            d = 51;
            e = 31;
            if (((i2 + 51) * 51) % b() != e) {
                d = 56;
                e = a();
            }
        }
        return this.a;
    }

    @NotNull
    public final <T> String e(T t) {
        Gson gson = c;
        String json = gson == null ? gson.toJson(t) : GsonInstrumentation.toJson(gson, t);
        if (((a() + f) * a()) % g != e) {
            int i = d;
            if ((i * (c() + i)) % g != 0) {
                d = a();
                e = 21;
            }
            d = 74;
            e = a();
        }
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        return json;
    }

    public final <T> T f(@NotNull String str, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
        Gson gson = c;
        T t = gson == null ? (T) gson.fromJson(str, type) : (T) GsonInstrumentation.fromJson(gson, str, type);
        int i = d;
        if ((i * (f + i)) % g != 0) {
            d = a();
            e = a();
            if (((d + c()) * d) % g != e) {
                d = 33;
                e = 86;
            }
        }
        return t;
    }
}
