package com.disney.wdpro.facility.localization;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006JA\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u0002H\f0\u0003\"\u0004\b\u0000\u0010\f2\u001e\u0010\r\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\f0\u000f0\u000e\"\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u001b\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR4\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facility/localization/RateAppGlueTextModel;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "rateApp", "", "", "<init>", "(Ljava/util/Map;)V", "getRateApp", "()Ljava/util/Map;", "glueTextMap", "getGlueTextMap", "mapOfProperties", "T", "properties", "", "Lkotlin/reflect/KProperty0;", "([Lkotlin/reflect/KProperty0;)Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRateAppGlueTextModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RateAppGlueTextModel.kt\ncom/disney/wdpro/facility/localization/RateAppGlueTextModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,19:1\n8902#2,2:20\n9584#2,4:22\n*S KotlinDebug\n*F\n+ 1 RateAppGlueTextModel.kt\ncom/disney/wdpro/facility/localization/RateAppGlueTextModel\n*L\n17#1:20,2\n17#1:22,4\n*E\n"})
public final /* data */ class RateAppGlueTextModel implements GlueTextDataMap {

    @NotNull
    private final Map<String, Map<String, String>> glueTextMap = mapOfProperties(new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.RateAppGlueTextModel$glueTextMap$1
        public Object get() {
            return ((RateAppGlueTextModel) ((CallableReference) this).receiver).getRateApp();
        }
    });

    @Nullable
    private final Map<String, String> rateApp;

    public RateAppGlueTextModel(@Nullable Map<String, String> map) {
        this.rateApp = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RateAppGlueTextModel copy$default(RateAppGlueTextModel rateAppGlueTextModel, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = rateAppGlueTextModel.rateApp;
        }
        return rateAppGlueTextModel.copy(map);
    }

    private final <T> Map<String, T> mapOfProperties(KProperty0<? extends T>... properties) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(properties.length), 16));
        for (KProperty0<? extends T> kProperty0 : properties) {
            Pair pair = TuplesKt.to(kProperty0.getName(), kProperty0.get());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.rateApp;
    }

    @NotNull
    public final RateAppGlueTextModel copy(@Nullable Map<String, String> rateApp) {
        return new RateAppGlueTextModel(rateApp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RateAppGlueTextModel) && Intrinsics.areEqual(this.rateApp, ((RateAppGlueTextModel) other).rateApp);
    }

    @Override // com.disney.wdpro.facility.localization.GlueTextDataMap
    @NotNull
    public Map<String, Map<String, String>> getGlueTextMap() {
        return this.glueTextMap;
    }

    @Nullable
    public final Map<String, String> getRateApp() {
        return this.rateApp;
    }

    public int hashCode() {
        Map<String, String> map = this.rateApp;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @NotNull
    public String toString() {
        return "RateAppGlueTextModel(rateApp=" + this.rateApp + ")";
    }
}
