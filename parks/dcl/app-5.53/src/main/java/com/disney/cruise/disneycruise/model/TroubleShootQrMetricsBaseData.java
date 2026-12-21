package com.disney.cruise.disneycruise.model;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleShootQrMetricsBaseData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b \u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\"\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b#\u0010\u0011R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;", "", "", "ghostPackage", "", "pushToken", "lowPowerMode", "", "shipName", "voyageState", "voyageNumber", "stateroom", "voyageStartDate", "voyageEndDate", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getGhostPackage", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "getPushToken", "()Ljava/lang/Boolean;", "getLowPowerMode", "Ljava/lang/String;", "getShipName", "getVoyageState", "getVoyageNumber", "getStateroom", "getVoyageStartDate", "getVoyageEndDate", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TroubleShootQrMetricsBaseData {

    @SerializedName("gp")
    private final Integer ghostPackage;

    @SerializedName("lpm")
    private final Boolean lowPowerMode;

    @SerializedName("pt")
    private final Boolean pushToken;

    @SerializedName("sn")
    private final String shipName;

    @SerializedName(Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY)
    private final String stateroom;

    @SerializedName("ved")
    private final String voyageEndDate;

    @SerializedName("vn")
    private final String voyageNumber;

    @SerializedName("vsd")
    private final String voyageStartDate;

    @SerializedName("vs")
    private final String voyageState;

    public TroubleShootQrMetricsBaseData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TroubleShootQrMetricsBaseData)) {
            return false;
        }
        TroubleShootQrMetricsBaseData troubleShootQrMetricsBaseData = (TroubleShootQrMetricsBaseData) other;
        return Intrinsics.areEqual(this.ghostPackage, troubleShootQrMetricsBaseData.ghostPackage) && Intrinsics.areEqual(this.pushToken, troubleShootQrMetricsBaseData.pushToken) && Intrinsics.areEqual(this.lowPowerMode, troubleShootQrMetricsBaseData.lowPowerMode) && Intrinsics.areEqual(this.shipName, troubleShootQrMetricsBaseData.shipName) && Intrinsics.areEqual(this.voyageState, troubleShootQrMetricsBaseData.voyageState) && Intrinsics.areEqual(this.voyageNumber, troubleShootQrMetricsBaseData.voyageNumber) && Intrinsics.areEqual(this.stateroom, troubleShootQrMetricsBaseData.stateroom) && Intrinsics.areEqual(this.voyageStartDate, troubleShootQrMetricsBaseData.voyageStartDate) && Intrinsics.areEqual(this.voyageEndDate, troubleShootQrMetricsBaseData.voyageEndDate);
    }

    public int hashCode() {
        Integer num = this.ghostPackage;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.pushToken;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.lowPowerMode;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.shipName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.voyageState;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.voyageNumber;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stateroom;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.voyageStartDate;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.voyageEndDate;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "TroubleShootQrMetricsBaseData(ghostPackage=" + this.ghostPackage + ", pushToken=" + this.pushToken + ", lowPowerMode=" + this.lowPowerMode + ", shipName=" + this.shipName + ", voyageState=" + this.voyageState + ", voyageNumber=" + this.voyageNumber + ", stateroom=" + this.stateroom + ", voyageStartDate=" + this.voyageStartDate + ", voyageEndDate=" + this.voyageEndDate + ")";
    }

    public TroubleShootQrMetricsBaseData(Integer num, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6) {
        this.ghostPackage = num;
        this.pushToken = bool;
        this.lowPowerMode = bool2;
        this.shipName = str;
        this.voyageState = str2;
        this.voyageNumber = str3;
        this.stateroom = str4;
        this.voyageStartDate = str5;
        this.voyageEndDate = str6;
    }

    public /* synthetic */ TroubleShootQrMetricsBaseData(Integer num, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6);
    }
}
