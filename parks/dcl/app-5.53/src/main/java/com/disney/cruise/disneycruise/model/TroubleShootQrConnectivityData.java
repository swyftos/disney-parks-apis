package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleShootQrConnectivityData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0004\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;", "", "", "shipConnectionStatus", "isOFUrlReachable", "", "networkName", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getShipConnectionStatus", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getNetworkName", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TroubleShootQrConnectivityData {

    @SerializedName("iofr")
    private final Boolean isOFUrlReachable;

    @SerializedName("nn")
    private final String networkName;

    @SerializedName("scs")
    private final Boolean shipConnectionStatus;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TroubleShootQrConnectivityData)) {
            return false;
        }
        TroubleShootQrConnectivityData troubleShootQrConnectivityData = (TroubleShootQrConnectivityData) other;
        return Intrinsics.areEqual(this.shipConnectionStatus, troubleShootQrConnectivityData.shipConnectionStatus) && Intrinsics.areEqual(this.isOFUrlReachable, troubleShootQrConnectivityData.isOFUrlReachable) && Intrinsics.areEqual(this.networkName, troubleShootQrConnectivityData.networkName);
    }

    public int hashCode() {
        Boolean bool = this.shipConnectionStatus;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isOFUrlReachable;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.networkName;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "TroubleShootQrConnectivityData(shipConnectionStatus=" + this.shipConnectionStatus + ", isOFUrlReachable=" + this.isOFUrlReachable + ", networkName=" + this.networkName + ")";
    }

    public TroubleShootQrConnectivityData(Boolean bool, Boolean bool2, String str) {
        this.shipConnectionStatus = bool;
        this.isOFUrlReachable = bool2;
        this.networkName = str;
    }
}
