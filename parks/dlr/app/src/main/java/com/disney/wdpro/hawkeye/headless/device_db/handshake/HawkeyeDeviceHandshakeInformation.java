package com.disney.wdpro.hawkeye.headless.device_db.handshake;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.device_db.handshake.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/a;", StringUtils.EMPTY, StringUtils.EMPTY, "physicalAddress", "vid", "endpointId", StringUtils.EMPTY, "mtu", "maxTransactionalSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "e", "a", "I", "c", "b", "hawkeye-headless-device-db_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeDeviceHandshakeInformation {

    @NotNull
    private final String endpointId;
    private final int maxTransactionalSize;
    private final int mtu;

    @NotNull
    private final String physicalAddress;

    @NotNull
    private final String vid;

    public HawkeyeDeviceHandshakeInformation(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "physicalAddress");
        Intrinsics.checkNotNullParameter(str2, "vid");
        Intrinsics.checkNotNullParameter(str3, "endpointId");
        this.physicalAddress = str;
        this.vid = str2;
        this.endpointId = str3;
        this.mtu = i;
        this.maxTransactionalSize = i2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEndpointId() {
        return this.endpointId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMaxTransactionalSize() {
        return this.maxTransactionalSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMtu() {
        return this.mtu;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPhysicalAddress() {
        return this.physicalAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "HawkeyeDeviceHandshakeInformation(physicalAddress=" + this.physicalAddress + ", vid=" + this.vid + ", endpointId=" + this.endpointId + ", mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ")";
    }
}
