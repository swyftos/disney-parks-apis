package com.disney.wdpro.support.acp.model.vdm;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/acp/model/vdm/VDMMigratedConfig;", "Ljava/io/Serializable;", "locationScanSpan", "", "minAppVersionForceUpgradeAndroid", "enableGuestPhoto", "", "mapTilesVersion", "inParkBounds", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getLocationScanSpan", "()Ljava/lang/String;", "getMinAppVersionForceUpgradeAndroid", "getEnableGuestPhoto", "()Z", "getMapTilesVersion", "getInParkBounds", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VDMMigratedConfig implements Serializable {
    private final boolean enableGuestPhoto;
    private final String inParkBounds;
    private final String locationScanSpan;
    private final String mapTilesVersion;
    private final String minAppVersionForceUpgradeAndroid;

    public VDMMigratedConfig(String str, String str2, boolean z, String str3, String str4) {
        this.locationScanSpan = str;
        this.minAppVersionForceUpgradeAndroid = str2;
        this.enableGuestPhoto = z;
        this.mapTilesVersion = str3;
        this.inParkBounds = str4;
    }

    public /* synthetic */ VDMMigratedConfig(String str, String str2, boolean z, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, str3, str4);
    }

    public static /* synthetic */ VDMMigratedConfig copy$default(VDMMigratedConfig vDMMigratedConfig, String str, String str2, boolean z, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vDMMigratedConfig.locationScanSpan;
        }
        if ((i & 2) != 0) {
            str2 = vDMMigratedConfig.minAppVersionForceUpgradeAndroid;
        }
        if ((i & 4) != 0) {
            z = vDMMigratedConfig.enableGuestPhoto;
        }
        if ((i & 8) != 0) {
            str3 = vDMMigratedConfig.mapTilesVersion;
        }
        if ((i & 16) != 0) {
            str4 = vDMMigratedConfig.inParkBounds;
        }
        String str5 = str4;
        boolean z2 = z;
        return vDMMigratedConfig.copy(str, str2, z2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationScanSpan() {
        return this.locationScanSpan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMinAppVersionForceUpgradeAndroid() {
        return this.minAppVersionForceUpgradeAndroid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnableGuestPhoto() {
        return this.enableGuestPhoto;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMapTilesVersion() {
        return this.mapTilesVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInParkBounds() {
        return this.inParkBounds;
    }

    public final VDMMigratedConfig copy(String locationScanSpan, String minAppVersionForceUpgradeAndroid, boolean enableGuestPhoto, String mapTilesVersion, String inParkBounds) {
        return new VDMMigratedConfig(locationScanSpan, minAppVersionForceUpgradeAndroid, enableGuestPhoto, mapTilesVersion, inParkBounds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VDMMigratedConfig)) {
            return false;
        }
        VDMMigratedConfig vDMMigratedConfig = (VDMMigratedConfig) other;
        return Intrinsics.areEqual(this.locationScanSpan, vDMMigratedConfig.locationScanSpan) && Intrinsics.areEqual(this.minAppVersionForceUpgradeAndroid, vDMMigratedConfig.minAppVersionForceUpgradeAndroid) && this.enableGuestPhoto == vDMMigratedConfig.enableGuestPhoto && Intrinsics.areEqual(this.mapTilesVersion, vDMMigratedConfig.mapTilesVersion) && Intrinsics.areEqual(this.inParkBounds, vDMMigratedConfig.inParkBounds);
    }

    public final boolean getEnableGuestPhoto() {
        return this.enableGuestPhoto;
    }

    public final String getInParkBounds() {
        return this.inParkBounds;
    }

    public final String getLocationScanSpan() {
        return this.locationScanSpan;
    }

    public final String getMapTilesVersion() {
        return this.mapTilesVersion;
    }

    public final String getMinAppVersionForceUpgradeAndroid() {
        return this.minAppVersionForceUpgradeAndroid;
    }

    public int hashCode() {
        String str = this.locationScanSpan;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.minAppVersionForceUpgradeAndroid;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.enableGuestPhoto)) * 31;
        String str3 = this.mapTilesVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inParkBounds;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "VDMMigratedConfig(locationScanSpan=" + this.locationScanSpan + ", minAppVersionForceUpgradeAndroid=" + this.minAppVersionForceUpgradeAndroid + ", enableGuestPhoto=" + this.enableGuestPhoto + ", mapTilesVersion=" + this.mapTilesVersion + ", inParkBounds=" + this.inParkBounds + ")";
    }
}
