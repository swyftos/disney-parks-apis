package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIdentifierDTO;", C4Constants.LogDomain.DEFAULT, "guestId", C4Constants.LogDomain.DEFAULT, "guestIDTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;)V", "getGuestId", "()Ljava/lang/String;", "getGuestIDTypeDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestIDTypeDTO;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GuestIdentifierDTO {
    private final GuestIDTypeDTO guestIDTypeDTO;
    private final String guestId;

    public GuestIdentifierDTO(String str, GuestIDTypeDTO guestIDTypeDTO) {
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestIDTypeDTO getGuestIDTypeDTO() {
        return this.guestIDTypeDTO;
    }

    public final GuestIdentifierDTO copy(String guestId, GuestIDTypeDTO guestIDTypeDTO) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestIDTypeDTO, "guestIDTypeDTO");
        return new GuestIdentifierDTO(guestId, guestIDTypeDTO);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestIdentifierDTO)) {
            return false;
        }
        GuestIdentifierDTO guestIdentifierDTO = (GuestIdentifierDTO) other;
        return Intrinsics.areEqual(this.guestId, guestIdentifierDTO.guestId) && this.guestIDTypeDTO == guestIdentifierDTO.guestIDTypeDTO;
    }

    public final GuestIDTypeDTO getGuestIDTypeDTO() {
        return this.guestIDTypeDTO;
    }

    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        return (this.guestId.hashCode() * 31) + this.guestIDTypeDTO.hashCode();
    }

    public String toString() {
        return "GuestIdentifierDTO(guestId=" + this.guestId + ", guestIDTypeDTO=" + this.guestIDTypeDTO + ")";
    }
}
