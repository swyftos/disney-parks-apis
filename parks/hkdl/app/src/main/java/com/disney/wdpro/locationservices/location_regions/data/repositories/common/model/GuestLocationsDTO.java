package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", C4Constants.LogDomain.DEFAULT, "gpsPoints", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointDTO;", "user", C4Constants.LogDomain.DEFAULT, "userType", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;)V", "getGpsPoints", "()Ljava/util/List;", "getUser", "()Ljava/lang/String;", "getUserType", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/UserTypeDTO;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GuestLocationsDTO {
    private final List<GPSPointDTO> gpsPoints;
    private final String user;
    private final UserTypeDTO userType;

    public GuestLocationsDTO(List<GPSPointDTO> list, String str, UserTypeDTO userTypeDTO) {
        Intrinsics.checkNotNullParameter(list, "gpsPoints");
        this.gpsPoints = list;
        this.user = str;
        this.userType = userTypeDTO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestLocationsDTO copy$default(GuestLocationsDTO guestLocationsDTO, List list, String str, UserTypeDTO userTypeDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guestLocationsDTO.gpsPoints;
        }
        if ((i & 2) != 0) {
            str = guestLocationsDTO.user;
        }
        if ((i & 4) != 0) {
            userTypeDTO = guestLocationsDTO.userType;
        }
        return guestLocationsDTO.copy(list, str, userTypeDTO);
    }

    public final List<GPSPointDTO> component1() {
        return this.gpsPoints;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UserTypeDTO getUserType() {
        return this.userType;
    }

    public final GuestLocationsDTO copy(List<GPSPointDTO> gpsPoints, String user, UserTypeDTO userType) {
        Intrinsics.checkNotNullParameter(gpsPoints, "gpsPoints");
        return new GuestLocationsDTO(gpsPoints, user, userType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestLocationsDTO)) {
            return false;
        }
        GuestLocationsDTO guestLocationsDTO = (GuestLocationsDTO) other;
        return Intrinsics.areEqual(this.gpsPoints, guestLocationsDTO.gpsPoints) && Intrinsics.areEqual(this.user, guestLocationsDTO.user) && this.userType == guestLocationsDTO.userType;
    }

    public final List<GPSPointDTO> getGpsPoints() {
        return this.gpsPoints;
    }

    public final String getUser() {
        return this.user;
    }

    public final UserTypeDTO getUserType() {
        return this.userType;
    }

    public int hashCode() {
        int iHashCode = this.gpsPoints.hashCode() * 31;
        String str = this.user;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserTypeDTO userTypeDTO = this.userType;
        return iHashCode2 + (userTypeDTO != null ? userTypeDTO.hashCode() : 0);
    }

    public String toString() {
        return "GuestLocationsDTO(gpsPoints=" + this.gpsPoints + ", user=" + this.user + ", userType=" + this.userType + ")";
    }

    public /* synthetic */ GuestLocationsDTO(List list, String str, UserTypeDTO userTypeDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : userTypeDTO);
    }
}
