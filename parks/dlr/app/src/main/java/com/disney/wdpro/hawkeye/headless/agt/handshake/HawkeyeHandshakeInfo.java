package com.disney.wdpro.hawkeye.headless.agt.handshake;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", StringUtils.EMPTY, StringUtils.EMPTY, "physicalAddress", "endpointId", StringUtils.EMPTY, "mtu", "maxTransactionalSize", "serialNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "a", "I", "c", "b", "e", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeHandshakeInfo {

    @NotNull
    private final String endpointId;
    private final int maxTransactionalSize;
    private final int mtu;

    @NotNull
    private final String physicalAddress;

    @NotNull
    private final String serialNumber;

    public HawkeyeHandshakeInfo(@NotNull String str, @NotNull String str2, int i, int i2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "physicalAddress");
        Intrinsics.checkNotNullParameter(str2, "endpointId");
        Intrinsics.checkNotNullParameter(str3, "serialNumber");
        this.physicalAddress = str;
        this.endpointId = str2;
        this.mtu = i;
        this.maxTransactionalSize = i2;
        this.serialNumber = str3;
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
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "HawkeyeHandshakeInfo(physicalAddress=" + this.physicalAddress + ", endpointId=" + this.endpointId + ", mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ", serialNumber=" + this.serialNumber + ")";
    }
}
