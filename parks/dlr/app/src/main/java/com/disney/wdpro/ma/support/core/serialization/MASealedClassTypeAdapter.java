package com.disney.wdpro.ma.support.core.serialization;

import com.disney.wdpro.opp.dine.common.AnalyticsLinkCategory;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007H\u0002J\u0017\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u0017*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0007H\u0002J \u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/core/serialization/MASealedClassTypeAdapter;", "T", OppStringUtils.EMPTY_STRING, "Lcom/google/gson/TypeAdapter;", "typeFieldName", OppStringUtils.EMPTY_STRING, "sealedClass", "Lkotlin/reflect/KClass;", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KClass;)V", "write", OppStringUtils.EMPTY_STRING, "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V", "getAssetTypeName", "writeValueClass", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;", "isEnum", OppStringUtils.EMPTY_STRING, "getEnumValue", "clazz", "enumValue", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMASealedClassTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASealedClassTypeAdapter.kt\ncom/disney/wdpro/ma/support/core/serialization/MASealedClassTypeAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,174:1\n1878#2,2:175\n1880#2:181\n230#2,2:182\n295#2:184\n295#2,2:185\n296#2:187\n295#2:205\n295#2,2:206\n296#2:208\n774#2:212\n865#2:213\n2746#2,3:214\n866#2:217\n1193#2,2:218\n1267#2,4:220\n126#3:177\n153#3,3:178\n136#3,9:195\n216#3:204\n217#3:210\n145#3:211\n536#4:188\n521#4,6:189\n1#5:209\n1#5:224\n1400#6,2:225\n*S KotlinDebug\n*F\n+ 1 MASealedClassTypeAdapter.kt\ncom/disney/wdpro/ma/support/core/serialization/MASealedClassTypeAdapter\n*L\n64#1:175,2\n64#1:181\n87#1:182,2\n116#1:184\n118#1:185,2\n116#1:187\n128#1:205\n130#1:206,2\n128#1:208\n153#1:212\n153#1:213\n153#1:214,3\n153#1:217\n154#1:218,2\n154#1:220,4\n70#1:177\n70#1:178,3\n126#1:195,9\n126#1:204\n126#1:210\n126#1:211\n125#1:188\n125#1:189,6\n126#1:209\n172#1:225,2\n*E\n"})
public final class MASealedClassTypeAdapter<T> extends TypeAdapter<T> {

    @NotNull
    private final KClass<T> sealedClass;

    @NotNull
    private final String typeFieldName;

    public MASealedClassTypeAdapter(@NotNull String str, @NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(str, "typeFieldName");
        Intrinsics.checkNotNullParameter(kClass, "sealedClass");
        this.typeFieldName = str;
        this.sealedClass = kClass;
    }

