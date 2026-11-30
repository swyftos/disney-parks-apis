package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "SWID", "ANONYMOUS_APP_ID", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GuestIDTypeDTO {
    SWID(ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID),
    ANONYMOUS_APP_ID("anonymous-app-id");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String type;

    GuestIDTypeDTO(String str) {
        this.type = str;
    }

    @NotNull
    public static EnumEntries<GuestIDTypeDTO> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.type;
    }
}
