package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/acp/model/SensorAnalyticsSetting;", "Ljava/io/Serializable;", "sensorToggleOff", "", "sensorAutoTrackToggleOff", "sensorLoginToggleOff", "sensorDataServerUrl", "", "iOSLowestVersion", "androidLowestVersion", "popupToggleOff", "popupServiceUrl", "iOSPopupLowestVersion", "androidPopupLowestVersion", "<init>", "(ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSensorToggleOff", "()Z", "getSensorAutoTrackToggleOff", "getSensorLoginToggleOff", "getSensorDataServerUrl", "()Ljava/lang/String;", "getIOSLowestVersion", "getAndroidLowestVersion", "getPopupToggleOff", "getPopupServiceUrl", "getIOSPopupLowestVersion", "getAndroidPopupLowestVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SensorAnalyticsSetting implements Serializable {
    private final String androidLowestVersion;

    @SerializedName("androidPopupLowestVersion")
    private final String androidPopupLowestVersion;
    private final String iOSLowestVersion;

    @SerializedName("iOSPopupLowestVersion")
    private final String iOSPopupLowestVersion;

    @SerializedName("SensorsPopupServiceUrl")
    private final String popupServiceUrl;

    @SerializedName("SensorsPopupToggleOff")
    private final boolean popupToggleOff;

    @SerializedName("SensorAutoTrackToggleOff")
    private final boolean sensorAutoTrackToggleOff;

    @SerializedName("SensorDataServerUrl")
    private final String sensorDataServerUrl;

    @SerializedName("SensorLoginToggleOff")
    private final boolean sensorLoginToggleOff;

    @SerializedName("SensorToggleOff")
    private final boolean sensorToggleOff;

    public SensorAnalyticsSetting(boolean z, boolean z2, boolean z3, String sensorDataServerUrl, String iOSLowestVersion, String androidLowestVersion, boolean z4, String popupServiceUrl, String iOSPopupLowestVersion, String androidPopupLowestVersion) {
        Intrinsics.checkNotNullParameter(sensorDataServerUrl, "sensorDataServerUrl");
        Intrinsics.checkNotNullParameter(iOSLowestVersion, "iOSLowestVersion");
        Intrinsics.checkNotNullParameter(androidLowestVersion, "androidLowestVersion");
        Intrinsics.checkNotNullParameter(popupServiceUrl, "popupServiceUrl");
        Intrinsics.checkNotNullParameter(iOSPopupLowestVersion, "iOSPopupLowestVersion");
        Intrinsics.checkNotNullParameter(androidPopupLowestVersion, "androidPopupLowestVersion");
        this.sensorToggleOff = z;
        this.sensorAutoTrackToggleOff = z2;
        this.sensorLoginToggleOff = z3;
        this.sensorDataServerUrl = sensorDataServerUrl;
        this.iOSLowestVersion = iOSLowestVersion;
        this.androidLowestVersion = androidLowestVersion;
        this.popupToggleOff = z4;
        this.popupServiceUrl = popupServiceUrl;
        this.iOSPopupLowestVersion = iOSPopupLowestVersion;
        this.androidPopupLowestVersion = androidPopupLowestVersion;
    }

    public static /* synthetic */ SensorAnalyticsSetting copy$default(SensorAnalyticsSetting sensorAnalyticsSetting, boolean z, boolean z2, boolean z3, String str, String str2, String str3, boolean z4, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sensorAnalyticsSetting.sensorToggleOff;
        }
        if ((i & 2) != 0) {
            z2 = sensorAnalyticsSetting.sensorAutoTrackToggleOff;
        }
        if ((i & 4) != 0) {
            z3 = sensorAnalyticsSetting.sensorLoginToggleOff;
        }
        if ((i & 8) != 0) {
            str = sensorAnalyticsSetting.sensorDataServerUrl;
        }
        if ((i & 16) != 0) {
            str2 = sensorAnalyticsSetting.iOSLowestVersion;
        }
        if ((i & 32) != 0) {
            str3 = sensorAnalyticsSetting.androidLowestVersion;
        }
        if ((i & 64) != 0) {
            z4 = sensorAnalyticsSetting.popupToggleOff;
        }
        if ((i & 128) != 0) {
            str4 = sensorAnalyticsSetting.popupServiceUrl;
        }
        if ((i & 256) != 0) {
            str5 = sensorAnalyticsSetting.iOSPopupLowestVersion;
        }
        if ((i & 512) != 0) {
            str6 = sensorAnalyticsSetting.androidPopupLowestVersion;
        }
        String str7 = str5;
        String str8 = str6;
        boolean z5 = z4;
        String str9 = str4;
        String str10 = str2;
        String str11 = str3;
        return sensorAnalyticsSetting.copy(z, z2, z3, str, str10, str11, z5, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSensorToggleOff() {
        return this.sensorToggleOff;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAndroidPopupLowestVersion() {
        return this.androidPopupLowestVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSensorAutoTrackToggleOff() {
        return this.sensorAutoTrackToggleOff;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSensorLoginToggleOff() {
        return this.sensorLoginToggleOff;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSensorDataServerUrl() {
        return this.sensorDataServerUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIOSLowestVersion() {
        return this.iOSLowestVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAndroidLowestVersion() {
        return this.androidLowestVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPopupToggleOff() {
        return this.popupToggleOff;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPopupServiceUrl() {
        return this.popupServiceUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIOSPopupLowestVersion() {
        return this.iOSPopupLowestVersion;
    }

    public final SensorAnalyticsSetting copy(boolean sensorToggleOff, boolean sensorAutoTrackToggleOff, boolean sensorLoginToggleOff, String sensorDataServerUrl, String iOSLowestVersion, String androidLowestVersion, boolean popupToggleOff, String popupServiceUrl, String iOSPopupLowestVersion, String androidPopupLowestVersion) {
        Intrinsics.checkNotNullParameter(sensorDataServerUrl, "sensorDataServerUrl");
        Intrinsics.checkNotNullParameter(iOSLowestVersion, "iOSLowestVersion");
        Intrinsics.checkNotNullParameter(androidLowestVersion, "androidLowestVersion");
        Intrinsics.checkNotNullParameter(popupServiceUrl, "popupServiceUrl");
        Intrinsics.checkNotNullParameter(iOSPopupLowestVersion, "iOSPopupLowestVersion");
        Intrinsics.checkNotNullParameter(androidPopupLowestVersion, "androidPopupLowestVersion");
        return new SensorAnalyticsSetting(sensorToggleOff, sensorAutoTrackToggleOff, sensorLoginToggleOff, sensorDataServerUrl, iOSLowestVersion, androidLowestVersion, popupToggleOff, popupServiceUrl, iOSPopupLowestVersion, androidPopupLowestVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorAnalyticsSetting)) {
            return false;
        }
        SensorAnalyticsSetting sensorAnalyticsSetting = (SensorAnalyticsSetting) other;
        return this.sensorToggleOff == sensorAnalyticsSetting.sensorToggleOff && this.sensorAutoTrackToggleOff == sensorAnalyticsSetting.sensorAutoTrackToggleOff && this.sensorLoginToggleOff == sensorAnalyticsSetting.sensorLoginToggleOff && Intrinsics.areEqual(this.sensorDataServerUrl, sensorAnalyticsSetting.sensorDataServerUrl) && Intrinsics.areEqual(this.iOSLowestVersion, sensorAnalyticsSetting.iOSLowestVersion) && Intrinsics.areEqual(this.androidLowestVersion, sensorAnalyticsSetting.androidLowestVersion) && this.popupToggleOff == sensorAnalyticsSetting.popupToggleOff && Intrinsics.areEqual(this.popupServiceUrl, sensorAnalyticsSetting.popupServiceUrl) && Intrinsics.areEqual(this.iOSPopupLowestVersion, sensorAnalyticsSetting.iOSPopupLowestVersion) && Intrinsics.areEqual(this.androidPopupLowestVersion, sensorAnalyticsSetting.androidPopupLowestVersion);
    }

    public final String getAndroidLowestVersion() {
        return this.androidLowestVersion;
    }

    public final String getAndroidPopupLowestVersion() {
        return this.androidPopupLowestVersion;
    }

    public final String getIOSLowestVersion() {
        return this.iOSLowestVersion;
    }

    public final String getIOSPopupLowestVersion() {
        return this.iOSPopupLowestVersion;
    }

    public final String getPopupServiceUrl() {
        return this.popupServiceUrl;
    }

    public final boolean getPopupToggleOff() {
        return this.popupToggleOff;
    }

    public final boolean getSensorAutoTrackToggleOff() {
        return this.sensorAutoTrackToggleOff;
    }

    public final String getSensorDataServerUrl() {
        return this.sensorDataServerUrl;
    }

    public final boolean getSensorLoginToggleOff() {
        return this.sensorLoginToggleOff;
    }

    public final boolean getSensorToggleOff() {
        return this.sensorToggleOff;
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.sensorToggleOff) * 31) + Boolean.hashCode(this.sensorAutoTrackToggleOff)) * 31) + Boolean.hashCode(this.sensorLoginToggleOff)) * 31) + this.sensorDataServerUrl.hashCode()) * 31) + this.iOSLowestVersion.hashCode()) * 31) + this.androidLowestVersion.hashCode()) * 31) + Boolean.hashCode(this.popupToggleOff)) * 31) + this.popupServiceUrl.hashCode()) * 31) + this.iOSPopupLowestVersion.hashCode()) * 31) + this.androidPopupLowestVersion.hashCode();
    }

    public String toString() {
        return "SensorAnalyticsSetting(sensorToggleOff=" + this.sensorToggleOff + ", sensorAutoTrackToggleOff=" + this.sensorAutoTrackToggleOff + ", sensorLoginToggleOff=" + this.sensorLoginToggleOff + ", sensorDataServerUrl=" + this.sensorDataServerUrl + ", iOSLowestVersion=" + this.iOSLowestVersion + ", androidLowestVersion=" + this.androidLowestVersion + ", popupToggleOff=" + this.popupToggleOff + ", popupServiceUrl=" + this.popupServiceUrl + ", iOSPopupLowestVersion=" + this.iOSPopupLowestVersion + ", androidPopupLowestVersion=" + this.androidPopupLowestVersion + ")";
    }
}
