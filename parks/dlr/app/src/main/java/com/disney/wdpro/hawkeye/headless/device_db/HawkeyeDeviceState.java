package com.disney.wdpro.hawkeye.headless.device_db;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.device_db.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/a;", StringUtils.EMPTY, StringUtils.EMPTY, "vid", "deviceAddress", StringUtils.EMPTY, "deviceTokenExpirationTimestamp", StringUtils.EMPTY, "tokenNeedsRefresh", "serverTokenExpirationTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/Long;)V", "a", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/Long;)Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "c", "J", "d", "()J", "Z", "f", "()Z", "Ljava/lang/Long;", "e", "()Ljava/lang/Long;", "hawkeye-headless-device-db_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeDeviceState {

    @NotNull
    private final String deviceAddress;
    private final long deviceTokenExpirationTimestamp;

    @Nullable
    private final Long serverTokenExpirationTimestamp;
    private final boolean tokenNeedsRefresh;

    @NotNull
    private final String vid;

    public HawkeyeDeviceState(@NotNull String str, @NotNull String str2, long j, boolean z, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(str, "vid");
        Intrinsics.checkNotNullParameter(str2, "deviceAddress");
        this.vid = str;
        this.deviceAddress = str2;
        this.deviceTokenExpirationTimestamp = j;
        this.tokenNeedsRefresh = z;
        this.serverTokenExpirationTimestamp = l;
    }

    public static /* synthetic */ HawkeyeDeviceState b(HawkeyeDeviceState hawkeyeDeviceState, String str, String str2, long j, boolean z, Long l, int i, Object obj) {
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
        return hawkeyeDeviceState.a(str, str2, j2, z, l);
    }

    @NotNull
    public final HawkeyeDeviceState a(@NotNull String vid, @NotNull String deviceAddress, long deviceTokenExpirationTimestamp, boolean tokenNeedsRefresh, @Nullable Long serverTokenExpirationTimestamp) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        return new HawkeyeDeviceState(vid, deviceAddress, deviceTokenExpirationTimestamp, tokenNeedsRefresh, serverTokenExpirationTimestamp);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getDeviceTokenExpirationTimestamp() {
        return this.deviceTokenExpirationTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getServerTokenExpirationTimestamp() {
        return this.serverTokenExpirationTimestamp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDeviceState)) {
            return false;
        }
        HawkeyeDeviceState hawkeyeDeviceState = (HawkeyeDeviceState) other;
        return Intrinsics.areEqual(this.vid, hawkeyeDeviceState.vid) && Intrinsics.areEqual(this.deviceAddress, hawkeyeDeviceState.deviceAddress) && this.deviceTokenExpirationTimestamp == hawkeyeDeviceState.deviceTokenExpirationTimestamp && this.tokenNeedsRefresh == hawkeyeDeviceState.tokenNeedsRefresh && Intrinsics.areEqual(this.serverTokenExpirationTimestamp, hawkeyeDeviceState.serverTokenExpirationTimestamp);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getTokenNeedsRefresh() {
        return this.tokenNeedsRefresh;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        int iHashCode = ((((((this.vid.hashCode() * 31) + this.deviceAddress.hashCode()) * 31) + Long.hashCode(this.deviceTokenExpirationTimestamp)) * 31) + Boolean.hashCode(this.tokenNeedsRefresh)) * 31;
        Long l = this.serverTokenExpirationTimestamp;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeDeviceState(vid=" + this.vid + ", deviceAddress=" + this.deviceAddress + ", deviceTokenExpirationTimestamp=" + this.deviceTokenExpirationTimestamp + ", tokenNeedsRefresh=" + this.tokenNeedsRefresh + ", serverTokenExpirationTimestamp=" + this.serverTokenExpirationTimestamp + ")";
    }
}
