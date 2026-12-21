package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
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

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\f\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/inmobile/sse/serialization/JsonSerializationService;", "", "<init>", "()V", "input", "Lkotlinx/serialization/json/JsonArray;", "asJsonArray", "(Ljava/lang/Object;)Lkotlinx/serialization/json/JsonArray;", "Lkotlinx/serialization/json/JsonObject;", "asJsonObject", "(Ljava/lang/Object;)Lkotlinx/serialization/json/JsonObject;", "T", "", "json", "Ljava/lang/reflect/Type;", "type", "deserialize", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "obj", "serialize", "(Ljava/lang/Object;)Ljava/lang/String;", "Lkotlinx/serialization/json/Json;", "kotlinxJson", "Lkotlinx/serialization/json/Json;", "getKotlinxJson", "()Lkotlinx/serialization/json/Json;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nJsonSerializationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonSerializationService.kt\ncom/inmobile/sse/serialization/JsonSerializationService\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 4 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n123#2:83\n123#2:89\n123#2:92\n123#2:96\n123#2:99\n123#2:102\n32#3:84\n32#3:90\n32#3:93\n32#3:97\n32#3:100\n32#3:103\n80#4:85\n80#4:91\n80#4:94\n80#4:98\n80#4:101\n80#4:104\n1549#5:86\n1620#5,2:87\n1622#5:95\n*S KotlinDebug\n*F\n+ 1 JsonSerializationService.kt\ncom/inmobile/sse/serialization/JsonSerializationService\n*L\n47#1:83\n54#1:89\n56#1:92\n61#1:96\n71#1:99\n74#1:102\n47#1:84\n54#1:90\n56#1:93\n61#1:97\n71#1:100\n74#1:103\n47#1:85\n54#1:91\n56#1:94\n61#1:98\n71#1:101\n74#1:104\n49#1:86\n49#1:87,2\n49#1:95\n*E\n"})
public final class C0487 {

    /* JADX INFO: renamed from: Џ040F040FЏ040FЏЏ, reason: contains not printable characters */
    public static int f1985040F040F040F = 0;

    /* JADX INFO: renamed from: Џ040FЏ040F040FЏЏ, reason: contains not printable characters */
    public static int f1986040F040F040F = 2;

    /* JADX INFO: renamed from: ЏЏ040FЏ040FЏЏ, reason: contains not printable characters */
    public static int f1987040F040F = 84;

    /* JADX INFO: renamed from: ЏЏЏ040F040FЏЏ, reason: contains not printable characters */
    public static int f1988040F040F = 1;

    /* JADX INFO: renamed from: оо043E043Eо043E043E, reason: contains not printable characters */
    public static final C0488 f1989043E043E043E043E = new C0488(null);

    /* JADX INFO: renamed from: оооо043E043E043E, reason: contains not printable characters */
    private static final Gson f1990043E043E043E;

    /* JADX INFO: renamed from: о043E043E043Eо043E043E, reason: contains not printable characters */
    private final Json f1991043E043E043E043E043E = Json.Default;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕΰΰϕ$ϕΰϕϕΰΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/serialization/JsonSerializationService$Companion;", "", "()V", "gson", "Lcom/google/gson/Gson;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0488 {
        private C0488() {
        }

        public /* synthetic */ C0488(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        GsonBuilder gsonBuilderDisableHtmlEscaping = new GsonBuilder().disableHtmlEscaping();
        int i = f1987040F040F;
        int i2 = f1988040F040F;
        int i3 = i * (i + i2);
        int i4 = f1986040F040F040F;
        if (i3 % i4 != 0) {
            f1987040F040F = 22;
            f1985040F040F040F = 21;
        }
        int i5 = f1987040F040F;
        if (((i2 + i5) * i5) % i4 != f1985040F040F040F) {
            f1987040F040F = m3996040F040F040F040F();
            f1985040F040F040F = 58;
        }
        Gson gsonCreate = gsonBuilderDisableHtmlEscaping.serializeNulls().registerTypeAdapter(IApplicationObject.class, new C0492()).registerTypeAdapter(JsonElement.class, new C0439()).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "GsonBuilder()\n          …  )\n            .create()");
        f1990043E043E043E = gsonCreate;
    }

    /* JADX INFO: renamed from: Џ040F040F040F040FЏЏ, reason: contains not printable characters */
    public static int m3996040F040F040F040F() {
        return 43;
    }

    /* JADX INFO: renamed from: ЏЏ040F040F040FЏЏ, reason: contains not printable characters */
    public static int m3997040F040F040F() {
        return 2;
    }

    /* JADX INFO: renamed from: ЏЏЏЏЏ040FЏ, reason: contains not printable characters */
    public static int m3998040F() {
        return 1;
    }

    /* JADX INFO: renamed from: Ф0424Ф042404240424Ф, reason: contains not printable characters */
    public final Json m39990424042404240424() {
        int i = f1987040F040F;
        int i2 = f1988040F040F;
        if (((i + i2) * i) % f1986040F040F040F != f1985040F040F040F) {
            f1987040F040F = 51;
            f1985040F040F040F = 31;
            if (((i2 + 51) * 51) % m3997040F040F040F() != f1985040F040F040F) {
                f1987040F040F = 56;
                f1985040F040F040F = m3996040F040F040F040F();
            }
        }
        return this.f1991043E043E043E043E043E;
    }

    /* JADX INFO: renamed from: ФФ0424042404240424Ф, reason: contains not printable characters */
    public final <T> String m40000424042404240424(T t) {
        Gson gson = f1990043E043E043E;
        String json = gson == null ? gson.toJson(t) : GsonInstrumentation.toJson(gson, t);
        if (((m3996040F040F040F040F() + f1988040F040F) * m3996040F040F040F040F()) % f1986040F040F040F != f1985040F040F040F) {
            int i = f1987040F040F;
            if ((i * (m3998040F() + i)) % f1986040F040F040F != 0) {
                f1987040F040F = m3996040F040F040F040F();
                f1985040F040F040F = 21;
            }
            f1987040F040F = 74;
            f1985040F040F040F = m3996040F040F040F040F();
        }
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        return json;
    }

    /* JADX INFO: renamed from: ФФФ042404240424Ф, reason: contains not printable characters */
    public final <T> T m4001042404240424(String str, Type type) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(type, "type");
        Gson gson = f1990043E043E043E;
        T t = gson == null ? (T) gson.fromJson(str, type) : (T) GsonInstrumentation.fromJson(gson, str, type);
        int i = f1987040F040F;
        if ((i * (f1988040F040F + i)) % f1986040F040F040F != 0) {
            f1987040F040F = m3996040F040F040F040F();
            f1985040F040F040F = m3996040F040F040F040F();
            if (((f1987040F040F + m3998040F()) * f1987040F040F) % f1986040F040F040F != f1985040F040F040F) {
                f1987040F040F = 33;
                f1985040F040F040F = 86;
            }
        }
        return t;
    }
}