    private final String getAssetTypeName(KClass<? extends T> writeValueClass) {
        for (T t : writeValueClass.getAnnotations()) {
            if (((Annotation) t) instanceof MASerializedTypeName) {
                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.serialization.MASerializedTypeName");
                return ((MASerializedTypeName) t).value();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final Object getEnumValue(KClass<?> clazz, String enumValue) {
        if (enumValue == null) {
            return null;
        }
        Object[] enumConstants = JvmClassMappingKt.getJavaClass(clazz).getEnumConstants();
        Intrinsics.checkNotNull(enumConstants, "null cannot be cast to non-null type kotlin.Array<kotlin.Enum<*>>");
        for (Enum r2 : (Enum[]) enumConstants) {
            if (Intrinsics.areEqual(r2.name(), enumValue)) {
                return r2;
            }
        }
        return null;
    }

    private final boolean isEnum(KClass<? extends Object> kClass) {
        return KClasses.isSubclassOf(kClass, Reflection.getOrCreateKotlinClass(Enum.class));
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    @Nullable
    public T read(@NotNull JsonReader reader) {
        T next;
        List parameters;
        List parameters2;
        Pair pair;
        List parameters3;
        T next2;
        Object value;
        KParameter kParameter;
        T next3;
        T next4;
        MASerializedTypeName mASerializedTypeName;
        Intrinsics.checkNotNullParameter(reader, "reader");
        T t = null;
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        reader.beginObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            JsonToken jsonTokenPeek = reader.peek();
            if (jsonTokenPeek == JsonToken.STRING) {
                linkedHashMap.put(strNextName, reader.nextString());
            } else if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
                reader.beginObject();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (reader.hasNext()) {
                    linkedHashMap2.put(reader.nextName(), reader.nextString());
                }
                linkedHashMap.put(strNextName, linkedHashMap2);
                reader.endObject();
            }
            JsonToken jsonTokenPeek2 = reader.peek();
            if (jsonTokenPeek2 != JsonToken.NAME && jsonTokenPeek2 != JsonToken.END_OBJECT) {
                reader.nextNull();
            }
        }
        Object obj = linkedHashMap.get(this.typeFieldName);
        if (obj != null) {
            Iterator<T> it = this.sealedClass.getSealedSubclasses().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Iterator<T> it2 = ((KClass) next).getAnnotations().iterator();
                do {
                    if (!it2.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it2.next();
                } while (!(((Annotation) next4) instanceof MASerializedTypeName));
                mASerializedTypeName = next4 instanceof MASerializedTypeName ? (MASerializedTypeName) next4 : null;
            } while (!Intrinsics.areEqual(mASerializedTypeName != null ? mASerializedTypeName.value() : null, obj));
            KClass kClass = (KClass) next;
            if (kClass != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), this.typeFieldName)) {
                        linkedHashMap4.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                    KFunction primaryConstructor = KClasses.getPrimaryConstructor(kClass);
                    if (primaryConstructor == null || (parameters3 = primaryConstructor.getParameters()) == null) {
                        pair = null;
                    } else {
                        Iterator<T> it3 = parameters3.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                            kParameter = (KParameter) next2;
                            Iterator<T> it4 = kParameter.getAnnotations().iterator();
                            do {
                                if (!it4.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it4.next();
                            } while (!(((Annotation) next3) instanceof SerializedName));
                            SerializedName serializedName = next3 instanceof SerializedName ? (SerializedName) next3 : null;
                            if (Intrinsics.areEqual(serializedName != null ? serializedName.value() : null, entry2.getKey())) {
                                break;
                            }
                        } while (!Intrinsics.areEqual(kParameter.getName(), entry2.getKey()));
                        KParameter kParameter2 = (KParameter) next2;
                        if (kParameter2 == null) {
                            pair = null;
                        } else {
                            KClassifier classifier = kParameter2.getType().getClassifier();
                            KClass<? extends Object> kClass2 = classifier instanceof KClass ? (KClass) classifier : null;
                            if (kClass2 == null || !isEnum(kClass2)) {
                                value = entry2.getValue();
                            } else {
                                value = getEnumValue(kClass2, (String) entry2.getValue());
                                if (value == null) {
                                    pair = null;
                                }
                            }
                            pair = TuplesKt.to(kParameter2, value);
                        }
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                MapsKt.toMap(arrayList, linkedHashMap3);
                KFunction primaryConstructor2 = KClasses.getPrimaryConstructor(kClass);
                if (primaryConstructor2 == null || (parameters2 = primaryConstructor2.getParameters()) == null || linkedHashMap3.size() != parameters2.size()) {
                    Set setKeySet = linkedHashMap3.keySet();
                    KFunction primaryConstructor3 = KClasses.getPrimaryConstructor(kClass);
                    if (primaryConstructor3 != null && (parameters = primaryConstructor3.getParameters()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (T t2 : parameters) {
                            KParameter kParameter3 = (KParameter) t2;
                            Set set = setKeySet;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator<T> it5 = set.iterator();
                                do {
                                    if (it5.hasNext()) {
                                    }
                                } while (!Intrinsics.areEqual(((KParameter) it5.next()).getName(), kParameter3.getName()));
                            }
                            arrayList2.add(t2);
                        }
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                        Iterator<T> it6 = arrayList2.iterator();
                        while (it6.hasNext()) {
                            Pair pair2 = new Pair((KParameter) it6.next(), (Object) null);
                            linkedHashMap5.put(pair2.getFirst(), pair2.getSecond());
                        }
                        linkedHashMap3.putAll(linkedHashMap5);
                    }
                }
                KFunction primaryConstructor4 = KClasses.getPrimaryConstructor(kClass);
                if (primaryConstructor4 != null) {
                    t = (T) primaryConstructor4.callBy(linkedHashMap3);
                }
            }
        }
        reader.endObject();
        return t;
    }

    public void write(@NotNull JsonWriter writer, @Nullable T value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value == null) {
            writer.nullValue();
            return;
        }
        KClass<? extends T> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(value.getClass());
        String assetTypeName = getAssetTypeName(orCreateKotlinClass);
        StringBuilder sb = new StringBuilder();
        sb.append("{\"" + this.typeFieldName + "\":\"" + assetTypeName + "\",");
        int i = 0;
        for (T t : KClasses.getDeclaredMemberProperties(orCreateKotlinClass)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            KProperty1 kProperty1 = (KProperty1) t;
            Object objCall = kProperty1.getGetter().call(new Object[]{value});
            if (objCall instanceof Map) {
                sb.append("\"" + kProperty1.getName() + "\":");
                sb.append("{");
                Map map = (Map) objCall;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add("\"" + entry.getKey() + "\":\"" + entry.getValue() + "\"");
                }
                sb.append(CollectionsKt.joinToString$default(arrayList, AnalyticsLinkCategory.CATEGORY_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                sb.append("}");
            } else {
                sb.append("\"" + kProperty1.getName() + "\":\"" + kProperty1.getGetter().call(new Object[]{value}) + "\"");
            }
            if (i != KClasses.getDeclaredMemberProperties(orCreateKotlinClass).size() - 1) {
                sb.append(AnalyticsLinkCategory.CATEGORY_SEPARATOR);
            }
            i = i2;
        }
        sb.append("}");
        writer.jsonValue(sb.toString());
    }
}
