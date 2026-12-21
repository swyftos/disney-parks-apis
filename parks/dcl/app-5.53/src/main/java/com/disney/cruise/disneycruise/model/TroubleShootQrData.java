package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleShootQrData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/disney/cruise/disneycruise/model/TroubleShootQrData;", "", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;", "connectivityData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;", "deviceInfoData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;", "reachabilityData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrChatConnectionData;", "chatConnectionData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrUserInfoData;", "userInfo", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;", "metricsBase", "", "Lcom/go/disney/disneycruise/network/ServiceResponseData;", "historicalFailedCalls", "<init>", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;Lcom/disney/cruise/disneycruise/model/TroubleShootQrChatConnectionData;Lcom/disney/cruise/disneycruise/model/TroubleShootQrUserInfoData;Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;", "getConnectivityData", "()Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;", "setConnectivityData", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;)V", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;", "getDeviceInfoData", "()Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;", "setDeviceInfoData", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;)V", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;", "getReachabilityData", "()Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;", "setReachabilityData", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;)V", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrChatConnectionData;", "getChatConnectionData", "()Lcom/disney/cruise/disneycruise/model/TroubleShootQrChatConnectionData;", "setChatConnectionData", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrChatConnectionData;)V", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrUserInfoData;", "getUserInfo", "()Lcom/disney/cruise/disneycruise/model/TroubleShootQrUserInfoData;", "setUserInfo", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrUserInfoData;)V", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;", "getMetricsBase", "()Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;", "setMetricsBase", "(Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;)V", "Ljava/util/List;", "getHistoricalFailedCalls", "()Ljava/util/List;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TroubleShootQrData {

    @SerializedName("cc")
    private TroubleShootQrChatConnectionData chatConnectionData;

    @SerializedName("c")
    private TroubleShootQrConnectivityData connectivityData;

    @SerializedName("di")
    private TroubleShootQrDeviceInfoData deviceInfoData;

    @SerializedName("hfc")
    private final List<ServiceResponseData> historicalFailedCalls;

    @SerializedName("nrb")
    private TroubleShootQrMetricsBaseData metricsBase;

    @SerializedName("r")
    private TroubleShootQrReachabilityData reachabilityData;

    @SerializedName("ui")
    private TroubleShootQrUserInfoData userInfo;

    public TroubleShootQrData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TroubleShootQrData)) {
            return false;
        }
        TroubleShootQrData troubleShootQrData = (TroubleShootQrData) other;
        return Intrinsics.areEqual(this.connectivityData, troubleShootQrData.connectivityData) && Intrinsics.areEqual(this.deviceInfoData, troubleShootQrData.deviceInfoData) && Intrinsics.areEqual(this.reachabilityData, troubleShootQrData.reachabilityData) && Intrinsics.areEqual(this.chatConnectionData, troubleShootQrData.chatConnectionData) && Intrinsics.areEqual(this.userInfo, troubleShootQrData.userInfo) && Intrinsics.areEqual(this.metricsBase, troubleShootQrData.metricsBase) && Intrinsics.areEqual(this.historicalFailedCalls, troubleShootQrData.historicalFailedCalls);
    }

    public int hashCode() {
        TroubleShootQrConnectivityData troubleShootQrConnectivityData = this.connectivityData;
        int iHashCode = (troubleShootQrConnectivityData == null ? 0 : troubleShootQrConnectivityData.hashCode()) * 31;
        TroubleShootQrDeviceInfoData troubleShootQrDeviceInfoData = this.deviceInfoData;
        int iHashCode2 = (iHashCode + (troubleShootQrDeviceInfoData == null ? 0 : troubleShootQrDeviceInfoData.hashCode())) * 31;
        TroubleShootQrReachabilityData troubleShootQrReachabilityData = this.reachabilityData;
        int iHashCode3 = (iHashCode2 + (troubleShootQrReachabilityData == null ? 0 : troubleShootQrReachabilityData.hashCode())) * 31;
        TroubleShootQrChatConnectionData troubleShootQrChatConnectionData = this.chatConnectionData;
        int iHashCode4 = (iHashCode3 + (troubleShootQrChatConnectionData == null ? 0 : troubleShootQrChatConnectionData.hashCode())) * 31;
        TroubleShootQrUserInfoData troubleShootQrUserInfoData = this.userInfo;
        int iHashCode5 = (iHashCode4 + (troubleShootQrUserInfoData == null ? 0 : troubleShootQrUserInfoData.hashCode())) * 31;
        TroubleShootQrMetricsBaseData troubleShootQrMetricsBaseData = this.metricsBase;
        int iHashCode6 = (iHashCode5 + (troubleShootQrMetricsBaseData == null ? 0 : troubleShootQrMetricsBaseData.hashCode())) * 31;
        List<ServiceResponseData> list = this.historicalFailedCalls;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TroubleShootQrData(connectivityData=" + this.connectivityData + ", deviceInfoData=" + this.deviceInfoData + ", reachabilityData=" + this.reachabilityData + ", chatConnectionData=" + this.chatConnectionData + ", userInfo=" + this.userInfo + ", metricsBase=" + this.metricsBase + ", historicalFailedCalls=" + this.historicalFailedCalls + ")";
    }

    public TroubleShootQrData(TroubleShootQrConnectivityData troubleShootQrConnectivityData, TroubleShootQrDeviceInfoData troubleShootQrDeviceInfoData, TroubleShootQrReachabilityData troubleShootQrReachabilityData, TroubleShootQrChatConnectionData troubleShootQrChatConnectionData, TroubleShootQrUserInfoData troubleShootQrUserInfoData, TroubleShootQrMetricsBaseData troubleShootQrMetricsBaseData, List<ServiceResponseData> list) {
        this.connectivityData = troubleShootQrConnectivityData;
        this.deviceInfoData = troubleShootQrDeviceInfoData;
        this.reachabilityData = troubleShootQrReachabilityData;
        this.chatConnectionData = troubleShootQrChatConnectionData;
        this.userInfo = troubleShootQrUserInfoData;
        this.metricsBase = troubleShootQrMetricsBaseData;
        this.historicalFailedCalls = list;
    }

    public /* synthetic */ TroubleShootQrData(TroubleShootQrConnectivityData troubleShootQrConnectivityData, TroubleShootQrDeviceInfoData troubleShootQrDeviceInfoData, TroubleShootQrReachabilityData troubleShootQrReachabilityData, TroubleShootQrChatConnectionData troubleShootQrChatConnectionData, TroubleShootQrUserInfoData troubleShootQrUserInfoData, TroubleShootQrMetricsBaseData troubleShootQrMetricsBaseData, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : troubleShootQrConnectivityData, (i & 2) != 0 ? null : troubleShootQrDeviceInfoData, (i & 4) != 0 ? null : troubleShootQrReachabilityData, (i & 8) != 0 ? null : troubleShootQrChatConnectionData, (i & 16) != 0 ? null : troubleShootQrUserInfoData, (i & 32) != 0 ? null : troubleShootQrMetricsBaseData, (i & 64) != 0 ? null : list);
    }
}
