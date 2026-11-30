package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIdentifierDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestIdentifier", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIdentifierDTO;", "guestLocations", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "source", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIdentifierDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;)V", "getGuestIdentifier", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIdentifierDTO;", "getGuestLocations", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UploadSingleGuestGPSLocationsRequestParams {

    @NotNull
    private final GuestIdentifierDTO guestIdentifier;

    @NotNull
    private final GuestLocationsDTO guestLocations;

    @NotNull
    private final SourceDTO source;

    public UploadSingleGuestGPSLocationsRequestParams(@NotNull GuestIdentifierDTO guestIdentifierDTO, @NotNull GuestLocationsDTO guestLocationsDTO, @NotNull SourceDTO sourceDTO) {
        Intrinsics.checkNotNullParameter(guestIdentifierDTO, "guestIdentifier");
        Intrinsics.checkNotNullParameter(guestLocationsDTO, "guestLocations");
        Intrinsics.checkNotNullParameter(sourceDTO, "source");
        this.guestIdentifier = guestIdentifierDTO;
        this.guestLocations = guestLocationsDTO;
        this.source = sourceDTO;
    }

    public static /* synthetic */ UploadSingleGuestGPSLocationsRequestParams copy$default(UploadSingleGuestGPSLocationsRequestParams uploadSingleGuestGPSLocationsRequestParams, GuestIdentifierDTO guestIdentifierDTO, GuestLocationsDTO guestLocationsDTO, SourceDTO sourceDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            guestIdentifierDTO = uploadSingleGuestGPSLocationsRequestParams.guestIdentifier;
        }
        if ((i & 2) != 0) {
            guestLocationsDTO = uploadSingleGuestGPSLocationsRequestParams.guestLocations;
        }
        if ((i & 4) != 0) {
            sourceDTO = uploadSingleGuestGPSLocationsRequestParams.source;
        }
        return uploadSingleGuestGPSLocationsRequestParams.copy(guestIdentifierDTO, guestLocationsDTO, sourceDTO);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GuestIdentifierDTO getGuestIdentifier() {
        return this.guestIdentifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestLocationsDTO getGuestLocations() {
        return this.guestLocations;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SourceDTO getSource() {
        return this.source;
    }

    @NotNull
    public final UploadSingleGuestGPSLocationsRequestParams copy(@NotNull GuestIdentifierDTO guestIdentifier, @NotNull GuestLocationsDTO guestLocations, @NotNull SourceDTO source) {
        Intrinsics.checkNotNullParameter(guestIdentifier, "guestIdentifier");
        Intrinsics.checkNotNullParameter(guestLocations, "guestLocations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new UploadSingleGuestGPSLocationsRequestParams(guestIdentifier, guestLocations, source);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadSingleGuestGPSLocationsRequestParams)) {
            return false;
        }
        UploadSingleGuestGPSLocationsRequestParams uploadSingleGuestGPSLocationsRequestParams = (UploadSingleGuestGPSLocationsRequestParams) other;
        return Intrinsics.areEqual(this.guestIdentifier, uploadSingleGuestGPSLocationsRequestParams.guestIdentifier) && Intrinsics.areEqual(this.guestLocations, uploadSingleGuestGPSLocationsRequestParams.guestLocations) && this.source == uploadSingleGuestGPSLocationsRequestParams.source;
    }

    @NotNull
    public final GuestIdentifierDTO getGuestIdentifier() {
        return this.guestIdentifier;
    }

    @NotNull
    public final GuestLocationsDTO getGuestLocations() {
        return this.guestLocations;
    }

    @NotNull
    public final SourceDTO getSource() {
        return this.source;
    }

    public int hashCode() {
        return (((this.guestIdentifier.hashCode() * 31) + this.guestLocations.hashCode()) * 31) + this.source.hashCode();
    }

    @NotNull
    public String toString() {
        return "UploadSingleGuestGPSLocationsRequestParams(guestIdentifier=" + this.guestIdentifier + ", guestLocations=" + this.guestLocations + ", source=" + this.source + ")";
    }
}
