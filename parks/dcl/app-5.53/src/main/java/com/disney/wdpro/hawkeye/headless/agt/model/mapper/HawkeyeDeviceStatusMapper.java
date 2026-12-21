package com.disney.wdpro.hawkeye.headless.agt.model.mapper;

import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBleTokenStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeDeviceStatusMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/mapper/HawkeyeDeviceStatusMapper;", "", "()V", "map", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "deviceStatusPayload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeDeviceStatusMapper {
    public final HawkeyePeripheralDeviceStatus map(Gadget gadget, Messages.DeviceStatusEventPayload deviceStatusPayload) {
        Intrinsics.checkNotNullParameter(gadget, "gadget");
        if (deviceStatusPayload != null) {
            String serialNumber = gadget.getSerialNumber();
            HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus = new HawkeyePeripheralBatteryStatus(deviceStatusPayload.getBatPercentage(), deviceStatusPayload.getBatCharging());
            String strValueOf = String.valueOf(deviceStatusPayload.getAgtSdkVersion());
            String assetVersion = deviceStatusPayload.getAssetVersion();
            Intrinsics.checkNotNullExpressionValue(assetVersion, "assetVersion");
            return new HawkeyePeripheralDeviceStatus(serialNumber, hawkeyePeripheralBatteryStatus, new HawkeyePeripheralDeviceStatus.DeviceVersions(strValueOf, assetVersion, String.valueOf(deviceStatusPayload.getAppVersion())), new HawkeyePeripheralBleTokenStatus(deviceStatusPayload.getNeedsTokens(), deviceStatusPayload.getMsUntilTokensStale()), new HawkeyePeripheralDeviceStatus.DeviceTogglesStatus(deviceStatusPayload.getHapticsEnabled(), deviceStatusPayload.getIsInpark(), deviceStatusPayload.getInparkExpEnabled(), deviceStatusPayload.getGestureAccessEnabled(), !deviceStatusPayload.getLedsDisabled(), deviceStatusPayload.getLedBrightnessReduced()));
        }
        return new HawkeyePeripheralDeviceStatus(gadget.getSerialNumber(), new HawkeyePeripheralBatteryStatus(0, false), new HawkeyePeripheralDeviceStatus.DeviceVersions("", "", ""), new HawkeyePeripheralBleTokenStatus(false, 0L), new HawkeyePeripheralDeviceStatus.DeviceTogglesStatus(false, false, false, false, false, false));
    }
}
