package rrdmyaixwdidvtq;

import com.google.gson.Gson;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import gq0.l1;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰϕΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/serialization/KotlinxGsonSerializer;", "Lcom/google/gson/JsonSerializer;", "Lkotlinx/serialization/json/JsonElement;", "()V", "isBoolean", "Lkotlin/text/Regex;", "isFloat", "isInteger", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class C0162 implements JsonSerializer<JsonElement> {
    public static int d = 73;
    public static int e = 1;
    public static int f = 2;
    public static int g;
    private final Regex a = new Regex("(true|false)");
    private final Regex b = new Regex("[\\-0-9]*.[\\-0-9]*");
    private final Regex c = new Regex("[0-9]*");

    public static int a() {
        return 2;
    }

    public static int b() {
        return 95;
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
    public com.google.gson.JsonElement c(JsonElement src, Type type, JsonSerializationContext jsonSerializationContext) {
        Gson gsonD;
        String string;
        Class<JsonObject> cls;
        JsonNull jsonElement;
        Object objFromJson;
        int i = d;
        if ((i * (e + i)) % f != 0) {
            d = b();
            e = 9;
        }
        Intrinsics.checkNotNullParameter(src, "src");
        if (src instanceof kotlinx.serialization.json.JsonNull) {
            jsonElement = JsonNull.INSTANCE;
        } else if (src instanceof kotlinx.serialization.json.JsonObject) {
            gsonD = l1.d();
            string = src.toString();
            cls = JsonObject.class;
            if (gsonD == null) {
                objFromJson = gsonD.fromJson(string, cls);
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonD, string, cls);
            }
            jsonElement = (com.google.gson.JsonElement) objFromJson;
        } else if (src instanceof JsonArray) {
            gsonD = l1.d();
            string = src.toString();
            cls = com.google.gson.JsonArray.class;
            if (gsonD == null) {
                objFromJson = gsonD.fromJson(string, cls);
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonD, string, cls);
            }
            jsonElement = (com.google.gson.JsonElement) objFromJson;
        } else if (src instanceof JsonPrimitive) {
            boolean isString = ((JsonPrimitive) src).getIsString();
            int i2 = d;
            if (((e + i2) * i2) % f != g) {
                d = b();
                g = 54;
            }
            if (isString) {
                jsonElement = new com.google.gson.JsonPrimitive(((JsonPrimitive) src).getContent());
            } else if (this.a.matches(((JsonPrimitive) src).getContent())) {
                jsonElement = new com.google.gson.JsonPrimitive(Boolean.valueOf(Intrinsics.areEqual(((JsonPrimitive) src).getContent(), "true")));
            } else if (this.c.matches(((JsonPrimitive) src).getContent())) {
                jsonElement = new com.google.gson.JsonPrimitive(Long.valueOf(Long.parseLong(((JsonPrimitive) src).getContent())));
            } else if (this.b.matches(((JsonPrimitive) src).getContent())) {
                Gson gsonD2 = l1.d();
                String content = ((JsonPrimitive) src).getContent();
                jsonElement = (com.google.gson.JsonPrimitive) (gsonD2 == null ? gsonD2.fromJson(content, com.google.gson.JsonPrimitive.class) : GsonInstrumentation.fromJson(gsonD2, content, com.google.gson.JsonPrimitive.class));
            } else {
                s0.a.g("JSON primitive type not recognized. Resulting serialized JSON may be incorrect.", new Object[0]);
                jsonElement = new com.google.gson.JsonPrimitive(((JsonPrimitive) src).getContent());
            }
        } else {
            gsonD = l1.d();
            string = src.toString();
            cls = com.google.gson.JsonElement.class;
            if (gsonD == null) {
                objFromJson = gsonD.fromJson(string, cls);
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonD, string, cls);
            }
            jsonElement = (com.google.gson.JsonElement) objFromJson;
        }
        Intrinsics.checkNotNullExpressionValue(jsonElement, "jsonElement");
        return jsonElement;
    }

    public /* bridge */ /* synthetic */ com.google.gson.JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonElement jsonElement = (JsonElement) obj;
        int i = d;
        int i2 = e;
        if (((i + i2) * i) % f != g) {
            if ((i * (i2 + i)) % a() != 0) {
                d = 49;
                g = b();
            }
            d = b();
            g = b();
        }
        return c(jsonElement, type, jsonSerializationContext);
    }
}
