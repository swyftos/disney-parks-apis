package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \t2\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0001\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/model/JSONValue;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "toAny", "StringValue", "BooleanValue", "ObjectValue", "ArrayValue", "Companion", "Lcom/disney/id/android/model/JSONValue$ArrayValue;", "Lcom/disney/id/android/model/JSONValue$BooleanValue;", "Lcom/disney/id/android/model/JSONValue$ObjectValue;", "Lcom/disney/id/android/model/JSONValue$StringValue;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nJSONValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSONValue.kt\ncom/disney/id/android/model/JSONValue\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n463#2:92\n413#2:93\n1252#3,4:94\n1563#3:98\n1634#3,3:99\n*S KotlinDebug\n*F\n+ 1 JSONValue.kt\ncom/disney/id/android/model/JSONValue\n*L\n23#1:92\n23#1:93\n23#1:94,4\n24#1:98\n24#1:99,3\n*E\n"})
public abstract class JSONValue {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_MAX_DEPTH = 100;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/JSONValue$ArrayValue;", "Lcom/disney/id/android/model/JSONValue;", "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/List;)V", "getValue", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ArrayValue extends JSONValue {
        public static final int $stable = 8;

        @NotNull
        private final List<JSONValue> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ArrayValue(@NotNull List<? extends JSONValue> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "value");
            this.value = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ArrayValue copy$default(ArrayValue arrayValue, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = arrayValue.value;
            }
            return arrayValue.copy(list);
        }

        @NotNull
        public final List<JSONValue> component1() {
            return this.value;
        }

        @NotNull
        public final ArrayValue copy(@NotNull List<? extends JSONValue> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new ArrayValue(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ArrayValue) && Intrinsics.areEqual(this.value, ((ArrayValue) other).value);
        }

        @NotNull
        public final List<JSONValue> getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ArrayValue(value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/JSONValue$BooleanValue;", "Lcom/disney/id/android/model/JSONValue;", "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class BooleanValue extends JSONValue {
        public static final int $stable = 0;
        private final boolean value;

        public BooleanValue(boolean z) {
            super(null);
            this.value = z;
        }

        public static /* synthetic */ BooleanValue copy$default(BooleanValue booleanValue, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = booleanValue.value;
            }
            return booleanValue.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        @NotNull
        public final BooleanValue copy(boolean value) {
            return new BooleanValue(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BooleanValue) && this.value == ((BooleanValue) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        @NotNull
        public String toString() {
            return "BooleanValue(value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\t\u001a\u00020\u0005J$\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/id/android/model/JSONValue$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "DEFAULT_MAX_DEPTH", C4Constants.LogDomain.DEFAULT, "from", "Lcom/disney/id/android/model/JSONValue;", "value", "maxDepth", "fromInternal", "currentDepth", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nJSONValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSONValue.kt\ncom/disney/id/android/model/JSONValue$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1617#2,9:92\n1869#2:101\n1870#2:103\n1626#2:104\n1617#2,9:105\n1869#2:114\n1870#2:116\n1626#2:117\n1#3:102\n1#3:115\n*S KotlinDebug\n*F\n+ 1 JSONValue.kt\ncom/disney/id/android/model/JSONValue$Companion\n*L\n48#1:92,9\n48#1:101\n48#1:103\n48#1:104\n62#1:105,9\n62#1:114\n62#1:116\n62#1:117\n48#1:102\n62#1:115\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ JSONValue from$default(Companion companion, Object obj, int i, int i2, Object obj2) {
            if ((i2 & 2) != 0) {
                i = 100;
            }
            return companion.from(obj, i);
        }

        private final JSONValue fromInternal(Object value, int currentDepth, int maxDepth) {
            JSONValue jSONValueFromInternal;
            if (currentDepth >= maxDepth) {
                Stumper.Companion.w$default(Stumper.INSTANCE, "JSONValue", "Maximum recursion depth exceeded (" + maxDepth + ")", null, null, 12, null);
                return null;
            }
            if (value == null) {
                return null;
            }
            if (value instanceof String) {
                return new StringValue((String) value);
            }
            if (value instanceof Map) {
                Map map = (Map) value;
                Set<Map.Entry> setEntrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : setEntrySet) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    String str = key instanceof String ? (String) key : null;
                    Pair pair = (str == null || (jSONValueFromInternal = JSONValue.INSTANCE.fromInternal(value2, currentDepth + 1, maxDepth)) == null) ? null : TuplesKt.to(str, jSONValueFromInternal);
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                Map map2 = MapsKt.toMap(arrayList);
                if (map2.size() == map.size()) {
                    return new ObjectValue(map2);
                }
                Stumper.Companion.e$default(Stumper.INSTANCE, "JSONValue", "Non-string keys found in map", null, null, 12, null);
                return null;
            }
            if (value instanceof List) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((Iterable) value).iterator();
                while (it.hasNext()) {
                    JSONValue jSONValueFromInternal2 = JSONValue.INSTANCE.fromInternal(it.next(), currentDepth + 1, maxDepth);
                    if (jSONValueFromInternal2 != null) {
                        arrayList2.add(jSONValueFromInternal2);
                    }
                }
                if (arrayList2.size() == ((List) value).size()) {
                    return new ArrayValue(arrayList2);
                }
                Stumper.Companion.e$default(Stumper.INSTANCE, "JSONValue", "Unsupported type in array", null, null, 12, null);
                return null;
            }
            if (value instanceof Boolean) {
                return new BooleanValue(((Boolean) value).booleanValue());
            }
            if (value instanceof Integer) {
                return new StringValue(String.valueOf(((Number) value).intValue()));
            }
            if (value instanceof Long) {
                return new StringValue(String.valueOf(((Number) value).longValue()));
            }
            if (value instanceof Float) {
                return new StringValue(String.valueOf(((Number) value).floatValue()));
            }
            if (value instanceof Double) {
                return new StringValue(String.valueOf(((Number) value).doubleValue()));
            }
            Stumper.Companion.e$default(Stumper.INSTANCE, "JSONValue", "Unsupported type encountered: " + StringsKt.take(value.toString(), 150), null, null, 12, null);
            return null;
        }

        @Nullable
        public final JSONValue from(@Nullable Object value, int maxDepth) {
            return fromInternal(value, 0, maxDepth);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/JSONValue$ObjectValue;", "Lcom/disney/id/android/model/JSONValue;", "value", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Map;)V", "getValue", "()Ljava/util/Map;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ObjectValue extends JSONValue {
        public static final int $stable = 8;

        @NotNull
        private final Map<String, JSONValue> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ObjectValue(@NotNull Map<String, ? extends JSONValue> map) {
            super(null);
            Intrinsics.checkNotNullParameter(map, "value");
            this.value = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ObjectValue copy$default(ObjectValue objectValue, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = objectValue.value;
            }
            return objectValue.copy(map);
        }

        @NotNull
        public final Map<String, JSONValue> component1() {
            return this.value;
        }

        @NotNull
        public final ObjectValue copy(@NotNull Map<String, ? extends JSONValue> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new ObjectValue(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ObjectValue) && Intrinsics.areEqual(this.value, ((ObjectValue) other).value);
        }

        @NotNull
        public final Map<String, JSONValue> getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ObjectValue(value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/JSONValue$StringValue;", "Lcom/disney/id/android/model/JSONValue;", "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class StringValue extends JSONValue {
        public static final int $stable = 0;

        @NotNull
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringValue(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "value");
            this.value = str;
        }

        public static /* synthetic */ StringValue copy$default(StringValue stringValue, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stringValue.value;
            }
            return stringValue.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final StringValue copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new StringValue(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringValue) && Intrinsics.areEqual(this.value, ((StringValue) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "StringValue(value=" + this.value + ")";
        }
    }

    public /* synthetic */ JSONValue(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Object toAny() throws NoWhenBranchMatchedException {
        if (this instanceof StringValue) {
            return ((StringValue) this).getValue();
        }
        if (this instanceof BooleanValue) {
            return Boolean.valueOf(((BooleanValue) this).getValue());
        }
        if (this instanceof ObjectValue) {
            Map<String, JSONValue> value = ((ObjectValue) this).getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(value.size()));
            Iterator<T> it = value.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), ((JSONValue) entry.getValue()).toAny());
            }
            return linkedHashMap;
        }
        if (!(this instanceof ArrayValue)) {
            throw new NoWhenBranchMatchedException();
        }
        List<JSONValue> value2 = ((ArrayValue) this).getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
        Iterator<T> it2 = value2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((JSONValue) it2.next()).toAny());
        }
        return arrayList;
    }

    private JSONValue() {
    }
}
