package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionClosedExperienceFacilityPressedContextMap;", "", "attractionName", "", "oneSourceId", "viewType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttractionName", "()Ljava/lang/String;", "getOneSourceId", "getViewType", "build", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionClosedExperienceFacilityPressedContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String viewType;

    public OrionClosedExperienceFacilityPressedContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        Intrinsics.checkNotNullParameter(str3, "viewType");
        this.attractionName = str;
        this.oneSourceId = str2;
        this.viewType = str3;
    }

    public static /* synthetic */ OrionClosedExperienceFacilityPressedContextMap copy$default(OrionClosedExperienceFacilityPressedContextMap orionClosedExperienceFacilityPressedContextMap, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionClosedExperienceFacilityPressedContextMap.attractionName;
        }
        if ((i & 2) != 0) {
            str2 = orionClosedExperienceFacilityPressedContextMap.oneSourceId;
        }
        if ((i & 4) != 0) {
            str3 = orionClosedExperienceFacilityPressedContextMap.viewType;
        }
        return orionClosedExperienceFacilityPressedContextMap.copy(str, str2, str3);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("view.type", this.viewType), TuplesKt.to("flow.name", "Genie_TipBoard")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    @NotNull
    public final OrionClosedExperienceFacilityPressedContextMap copy(@NotNull String attractionName, @NotNull String oneSourceId, @NotNull String viewType) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return new OrionClosedExperienceFacilityPressedContextMap(attractionName, oneSourceId, viewType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionClosedExperienceFacilityPressedContextMap)) {
            return false;
        }
        OrionClosedExperienceFacilityPressedContextMap orionClosedExperienceFacilityPressedContextMap = (OrionClosedExperienceFacilityPressedContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionClosedExperienceFacilityPressedContextMap.attractionName) && Intrinsics.areEqual(this.oneSourceId, orionClosedExperienceFacilityPressedContextMap.oneSourceId) && Intrinsics.areEqual(this.viewType, orionClosedExperienceFacilityPressedContextMap.viewType);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return (((this.attractionName.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.viewType.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionClosedExperienceFacilityPressedContextMap(attractionName=" + this.attractionName + ", oneSourceId=" + this.oneSourceId + ", viewType=" + this.viewType + ")";
    }
}
