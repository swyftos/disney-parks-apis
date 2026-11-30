package com.disney.wdpro.magicble.common.config;

import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/magicble/common/config/MbleCastAreaConfig;", "", "beacons", "", "Lcom/disney/wdpro/magicble/beacon/model/MbleBeacon;", "disableAdvertForHours", "", "<init>", "(Ljava/util/List;I)V", "getBeacons", "()Ljava/util/List;", "getDisableAdvertForHours", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MbleCastAreaConfig {

    @Nullable
    private final List<MbleBeacon> beacons;
    private final int disableAdvertForHours;

    public MbleCastAreaConfig(@Nullable List<MbleBeacon> list, int i) {
        this.beacons = list;
        this.disableAdvertForHours = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MbleCastAreaConfig copy$default(MbleCastAreaConfig mbleCastAreaConfig, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = mbleCastAreaConfig.beacons;
        }
        if ((i2 & 2) != 0) {
            i = mbleCastAreaConfig.disableAdvertForHours;
        }
        return mbleCastAreaConfig.copy(list, i);
    }

    @Nullable
    public final List<MbleBeacon> component1() {
        return this.beacons;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDisableAdvertForHours() {
        return this.disableAdvertForHours;
    }

    @NotNull
    public final MbleCastAreaConfig copy(@Nullable List<MbleBeacon> beacons, int disableAdvertForHours) {
        return new MbleCastAreaConfig(beacons, disableAdvertForHours);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MbleCastAreaConfig)) {
            return false;
        }
        MbleCastAreaConfig mbleCastAreaConfig = (MbleCastAreaConfig) other;
        return Intrinsics.areEqual(this.beacons, mbleCastAreaConfig.beacons) && this.disableAdvertForHours == mbleCastAreaConfig.disableAdvertForHours;
    }

    @Nullable
    public final List<MbleBeacon> getBeacons() {
        return this.beacons;
    }

    public final int getDisableAdvertForHours() {
        return this.disableAdvertForHours;
    }

    public int hashCode() {
        List<MbleBeacon> list = this.beacons;
        return ((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.disableAdvertForHours);
    }

    @NotNull
    public String toString() {
        return "MbleCastAreaConfig(beacons=" + this.beacons + ", disableAdvertForHours=" + this.disableAdvertForHours + ")";
    }
}
