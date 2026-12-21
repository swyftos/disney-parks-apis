package com.segment.analytics.kotlin.core.utilities;

import com.segment.analytics.kotlin.core.AliasEvent;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.GroupEvent;
import com.segment.analytics.kotlin.core.IdentifyEvent;
import com.segment.analytics.kotlin.core.ScreenEvent;
import com.segment.analytics.kotlin.core.TrackEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010&\n\u0002\b\u0004\u001a-\u0010\u001c\u001a\n\u0012\u0004\u0012\u0002H\u001d\u0018\u00010\n\"\n\b\u0000\u0010\u001d\u0018\u0001*\u00020\t2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u001d0\bH\u0086\b\u001a.\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u001e\u0010!\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00110#\u0012\u0004\u0012\u00020%0\"\u001a\u0019\u0010&\u001a\u0004\u0018\u00010'*\u00020\u00152\u0006\u0010(\u001a\u00020$¢\u0006\u0002\u0010)\u001a\u0019\u0010*\u001a\u0004\u0018\u00010+*\u00020\u00152\u0006\u0010(\u001a\u00020$¢\u0006\u0002\u0010,\u001a\u0019\u0010-\u001a\u0004\u0018\u00010.*\u00020\u00152\u0006\u0010(\u001a\u00020$¢\u0006\u0002\u0010/\u001a\u0019\u00100\u001a\u0004\u0018\u000101*\u00020\u00152\u0006\u0010(\u001a\u00020$¢\u0006\u0002\u00102\u001a(\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0018\u000104*\u00020\u00152\u0006\u0010(\u001a\u00020$\u001a\u0014\u00105\u001a\u0004\u0018\u00010$*\u00020\u00152\u0006\u0010(\u001a\u00020$\u001a\u001a\u00106\u001a\n\u0012\u0004\u0012\u00020$\u0018\u000107*\u00020\u00152\u0006\u0010(\u001a\u00020$\u001aZ\u00108\u001a\u00020\u0010*\u00020\u00102\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0\u00072:\b\u0002\u0010:\u001a4\u0012\u0013\u0012\u00110$¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0011\u0018\u00010;\u001aZ\u00108\u001a\u00020\u0015*\u00020\u00152\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0\u00072:\b\u0002\u0010:\u001a4\u0012\u0013\u0012\u00110$¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0011\u0018\u00010;\u001a\u0012\u0010>\u001a\u00020%*\u00020?2\u0006\u0010@\u001a\u00020\u0015\u001a\u001e\u0010A\u001a\u0004\u0018\u00010\u0011*\u00020?2\u0006\u0010(\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010B\u001a)\u0010C\u001a\u00020%*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00110#2\u0006\u0010(\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020'H\u0086\u0002\u001a)\u0010C\u001a\u00020%*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00110#2\u0006\u0010(\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020DH\u0086\u0002\u001a+\u0010C\u001a\u00020%*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00110#2\u0006\u0010(\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010$H\u0086\u0002\u001a\f\u0010E\u001a\u0004\u0018\u00010F*\u00020\u0015\u001a\u0012\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t04*\u00020\u0010\u001a\f\u0010G\u001a\u0004\u0018\u00010\t*\u00020\u0011\u001a\u0018\u0010G\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007*\u00020\u0015\u001a\f\u0010G\u001a\u0004\u0018\u00010\t*\u00020\u0019\u001a\n\u0010H\u001a\u00020\u0011*\u00020\t\u001a\u0015\u0010H\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\t0I¢\u0006\u0002\u0010J\u001a\u0016\u0010H\u001a\u00020\u0011*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0K\u001a\u001c\u0010H\u001a\u00020\u0011*\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0L\u001a\u0010\u0010H\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\t0M\u001a\u0016\u0010H\u001a\u00020\u0011*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0N\u001a\u0016\u0010H\u001a\u00020\u0011*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u0007\u001a\u001e\u0010O\u001a\u00020\u0015*\u00020\u00152\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0\"\u001a\u001e\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\"\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"3\u0010\u0006\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\n0\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u0019*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006R"}, d2 = {"EncodeDefaultsJson", "Lkotlinx/serialization/json/Json;", "getEncodeDefaultsJson", "()Lkotlinx/serialization/json/Json;", "LenientJson", "getLenientJson", "primitiveSerializers", "", "Lkotlin/reflect/KClass;", "", "Lkotlinx/serialization/KSerializer;", "getPrimitiveSerializers$annotations", "()V", "getPrimitiveSerializers", "()Ljava/util/Map;", "safeJsonArray", "Lkotlinx/serialization/json/JsonArray;", "Lkotlinx/serialization/json/JsonElement;", "getSafeJsonArray", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;", "safeJsonObject", "Lkotlinx/serialization/json/JsonObject;", "getSafeJsonObject", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonObject;", "safeJsonPrimitive", "Lkotlinx/serialization/json/JsonPrimitive;", "getSafeJsonPrimitive", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;", "serializerFor", "T", "value", "updateJsonObject", "jsonObject", "closure", "Lkotlin/Function1;", "", "", "", "getBoolean", "", "key", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "getDouble", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Double;", "getInt", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "getLong", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;", "getMapList", "", "getString", "getStringSet", "", "mapTransform", "keyMapper", "valueTransform", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "putAll", "Lkotlinx/serialization/json/JsonObjectBuilder;", "obj", "putUndefinedIfNull", "", "set", "", "toBaseEvent", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "toContent", "toJsonElement", "", "([Ljava/lang/Object;)Lkotlinx/serialization/json/JsonArray;", "Lkotlin/Pair;", "Lkotlin/Triple;", "", "", "transformKeys", "transform", "transformValues", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "JsonUtils")
@SourceDebugExtension({"SMAP\nJSON.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSON.kt\ncom/segment/analytics/kotlin/core/utilities/JsonUtils\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,442:1\n260#1,2:522\n442#2:443\n392#2:444\n457#2:486\n403#2:487\n442#2:492\n392#2:493\n1238#3,4:445\n1549#3:449\n1620#3,3:450\n1549#3:455\n1620#3,3:456\n800#3,11:459\n1549#3:470\n1620#3,3:471\n1855#3,2:483\n1238#3,4:488\n1238#3,4:494\n215#4,2:453\n215#4,2:477\n28#5,3:474\n31#5:479\n51#5,3:480\n54#5:485\n28#5,4:498\n51#5,4:502\n51#5,4:506\n28#5,4:510\n28#5,4:514\n28#5,4:518\n*S KotlinDebug\n*F\n+ 1 JSON.kt\ncom/segment/analytics/kotlin/core/utilities/JsonUtils\n*L\n423#1:522,2\n84#1:443\n84#1:444\n196#1:486\n196#1:487\n201#1:492\n201#1:493\n84#1:445,4\n89#1:449\n89#1:450,3\n135#1:455\n135#1:456,3\n140#1:459,11\n140#1:470\n140#1:471,3\n182#1:483,2\n196#1:488,4\n201#1:494,4\n105#1:453,2\n149#1:477,2\n147#1:474,3\n147#1:479\n180#1:480,3\n180#1:485\n269#1:498,4\n285#1:502,4\n304#1:506,4\n322#1:510,4\n336#1:514,4\n350#1:518,4\n*E\n"})
public final class JsonUtils {
    private static final Json EncodeDefaultsJson = JsonKt.Json$default((Json) null, new Function1() { // from class: com.segment.analytics.kotlin.core.utilities.JsonUtils$EncodeDefaultsJson$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JsonBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
            jsonBuilder.setEncodeDefaults(true);
        }
    }, 1, (Object) null);
    private static final Json LenientJson = JsonKt.Json$default((Json) null, new Function1() { // from class: com.segment.analytics.kotlin.core.utilities.JsonUtils$LenientJson$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JsonBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
            jsonBuilder.setIgnoreUnknownKeys(true);
            jsonBuilder.setLenient(true);
        }
    }, 1, (Object) null);
    private static final Map primitiveSerializers = MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(String.class), BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(Character.TYPE), BuiltinSerializersKt.serializer(CharCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(char[].class), BuiltinSerializersKt.CharArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Double.TYPE), BuiltinSerializersKt.serializer(DoubleCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(double[].class), BuiltinSerializersKt.DoubleArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Float.TYPE), BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(float[].class), BuiltinSerializersKt.FloatArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Long.TYPE), BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(long[].class), BuiltinSerializersKt.LongArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Integer.TYPE), BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(int[].class), BuiltinSerializersKt.IntArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Short.TYPE), BuiltinSerializersKt.serializer(ShortCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(short[].class), BuiltinSerializersKt.ShortArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Byte.TYPE), BuiltinSerializersKt.serializer(ByteCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(byte[].class), BuiltinSerializersKt.ByteArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Boolean.TYPE), BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(boolean[].class), BuiltinSerializersKt.BooleanArraySerializer()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Unit.class), BuiltinSerializersKt.serializer(Unit.INSTANCE)), TuplesKt.to(Reflection.getOrCreateKotlinClass(UInt.class), BuiltinSerializersKt.serializer(UInt.Companion)), TuplesKt.to(Reflection.getOrCreateKotlinClass(ULong.class), BuiltinSerializersKt.serializer(ULong.Companion)), TuplesKt.to(Reflection.getOrCreateKotlinClass(UByte.class), BuiltinSerializersKt.serializer(UByte.Companion)), TuplesKt.to(Reflection.getOrCreateKotlinClass(UShort.class), BuiltinSerializersKt.serializer(UShort.Companion)));

    public static /* synthetic */ void getPrimitiveSerializers$annotations() {
    }

    @NotNull
    public static final JsonObject mapTransform(@NotNull JsonObject jsonObject, @NotNull Map<String, String> map, @Nullable Function2<? super String, ? super JsonElement, ? extends JsonElement> function2) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(map, "keyMapper");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String str = (String) entry.getKey();
            JsonObject jsonObjectMapTransform = (JsonElement) entry.getValue();
            String str2 = map.get(str);
            if (str2 != null) {
                str = str2;
            }
            if (jsonObjectMapTransform instanceof JsonObject) {
                jsonObjectMapTransform = mapTransform(jsonObjectMapTransform, map, function2);
            } else if (jsonObjectMapTransform instanceof JsonArray) {
                jsonObjectMapTransform = mapTransform((JsonArray) jsonObjectMapTransform, map, function2);
            }
            if (!(jsonObjectMapTransform instanceof JsonObject) && function2 != null) {
                jsonObjectMapTransform = (JsonElement) function2.invoke(str, jsonObjectMapTransform);
            }
            jsonObjectBuilder.put(str, jsonObjectMapTransform);
        }
        return jsonObjectBuilder.build();
    }

    @NotNull
    public static final JsonElement toJsonElement(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof JsonElement) {
                jsonObjectBuilder.put(key, (JsonElement) value);
            } else {
                jsonObjectBuilder.put(key, toJsonElement(value));
            }
        }
        return jsonObjectBuilder.build();
    }

    @NotNull
    public static final Json getEncodeDefaultsJson() {
        return EncodeDefaultsJson;
    }

    @NotNull
    public static final Json getLenientJson() {
        return LenientJson;
    }

    @Nullable
    public static final JsonPrimitive getSafeJsonPrimitive(@NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonPrimitive) {
            return (JsonPrimitive) jsonElement;
        }
        return null;
    }

    @NotNull
    public static final JsonArray mapTransform(@NotNull JsonArray jsonArray, @NotNull Map<String, String> map, @Nullable Function2<? super String, ? super JsonElement, ? extends JsonElement> function2) {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        Intrinsics.checkNotNullParameter(map, "keyMapper");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonObject jsonObjectMapTransform = (JsonElement) it.next();
            if (jsonObjectMapTransform instanceof JsonObject) {
                jsonObjectMapTransform = mapTransform(jsonObjectMapTransform, map, function2);
            } else if (jsonObjectMapTransform instanceof JsonArray) {
                jsonObjectMapTransform = mapTransform((JsonArray) jsonObjectMapTransform, map, function2);
            }
            jsonArrayBuilder.add(jsonObjectMapTransform);
        }
        return jsonArrayBuilder.build();
    }

    @NotNull
    public static final JsonArray toJsonElement(@NotNull Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (Object obj : collection) {
            if (obj instanceof JsonElement) {
                jsonArrayBuilder.add((JsonElement) obj);
            } else {
                jsonArrayBuilder.add(toJsonElement(obj));
            }
        }
        return jsonArrayBuilder.build();
    }

    @NotNull
    public static final JsonArray toJsonElement(@NotNull Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (Object obj : objArr) {
            if (obj instanceof JsonElement) {
                jsonArrayBuilder.add((JsonElement) obj);
            } else {
                jsonArrayBuilder.add(toJsonElement(obj));
            }
        }
        return jsonArrayBuilder.build();
    }

    @Nullable
    public static final JsonObject getSafeJsonObject(@NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonObject) {
            return (JsonObject) jsonElement;
        }
        return null;
    }

    @Nullable
    public static final JsonArray getSafeJsonArray(@NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonArray) {
            return (JsonArray) jsonElement;
        }
        return null;
    }

    @Nullable
    public static final Object toContent(@NotNull JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive);
        if (booleanOrNull != null) {
            return booleanOrNull;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
        if (intOrNull != null) {
            return Integer.valueOf(intOrNull.intValue());
        }
        Long longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
        if (longOrNull != null) {
            return Long.valueOf(longOrNull.longValue());
        }
        Double doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive);
        if (doubleOrNull != null) {
            return Double.valueOf(doubleOrNull.doubleValue());
        }
        return JsonElementKt.getContentOrNull(jsonPrimitive);
    }

    @Nullable
    public static final Object toContent(@NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonPrimitive) {
            return toContent((JsonPrimitive) jsonElement);
        }
        if (jsonElement instanceof JsonObject) {
            return toContent((JsonObject) jsonElement);
        }
        if (jsonElement instanceof JsonArray) {
            return toContent((JsonArray) jsonElement);
        }
        return null;
    }

    @Nullable
    public static final JsonElement putUndefinedIfNull(@NotNull JsonObjectBuilder jsonObjectBuilder, @NotNull String str, @Nullable CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (charSequence == null || charSequence.length() == 0) {
            return JsonElementBuildersKt.put(jsonObjectBuilder, str, "undefined");
        }
        return JsonElementBuildersKt.put(jsonObjectBuilder, str, charSequence.toString());
    }

    @Nullable
    public static final Boolean getBoolean(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonPrimitive safeJsonPrimitive;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonPrimitive = getSafeJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getBooleanOrNull(safeJsonPrimitive);
    }

    @Nullable
    public static final String getString(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonPrimitive safeJsonPrimitive;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonPrimitive = getSafeJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getContentOrNull(safeJsonPrimitive);
    }

    @Nullable
    public static final Double getDouble(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonPrimitive safeJsonPrimitive;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonPrimitive = getSafeJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getDoubleOrNull(safeJsonPrimitive);
    }

    @Nullable
    public static final Integer getInt(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonPrimitive safeJsonPrimitive;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonPrimitive = getSafeJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getIntOrNull(safeJsonPrimitive);
    }

    @Nullable
    public static final Long getLong(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonPrimitive safeJsonPrimitive;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonPrimitive = getSafeJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getLongOrNull(safeJsonPrimitive);
    }

    @Nullable
    public static final Set<String> getStringSet(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonArray safeJsonArray;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonArray = getSafeJsonArray(jsonElement)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(safeJsonArray, 10));
        Iterator it = safeJsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(toContent((JsonElement) it.next())));
        }
        return CollectionsKt.toSet(arrayList);
    }

    @Nullable
    public static final List<Map<String, Object>> getMapList(@NotNull JsonObject jsonObject, @NotNull String str) {
        JsonArray safeJsonArray;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement == null || (safeJsonArray = getSafeJsonArray(jsonElement)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : safeJsonArray) {
            if (obj instanceof JsonObject) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(toContent(JsonElementKt.getJsonObject((JsonObject) it.next())));
        }
        return arrayList2;
    }

    public static /* synthetic */ JsonObject mapTransform$default(JsonObject jsonObject, Map map, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        return mapTransform(jsonObject, (Map<String, String>) map, (Function2<? super String, ? super JsonElement, ? extends JsonElement>) function2);
    }

    public static /* synthetic */ JsonArray mapTransform$default(JsonArray jsonArray, Map map, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        return mapTransform(jsonArray, (Map<String, String>) map, (Function2<? super String, ? super JsonElement, ? extends JsonElement>) function2);
    }

    @NotNull
    public static final JsonObject updateJsonObject(@NotNull JsonObject jsonObject, @NotNull Function1<? super Map<String, JsonElement>, Unit> function1) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(function1, "closure");
        Map mutableMap = MapsKt.toMutableMap(jsonObject);
        function1.invoke(mutableMap);
        return new JsonObject(mutableMap);
    }

    public static final void set(@NotNull Map<String, JsonElement> map, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (str2 == null) {
            map.remove(str);
        } else {
            map.put(str, JsonElementKt.JsonPrimitive(str2));
        }
    }

    public static final void set(@NotNull Map<String, JsonElement> map, @NotNull String str, @NotNull Number number) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(number, "value");
        map.put(str, JsonElementKt.JsonPrimitive(number));
    }

    public static final void set(@NotNull Map<String, JsonElement> map, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        map.put(str, JsonElementKt.JsonPrimitive(Boolean.valueOf(z)));
    }

    @NotNull
    public static final Map<KClass<? extends Object>, KSerializer<? extends Object>> getPrimitiveSerializers() {
        return primitiveSerializers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T> KSerializer<T> serializerFor(KClass<? extends T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "value");
        KSerializer<? extends Object> kSerializer = getPrimitiveSerializers().get(kClass);
        if (kSerializer == null) {
            return null;
        }
        return kSerializer;
    }

    @NotNull
    public static final JsonElement toJsonElement(@NotNull Pair<? extends Object, ? extends Object> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        JsonElement jsonElement = toJsonElement(pair.getFirst());
        JsonElement jsonElement2 = toJsonElement(pair.getSecond());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("first", jsonElement);
        jsonObjectBuilder.put("second", jsonElement2);
        return jsonObjectBuilder.build();
    }

    @NotNull
    public static final JsonElement toJsonElement(@NotNull Triple<? extends Object, ? extends Object, ? extends Object> triple) {
        Intrinsics.checkNotNullParameter(triple, "<this>");
        JsonElement jsonElement = toJsonElement(triple.getFirst());
        JsonElement jsonElement2 = toJsonElement(triple.getSecond());
        JsonElement jsonElement3 = toJsonElement(triple.getThird());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("first", jsonElement);
        jsonObjectBuilder.put("second", jsonElement2);
        jsonObjectBuilder.put("third", jsonElement3);
        return jsonObjectBuilder.build();
    }

    @NotNull
    public static final JsonElement toJsonElement(@NotNull Map.Entry<? extends Object, ? extends Object> entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        JsonElement jsonElement = toJsonElement(entry.getKey());
        JsonElement jsonElement2 = toJsonElement(entry.getValue());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("key", jsonElement);
        jsonObjectBuilder.put("value", jsonElement2);
        return jsonObjectBuilder.build();
    }

    @NotNull
    public static final JsonElement toJsonElement(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Map) {
            return toJsonElement((Map<String, ? extends Object>) obj);
        }
        if (obj instanceof Object[]) {
            return toJsonElement((Object[]) obj);
        }
        if (obj instanceof Collection) {
            return toJsonElement((Collection<? extends Object>) obj);
        }
        if (obj instanceof Pair) {
            return toJsonElement((Pair<? extends Object, ? extends Object>) obj);
        }
        if (obj instanceof Triple) {
            return toJsonElement((Triple<? extends Object, ? extends Object, ? extends Object>) obj);
        }
        if (obj instanceof Map.Entry) {
            return toJsonElement((Map.Entry<? extends Object, ? extends Object>) obj);
        }
        SerializationStrategy serializationStrategy = (KSerializer) getPrimitiveSerializers().get(Reflection.getOrCreateKotlinClass(obj.getClass()));
        if (serializationStrategy == null) {
            serializationStrategy = null;
        } else {
            Intrinsics.checkNotNull(serializationStrategy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.segment.analytics.kotlin.core.utilities.JsonUtils.serializerFor>");
        }
        if (serializationStrategy != null) {
            return Json.Default.encodeToJsonElement(serializationStrategy, obj);
        }
        return JsonNull.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final BaseEvent toBaseEvent(@NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        String string = getString(jsonObject, "type");
        if (string != null) {
            switch (string.hashCode()) {
                case -907689876:
                    if (string.equals("screen")) {
                        return (BaseEvent) LenientJson.decodeFromJsonElement(ScreenEvent.INSTANCE.serializer(), jsonObject);
                    }
                    break;
                case -135762164:
                    if (string.equals("identify")) {
                        return (BaseEvent) LenientJson.decodeFromJsonElement(IdentifyEvent.INSTANCE.serializer(), jsonObject);
                    }
                    break;
                case 92902992:
                    if (string.equals("alias")) {
                        return (BaseEvent) LenientJson.decodeFromJsonElement(AliasEvent.INSTANCE.serializer(), jsonObject);
                    }
                    break;
                case 98629247:
                    if (string.equals("group")) {
                        return (BaseEvent) LenientJson.decodeFromJsonElement(GroupEvent.INSTANCE.serializer(), jsonObject);
                    }
                    break;
                case 110621003:
                    if (string.equals("track")) {
                        return (BaseEvent) LenientJson.decodeFromJsonElement(TrackEvent.INSTANCE.serializer(), jsonObject);
                    }
                    break;
            }
        }
        return null;
    }

    @NotNull
    public static final Map<String, Object> toContent(@NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject.size()));
        for (Map.Entry entry : jsonObject.entrySet()) {
            linkedHashMap.put(entry.getKey(), toContent((JsonElement) entry.getValue()));
        }
        return linkedHashMap;
    }

    @NotNull
    public static final JsonObject transformValues(@NotNull JsonObject jsonObject, @NotNull Function1<? super JsonElement, ? extends JsonElement> function1) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject.size()));
        for (Map.Entry entry : jsonObject.entrySet()) {
            linkedHashMap.put(entry.getKey(), (JsonElement) function1.invoke(entry.getValue()));
        }
        return new JsonObject(linkedHashMap);
    }

    @NotNull
    public static final List<Object> toContent(@NotNull JsonArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(toContent((JsonElement) it.next()));
        }
        return arrayList;
    }

    public static final void putAll(@NotNull JsonObjectBuilder jsonObjectBuilder, @NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        Intrinsics.checkNotNullParameter(jsonObject, "obj");
        for (Map.Entry entry : jsonObject.entrySet()) {
            jsonObjectBuilder.put((String) entry.getKey(), (JsonElement) entry.getValue());
        }
    }

    @NotNull
    public static final JsonObject transformKeys(@NotNull JsonObject jsonObject, @NotNull Function1<? super String, String> function1) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject.size()));
        for (Map.Entry entry : jsonObject.entrySet()) {
            linkedHashMap.put((String) function1.invoke(entry.getKey()), entry.getValue());
        }
        return new JsonObject(linkedHashMap);
    }
}
