package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: HawkeyeDeviceOrchestrator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005J\u0013\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\u001b\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0005J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0011\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0011\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H¦@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH¦@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0005J!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0011\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0013J!\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0011\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b#\u0010\u0013J!\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010$\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b%\u0010\u0013R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;", "", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "getBatteryStatus", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isDeviceConnected", "", "disconnectDevice", "connect", "Lkotlinx/coroutines/CoroutineScope;", "subscriberScope", "registerSubscriberForHub", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getDeviceStatus", "enabled", "setHapticFeedbackEnabled", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInParkExperiencedEnabled", "viewModelScope", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "assetUpdateConfig", "startAssetOta", "(Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coroutineScope", "", "version", "", "firmwareFile", "updateFirmware", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recycle", "setGestureAccessibility", "setReducedBrightness", "disable", "disableLeds", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "getHub", "()Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "hub", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "getPeripheral", "()Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "peripheral", "Lkotlinx/coroutines/flow/StateFlow;", "", "getSubscriberCount", "()Lkotlinx/coroutines/flow/StateFlow;", "subscriberCount", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeDeviceOrchestrator {
    Object connect(Continuation<? super HawkeyeResult<Unit>> continuation);

    Object disableLeds(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object disconnectDevice(Continuation<? super Unit> continuation);

    Object getBatteryStatus(Continuation<? super HawkeyeResult<HawkeyePeripheralBatteryStatus>> continuation);

    Object getDeviceStatus(Continuation<? super HawkeyeResult<HawkeyePeripheralDeviceStatus>> continuation);

    MagicBandPlusHub getHub();

    HawkeyeAGTPeripheral getPeripheral();

    StateFlow<Integer> getSubscriberCount();

    Object isDeviceConnected(Continuation<? super Boolean> continuation);

    Object recycle(Continuation<? super Unit> continuation);

    Object registerSubscriberForHub(CoroutineScope coroutineScope, Continuation<? super Unit> continuation);

    Object setGestureAccessibility(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object setHapticFeedbackEnabled(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object setInParkExperiencedEnabled(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object setReducedBrightness(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object startAssetOta(CoroutineScope coroutineScope, HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object updateFirmware(CoroutineScope coroutineScope, String str, byte[] bArr, Continuation<? super HawkeyeResult<Unit>> continuation);
}
