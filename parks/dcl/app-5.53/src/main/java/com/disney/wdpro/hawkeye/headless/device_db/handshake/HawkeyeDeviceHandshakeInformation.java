package com.disney.wdpro.hawkeye.headless.device_db.handshake;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeDeviceHandshakeInformation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformation;", "", "", "physicalAddress", "vid", "endpointId", "", "mtu", "maxTransactionalSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPhysicalAddress", "getVid", "getEndpointId", "I", "getMtu", "getMaxTransactionalSize", "hawkeye-headless-device-db_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyeDeviceHandshakeInformation {
    private final String endpointId;
    private final int maxTransactionalSize;
    private final int mtu;
    private final String physicalAddress;
    private final String vid;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDeviceHandshakeInformation)) {
            return false;
        }
        HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation = (HawkeyeDeviceHandshakeInformation) other;
        return Intrinsics.areEqual(this.physicalAddress, hawkeyeDeviceHandshakeInformation.physicalAddress) && Intrinsics.areEqual(this.vid, hawkeyeDeviceHandshakeInformation.vid) && Intrinsics.areEqual(this.endpointId, hawkeyeDeviceHandshakeInformation.endpointId) && this.mtu == hawkeyeDeviceHandshakeInformation.mtu && this.maxTransactionalSize == hawkeyeDeviceHandshakeInformation.maxTransactionalSize;
    }

    public int hashCode() {
        return (((((((this.physicalAddress.hashCode() * 31) + this.vid.hashCode()) * 31) + this.endpointId.hashCode()) * 31) + Integer.hashCode(this.mtu)) * 31) + Integer.hashCode(this.maxTransactionalSize);
    }

    public String toString() {
        return "HawkeyeDeviceHandshakeInformation(physicalAddress=" + this.physicalAddress + ", vid=" + this.vid + ", endpointId=" + this.endpointId + ", mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ')';
    }

    public HawkeyeDeviceHandshakeInformation(String physicalAddress, String vid, String endpointId, int i, int i2) {
        Intrinsics.checkNotNullParameter(physicalAddress, "physicalAddress");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(endpointId, "endpointId");
        this.physicalAddress = physicalAddress;
        this.vid = vid;
        this.endpointId = endpointId;
        this.mtu = i;
        this.maxTransactionalSize = i2;
    }

    public final String getPhysicalAddress() {
        return this.physicalAddress;
    }

    public final String getVid() {
        return this.vid;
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
}
