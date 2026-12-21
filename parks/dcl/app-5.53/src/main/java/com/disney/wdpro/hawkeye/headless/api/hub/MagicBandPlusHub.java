package com.disney.wdpro.hawkeye.headless.api.hub;

import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAState;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.ble.BondState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import java.util.UUID;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MagicBandPlusHub.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "", "", "getVid", "()Ljava/lang/String;", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "getMagicBandPlus", "()Lkotlinx/coroutines/flow/SharedFlow;", "magicBandPlus", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "getBondState", "bondState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "getConnectionStatus", "connectionStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "getHandshakeStage", "handshakeStage", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAState;", "getAssetOtaState", "()Lkotlinx/coroutines/flow/StateFlow;", "assetOtaState", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface MagicBandPlusHub {
    StateFlow<HawkeyeAssetOTAState> getAssetOtaState();

    SharedFlow<BondState> getBondState();

    SharedFlow<BleGattConnectionState> getConnectionStatus();

    SharedFlow<HandshakeStage> getHandshakeStage();

    UUID getId();

    SharedFlow<HawkeyeDevice> getMagicBandPlus();

    String getVid();
}
