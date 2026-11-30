package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper;

import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/GuestLocation;", C4Constants.LogDomain.DEFAULT, "guestId", C4Constants.LogDomain.DEFAULT, "guestIDTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "location", "Landroid/location/Location;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;Landroid/location/Location;)V", "getGuestId", "()Ljava/lang/String;", "getGuestIDTypeDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "getLocation", "()Landroid/location/Location;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GuestLocation {
    private final GuestIDTypeDTO guestIDTypeDTO;
    private final String guestId;
    private final Location location;

    public GuestLocation(String str, GuestIDTypeDTO guestIDTypeDTO, Location location) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIDTypeDTO");
        Intrinsics.checkNotNullParameter(location, "location");
        this.guestId = str;
        this.guestIDTypeDTO = guestIDTypeDTO;
        this.location = location;
    }

    public static /* synthetic */ GuestLocation copy$default(GuestLocation guestLocation, String str, GuestIDTypeDTO guestIDTypeDTO, Location location, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestLocation.guestId;
        }
        if ((i & 2) != 0) {
            guestIDTypeDTO = guestLocation.guestIDTypeDTO;
        }
        if ((i & 4) != 0) {
            location = guestLocation.location;
        }
        return guestLocation.copy(str, guestIDTypeDTO, location);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestIDTypeDTO getGuestIDTypeDTO() {
        return this.guestIDTypeDTO;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    public final GuestLocation copy(String guestId, GuestIDTypeDTO guestIDTypeDTO, Location location) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIDTypeDTO");
        Intrinsics.checkNotNullParameter(location, "location");
        return new GuestLocation(guestId, guestIDTypeDTO, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestLocation)) {
            return false;
        }
        GuestLocation guestLocation = (GuestLocation) other;
        return Intrinsics.areEqual(this.guestId, guestLocation.guestId) && this.guestIDTypeDTO == guestLocation.guestIDTypeDTO && Intrinsics.areEqual(this.location, guestLocation.location);
    }

    public final GuestIDTypeDTO getGuestIDTypeDTO() {
        return this.guestIDTypeDTO;
    }

    public final String getGuestId() {
        return this.guestId;
    }

    public final Location getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (((this.guestId.hashCode() * 31) + this.guestIDTypeDTO.hashCode()) * 31) + this.location.hashCode();
    }

    public String toString() {
        return "GuestLocation(guestId=" + this.guestId + ", guestIDTypeDTO=" + this.guestIDTypeDTO + ", location=" + this.location + ")";
    }
}
