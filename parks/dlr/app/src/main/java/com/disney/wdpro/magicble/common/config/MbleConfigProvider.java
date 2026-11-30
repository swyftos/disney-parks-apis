package com.disney.wdpro.magicble.common.config;

import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&J\b\u0010\u0010\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getCastAreaConfig", "Lcom/disney/wdpro/magicble/common/config/MbleCastAreaConfig;", "getBeaconConfig", "Lcom/disney/wdpro/magicble/common/config/MbleBeaconConfig;", "getUpdateTokenTimeIntervalHours", "", "isReportingEnabled", "", "isMagicBleEnabled", "isAdvertiseOutsideGeofenceEnabled", "isBeaconDetectionEnabled", "getBeaconUuids", "", "", "isDisneyLocationServicesEnabled", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleConfigProvider extends MbleCoreToggles {
    @NotNull
    MbleBeaconConfig getBeaconConfig();

    @NotNull
    List<String> getBeaconUuids();

    @NotNull
    MbleCastAreaConfig getCastAreaConfig();

    int getUpdateTokenTimeIntervalHours();

    boolean isAdvertiseOutsideGeofenceEnabled();

    boolean isBeaconDetectionEnabled();

    boolean isDisneyLocationServicesEnabled();

    boolean isMagicBleEnabled();

    boolean isReportingEnabled();
}
