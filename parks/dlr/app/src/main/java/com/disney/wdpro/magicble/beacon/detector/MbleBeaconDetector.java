package com.disney.wdpro.magicble.beacon.detector;

import android.content.Context;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconRegion;
import com.disney.wdpro.magicble.beacon.helper.MbleBeaconAdvertisingHelper;
import com.disney.wdpro.magicble.beacon.identifier.MbleCastBeaconIdentifier;
import com.disney.wdpro.magicble.beacon.identifier.MbleDetectedBeaconIdentifier;
import com.disney.wdpro.magicble.services.MbleStartAdvertScheduler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/magicble/beacon/detector/MbleBeaconDetector;", "", "context", "Landroid/content/Context;", "beaconAdvertisingHelper", "Lcom/disney/wdpro/magicble/beacon/helper/MbleBeaconAdvertisingHelper;", "detectedBeaconIdentifier", "Lcom/disney/wdpro/magicble/beacon/identifier/MbleDetectedBeaconIdentifier;", "castBeaconIdentifier", "Lcom/disney/wdpro/magicble/beacon/identifier/MbleCastBeaconIdentifier;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/magicble/beacon/helper/MbleBeaconAdvertisingHelper;Lcom/disney/wdpro/magicble/beacon/identifier/MbleDetectedBeaconIdentifier;Lcom/disney/wdpro/magicble/beacon/identifier/MbleCastBeaconIdentifier;)V", "checkNewBeacon", "", "detectedBeacon", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;", "checkForCastBeacons", "", "newBeacon", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleBeaconDetector {

    @NotNull
    private final MbleBeaconAdvertisingHelper beaconAdvertisingHelper;

    @NotNull
    private final MbleCastBeaconIdentifier castBeaconIdentifier;

    @NotNull
    private final Context context;

    @NotNull
    private final MbleDetectedBeaconIdentifier detectedBeaconIdentifier;

    @Inject
    public MbleBeaconDetector(@NotNull Context context, @NotNull MbleBeaconAdvertisingHelper mbleBeaconAdvertisingHelper, @NotNull MbleDetectedBeaconIdentifier mbleDetectedBeaconIdentifier, @NotNull MbleCastBeaconIdentifier mbleCastBeaconIdentifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleBeaconAdvertisingHelper, "beaconAdvertisingHelper");
        Intrinsics.checkNotNullParameter(mbleDetectedBeaconIdentifier, "detectedBeaconIdentifier");
        Intrinsics.checkNotNullParameter(mbleCastBeaconIdentifier, "castBeaconIdentifier");
        this.context = context;
        this.beaconAdvertisingHelper = mbleBeaconAdvertisingHelper;
        this.detectedBeaconIdentifier = mbleDetectedBeaconIdentifier;
        this.castBeaconIdentifier = mbleCastBeaconIdentifier;
    }

    private final void checkForCastBeacons(MaBeaconRegion newBeacon) {
        if (this.castBeaconIdentifier.isNewBeacon(newBeacon)) {
            newBeacon.getUniqueIdentifier();
            this.beaconAdvertisingHelper.updateCastAreaLastScanTimestamp();
            this.beaconAdvertisingHelper.stopAdvertising();
            MbleStartAdvertScheduler.Companion companion = MbleStartAdvertScheduler.INSTANCE;
            companion.cancel(this.context);
            companion.schedule(this.context, this.beaconAdvertisingHelper.getDisableAdvertisingHoursMillis());
        }
    }

    public final boolean checkNewBeacon(@NotNull MaBeaconRegion detectedBeacon) {
        Intrinsics.checkNotNullParameter(detectedBeacon, "detectedBeacon");
        if (!this.detectedBeaconIdentifier.isNewBeacon(detectedBeacon)) {
            return false;
        }
        checkForCastBeacons(detectedBeacon);
        return true;
    }
}
