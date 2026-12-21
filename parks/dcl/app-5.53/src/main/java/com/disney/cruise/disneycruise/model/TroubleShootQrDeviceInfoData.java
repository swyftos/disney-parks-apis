package com.disney.cruise.disneycruise.model;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleShootQrDeviceInfoData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;", "", "", "deviceModel", "appVersion", "osVersion", "timeZone", "platform", "deviceDate", "deviceUuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeviceModel", "getAppVersion", "getOsVersion", "getTimeZone", "getPlatform", "getDeviceDate", "getDeviceUuid", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TroubleShootQrDeviceInfoData {

    @SerializedName("av")
    private final String appVersion;

    @SerializedName("dd")
    private final String deviceDate;

    @SerializedName("dm")
    private final String deviceModel;

    @SerializedName("UUID")
    private final String deviceUuid;

    @SerializedName("osv")
    private final String osVersion;

    @SerializedName(Constants.BRAZE_PUSH_PRIORITY_KEY)
    private final String platform;

    @SerializedName("tz")
    private final String timeZone;

    public TroubleShootQrDeviceInfoData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TroubleShootQrDeviceInfoData)) {
            return false;
        }
        TroubleShootQrDeviceInfoData troubleShootQrDeviceInfoData = (TroubleShootQrDeviceInfoData) other;
        return Intrinsics.areEqual(this.deviceModel, troubleShootQrDeviceInfoData.deviceModel) && Intrinsics.areEqual(this.appVersion, troubleShootQrDeviceInfoData.appVersion) && Intrinsics.areEqual(this.osVersion, troubleShootQrDeviceInfoData.osVersion) && Intrinsics.areEqual(this.timeZone, troubleShootQrDeviceInfoData.timeZone) && Intrinsics.areEqual(this.platform, troubleShootQrDeviceInfoData.platform) && Intrinsics.areEqual(this.deviceDate, troubleShootQrDeviceInfoData.deviceDate) && Intrinsics.areEqual(this.deviceUuid, troubleShootQrDeviceInfoData.deviceUuid);
    }

    public int hashCode() {
        String str = this.deviceModel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timeZone;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.platform;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceUuid;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "TroubleShootQrDeviceInfoData(deviceModel=" + this.deviceModel + ", appVersion=" + this.appVersion + ", osVersion=" + this.osVersion + ", timeZone=" + this.timeZone + ", platform=" + this.platform + ", deviceDate=" + this.deviceDate + ", deviceUuid=" + this.deviceUuid + ")";
    }

    public TroubleShootQrDeviceInfoData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.deviceModel = str;
        this.appVersion = str2;
        this.osVersion = str3;
        this.timeZone = str4;
        this.platform = str5;
        this.deviceDate = str6;
        this.deviceUuid = str7;
    }

    public /* synthetic */ TroubleShootQrDeviceInfoData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
