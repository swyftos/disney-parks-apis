package com.go.disney.disneycruise.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkVoyageStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0004\"\u0004\b\u001a\u0010\u0011R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u0004\"\u0004\b\u001d\u0010\u0011R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010\u0004\"\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/model/NetworkVoyageStatus;", "Ljava/io/Serializable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "status", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "connectedToShipNetwork", "Z", "getConnectedToShipNetwork", "()Z", "setConnectedToShipNetwork", "(Z)V", "currentShipDateAndTime", "getCurrentShipDateAndTime", "setCurrentShipDateAndTime", "currentShipTimeOffset", "getCurrentShipTimeOffset", "setCurrentShipTimeOffset", "currentShipName", "getCurrentShipName", "setCurrentShipName", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class NetworkVoyageStatus implements Serializable {
    private boolean connectedToShipNetwork;
    private String currentShipDateAndTime;
    private String currentShipName;
    private String currentShipTimeOffset;
    private String status;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkVoyageStatus)) {
            return false;
        }
        NetworkVoyageStatus networkVoyageStatus = (NetworkVoyageStatus) other;
        return Intrinsics.areEqual(this.status, networkVoyageStatus.status) && this.connectedToShipNetwork == networkVoyageStatus.connectedToShipNetwork && Intrinsics.areEqual(this.currentShipDateAndTime, networkVoyageStatus.currentShipDateAndTime) && Intrinsics.areEqual(this.currentShipTimeOffset, networkVoyageStatus.currentShipTimeOffset) && Intrinsics.areEqual(this.currentShipName, networkVoyageStatus.currentShipName);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.connectedToShipNetwork)) * 31;
        String str2 = this.currentShipDateAndTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currentShipTimeOffset;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.currentShipName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "NetworkVoyageStatus(status=" + this.status + ", connectedToShipNetwork=" + this.connectedToShipNetwork + ", currentShipDateAndTime=" + this.currentShipDateAndTime + ", currentShipTimeOffset=" + this.currentShipTimeOffset + ", currentShipName=" + this.currentShipName + ')';
    }

    public final boolean getConnectedToShipNetwork() {
        return this.connectedToShipNetwork;
    }

    public final String getCurrentShipDateAndTime() {
        return this.currentShipDateAndTime;
    }

    public final String getCurrentShipTimeOffset() {
        return this.currentShipTimeOffset;
    }

    public final String getCurrentShipName() {
        return this.currentShipName;
    }
}
