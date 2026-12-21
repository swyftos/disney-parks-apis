package com.segment.analytics.kotlin.core.utilities;

import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.EventsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0004\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0004\u001a.\u0010\t\u001a\u00020\u0001\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u0002H\nH\u0086\b¢\u0006\u0002\u0010\u000e\u001a7\u0010\t\u001a\u00020\u0001\"\b\b\u0000\u0010\n*\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u0002H\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\u0010¢\u0006\u0002\u0010\u0011\u001a!\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013\u001a\u001c\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0014\u001a\u001c\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u001a\u001a\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016\u001a6\u0010\u0017\u001a\u00020\u0001\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u000b*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u0002H\nH\u0086\b¢\u0006\u0002\u0010\u0019\u001a?\u0010\u0017\u001a\u00020\u0001\"\b\b\u0000\u0010\n*\u00020\u000b*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u0002H\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\u0010¢\u0006\u0002\u0010\u001a\u001a\"\u0010\u0017\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016\u001a.\u0010\u001b\u001a\u00020\u0001\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u0002H\nH\u0086\b¢\u0006\u0002\u0010\u000e\u001a7\u0010\u001b\u001a\u00020\u0001\"\b\b\u0000\u0010\n*\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u0002H\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\u0010¢\u0006\u0002\u0010\u0011\u001a\u001a\u0010\u001b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0012\u0010\u001c\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u0004¨\u0006\u001d"}, d2 = {"disableCloudIntegrations", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "exceptKeys", "", "", "disableIntegration", "integrationName", "enableCloudIntegrations", "enableIntegration", "putInContext", "T", "", "key", "value", "(Lcom/segment/analytics/kotlin/core/BaseEvent;Ljava/lang/String;Ljava/lang/Object;)Lcom/segment/analytics/kotlin/core/BaseEvent;", "serializationStrategy", "Lkotlinx/serialization/SerializationStrategy;", "(Lcom/segment/analytics/kotlin/core/BaseEvent;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)Lcom/segment/analytics/kotlin/core/BaseEvent;", "", "(Lcom/segment/analytics/kotlin/core/BaseEvent;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/segment/analytics/kotlin/core/BaseEvent;", "", "jsonElement", "Lkotlinx/serialization/json/JsonElement;", "putInContextUnderKey", "parentKey", "(Lcom/segment/analytics/kotlin/core/BaseEvent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/segment/analytics/kotlin/core/BaseEvent;", "(Lcom/segment/analytics/kotlin/core/BaseEvent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)Lcom/segment/analytics/kotlin/core/BaseEvent;", "putIntegrations", "removeFromContext", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "EventTransformer")
@SourceDebugExtension({"SMAP\nEventManipulationFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventManipulationFunctions.kt\ncom/segment/analytics/kotlin/core/utilities/EventTransformer\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n53#1:150\n53#1:151\n53#1:152\n28#2,4:153\n28#2,4:157\n28#2,3:161\n28#2,4:164\n31#2:168\n28#2,3:176\n31#2:181\n28#2,3:182\n31#2:187\n540#3:169\n525#3,6:170\n1855#4,2:179\n1855#4,2:185\n*S KotlinDebug\n*F\n+ 1 EventManipulationFunctions.kt\ncom/segment/analytics/kotlin/core/utilities/EventTransformer\n*L\n15#1:150\n23#1:151\n34#1:152\n38#1:153,4\n57#1:157,4\n87#1:161,3\n89#1:164,4\n87#1:168\n121#1:176,3\n121#1:181\n140#1:182,3\n140#1:187\n115#1:169\n115#1:170,6\n124#1:179,2\n143#1:185,2\n*E\n"})
public final class EventTransformer {
    @NotNull
    public static final BaseEvent enableIntegration(@NotNull BaseEvent baseEvent, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "integrationName");
        if (!baseEvent.getIntegrations().containsKey(str)) {
            Boolean bool = Boolean.TRUE;
            Json.Default.getSerializersModule();
            return putIntegrations(baseEvent, str, bool, BooleanSerializer.INSTANCE);
        }
        Boolean bool2 = JsonUtils.getBoolean(baseEvent.getIntegrations(), str);
        if (bool2 == null || bool2.booleanValue()) {
            return baseEvent;
        }
        Boolean bool3 = Boolean.TRUE;
        Json.Default.getSerializersModule();
        return putIntegrations(baseEvent, str, bool3, BooleanSerializer.INSTANCE);
    }

    @NotNull
    public static final BaseEvent disableCloudIntegrations(@NotNull BaseEvent baseEvent, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, BaseEvent.ALL_INTEGRATIONS_KEY, Boolean.FALSE);
        if (list != null) {
            for (String str : list) {
                if (baseEvent.getIntegrations().containsKey(str)) {
                    if (JsonUtils.getBoolean(baseEvent.getIntegrations(), str) != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, str, Boolean.TRUE);
                    } else {
                        Object obj = baseEvent.getIntegrations().get(str);
                        Intrinsics.checkNotNull(obj);
                        jsonObjectBuilder.put(str, (JsonElement) obj);
                    }
                }
            }
        }
        baseEvent.setIntegrations(jsonObjectBuilder.build());
        return baseEvent;
    }

    @NotNull
    public static final BaseEvent enableCloudIntegrations(@NotNull BaseEvent baseEvent, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, BaseEvent.ALL_INTEGRATIONS_KEY, Boolean.TRUE);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, (String) it.next(), Boolean.FALSE);
            }
        }
        baseEvent.setIntegrations(jsonObjectBuilder.build());
        return baseEvent;
    }

    @NotNull
    public static final BaseEvent putInContext(@NotNull BaseEvent baseEvent, @NotNull String str, @NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonUtils.putAll(jsonObjectBuilder, baseEvent.getContext());
        jsonObjectBuilder.put(str, jsonElement);
        baseEvent.setContext(jsonObjectBuilder.build());
        return baseEvent;
    }

    @NotNull
    public static final BaseEvent putIntegrations(@NotNull BaseEvent baseEvent, @NotNull String str, @NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonUtils.putAll(jsonObjectBuilder, baseEvent.getIntegrations());
        jsonObjectBuilder.put(str, jsonElement);
        baseEvent.setIntegrations(jsonObjectBuilder.build());
        return baseEvent;
    }

    @NotNull
    public static final BaseEvent disableIntegration(@NotNull BaseEvent baseEvent, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "integrationName");
        Boolean bool = Boolean.FALSE;
        Json.Default.getSerializersModule();
        return putIntegrations(baseEvent, str, bool, BooleanSerializer.INSTANCE);
    }

    @NotNull
    public static final <T> BaseEvent putIntegrations(@NotNull BaseEvent baseEvent, @NotNull String str, @NotNull T t, @NotNull SerializationStrategy<? super T> serializationStrategy) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        return putIntegrations(baseEvent, str, Json.Default.encodeToJsonElement(serializationStrategy, t));
    }

    public static final /* synthetic */ <T> BaseEvent putIntegrations(BaseEvent baseEvent, String str, T t) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        SerializersModule serializersModule = Json.Default.getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return putIntegrations(baseEvent, str, t, SerializersKt.serializer(serializersModule, (KType) null));
    }

    @NotNull
    public static final BaseEvent putInContext(@NotNull BaseEvent baseEvent, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return putInContext(baseEvent, str, (JsonElement) JsonElementKt.JsonPrimitive(str2));
    }

    @NotNull
    public static final BaseEvent putInContext(@NotNull BaseEvent baseEvent, @NotNull String str, @Nullable Number number) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return putInContext(baseEvent, str, (JsonElement) JsonElementKt.JsonPrimitive(number));
    }

    @NotNull
    public static final BaseEvent putInContext(@NotNull BaseEvent baseEvent, @NotNull String str, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return putInContext(baseEvent, str, (JsonElement) JsonElementKt.JsonPrimitive(bool));
    }

    @NotNull
    public static final <T> BaseEvent putInContext(@NotNull BaseEvent baseEvent, @NotNull String str, @NotNull T t, @NotNull SerializationStrategy<? super T> serializationStrategy) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        return putInContext(baseEvent, str, Json.Default.encodeToJsonElement(serializationStrategy, t));
    }

    public static final /* synthetic */ <T> BaseEvent putInContext(BaseEvent baseEvent, String str, T t) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        SerializersModule serializersModule = Json.Default.getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return putInContext(baseEvent, str, t, SerializersKt.serializer(serializersModule, (KType) null));
    }

    @NotNull
    public static final BaseEvent putInContextUnderKey(@NotNull BaseEvent baseEvent, @NotNull String str, @NotNull String str2, @NotNull JsonElement jsonElement) {
        JsonObject emptyJsonObject;
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentKey");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        JsonElement jsonElement2 = (JsonElement) baseEvent.getContext().get(str);
        if (jsonElement2 == null || (emptyJsonObject = JsonUtils.getSafeJsonObject(jsonElement2)) == null) {
            emptyJsonObject = EventsKt.getEmptyJsonObject();
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonUtils.putAll(jsonObjectBuilder, baseEvent.getContext());
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonUtils.putAll(jsonObjectBuilder2, emptyJsonObject);
        jsonObjectBuilder2.put(str2, jsonElement);
        jsonObjectBuilder.put(str, jsonObjectBuilder2.build());
        baseEvent.setContext(jsonObjectBuilder.build());
        return baseEvent;
    }

    @NotNull
    public static final <T> BaseEvent putInContextUnderKey(@NotNull BaseEvent baseEvent, @NotNull String str, @NotNull String str2, @NotNull T t, @NotNull SerializationStrategy<? super T> serializationStrategy) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentKey");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        return putInContextUnderKey(baseEvent, str, str2, Json.Default.encodeToJsonElement(serializationStrategy, t));
    }

    public static final /* synthetic */ <T> BaseEvent putInContextUnderKey(BaseEvent baseEvent, String str, String str2, T t) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentKey");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        SerializersModule serializersModule = Json.Default.getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return putInContextUnderKey(baseEvent, str, str2, t, SerializersKt.serializer(serializersModule, (KType) null));
    }

    @NotNull
    public static final BaseEvent removeFromContext(@NotNull BaseEvent baseEvent, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonObject context = baseEvent.getContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : context.entrySet()) {
            if (!Intrinsics.areEqual((String) entry.getKey(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        baseEvent.setContext(new JsonObject(linkedHashMap));
        return baseEvent;
    }

    public static /* synthetic */ BaseEvent disableCloudIntegrations$default(BaseEvent baseEvent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return disableCloudIntegrations(baseEvent, list);
    }

    public static /* synthetic */ BaseEvent enableCloudIntegrations$default(BaseEvent baseEvent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return enableCloudIntegrations(baseEvent, list);
    }
}
