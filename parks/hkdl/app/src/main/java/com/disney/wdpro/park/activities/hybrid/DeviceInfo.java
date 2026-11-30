package com.disney.wdpro.park.activities.hybrid;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b \u0010\u0017J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b-\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b.\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b/\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b0\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b1\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b2\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b3\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b4\u0010\u001fR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b5\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b6\u0010\u001f¨\u00067"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/DeviceInfo;", "Landroid/os/Parcelable;", "", "guestFirstName", "guestLastName", "email", "appName", "appVersion", "swid", "deviceName", "osVersion", "deviceManufacturer", "deviceModel", "osName", "networkProvider", "networkStrength", "batteryLevel", "language", "timezone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestFirstName", "getGuestLastName", "getEmail", "getAppName", "getAppVersion", "getSwid", "getDeviceName", "getOsVersion", "getDeviceManufacturer", "getDeviceModel", "getOsName", "getNetworkProvider", "getNetworkStrength", "getBatteryLevel", "getLanguage", "getTimezone", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeviceInfo implements Parcelable {
    private final String appName;
    private final String appVersion;
    private final String batteryLevel;
    private final String deviceManufacturer;
    private final String deviceModel;
    private final String deviceName;
    private final String email;
    private final String guestFirstName;
    private final String guestLastName;
    private final String language;
    private final String networkProvider;
    private final String networkStrength;
    private final String osName;
    private final String osVersion;
    private final String swid;
    private final String timezone;
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeviceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeviceInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DeviceInfo[] newArray(int i) {
            return new DeviceInfo[i];
        }
    }

    public DeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        Intrinsics.checkNotNullParameter(str, "guestFirstName");
        Intrinsics.checkNotNullParameter(str2, "guestLastName");
        Intrinsics.checkNotNullParameter(str3, "email");
        Intrinsics.checkNotNullParameter(str4, "appName");
        Intrinsics.checkNotNullParameter(str5, "appVersion");
        Intrinsics.checkNotNullParameter(str6, "swid");
        Intrinsics.checkNotNullParameter(str7, "deviceName");
        Intrinsics.checkNotNullParameter(str8, "osVersion");
        Intrinsics.checkNotNullParameter(str9, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(str10, "deviceModel");
        Intrinsics.checkNotNullParameter(str11, "osName");
        Intrinsics.checkNotNullParameter(str12, "networkProvider");
        Intrinsics.checkNotNullParameter(str13, "networkStrength");
        Intrinsics.checkNotNullParameter(str14, "batteryLevel");
        Intrinsics.checkNotNullParameter(str15, "language");
        Intrinsics.checkNotNullParameter(str16, "timezone");
        this.guestFirstName = str;
        this.guestLastName = str2;
        this.email = str3;
        this.appName = str4;
        this.appVersion = str5;
        this.swid = str6;
        this.deviceName = str7;
        this.osVersion = str8;
        this.deviceManufacturer = str9;
        this.deviceModel = str10;
        this.osName = str11;
        this.networkProvider = str12;
        this.networkStrength = str13;
        this.batteryLevel = str14;
        this.language = str15;
        this.timezone = str16;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.areEqual(this.guestFirstName, deviceInfo.guestFirstName) && Intrinsics.areEqual(this.guestLastName, deviceInfo.guestLastName) && Intrinsics.areEqual(this.email, deviceInfo.email) && Intrinsics.areEqual(this.appName, deviceInfo.appName) && Intrinsics.areEqual(this.appVersion, deviceInfo.appVersion) && Intrinsics.areEqual(this.swid, deviceInfo.swid) && Intrinsics.areEqual(this.deviceName, deviceInfo.deviceName) && Intrinsics.areEqual(this.osVersion, deviceInfo.osVersion) && Intrinsics.areEqual(this.deviceManufacturer, deviceInfo.deviceManufacturer) && Intrinsics.areEqual(this.deviceModel, deviceInfo.deviceModel) && Intrinsics.areEqual(this.osName, deviceInfo.osName) && Intrinsics.areEqual(this.networkProvider, deviceInfo.networkProvider) && Intrinsics.areEqual(this.networkStrength, deviceInfo.networkStrength) && Intrinsics.areEqual(this.batteryLevel, deviceInfo.batteryLevel) && Intrinsics.areEqual(this.language, deviceInfo.language) && Intrinsics.areEqual(this.timezone, deviceInfo.timezone);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.guestFirstName.hashCode() * 31) + this.guestLastName.hashCode()) * 31) + this.email.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.swid.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.deviceManufacturer.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.osName.hashCode()) * 31) + this.networkProvider.hashCode()) * 31) + this.networkStrength.hashCode()) * 31) + this.batteryLevel.hashCode()) * 31) + this.language.hashCode()) * 31) + this.timezone.hashCode();
    }

    public String toString() {
        return "DeviceInfo(guestFirstName=" + this.guestFirstName + ", guestLastName=" + this.guestLastName + ", email=" + this.email + ", appName=" + this.appName + ", appVersion=" + this.appVersion + ", swid=" + this.swid + ", deviceName=" + this.deviceName + ", osVersion=" + this.osVersion + ", deviceManufacturer=" + this.deviceManufacturer + ", deviceModel=" + this.deviceModel + ", osName=" + this.osName + ", networkProvider=" + this.networkProvider + ", networkStrength=" + this.networkStrength + ", batteryLevel=" + this.batteryLevel + ", language=" + this.language + ", timezone=" + this.timezone + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.guestFirstName);
        dest.writeString(this.guestLastName);
        dest.writeString(this.email);
        dest.writeString(this.appName);
        dest.writeString(this.appVersion);
        dest.writeString(this.swid);
        dest.writeString(this.deviceName);
        dest.writeString(this.osVersion);
        dest.writeString(this.deviceManufacturer);
        dest.writeString(this.deviceModel);
        dest.writeString(this.osName);
        dest.writeString(this.networkProvider);
        dest.writeString(this.networkStrength);
        dest.writeString(this.batteryLevel);
        dest.writeString(this.language);
        dest.writeString(this.timezone);
    }
}
