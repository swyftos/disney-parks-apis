package com.disney.wdpro.hawkeye.headless.api.hub;

import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.directive.gesture.HawkeyeGestureType;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAState;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDeviceId;
import com.disney.wdpro.hawkeye.headless.ble.BondState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MagicBandPlusHub.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bc\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010#R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b$\u0010#R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010#R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\n\u0010!\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010#R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u0015008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R \u00103\u001a\b\u0012\u0004\u0012\u00020\u00150\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHubImpl;", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeGestureType;", "gestures", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "bondState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "connectionStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "handshakeStage", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAState;", "assetOtaState", "Lkotlinx/coroutines/flow/Flow;", "", "firmwareProgress", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceId;", "id", "<init>", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlinx/coroutines/flow/SharedFlow;Lkotlinx/coroutines/flow/SharedFlow;Lkotlinx/coroutines/flow/SharedFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/Flow;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceId;)V", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "device", "", "emitDeviceUpdate$hawkeye_headless_api_release", "(Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitDeviceUpdate", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "", "getVid", "()Ljava/lang/String;", "Lkotlinx/coroutines/flow/SharedFlow;", "getGestures", "()Lkotlinx/coroutines/flow/SharedFlow;", "getBondState", "getConnectionStatus", "getHandshakeStage", "getHandshakeStage$annotations", "()V", "Lkotlinx/coroutines/flow/StateFlow;", "getAssetOtaState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/Flow;", "getFirmwareProgress", "()Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceId;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_magicBandPlus", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "magicBandPlus", "getMagicBandPlus", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MagicBandPlusHubImpl implements MagicBandPlusHub {
    private final MutableSharedFlow<HawkeyeDevice> _magicBandPlus;
    private final StateFlow<HawkeyeAssetOTAState> assetOtaState;
    private final SharedFlow<BondState> bondState;
    private final SharedFlow<BleGattConnectionState> connectionStatus;
    private final Flow<Integer> firmwareProgress;
    private final SharedFlow<HawkeyeGestureType> gestures;
    private final SharedFlow<HandshakeStage> handshakeStage;
    private final HawkeyeDeviceId id;
    private final SharedFlow<HawkeyeDevice> magicBandPlus;

    /* JADX WARN: Multi-variable type inference failed */
    public MagicBandPlusHubImpl(SharedFlow<? extends HawkeyeGestureType> gestures, SharedFlow<? extends BondState> bondState, SharedFlow<? extends BleGattConnectionState> connectionStatus, SharedFlow<? extends HandshakeStage> handshakeStage, StateFlow<? extends HawkeyeAssetOTAState> assetOtaState, Flow<Integer> firmwareProgress, HawkeyeDeviceId id) {
        Intrinsics.checkNotNullParameter(gestures, "gestures");
        Intrinsics.checkNotNullParameter(bondState, "bondState");
        Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
        Intrinsics.checkNotNullParameter(handshakeStage, "handshakeStage");
        Intrinsics.checkNotNullParameter(assetOtaState, "assetOtaState");
        Intrinsics.checkNotNullParameter(firmwareProgress, "firmwareProgress");
        Intrinsics.checkNotNullParameter(id, "id");
        this.gestures = gestures;
        this.bondState = bondState;
        this.connectionStatus = connectionStatus;
        this.handshakeStage = handshakeStage;
        this.assetOtaState = assetOtaState;
        this.firmwareProgress = firmwareProgress;
        this.id = id;
        MutableSharedFlow<HawkeyeDevice> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 6, (Object) null);
        this._magicBandPlus = mutableSharedFlowMutableSharedFlow$default;
        this.magicBandPlus = mutableSharedFlowMutableSharedFlow$default;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public SharedFlow<BondState> getBondState() {
        return this.bondState;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public SharedFlow<BleGattConnectionState> getConnectionStatus() {
        return this.connectionStatus;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public SharedFlow<HandshakeStage> getHandshakeStage() {
        return this.handshakeStage;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public StateFlow<HawkeyeAssetOTAState> getAssetOtaState() {
        return this.assetOtaState;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public SharedFlow<HawkeyeDevice> getMagicBandPlus() {
        return this.magicBandPlus;
    }

    public final Object emitDeviceUpdate$hawkeye_headless_api_release(HawkeyeDevice hawkeyeDevice, Continuation<? super Unit> continuation) {
        Object objEmit = this._magicBandPlus.emit(hawkeyeDevice, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public UUID getId() {
        return this.id.getId();
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub
    public String getVid() {
        return this.id.getVid();
    }
}
