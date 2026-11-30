package com.disney.wdpro.magicble.beacon.identifier;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconRegion;
import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import com.disney.wdpro.magicble.common.config.MbleCastAreaConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/magicble/beacon/identifier/MbleCastBeaconIdentifier;", "Lcom/disney/wdpro/magicble/beacon/identifier/MbleIdentifier;", "configProvider", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "<init>", "(Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;)V", "isNewBeacon", "", "beacon", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconRegion;", "shouldRegisterBeacons", "mbleCastAreaConfig", "Lcom/disney/wdpro/magicble/common/config/MbleCastAreaConfig;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMbleCastBeaconIdentifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleCastBeaconIdentifier.kt\ncom/disney/wdpro/magicble/beacon/identifier/MbleCastBeaconIdentifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,27:1\n1761#2,3:28\n*S KotlinDebug\n*F\n+ 1 MbleCastBeaconIdentifier.kt\ncom/disney/wdpro/magicble/beacon/identifier/MbleCastBeaconIdentifier\n*L\n20#1:28,3\n*E\n"})
public final class MbleCastBeaconIdentifier implements MbleIdentifier {

    @NotNull
    private final MbleConfigProvider configProvider;

    @Inject
    public MbleCastBeaconIdentifier(@NotNull MbleConfigProvider mbleConfigProvider) {
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        this.configProvider = mbleConfigProvider;
    }

    private final boolean shouldRegisterBeacons(MbleCastAreaConfig mbleCastAreaConfig) {
        return mbleCastAreaConfig.getDisableAdvertForHours() > 0;
    }

    @Override // com.disney.wdpro.magicble.beacon.identifier.MbleIdentifier
    public boolean isNewBeacon(@NotNull MaBeaconRegion beacon) {
        List<MbleBeacon> beacons;
        Intrinsics.checkNotNullParameter(beacon, "beacon");
        MbleCastAreaConfig castAreaConfig = this.configProvider.getCastAreaConfig();
        if (!shouldRegisterBeacons(castAreaConfig) || (beacons = castAreaConfig.getBeacons()) == null) {
            return false;
        }
        List<MbleBeacon> list = beacons;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((MbleBeacon) it.next()).getUuid(), beacon.getUniqueIdentifier())) {
                return false;
            }
        }
        return true;
    }
}
