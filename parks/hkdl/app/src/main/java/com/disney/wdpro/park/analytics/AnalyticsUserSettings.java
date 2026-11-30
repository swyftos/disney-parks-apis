package com.disney.wdpro.park.analytics;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.park.analytics.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/analytics/b;", "", "", "locationInfo", "bluetoothEnabled", "optin", "bluetoothBackground", "locationDevice", "locationPrecise", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "f", "a", "c", "e", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticsUserSettings {
    private final String bluetoothBackground;
    private final String bluetoothEnabled;
    private final String locationDevice;
    private final String locationInfo;
    private final String locationPrecise;
    private final String optin;

    public AnalyticsUserSettings(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "locationInfo");
        Intrinsics.checkNotNullParameter(str2, "bluetoothEnabled");
        Intrinsics.checkNotNullParameter(str3, "optin");
        Intrinsics.checkNotNullParameter(str4, "bluetoothBackground");
        Intrinsics.checkNotNullParameter(str5, "locationDevice");
        Intrinsics.checkNotNullParameter(str6, "locationPrecise");
        this.locationInfo = str;
        this.bluetoothEnabled = str2;
        this.optin = str3;
        this.bluetoothBackground = str4;
        this.locationDevice = str5;
        this.locationPrecise = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBluetoothBackground() {
        return this.bluetoothBackground;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBluetoothEnabled() {
        return this.bluetoothEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLocationDevice() {
        return this.locationDevice;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLocationInfo() {
        return this.locationInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLocationPrecise() {
        return this.locationPrecise;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsUserSettings)) {
            return false;
        }
        AnalyticsUserSettings analyticsUserSettings = (AnalyticsUserSettings) other;
        return Intrinsics.areEqual(this.locationInfo, analyticsUserSettings.locationInfo) && Intrinsics.areEqual(this.bluetoothEnabled, analyticsUserSettings.bluetoothEnabled) && Intrinsics.areEqual(this.optin, analyticsUserSettings.optin) && Intrinsics.areEqual(this.bluetoothBackground, analyticsUserSettings.bluetoothBackground) && Intrinsics.areEqual(this.locationDevice, analyticsUserSettings.locationDevice) && Intrinsics.areEqual(this.locationPrecise, analyticsUserSettings.locationPrecise);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getOptin() {
        return this.optin;
    }

    public int hashCode() {
        return (((((((((this.locationInfo.hashCode() * 31) + this.bluetoothEnabled.hashCode()) * 31) + this.optin.hashCode()) * 31) + this.bluetoothBackground.hashCode()) * 31) + this.locationDevice.hashCode()) * 31) + this.locationPrecise.hashCode();
    }

    public String toString() {
        return "AnalyticsUserSettings(locationInfo=" + this.locationInfo + ", bluetoothEnabled=" + this.bluetoothEnabled + ", optin=" + this.optin + ", bluetoothBackground=" + this.bluetoothBackground + ", locationDevice=" + this.locationDevice + ", locationPrecise=" + this.locationPrecise + ")";
    }
}
