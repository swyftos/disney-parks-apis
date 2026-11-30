package com.disney.wdpro.locationservices.location_regions.commons.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "sourceId", "thirdPartyIdentifiers", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionLevel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSourceId", "getThirdPartyIdentifiers", "()Ljava/util/Map;", "getRegionLevel", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Region {

    @NotNull
    private final String id;

    @NotNull
    private final String regionLevel;

    @Nullable
    private final String sourceId;

    @Nullable
    private final Map<String, String> thirdPartyIdentifiers;

    public Region(@NotNull String str, @Nullable String str2, @Nullable Map<String, String> map, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str3, "regionLevel");
        this.id = str;
        this.sourceId = str2;
        this.thirdPartyIdentifiers = map;
        this.regionLevel = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Region copy$default(Region region, String str, String str2, Map map, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = region.id;
        }
        if ((i & 2) != 0) {
            str2 = region.sourceId;
        }
        if ((i & 4) != 0) {
            map = region.thirdPartyIdentifiers;
        }
        if ((i & 8) != 0) {
            str3 = region.regionLevel;
        }
        return region.copy(str, str2, map, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.thirdPartyIdentifiers;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegionLevel() {
        return this.regionLevel;
    }

    @NotNull
    public final Region copy(@NotNull String id, @Nullable String sourceId, @Nullable Map<String, String> thirdPartyIdentifiers, @NotNull String regionLevel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(regionLevel, "regionLevel");
        return new Region(id, sourceId, thirdPartyIdentifiers, regionLevel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Region)) {
            return false;
        }
        Region region = (Region) other;
        return Intrinsics.areEqual(this.id, region.id) && Intrinsics.areEqual(this.sourceId, region.sourceId) && Intrinsics.areEqual(this.thirdPartyIdentifiers, region.thirdPartyIdentifiers) && Intrinsics.areEqual(this.regionLevel, region.regionLevel);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getRegionLevel() {
        return this.regionLevel;
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final Map<String, String> getThirdPartyIdentifiers() {
        return this.thirdPartyIdentifiers;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.sourceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.thirdPartyIdentifiers;
        return ((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + this.regionLevel.hashCode();
    }

    @NotNull
    public String toString() {
        return "Region(id=" + this.id + ", sourceId=" + this.sourceId + ", thirdPartyIdentifiers=" + this.thirdPartyIdentifiers + ", regionLevel=" + this.regionLevel + ")";
    }
}
