package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIdentifierDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestIDTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;)V", "getGuestId", "()Ljava/lang/String;", "getGuestIDTypeDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestIdentifierDTO {

    @NotNull
    private final GuestIDTypeDTO guestIDTypeDTO;

    @NotNull
    private final String guestId;

    public GuestIdentifierDTO(@NotNull String str, @NotNull GuestIDTypeDTO guestIDTypeDTO) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIDTypeDTO");
        this.guestId = str;
        this.guestIDTypeDTO = guestIDTypeDTO;
    }

    public static /* synthetic */ GuestIdentifierDTO copy$default(GuestIdentifierDTO guestIdentifierDTO, String str, GuestIDTypeDTO guestIDTypeDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestIdentifierDTO.guestId;
        }
        if ((i & 2) != 0) {
            guestIDTypeDTO = guestIdentifierDTO.guestIDTypeDTO;
        }
        return guestIdentifierDTO.copy(str, guestIDTypeDTO);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestIDTypeDTO getGuestIDTypeDTO() {
        return this.guestIDTypeDTO;
    }

    @NotNull
    public final GuestIdentifierDTO copy(@NotNull String guestId, @NotNull GuestIDTypeDTO guestIDTypeDTO) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIDTypeDTO");
        return new GuestIdentifierDTO(guestId, guestIDTypeDTO);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestIdentifierDTO)) {
            return false;
        }
        GuestIdentifierDTO guestIdentifierDTO = (GuestIdentifierDTO) other;
        return Intrinsics.areEqual(this.guestId, guestIdentifierDTO.guestId) && this.guestIDTypeDTO == guestIdentifierDTO.guestIDTypeDTO;
    }

    @NotNull
    public final GuestIDTypeDTO getGuestIDTypeDTO() {
        return this.guestIDTypeDTO;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        return (this.guestId.hashCode() * 31) + this.guestIDTypeDTO.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestIdentifierDTO(guestId=" + this.guestId + ", guestIDTypeDTO=" + this.guestIDTypeDTO + ")";
    }
}
