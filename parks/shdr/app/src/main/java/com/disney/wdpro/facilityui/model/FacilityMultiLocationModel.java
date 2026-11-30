package com.disney.wdpro.facilityui.model;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FacilityMultiLocationModel;", "Ljava/io/Serializable;", "poiFacilityId", "", "locationName", "latLng", "Lcom/baidu/mapapi/model/LatLng;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/baidu/mapapi/model/LatLng;)V", "getPoiFacilityId", "()Ljava/lang/String;", "getLocationName", "getLatLng", "()Lcom/baidu/mapapi/model/LatLng;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacilityMultiLocationModel implements Serializable {
    private final LatLng latLng;
    private final String locationName;
    private final String poiFacilityId;

    public FacilityMultiLocationModel(String str, String str2, LatLng latLng) {
        this.poiFacilityId = str;
        this.locationName = str2;
        this.latLng = latLng;
    }

    public static /* synthetic */ FacilityMultiLocationModel copy$default(FacilityMultiLocationModel facilityMultiLocationModel, String str, String str2, LatLng latLng, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityMultiLocationModel.poiFacilityId;
        }
        if ((i & 2) != 0) {
            str2 = facilityMultiLocationModel.locationName;
        }
        if ((i & 4) != 0) {
            latLng = facilityMultiLocationModel.latLng;
        }
        return facilityMultiLocationModel.copy(str, str2, latLng);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoiFacilityId() {
        return this.poiFacilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationName() {
        return this.locationName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LatLng getLatLng() {
        return this.latLng;
    }

    public final FacilityMultiLocationModel copy(String poiFacilityId, String locationName, LatLng latLng) {
        return new FacilityMultiLocationModel(poiFacilityId, locationName, latLng);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityMultiLocationModel)) {
            return false;
        }
        FacilityMultiLocationModel facilityMultiLocationModel = (FacilityMultiLocationModel) other;
        return Intrinsics.areEqual(this.poiFacilityId, facilityMultiLocationModel.poiFacilityId) && Intrinsics.areEqual(this.locationName, facilityMultiLocationModel.locationName) && Intrinsics.areEqual(this.latLng, facilityMultiLocationModel.latLng);
    }

    public final LatLng getLatLng() {
        return this.latLng;
    }

    public final String getLocationName() {
        return this.locationName;
    }

    public final String getPoiFacilityId() {
        return this.poiFacilityId;
    }

    public int hashCode() {
        String str = this.poiFacilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.locationName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LatLng latLng = this.latLng;
        return iHashCode2 + (latLng != null ? latLng.hashCode() : 0);
    }

    public String toString() {
        return "FacilityMultiLocationModel(poiFacilityId=" + this.poiFacilityId + ", locationName=" + this.locationName + ", latLng=" + this.latLng + ")";
    }
}
