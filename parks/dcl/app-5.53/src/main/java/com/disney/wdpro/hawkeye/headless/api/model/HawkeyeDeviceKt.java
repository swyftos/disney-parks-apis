package com.disney.wdpro.hawkeye.headless.api.model;

import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeDevice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "handshakeStage", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "updateHandShakeStage", "(Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;)Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "hawkeyePeripheralBatteryStatus", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "updateBatteryStatus", "(Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;)Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "hawkeye-headless-api_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeDeviceKt {
    public static final HawkeyeDevice.HardwareInfo updateHandShakeStage(HawkeyeDevice hawkeyeDevice, HandshakeStage handshakeStage) {
        Intrinsics.checkNotNullParameter(hawkeyeDevice, "<this>");
        Intrinsics.checkNotNullParameter(handshakeStage, "handshakeStage");
        return HawkeyeDevice.HardwareInfo.copy$default(hawkeyeDevice.getHardwareInfo(), null, null, null, null, handshakeStage, 15, null);
    }

    public static final HawkeyeDevice.Properties updateBatteryStatus(HawkeyeDevice hawkeyeDevice, HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus) {
        Intrinsics.checkNotNullParameter(hawkeyeDevice, "<this>");
        Intrinsics.checkNotNullParameter(hawkeyePeripheralBatteryStatus, "hawkeyePeripheralBatteryStatus");
        return HawkeyeDevice.Properties.copy$default(hawkeyeDevice.getProperties(), null, null, null, new HawkeyeDevice.BatteryStatus(Integer.valueOf(hawkeyePeripheralBatteryStatus.getChargePercentage()), Boolean.valueOf(hawkeyePeripheralBatteryStatus.getIsCharging())), 7, null);
    }
}
