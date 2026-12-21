package com.disney.ix.sdk.api.core.serializer;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SerializerExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\u000e\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u0001H\u0000\u001a\u0015\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u0007H\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0002*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0000\u001a\u0018\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\b*\u00020\u0002H\u0000\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\f"}, d2 = {"toAny", "", "Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonPrimitive;", "toJsonElement", "", "([Ljava/lang/Object;)Lkotlinx/serialization/json/JsonElement;", "", "", "toMap", "", "toNullableAny", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSerializerExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializerExtensions.kt\ncom/disney/ix/sdk/api/core/serializer/SerializerExtensionsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n215#2,2:81\n125#2:91\n152#2,3:92\n135#2,9:99\n215#2:108\n216#2:110\n144#2:111\n1549#3:83\n1620#3,3:84\n1549#3:95\n1620#3,3:96\n11065#4:87\n11400#4,3:88\n1#5:109\n*S KotlinDebug\n*F\n+ 1 SerializerExtensions.kt\ncom/disney/ix/sdk/api/core/serializer/SerializerExtensionsKt\n*L\n34#1:81,2\n48#1:91\n48#1:92,3\n62#1:99,9\n62#1:108\n62#1:110\n62#1:111\n41#1:83\n41#1:84,3\n49#1:95\n49#1:96,3\n43#1:87\n43#1:88,3\n62#1:109\n*E\n"})
public final class SerializerExtensionsKt {
    public static final JsonElement toJsonElement(Object obj) {
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        if (obj instanceof Map) {
            return toJsonElement((Map<?, ?>) obj);
        }
        if (obj instanceof Collection) {
            return toJsonElement((Collection<?>) obj);
        }
        if (obj instanceof byte[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((byte[]) obj));
        }
        if (obj instanceof char[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((char[]) obj));
        }
        if (obj instanceof short[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((short[]) obj));
        }
        if (obj instanceof int[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((int[]) obj));
        }
        if (obj instanceof long[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((long[]) obj));
        }
        if (obj instanceof float[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((float[]) obj));
        }
        if (obj instanceof double[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((double[]) obj));
        }
        if (obj instanceof boolean[]) {
            return toJsonElement((Collection<?>) ArraysKt.toList((boolean[]) obj));
        }
        if (obj instanceof Object[]) {
            return toJsonElement((Object[]) obj);
        }
        if (obj instanceof Boolean) {
            return JsonElementKt.JsonPrimitive((Boolean) obj);
        }
        if (obj instanceof Number) {
            return JsonElementKt.JsonPrimitive((Number) obj);
        }
        if (obj instanceof String) {
            return JsonElementKt.JsonPrimitive((String) obj);
        }
        if (obj instanceof Enum) {
            return JsonElementKt.JsonPrimitive(obj.toString());
        }
        throw new IllegalStateException("Can't serialize unknown type: " + obj);
    }

    public static final JsonElement toJsonElement(Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put(key, toJsonElement(value));
        }
        return new JsonObject(linkedHashMap);
    }

    public static final JsonElement toJsonElement(Collection<?> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<?> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(toJsonElement(it.next()));
        }
        return new JsonArray(arrayList);
    }

    public static final Object toAny(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonPrimitive) {
            return toAny((JsonPrimitive) jsonElement);
        }
        if (!(jsonElement instanceof JsonObject)) {
            if (jsonElement instanceof JsonArray) {
                Iterable iterable = (Iterable) jsonElement;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(toAny((JsonElement) it.next()));
                }
                return arrayList;
            }
            throw new NoWhenBranchMatchedException();
        }
        Map map = (Map) jsonElement;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList2.add(TuplesKt.to(entry.getKey(), toNullableAny((JsonElement) entry.getValue())));
        }
        return MapsKt.toMap(arrayList2);
    }

    public static final Object toNullableAny(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonPrimitive ? true : jsonElement instanceof JsonObject ? true : jsonElement instanceof JsonArray) {
            return toAny(jsonElement);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Map<String, Object> toMap(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (!(jsonElement instanceof JsonObject)) {
            throw new IllegalStateException("Not supported");
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) jsonElement).entrySet()) {
            Object nullableAny = toNullableAny((JsonElement) entry.getValue());
            Pair pair = nullableAny == null ? null : TuplesKt.to(entry.getKey(), nullableAny);
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public static final Object toAny(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive.isString()) {
            return jsonPrimitive.getContent();
        }
        if (StringsKt.equals(jsonPrimitive.getContent(), "true", true)) {
            return Boolean.TRUE;
        }
        if (StringsKt.equals(jsonPrimitive.getContent(), "false", true)) {
            return Boolean.FALSE;
        }
        if (StringsKt.toIntOrNull(jsonPrimitive.getContent()) != null) {
            return Integer.valueOf(Integer.parseInt(jsonPrimitive.getContent()));
        }
        if (StringsKt.toDoubleOrNull(jsonPrimitive.getContent()) != null) {
            return Double.valueOf(Double.parseDouble(jsonPrimitive.getContent()));
        }
        if (StringsKt.toLongOrNull(jsonPrimitive.getContent()) != null) {
            return Long.valueOf(Long.parseLong(jsonPrimitive.getContent()));
        }
        throw new IllegalStateException("Unable to convert primitive");
    }

    public static final JsonElement toJsonElement(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(toJsonElement(obj));
        }
        return new JsonArray(arrayList);
    }
}
