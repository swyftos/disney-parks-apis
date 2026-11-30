package com.disney.wdpro.facility.localization;

import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJA\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u0002H\u00140\u0003\"\u0004\b\u0000\u0010\u00142\u001e\u0010\u0015\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00170\u0016\"\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0002¢\u0006\u0002\u0010\u0018J\u001b\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001c\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001d\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0095\u0001\u0010\u001e\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR#\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR#\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR#\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR4\u0010\u0011\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006&"}, d2 = {"Lcom/disney/wdpro/facility/localization/PhotoPassGlueTextModel;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "commons", "", "", ResortCardManager.PAGE_DASHBOARD_CTA, "memoryMaker", "paywall", "ticketing", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getCommons", "()Ljava/util/Map;", "getDashboard", "getMemoryMaker", "getPaywall", "getTicketing", "glueTextMap", "getGlueTextMap", "mapOfProperties", "T", "properties", "", "Lkotlin/reflect/KProperty0;", "([Lkotlin/reflect/KProperty0;)Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGlueTextModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGlueTextModel.kt\ncom/disney/wdpro/facility/localization/PhotoPassGlueTextModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,27:1\n8902#2,2:28\n9584#2,4:30\n*S KotlinDebug\n*F\n+ 1 PhotoPassGlueTextModel.kt\ncom/disney/wdpro/facility/localization/PhotoPassGlueTextModel\n*L\n25#1:28,2\n25#1:30,4\n*E\n"})
public final /* data */ class PhotoPassGlueTextModel implements GlueTextDataMap {

    @Nullable
    private final Map<String, String> commons;

    @Nullable
    private final Map<String, String> dashboard;

    @NotNull
    private final Map<String, Map<String, String>> glueTextMap = mapOfProperties(new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.PhotoPassGlueTextModel$glueTextMap$1
        public Object get() {
            return ((PhotoPassGlueTextModel) ((CallableReference) this).receiver).getCommons();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.PhotoPassGlueTextModel$glueTextMap$2
        public Object get() {
            return ((PhotoPassGlueTextModel) ((CallableReference) this).receiver).getDashboard();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.PhotoPassGlueTextModel$glueTextMap$3
        public Object get() {
            return ((PhotoPassGlueTextModel) ((CallableReference) this).receiver).getMemoryMaker();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.PhotoPassGlueTextModel$glueTextMap$4
        public Object get() {
            return ((PhotoPassGlueTextModel) ((CallableReference) this).receiver).getPaywall();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.PhotoPassGlueTextModel$glueTextMap$5
        public Object get() {
            return ((PhotoPassGlueTextModel) ((CallableReference) this).receiver).getTicketing();
        }
    });

    @Nullable
    private final Map<String, String> memoryMaker;

    @Nullable
    private final Map<String, String> paywall;

    @Nullable
    private final Map<String, String> ticketing;

    public PhotoPassGlueTextModel(@Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable Map<String, String> map4, @Nullable Map<String, String> map5) {
        this.commons = map;
        this.dashboard = map2;
        this.memoryMaker = map3;
        this.paywall = map4;
        this.ticketing = map5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoPassGlueTextModel copy$default(PhotoPassGlueTextModel photoPassGlueTextModel, Map map, Map map2, Map map3, Map map4, Map map5, int i, Object obj) {
        if ((i & 1) != 0) {
            map = photoPassGlueTextModel.commons;
        }
        if ((i & 2) != 0) {
            map2 = photoPassGlueTextModel.dashboard;
        }
        if ((i & 4) != 0) {
            map3 = photoPassGlueTextModel.memoryMaker;
        }
        if ((i & 8) != 0) {
            map4 = photoPassGlueTextModel.paywall;
        }
        if ((i & 16) != 0) {
            map5 = photoPassGlueTextModel.ticketing;
        }
        Map map6 = map5;
        Map map7 = map3;
        return photoPassGlueTextModel.copy(map, map2, map7, map4, map6);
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
        return this.commons;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.dashboard;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.memoryMaker;
    }

    @Nullable
    public final Map<String, String> component4() {
        return this.paywall;
    }

    @Nullable
    public final Map<String, String> component5() {
        return this.ticketing;
    }

    @NotNull
    public final PhotoPassGlueTextModel copy(@Nullable Map<String, String> commons, @Nullable Map<String, String> dashboard, @Nullable Map<String, String> memoryMaker, @Nullable Map<String, String> paywall, @Nullable Map<String, String> ticketing) {
        return new PhotoPassGlueTextModel(commons, dashboard, memoryMaker, paywall, ticketing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassGlueTextModel)) {
            return false;
        }
        PhotoPassGlueTextModel photoPassGlueTextModel = (PhotoPassGlueTextModel) other;
        return Intrinsics.areEqual(this.commons, photoPassGlueTextModel.commons) && Intrinsics.areEqual(this.dashboard, photoPassGlueTextModel.dashboard) && Intrinsics.areEqual(this.memoryMaker, photoPassGlueTextModel.memoryMaker) && Intrinsics.areEqual(this.paywall, photoPassGlueTextModel.paywall) && Intrinsics.areEqual(this.ticketing, photoPassGlueTextModel.ticketing);
    }

    @Nullable
    public final Map<String, String> getCommons() {
        return this.commons;
    }

    @Nullable
    public final Map<String, String> getDashboard() {
        return this.dashboard;
    }

    @Override // com.disney.wdpro.facility.localization.GlueTextDataMap
    @NotNull
    public Map<String, Map<String, String>> getGlueTextMap() {
        return this.glueTextMap;
    }

    @Nullable
    public final Map<String, String> getMemoryMaker() {
        return this.memoryMaker;
    }

    @Nullable
    public final Map<String, String> getPaywall() {
        return this.paywall;
    }

    @Nullable
    public final Map<String, String> getTicketing() {
        return this.ticketing;
    }

    public int hashCode() {
        Map<String, String> map = this.commons;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.dashboard;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.memoryMaker;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.paywall;
        int iHashCode4 = (iHashCode3 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, String> map5 = this.ticketing;
        return iHashCode4 + (map5 != null ? map5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotoPassGlueTextModel(commons=" + this.commons + ", dashboard=" + this.dashboard + ", memoryMaker=" + this.memoryMaker + ", paywall=" + this.paywall + ", ticketing=" + this.ticketing + ")";
    }
}
