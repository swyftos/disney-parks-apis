package com.disney.wdpro.locationservices.location_regions.services.controllers.region_resource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/region_resource/AvailableRegionsParameters;", C4Constants.LogDomain.DEFAULT, "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "parentRegionId", C4Constants.LogDomain.DEFAULT, "includeParentRegion", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;Ljava/lang/String;Z)V", "getRegionLevel", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "getParentRegionId", "()Ljava/lang/String;", "getIncludeParentRegion", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AvailableRegionsParameters {
    private final boolean includeParentRegion;
    private final String parentRegionId;
    private final RegionLevel regionLevel;

    public AvailableRegionsParameters(RegionLevel regionLevel, String str, boolean z) {
        this.regionLevel = regionLevel;
        this.parentRegionId = str;
        this.includeParentRegion = z;
    }

    public static /* synthetic */ AvailableRegionsParameters copy$default(AvailableRegionsParameters availableRegionsParameters, RegionLevel regionLevel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            regionLevel = availableRegionsParameters.regionLevel;
        }
        if ((i & 2) != 0) {
            str = availableRegionsParameters.parentRegionId;
        }
        if ((i & 4) != 0) {
            z = availableRegionsParameters.includeParentRegion;
        }
        return availableRegionsParameters.copy(regionLevel, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegionLevel getRegionLevel() {
        return this.regionLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentRegionId() {
        return this.parentRegionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIncludeParentRegion() {
        return this.includeParentRegion;
    }

    public final AvailableRegionsParameters copy(RegionLevel regionLevel, String parentRegionId, boolean includeParentRegion) {
        return new AvailableRegionsParameters(regionLevel, parentRegionId, includeParentRegion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableRegionsParameters)) {
            return false;
        }
        AvailableRegionsParameters availableRegionsParameters = (AvailableRegionsParameters) other;
        return this.regionLevel == availableRegionsParameters.regionLevel && Intrinsics.areEqual(this.parentRegionId, availableRegionsParameters.parentRegionId) && this.includeParentRegion == availableRegionsParameters.includeParentRegion;
    }

    public final boolean getIncludeParentRegion() {
        return this.includeParentRegion;
    }

    public final String getParentRegionId() {
        return this.parentRegionId;
    }

    public final RegionLevel getRegionLevel() {
        return this.regionLevel;
    }

    public int hashCode() {
        RegionLevel regionLevel = this.regionLevel;
        int iHashCode = (regionLevel == null ? 0 : regionLevel.hashCode()) * 31;
        String str = this.parentRegionId;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.includeParentRegion);
    }

    public String toString() {
        return "AvailableRegionsParameters(regionLevel=" + this.regionLevel + ", parentRegionId=" + this.parentRegionId + ", includeParentRegion=" + this.includeParentRegion + ")";
    }

    public /* synthetic */ AvailableRegionsParameters(RegionLevel regionLevel, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(regionLevel, str, (i & 4) != 0 ? true : z);
    }
}
