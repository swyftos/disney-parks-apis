package com.disney.wdpro.magicble.beacon.helper;

import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import com.disney.wdpro.magicble.common.config.MbleCastAreaConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/magicble/beacon/helper/MbleBeaconAdvertisingHelper;", "", "configProvider", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "mbleLocalStorageManager", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "mbleCoreManager", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "<init>", "(Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;)V", "isAdvertisingDisabledInCastArea", "", "currentTime", "", "updateCastAreaLastScanTimestamp", "", "startAdvertising", "stopAdvertising", "getDisableAdvertisingHoursMillis", "isAdvertisingDisabledForHours", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleBeaconAdvertisingHelper {

    @NotNull
    private final MbleConfigProvider configProvider;

    @NotNull
    private final MbleCoreManager mbleCoreManager;

    @NotNull
    private final MbleLocalStorageManager mbleLocalStorageManager;

    @Inject
    public MbleBeaconAdvertisingHelper(@NotNull MbleConfigProvider mbleConfigProvider, @NotNull MbleLocalStorageManager mbleLocalStorageManager, @NotNull MbleCoreManager mbleCoreManager) {
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(mbleLocalStorageManager, "mbleLocalStorageManager");
        Intrinsics.checkNotNullParameter(mbleCoreManager, "mbleCoreManager");
        this.configProvider = mbleConfigProvider;
        this.mbleLocalStorageManager = mbleLocalStorageManager;
        this.mbleCoreManager = mbleCoreManager;
    }

    private final boolean isAdvertisingDisabledForHours(long currentTime) {
        return currentTime - this.mbleLocalStorageManager.getCastAreaLastScanTimestamp() < getDisableAdvertisingHoursMillis();
    }

    public final long getDisableAdvertisingHoursMillis() {
        return TimeUnit.HOURS.toMillis(this.configProvider.getCastAreaConfig().getDisableAdvertForHours());
    }

    public final boolean isAdvertisingDisabledInCastArea(long currentTime) {
        List<MbleBeacon> beacons;
        MbleCastAreaConfig castAreaConfig = this.configProvider.getCastAreaConfig();
        return (castAreaConfig.getDisableAdvertForHours() == 0 || (beacons = castAreaConfig.getBeacons()) == null || beacons.isEmpty() || !isAdvertisingDisabledForHours(currentTime)) ? false : true;
    }

    public final void startAdvertising() {
        this.mbleCoreManager.startAdvertising(3);
    }

    public final void stopAdvertising() {
        this.mbleCoreManager.stopAdvertising(-2);
    }

    public final void updateCastAreaLastScanTimestamp() {
        this.mbleLocalStorageManager.updateCastAreaLastScanTimestamp();
    }
}
