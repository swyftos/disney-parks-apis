package com.disney.wdpro.hawkeye.headless.device_db;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeDeviceState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;", "", "", "vid", "deviceAddress", "", "deviceTokenExpirationTimestamp", "", "tokenNeedsRefresh", "serverTokenExpirationTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/Long;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/Long;)Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "getDeviceAddress", "J", "getDeviceTokenExpirationTimestamp", "()J", "Z", "getTokenNeedsRefresh", "()Z", "Ljava/lang/Long;", "getServerTokenExpirationTimestamp", "()Ljava/lang/Long;", "hawkeye-headless-device-db_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyeDeviceState {
    private final String deviceAddress;
    private final long deviceTokenExpirationTimestamp;
    private final Long serverTokenExpirationTimestamp;
    private final boolean tokenNeedsRefresh;
    private final String vid;

    public static /* synthetic */ HawkeyeDeviceState copy$default(HawkeyeDeviceState hawkeyeDeviceState, String str, String str2, long j, boolean z, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hawkeyeDeviceState.vid;
        }
        if ((i & 2) != 0) {
            str2 = hawkeyeDeviceState.deviceAddress;
        }
        if ((i & 4) != 0) {
            j = hawkeyeDeviceState.deviceTokenExpirationTimestamp;
        }
        if ((i & 8) != 0) {
            z = hawkeyeDeviceState.tokenNeedsRefresh;
        }
        if ((i & 16) != 0) {
            l = hawkeyeDeviceState.serverTokenExpirationTimestamp;
        }
        long j2 = j;
        return hawkeyeDeviceState.copy(str, str2, j2, z, l);
    }

    public final HawkeyeDeviceState copy(String vid, String deviceAddress, long deviceTokenExpirationTimestamp, boolean tokenNeedsRefresh, Long serverTokenExpirationTimestamp) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        return new HawkeyeDeviceState(vid, deviceAddress, deviceTokenExpirationTimestamp, tokenNeedsRefresh, serverTokenExpirationTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDeviceState)) {
            return false;
        }
        HawkeyeDeviceState hawkeyeDeviceState = (HawkeyeDeviceState) other;
        return Intrinsics.areEqual(this.vid, hawkeyeDeviceState.vid) && Intrinsics.areEqual(this.deviceAddress, hawkeyeDeviceState.deviceAddress) && this.deviceTokenExpirationTimestamp == hawkeyeDeviceState.deviceTokenExpirationTimestamp && this.tokenNeedsRefresh == hawkeyeDeviceState.tokenNeedsRefresh && Intrinsics.areEqual(this.serverTokenExpirationTimestamp, hawkeyeDeviceState.serverTokenExpirationTimestamp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.vid.hashCode() * 31) + this.deviceAddress.hashCode()) * 31) + Long.hashCode(this.deviceTokenExpirationTimestamp)) * 31;
        boolean z = this.tokenNeedsRefresh;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        Long l = this.serverTokenExpirationTimestamp;
        return i + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "HawkeyeDeviceState(vid=" + this.vid + ", deviceAddress=" + this.deviceAddress + ", deviceTokenExpirationTimestamp=" + this.deviceTokenExpirationTimestamp + ", tokenNeedsRefresh=" + this.tokenNeedsRefresh + ", serverTokenExpirationTimestamp=" + this.serverTokenExpirationTimestamp + ')';
    }

    public HawkeyeDeviceState(String vid, String deviceAddress, long j, boolean z, Long l) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        this.vid = vid;
        this.deviceAddress = deviceAddress;
        this.deviceTokenExpirationTimestamp = j;
        this.tokenNeedsRefresh = z;
        this.serverTokenExpirationTimestamp = l;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final long getDeviceTokenExpirationTimestamp() {
        return this.deviceTokenExpirationTimestamp;
    }

    public final boolean getTokenNeedsRefresh() {
        return this.tokenNeedsRefresh;
    }

    public final Long getServerTokenExpirationTimestamp() {
        return this.serverTokenExpirationTimestamp;
    }
}
