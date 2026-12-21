package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.Gson;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰϕΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/serialization/KotlinxGsonSerializer;", "Lcom/google/gson/JsonSerializer;", "Lkotlinx/serialization/json/JsonElement;", "()V", "isBoolean", "Lkotlin/text/Regex;", "isFloat", "isInteger", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class C0439 implements JsonSerializer<JsonElement> {

    /* JADX INFO: renamed from: Џ040F040F040FЏ040FЏ, reason: contains not printable characters */
    public static int f1800040F040F040F040F = 1;

    /* JADX INFO: renamed from: ЏЏ040F040FЏ040FЏ, reason: contains not printable characters */
    public static int f1801040F040F040F = 73;

    /* JADX INFO: renamed from: ЏЏ040FЏ040F040FЏ, reason: contains not printable characters */
    public static int f1802040F040F040F = 0;

    /* JADX INFO: renamed from: ЏЏЏЏ040F040FЏ, reason: contains not printable characters */
    public static int f1803040F040F = 2;

    /* JADX INFO: renamed from: о043Eоо043E043E043E, reason: contains not printable characters */
    private final Regex f1805043E043E043E043E = new Regex("(true|false)");

    /* JADX INFO: renamed from: оо043Eо043E043E043E, reason: contains not printable characters */
    private final Regex f1806043E043E043E043E = new Regex("[\\-0-9]*.[\\-0-9]*");

    /* JADX INFO: renamed from: о043E043Eо043E043E043E, reason: contains not printable characters */
    private final Regex f1804043E043E043E043E043E = new Regex("[0-9]*");

    /* JADX INFO: renamed from: Џ040F040FЏ040F040FЏ, reason: contains not printable characters */
    public static int m3740040F040F040F040F() {
        return 2;
    }

    /* JADX INFO: renamed from: Џ040FЏЏ040F040FЏ, reason: contains not printable characters */
    public static int m3741040F040F040F() {
        return 95;
    }

    public /* bridge */ /* synthetic */ com.google.gson.JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonElement jsonElement = (JsonElement) obj;
        int i = f1801040F040F040F;
        int i2 = f1800040F040F040F040F;
        if (((i + i2) * i) % f1803040F040F != f1802040F040F040F) {
            if ((i * (i2 + i)) % m3740040F040F040F040F() != 0) {
                f1801040F040F040F = 49;
                f1802040F040F040F = m3741040F040F040F();
            }
            f1801040F040F040F = m3741040F040F040F();
            f1802040F040F040F = m3741040F040F040F();
        }
        return m37420424(jsonElement, type, jsonSerializationContext);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033 A[PHI: r1 r2 r3
  0x0033: PHI (r1v19 com.google.gson.Gson) = (r1v1 com.google.gson.Gson), (r1v14 com.google.gson.Gson), (r1v21 com.google.gson.Gson) binds: [B:42:0x0115, B:18:0x004e, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r2v18 java.lang.String) = (r2v1 java.lang.String), (r2v16 java.lang.String), (r2v19 java.lang.String) binds: [B:42:0x0115, B:18:0x004e, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r3v26 java.lang.Class<com.google.gson.JsonObject>) = 
  (r3v9 java.lang.Class<com.google.gson.JsonObject>)
  (r3v24 java.lang.Class<com.google.gson.JsonObject>)
  (r3v27 java.lang.Class<com.google.gson.JsonObject>)
 binds: [B:42:0x0115, B:18:0x004e, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0038 A[PHI: r1 r2 r3
  0x0038: PHI (r1v15 com.google.gson.Gson) = (r1v1 com.google.gson.Gson), (r1v14 com.google.gson.Gson), (r1v21 com.google.gson.Gson) binds: [B:42:0x0115, B:18:0x004e, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0038: PHI (r2v17 java.lang.String) = (r2v1 java.lang.String), (r2v16 java.lang.String), (r2v19 java.lang.String) binds: [B:42:0x0115, B:18:0x004e, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0038: PHI (r3v25 java.lang.Class<com.google.gson.JsonObject>) = 
  (r3v9 java.lang.Class<com.google.gson.JsonObject>)
  (r3v24 java.lang.Class<com.google.gson.JsonObject>)
  (r3v27 java.lang.Class<com.google.gson.JsonObject>)
 binds: [B:42:0x0115, B:18:0x004e, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ФФФФФФ0424, reason: contains not printable characters */
    public com.google.gson.JsonElement m37420424(JsonElement jsonElement, Type type, JsonSerializationContext jsonSerializationContext) {
        Gson gsonM398004240424;
        String string;
        Class<JsonObject> cls;
        JsonNull jsonPrimitive;
        Object objFromJson;
        int i = f1801040F040F040F;
        if ((i * (f1800040F040F040F040F + i)) % f1803040F040F != 0) {
            f1801040F040F040F = m3741040F040F040F();
            f1800040F040F040F040F = 9;
        }
        Intrinsics.checkNotNullParameter(jsonElement, "src");
        if (jsonElement instanceof kotlinx.serialization.json.JsonNull) {
            jsonPrimitive = JsonNull.INSTANCE;
        } else if (jsonElement instanceof kotlinx.serialization.json.JsonObject) {
            gsonM398004240424 = C0481.m398004240424();
            string = jsonElement.toString();
            cls = JsonObject.class;
            if (gsonM398004240424 == null) {
                objFromJson = gsonM398004240424.fromJson(string, cls);
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonM398004240424, string, cls);
            }
            jsonPrimitive = (com.google.gson.JsonElement) objFromJson;
        } else if (jsonElement instanceof JsonArray) {
            gsonM398004240424 = C0481.m398004240424();
            string = jsonElement.toString();
            cls = com.google.gson.JsonArray.class;
            if (gsonM398004240424 == null) {
                objFromJson = gsonM398004240424.fromJson(string, cls);
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonM398004240424, string, cls);
            }
            jsonPrimitive = (com.google.gson.JsonElement) objFromJson;
        } else if (jsonElement instanceof JsonPrimitive) {
            boolean zIsString = ((JsonPrimitive) jsonElement).isString();
            int i2 = f1801040F040F040F;
            if (((f1800040F040F040F040F + i2) * i2) % f1803040F040F != f1802040F040F040F) {
                f1801040F040F040F = m3741040F040F040F();
                f1802040F040F040F = 54;
            }
            if (zIsString) {
                jsonPrimitive = new com.google.gson.JsonPrimitive(((JsonPrimitive) jsonElement).getContent());
            } else if (this.f1805043E043E043E043E.matches(((JsonPrimitive) jsonElement).getContent())) {
                jsonPrimitive = new com.google.gson.JsonPrimitive(Boolean.valueOf(Intrinsics.areEqual(((JsonPrimitive) jsonElement).getContent(), "true")));
            } else if (this.f1804043E043E043E043E043E.matches(((JsonPrimitive) jsonElement).getContent())) {
                jsonPrimitive = new com.google.gson.JsonPrimitive(Long.valueOf(Long.parseLong(((JsonPrimitive) jsonElement).getContent())));
            } else if (this.f1806043E043E043E043E.matches(((JsonPrimitive) jsonElement).getContent())) {
                Gson gsonM398004240425 = C0481.m398004240424();
                String content = ((JsonPrimitive) jsonElement).getContent();
                jsonPrimitive = (com.google.gson.JsonPrimitive) (gsonM398004240425 == null ? gsonM398004240425.fromJson(content, com.google.gson.JsonPrimitive.class) : GsonInstrumentation.fromJson(gsonM398004240425, content, com.google.gson.JsonPrimitive.class));
            } else {
                C0456.f1863043E043E.m3806047F047F047F("JSON primitive type not recognized. Resulting serialized JSON may be incorrect.", new Object[0]);
                jsonPrimitive = new com.google.gson.JsonPrimitive(((JsonPrimitive) jsonElement).getContent());
            }
        } else {
            gsonM398004240424 = C0481.m398004240424();
            string = jsonElement.toString();
            cls = com.google.gson.JsonElement.class;
            if (gsonM398004240424 == null) {
                objFromJson = gsonM398004240424.fromJson(string, cls);
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonM398004240424, string, cls);
            }
            jsonPrimitive = (com.google.gson.JsonElement) objFromJson;
        }
        Intrinsics.checkNotNullExpressionValue(jsonPrimitive, "jsonElement");
        return jsonPrimitive;
    }
}
