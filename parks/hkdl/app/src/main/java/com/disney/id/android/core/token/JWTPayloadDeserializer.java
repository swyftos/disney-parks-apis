package com.disney.id.android.core.token;

import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/id/android/core/token/JWTPayloadDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/id/android/core/token/JWT$Payload;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/google/gson/JsonDeserializationContext;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJWTPayloadDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JWTPayloadDeserializer.kt\ncom/disney/id/android/core/token/JWTPayloadDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1#2:116\n774#3:117\n865#3,2:118\n*S KotlinDebug\n*F\n+ 1 JWTPayloadDeserializer.kt\ncom/disney/id/android/core/token/JWTPayloadDeserializer\n*L\n78#1:117\n78#1:118,2\n*E\n"})
public final class JWTPayloadDeserializer implements JsonDeserializer<JWT.Payload> {
    public static final int $stable = 0;
    private static final Type STRING_LIST_TYPE = new TypeToken<List<? extends String>>() { // from class: com.disney.id.android.core.token.JWTPayloadDeserializer$Companion$STRING_LIST_TYPE$1
    }.getType();

    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public JWT.Payload m128deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        List listListOf;
        List list;
        List list2;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        JsonObject asJsonObject = json.getAsJsonObject();
        if (asJsonObject.has("aud") && !asJsonObject.get("aud").isJsonNull() && asJsonObject.get("aud").isJsonArray()) {
            listListOf = (List) context.deserialize(asJsonObject.get("aud"), STRING_LIST_TYPE);
            Intrinsics.checkNotNull(listListOf);
            list = !listListOf.isEmpty() ? listListOf : null;
        } else if (asJsonObject.has("aud") && !asJsonObject.get("aud").isJsonNull() && asJsonObject.get("aud").isJsonPrimitive()) {
            String asString = asJsonObject.get("aud").getAsString();
            Intrinsics.checkNotNull(asString);
            if (asString.length() > 0) {
                listListOf = CollectionsKt.listOf(asString);
            }
        }
        if (asJsonObject.has("scp") && !asJsonObject.get("scp").isJsonNull() && asJsonObject.get("scp").isJsonArray()) {
            List list3 = (List) context.deserialize(asJsonObject.get("scp"), STRING_LIST_TYPE);
            Intrinsics.checkNotNull(list3);
            if (list3.isEmpty()) {
                list2 = null;
            } else {
                list2 = list3;
            }
        } else if (asJsonObject.has("scp") && !asJsonObject.get("scp").isJsonNull() && asJsonObject.get("scp").isJsonPrimitive()) {
            String asString2 = asJsonObject.get("scp").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            List listSplit = new Regex("\\s+").split(StringsKt.trim(asString2).toString(), 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                list2 = null;
            } else {
                list2 = arrayList;
            }
        } else {
            list2 = null;
        }
        JsonElement jsonElement = asJsonObject.get("sub");
        String asString3 = jsonElement != null ? jsonElement.getAsString() : null;
        List list4 = asJsonObject.has("amr") ? (List) context.deserialize(asJsonObject.get("amr"), new TypeToken<List<? extends String>>() { // from class: com.disney.id.android.core.token.JWTPayloadDeserializer.deserialize.1
        }.getType()) : null;
        JsonElement jsonElement2 = asJsonObject.get("iss");
        String asString4 = jsonElement2 != null ? jsonElement2.getAsString() : null;
        JsonElement jsonElement3 = asJsonObject.get(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
        String asString5 = jsonElement3 != null ? jsonElement3.getAsString() : null;
        JsonElement jsonElement4 = asJsonObject.get("sid");
        String asString6 = jsonElement4 != null ? jsonElement4.getAsString() : null;
        List list5 = asJsonObject.has("acr") ? (List) context.deserialize(asJsonObject.get("acr"), new TypeToken<List<? extends String>>() { // from class: com.disney.id.android.core.token.JWTPayloadDeserializer.deserialize.2
        }.getType()) : null;
        JsonElement jsonElement5 = asJsonObject.get("auth_time");
        Long lValueOf = jsonElement5 != null ? Long.valueOf(jsonElement5.getAsLong()) : null;
        JsonElement jsonElement6 = asJsonObject.get("exp");
        Long lValueOf2 = jsonElement6 != null ? Long.valueOf(jsonElement6.getAsLong()) : null;
        JsonElement jsonElement7 = asJsonObject.get("jti");
        String asString7 = jsonElement7 != null ? jsonElement7.getAsString() : null;
        JsonElement jsonElement8 = asJsonObject.get("iat");
        return new JWT.Payload(asString3, list4, asString4, asString5, asString6, list, list2, list5, lValueOf, lValueOf2, asString7, jsonElement8 != null ? Long.valueOf(jsonElement8.getAsLong()) : null);
    }
}
