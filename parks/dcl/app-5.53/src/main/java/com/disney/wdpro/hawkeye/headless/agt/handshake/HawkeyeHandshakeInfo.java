package com.disney.wdpro.hawkeye.headless.agt.handshake;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeHandshakeInformationRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInfo;", "", "", "physicalAddress", "endpointId", "", "mtu", "maxTransactionalSize", "serialNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPhysicalAddress", "getEndpointId", "I", "getMtu", "getMaxTransactionalSize", "getSerialNumber", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyeHandshakeInfo {
    private final String endpointId;
    private final int maxTransactionalSize;
    private final int mtu;
    private final String physicalAddress;
    private final String serialNumber;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeHandshakeInfo)) {
            return false;
        }
        HawkeyeHandshakeInfo hawkeyeHandshakeInfo = (HawkeyeHandshakeInfo) other;
        return Intrinsics.areEqual(this.physicalAddress, hawkeyeHandshakeInfo.physicalAddress) && Intrinsics.areEqual(this.endpointId, hawkeyeHandshakeInfo.endpointId) && this.mtu == hawkeyeHandshakeInfo.mtu && this.maxTransactionalSize == hawkeyeHandshakeInfo.maxTransactionalSize && Intrinsics.areEqual(this.serialNumber, hawkeyeHandshakeInfo.serialNumber);
    }

    public int hashCode() {
        return (((((((this.physicalAddress.hashCode() * 31) + this.endpointId.hashCode()) * 31) + Integer.hashCode(this.mtu)) * 31) + Integer.hashCode(this.maxTransactionalSize)) * 31) + this.serialNumber.hashCode();
    }

    public String toString() {
        return "HawkeyeHandshakeInfo(physicalAddress=" + this.physicalAddress + ", endpointId=" + this.endpointId + ", mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ", serialNumber=" + this.serialNumber + ')';
    }

    public HawkeyeHandshakeInfo(String physicalAddress, String endpointId, int i, int i2, String serialNumber) {
        Intrinsics.checkNotNullParameter(physicalAddress, "physicalAddress");
        Intrinsics.checkNotNullParameter(endpointId, "endpointId");
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        this.physicalAddress = physicalAddress;
        this.endpointId = endpointId;
        this.mtu = i;
        this.maxTransactionalSize = i2;
        this.serialNumber = serialNumber;
    }

    public final String getPhysicalAddress() {
        return this.physicalAddress;
    }

    public final String getEndpointId() {
        return this.endpointId;
    }

    public final int getMtu() {
        return this.mtu;
    }

    public final int getMaxTransactionalSize() {
        return this.maxTransactionalSize;
    }

    public final String getSerialNumber() {
        return this.serialNumber;
    }
}
