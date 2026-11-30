package com.disney.wdpro.locationservices.location_core.common.room;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0018H\u0007J\u001a\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018H\u0007J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0002\u0010 J \u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\"2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0007J \u0010#\u001a\u0004\u0018\u00010\u000e2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\"H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/common/room/LocationCommonTypeConverters;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "toTimestamp", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "value", "Ljava/util/Date;", "fromTimestamp", "(Ljava/lang/Long;)Ljava/util/Date;", "toInt", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;)Ljava/lang/Integer;", "fromInt", "(Ljava/lang/Integer;)Ljava/lang/String;", "toDouble", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;)Ljava/lang/Double;", "fromDouble", "(Ljava/lang/Double;)Ljava/lang/String;", "toListOfString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "fromListOfString", "toListOfInt", "fromListOfInt", "toFloat", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;)Ljava/lang/Float;", "fromFloat", "(Ljava/lang/Float;)Ljava/lang/String;", "toMap", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "fromMap", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nLocationCommonTypeConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationCommonTypeConverters.kt\ncom/disney/wdpro/locationservices/location_core/common/room/LocationCommonTypeConverters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1#2:71\n1563#3:72\n1634#3,3:73\n*S KotlinDebug\n*F\n+ 1 LocationCommonTypeConverters.kt\ncom/disney/wdpro/locationservices/location_core/common/room/LocationCommonTypeConverters\n*L\n49#1:72\n49#1:73,3\n*E\n"})
public final class LocationCommonTypeConverters {

    @NotNull
    private final Gson gson = new Gson();

    @Nullable
    public final String fromDouble(@Nullable Double value) {
        if (value != null) {
            return String.valueOf(value.doubleValue());
        }
        return null;
    }

    @Nullable
    public final String fromFloat(@Nullable Float value) {
        if (value != null) {
            return String.valueOf(value.floatValue());
        }
        return null;
    }

    @Nullable
    public final String fromInt(@Nullable Integer value) {
        if (value != null) {
            return String.valueOf(value.intValue());
        }
        return null;
    }

    @Nullable
    public final String fromListOfInt(@Nullable List<Integer> value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        List<Integer> list = value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        return gson == null ? gson.toJson(arrayList) : GsonInstrumentation.toJson(gson, arrayList);
    }

    @Nullable
    public final String fromListOfString(@Nullable List<String> value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @Nullable
    public final String fromMap(@Nullable Map<String, String> value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @NotNull
    public final Date fromTimestamp(@Nullable Long value) {
        return value == null ? new Date() : new Date(value.longValue());
    }

    @Nullable
    public final Double toDouble(@Nullable String value) {
        if (value != null) {
            return Double.valueOf(Double.parseDouble(value));
        }
        return null;
    }

    @Nullable
    public final Float toFloat(@Nullable String value) {
        if (value != null) {
            return Float.valueOf(Float.parseFloat(value));
        }
        return null;
    }

    @Nullable
    public final Integer toInt(@Nullable String value) {
        if (value != null) {
            return Integer.valueOf(Integer.parseInt(value));
        }
        return null;
    }

    @Nullable
    public final List<Integer> toListOfInt(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(value, Integer[].class) : GsonInstrumentation.fromJson(gson, value, Integer[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return ArraysKt.toList((Object[]) objFromJson);
    }

    @Nullable
    public final List<String> toListOfString(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(value, String[].class) : GsonInstrumentation.fromJson(gson, value, String[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return ArraysKt.toList((Object[]) objFromJson);
    }

    @Nullable
    public final Map<String, String> toMap(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.wdpro.locationservices.location_core.common.room.LocationCommonTypeConverters$toMap$1$mapType$1
        }.getType();
        Gson gson = this.gson;
        return (Map) (gson == null ? gson.fromJson(value, type) : GsonInstrumentation.fromJson(gson, value, type));
    }

    public final long toTimestamp(@Nullable Date value) {
        return value != null ? value.getTime() : new Date().getTime();
    }
}
