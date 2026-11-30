package com.disney.wdpro.magicble.common.config;

import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import com.disney.wdpro.magicble.common.MbleGeofence;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/magicble/common/config/MbleBeaconConfig;", "", "geofences", "", "Lcom/disney/wdpro/magicble/common/MbleGeofence;", "updateTokenTimePeriodMins", "", "fastPingBeacons", "Lcom/disney/wdpro/magicble/beacon/model/MbleBeacon;", "fastPingTimePeriodMins", "<init>", "(Ljava/util/List;ILjava/util/List;I)V", "getGeofences", "()Ljava/util/List;", "getUpdateTokenTimePeriodMins", "()I", "getFastPingBeacons", "getFastPingTimePeriodMins", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MbleBeaconConfig {

    @Nullable
    private final List<MbleBeacon> fastPingBeacons;
    private final int fastPingTimePeriodMins;

    @NotNull
    private final List<MbleGeofence> geofences;
    private final int updateTokenTimePeriodMins;

    public MbleBeaconConfig(@NotNull List<MbleGeofence> list, int i, @Nullable List<MbleBeacon> list2, int i2) {
        Intrinsics.checkNotNullParameter(list, "geofences");
        this.geofences = list;
        this.updateTokenTimePeriodMins = i;
        this.fastPingBeacons = list2;
        this.fastPingTimePeriodMins = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MbleBeaconConfig copy$default(MbleBeaconConfig mbleBeaconConfig, List list, int i, List list2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = mbleBeaconConfig.geofences;
        }
        if ((i3 & 2) != 0) {
            i = mbleBeaconConfig.updateTokenTimePeriodMins;
        }
        if ((i3 & 4) != 0) {
            list2 = mbleBeaconConfig.fastPingBeacons;
        }
        if ((i3 & 8) != 0) {
            i2 = mbleBeaconConfig.fastPingTimePeriodMins;
        }
        return mbleBeaconConfig.copy(list, i, list2, i2);
    }

    @NotNull
    public final List<MbleGeofence> component1() {
        return this.geofences;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUpdateTokenTimePeriodMins() {
        return this.updateTokenTimePeriodMins;
    }

    @Nullable
    public final List<MbleBeacon> component3() {
        return this.fastPingBeacons;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFastPingTimePeriodMins() {
        return this.fastPingTimePeriodMins;
    }

    @NotNull
    public final MbleBeaconConfig copy(@NotNull List<MbleGeofence> geofences, int updateTokenTimePeriodMins, @Nullable List<MbleBeacon> fastPingBeacons, int fastPingTimePeriodMins) {
        Intrinsics.checkNotNullParameter(geofences, "geofences");
        return new MbleBeaconConfig(geofences, updateTokenTimePeriodMins, fastPingBeacons, fastPingTimePeriodMins);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MbleBeaconConfig)) {
            return false;
        }
        MbleBeaconConfig mbleBeaconConfig = (MbleBeaconConfig) other;
        return Intrinsics.areEqual(this.geofences, mbleBeaconConfig.geofences) && this.updateTokenTimePeriodMins == mbleBeaconConfig.updateTokenTimePeriodMins && Intrinsics.areEqual(this.fastPingBeacons, mbleBeaconConfig.fastPingBeacons) && this.fastPingTimePeriodMins == mbleBeaconConfig.fastPingTimePeriodMins;
    }

    @Nullable
    public final List<MbleBeacon> getFastPingBeacons() {
        return this.fastPingBeacons;
    }

    public final int getFastPingTimePeriodMins() {
        return this.fastPingTimePeriodMins;
    }

    @NotNull
    public final List<MbleGeofence> getGeofences() {
        return this.geofences;
    }

    public final int getUpdateTokenTimePeriodMins() {
        return this.updateTokenTimePeriodMins;
    }

    public int hashCode() {
        int iHashCode = ((this.geofences.hashCode() * 31) + Integer.hashCode(this.updateTokenTimePeriodMins)) * 31;
        List<MbleBeacon> list = this.fastPingBeacons;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.fastPingTimePeriodMins);
    }

    @NotNull
    public String toString() {
        return "MbleBeaconConfig(geofences=" + this.geofences + ", updateTokenTimePeriodMins=" + this.updateTokenTimePeriodMins + ", fastPingBeacons=" + this.fastPingBeacons + ", fastPingTimePeriodMins=" + this.fastPingTimePeriodMins + ")";
    }
}
