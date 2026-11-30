package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/Experience;", "Ljava/io/Serializable;", "facility", "", "facilityType", "locationId", "locationType", "parkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacility", "()Ljava/lang/String;", "setFacility", "(Ljava/lang/String;)V", "getFacilityType", "setFacilityType", "getLocationId", "setLocationId", "getLocationType", "setLocationType", "getParkId", "setParkId", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Experience implements Serializable {
    private String facility;
    private String facilityType;
    private String locationId;
    private String locationType;
    private String parkId;

    public Experience(String facility, String facilityType, String locationId, String locationType, String parkId) {
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        this.facility = facility;
        this.facilityType = facilityType;
        this.locationId = locationId;
        this.locationType = locationType;
        this.parkId = parkId;
    }

    public static /* synthetic */ Experience copy$default(Experience experience, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experience.facility;
        }
        if ((i & 2) != 0) {
            str2 = experience.facilityType;
        }
        if ((i & 4) != 0) {
            str3 = experience.locationId;
        }
        if ((i & 8) != 0) {
            str4 = experience.locationType;
        }
        if ((i & 16) != 0) {
            str5 = experience.parkId;
        }
        String str6 = str5;
        String str7 = str3;
        return experience.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacility() {
        return this.facility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    public final Experience copy(String facility, String facilityType, String locationId, String locationType, String parkId) {
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        return new Experience(facility, facilityType, locationId, locationType, parkId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.areEqual(this.facility, experience.facility) && Intrinsics.areEqual(this.facilityType, experience.facilityType) && Intrinsics.areEqual(this.locationId, experience.locationId) && Intrinsics.areEqual(this.locationType, experience.locationType) && Intrinsics.areEqual(this.parkId, experience.parkId);
    }

    public final String getFacility() {
        return this.facility;
    }

    public final String getFacilityType() {
        return this.facilityType;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final String getLocationType() {
        return this.locationType;
    }

    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return (((((((this.facility.hashCode() * 31) + this.facilityType.hashCode()) * 31) + this.locationId.hashCode()) * 31) + this.locationType.hashCode()) * 31) + this.parkId.hashCode();
    }

    public final void setFacility(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facility = str;
    }

    public final void setFacilityType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facilityType = str;
    }

    public final void setLocationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locationId = str;
    }

    public final void setLocationType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locationType = str;
    }

    public final void setParkId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkId = str;
    }

    public String toString() {
        return "Experience(facility=" + this.facility + ", facilityType=" + this.facilityType + ", locationId=" + this.locationId + ", locationType=" + this.locationType + ", parkId=" + this.parkId + ")";
    }
}
