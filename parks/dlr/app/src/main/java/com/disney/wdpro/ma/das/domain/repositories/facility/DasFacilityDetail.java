package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "summary", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "landName", "facets", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityFacet;", "operatingHours", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasScheduleWindow;", "performanceTimes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "getSummary", "()Ljava/lang/String;", "getLandName", "getFacets", "()Ljava/util/Map;", "getOperatingHours", "()Ljava/util/List;", "getPerformanceTimes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasFacilityDetail {

    @NotNull
    private final Map<String, List<DasFacilityFacet>> facets;

    @Nullable
    private final String landName;

    @NotNull
    private final List<DasScheduleWindow> operatingHours;

    @NotNull
    private final List<DasScheduleWindow> performanceTimes;

    @Nullable
    private final String summary;

    /* JADX WARN: Multi-variable type inference failed */
    public DasFacilityDetail(@Nullable String str, @Nullable String str2, @NotNull Map<String, ? extends List<DasFacilityFacet>> map, @NotNull List<DasScheduleWindow> list, @NotNull List<DasScheduleWindow> list2) {
        Intrinsics.checkNotNullParameter(map, "facets");
        Intrinsics.checkNotNullParameter(list, "operatingHours");
        Intrinsics.checkNotNullParameter(list2, "performanceTimes");
        this.summary = str;
        this.landName = str2;
        this.facets = map;
        this.operatingHours = list;
        this.performanceTimes = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasFacilityDetail copy$default(DasFacilityDetail dasFacilityDetail, String str, String str2, Map map, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasFacilityDetail.summary;
        }
        if ((i & 2) != 0) {
            str2 = dasFacilityDetail.landName;
        }
        if ((i & 4) != 0) {
            map = dasFacilityDetail.facets;
        }
        if ((i & 8) != 0) {
            list = dasFacilityDetail.operatingHours;
        }
        if ((i & 16) != 0) {
            list2 = dasFacilityDetail.performanceTimes;
        }
        List list3 = list2;
        Map map2 = map;
        return dasFacilityDetail.copy(str, str2, map2, list, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLandName() {
        return this.landName;
    }

    @NotNull
    public final Map<String, List<DasFacilityFacet>> component3() {
        return this.facets;
    }

    @NotNull
    public final List<DasScheduleWindow> component4() {
        return this.operatingHours;
    }

    @NotNull
    public final List<DasScheduleWindow> component5() {
        return this.performanceTimes;
    }

    @NotNull
    public final DasFacilityDetail copy(@Nullable String summary, @Nullable String landName, @NotNull Map<String, ? extends List<DasFacilityFacet>> facets, @NotNull List<DasScheduleWindow> operatingHours, @NotNull List<DasScheduleWindow> performanceTimes) {
        Intrinsics.checkNotNullParameter(facets, "facets");
        Intrinsics.checkNotNullParameter(operatingHours, "operatingHours");
        Intrinsics.checkNotNullParameter(performanceTimes, "performanceTimes");
        return new DasFacilityDetail(summary, landName, facets, operatingHours, performanceTimes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasFacilityDetail)) {
            return false;
        }
        DasFacilityDetail dasFacilityDetail = (DasFacilityDetail) other;
        return Intrinsics.areEqual(this.summary, dasFacilityDetail.summary) && Intrinsics.areEqual(this.landName, dasFacilityDetail.landName) && Intrinsics.areEqual(this.facets, dasFacilityDetail.facets) && Intrinsics.areEqual(this.operatingHours, dasFacilityDetail.operatingHours) && Intrinsics.areEqual(this.performanceTimes, dasFacilityDetail.performanceTimes);
    }

    @NotNull
    public final Map<String, List<DasFacilityFacet>> getFacets() {
        return this.facets;
    }

    @Nullable
    public final String getLandName() {
        return this.landName;
    }

    @NotNull
    public final List<DasScheduleWindow> getOperatingHours() {
        return this.operatingHours;
    }

    @NotNull
    public final List<DasScheduleWindow> getPerformanceTimes() {
        return this.performanceTimes;
    }

    @Nullable
    public final String getSummary() {
        return this.summary;
    }

    public int hashCode() {
        String str = this.summary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.landName;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.facets.hashCode()) * 31) + this.operatingHours.hashCode()) * 31) + this.performanceTimes.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasFacilityDetail(summary=" + this.summary + ", landName=" + this.landName + ", facets=" + this.facets + ", operatingHours=" + this.operatingHours + ", performanceTimes=" + this.performanceTimes + ")";
    }

    public /* synthetic */ DasFacilityDetail(String str, String str2, Map map, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
