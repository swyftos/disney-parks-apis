package com.disney.wdpro.locationservices.ma_beacons.manager.services;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/services/MaSimpleBeaconImpl;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeacon;", "uuid", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "major", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "minor", "<init>", "(Ljava/lang/String;II)V", "getUuid", "()Ljava/lang/String;", "setUuid", "(Ljava/lang/String;)V", "getMajor", "()I", "setMajor", "(I)V", "getMinor", "setMinor", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MaSimpleBeaconImpl implements MaBeacon {
    private int major;
    private int minor;

    @NotNull
    private String uuid;

    public MaSimpleBeaconImpl(@NotNull String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "uuid");
        this.uuid = str;
        this.major = i;
        this.minor = i2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaSimpleBeaconImpl)) {
            return false;
        }
        MaSimpleBeaconImpl maSimpleBeaconImpl = (MaSimpleBeaconImpl) other;
        return Intrinsics.areEqual(getUuid(), maSimpleBeaconImpl.getUuid()) && getMajor() == maSimpleBeaconImpl.getMajor() && getMinor() == maSimpleBeaconImpl.getMinor();
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon
    public int getMajor() {
        return this.major;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon
    public int getMinor() {
        return this.minor;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon
    @NotNull
    public String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (((getUuid().hashCode() * 31) + getMajor()) * 31) + getMinor();
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon
    public void setMajor(int i) {
        this.major = i;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon
    public void setMinor(int i) {
        this.minor = i;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeacon
    public void setUuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "MaSimpleBeaconImpl(uuid='" + getUuid() + "', major=" + getMajor() + ", minor=" + getMinor() + ")";
    }

    public /* synthetic */ MaSimpleBeaconImpl(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
