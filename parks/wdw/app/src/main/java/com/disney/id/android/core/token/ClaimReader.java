package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.lightbox.OneIDWebView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\r\u001a\u00020\fH\u0002J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/core/token/ClaimReader;", C4Constants.LogDomain.DEFAULT, "obj", "Lcom/google/gson/JsonObject;", "anomalies", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/token/ClaimAnomaly;", "<init>", "(Lcom/google/gson/JsonObject;Ljava/util/List;)V", "getAnomalies", "()Ljava/util/List;", "string", C4Constants.LogDomain.DEFAULT, "key", "long", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;)Ljava/lang/Long;", "int", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;)Ljava/lang/Integer;", "stringList", C4Constants.LogDomain.DEFAULT, "splitOnSpace", C4Constants.LogDomain.DEFAULT, "present", "Lcom/google/gson/JsonElement;", "anomaly", C4Constants.LogDomain.DEFAULT, "element", "jsonType", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nClaimReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClaimReader.kt\ncom/disney/id/android/core/token/ClaimReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1#2:99\n1#2:110\n1617#3,9:100\n1869#3:109\n1870#3:111\n1626#3:112\n774#3:113\n865#3,2:114\n*S KotlinDebug\n*F\n+ 1 ClaimReader.kt\ncom/disney/id/android/core/token/ClaimReader\n*L\n66#1:110\n66#1:100,9\n66#1:109\n66#1:111\n66#1:112\n78#1:113\n78#1:114,2\n*E\n"})
public final class ClaimReader {

    @NotNull
    private final List<ClaimAnomaly> anomalies;

    @NotNull
    private final JsonObject obj;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final ClosedRange<BigDecimal> LONG_RANGE = RangesKt.rangeTo(new BigDecimal(Long.MIN_VALUE), new BigDecimal(OneIDWebView.SHOW_PAGE_REQUEST_CODE));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/core/token/ClaimReader$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LONG_RANGE", "Lkotlin/ranges/ClosedRange;", "Ljava/math/BigDecimal;", "getLONG_RANGE", "()Lkotlin/ranges/ClosedRange;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ClosedRange<BigDecimal> getLONG_RANGE() {
            return ClaimReader.LONG_RANGE;
        }

        private Companion() {
        }
    }

    public ClaimReader(@NotNull JsonObject jsonObject, @NotNull List<ClaimAnomaly> list) {
        Intrinsics.checkNotNullParameter(jsonObject, "obj");
        Intrinsics.checkNotNullParameter(list, "anomalies");
        this.obj = jsonObject;
        this.anomalies = list;
    }

    private final Void anomaly(String key, JsonElement element) {
        this.anomalies.add(new ClaimAnomaly(key, jsonType(element)));
        return null;
    }

    private final String jsonType(JsonElement element) {
        if (element.isJsonArray()) {
            return "array";
        }
        if (element.isJsonObject()) {
            return "object";
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
            return "number";
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
            return "boolean";
        }
        return element.isJsonPrimitive() ? "string" : "null";
    }

    private final JsonElement present(String key) {
        JsonElement jsonElement = this.obj.get(key);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        return jsonElement;
    }

    public static /* synthetic */ List stringList$default(ClaimReader claimReader, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return claimReader.stringList(str, z);
    }

    @NotNull
    public final List<ClaimAnomaly> getAnomalies() {
        return this.anomalies;
    }

    @Nullable
    /* JADX INFO: renamed from: int, reason: not valid java name */
    public final Integer m19int(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long lM20long = m20long(key);
        Long l = null;
        if (lM20long == null) {
            return null;
        }
        long jLongValue = lM20long.longValue();
        if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
            l = lM20long;
        }
        return l != null ? Integer.valueOf((int) l.longValue()) : (Integer) anomaly(key, new JsonPrimitive(lM20long));
    }

    @Nullable
    /* JADX INFO: renamed from: long, reason: not valid java name */
    public final Long m20long(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElementPresent = present(key);
        if (jsonElementPresent == null) {
            return null;
        }
        JsonElement jsonElement = jsonElementPresent.isJsonPrimitive() ? jsonElementPresent : null;
        JsonPrimitive asJsonPrimitive = jsonElement != null ? jsonElement.getAsJsonPrimitive() : null;
        if (asJsonPrimitive != null && asJsonPrimitive.isNumber()) {
            BigDecimal asBigDecimal = asJsonPrimitive.getAsBigDecimal();
            ClosedRange<BigDecimal> closedRange = LONG_RANGE;
            Intrinsics.checkNotNull(asBigDecimal);
            BigDecimal bigDecimal = closedRange.contains(asBigDecimal) ? asBigDecimal : null;
            return bigDecimal != null ? Long.valueOf(bigDecimal.longValue()) : (Long) anomaly(key, jsonElementPresent);
        }
        if (asJsonPrimitive == null || !asJsonPrimitive.isString()) {
            return (Long) anomaly(key, jsonElementPresent);
        }
        String asString = asJsonPrimitive.getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim(asString).toString());
        anomaly(key, jsonElementPresent);
        return longOrNull;
    }

    @Nullable
    public final String string(@NotNull String key) {
        String asString;
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElementPresent = present(key);
        JsonElement jsonElement = null;
        if (jsonElementPresent == null) {
            return null;
        }
        if (jsonElementPresent.isJsonPrimitive() && jsonElementPresent.getAsJsonPrimitive().isString()) {
            jsonElement = jsonElementPresent;
        }
        return (jsonElement == null || (asString = jsonElement.getAsString()) == null) ? (String) anomaly(key, jsonElementPresent) : asString;
    }

    @Nullable
    public final List<String> stringList(@NotNull String key, boolean splitOnSpace) {
        Collection collectionEmptyList;
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElementPresent = present(key);
        if (jsonElementPresent == null) {
            return null;
        }
        if (jsonElementPresent.isJsonArray()) {
            JsonArray<JsonElement> asJsonArray = jsonElementPresent.getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            collectionEmptyList = new ArrayList();
            for (JsonElement jsonElement : asJsonArray) {
                JsonElement jsonElement2 = (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) ? jsonElement : null;
                String asString = jsonElement2 != null ? jsonElement2.getAsString() : null;
                if (asString == null) {
                    Intrinsics.checkNotNull(jsonElement);
                    anomaly(key, jsonElement);
                }
                if (asString != null) {
                    collectionEmptyList.add(asString);
                }
            }
        } else if (jsonElementPresent.isJsonPrimitive() && jsonElementPresent.getAsJsonPrimitive().isString()) {
            String asString2 = jsonElementPresent.getAsString();
            if (splitOnSpace) {
                Intrinsics.checkNotNull(asString2);
                collectionEmptyList = new Regex("\\s+").split(StringsKt.trim(asString2).toString(), 0);
            } else {
                collectionEmptyList = CollectionsKt.listOf(asString2);
            }
        } else {
            anomaly(key, jsonElementPresent);
            collectionEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionEmptyList) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public /* synthetic */ ClaimReader(JsonObject jsonObject, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonObject, (i & 2) != 0 ? new ArrayList() : list);
    }
}
