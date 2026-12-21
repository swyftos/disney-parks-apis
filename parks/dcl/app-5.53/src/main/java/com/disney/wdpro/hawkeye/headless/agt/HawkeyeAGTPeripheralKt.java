package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInformationRepository;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"toAGTPeripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "logger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "handshakeRepository", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTPeripheralKt {
    public static final HawkeyeAGTPeripheral toAGTPeripheral(BluetoothPeripheral bluetoothPeripheral, HawkeyeAGTLogger logger, CoroutineScope scope, HawkeyeHandshakeInformationRepository handshakeRepository) {
        Intrinsics.checkNotNullParameter(bluetoothPeripheral, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(handshakeRepository, "handshakeRepository");
        return new HawkeyeAGTPeripheral(bluetoothPeripheral, logger, scope, handshakeRepository);
    }
}
