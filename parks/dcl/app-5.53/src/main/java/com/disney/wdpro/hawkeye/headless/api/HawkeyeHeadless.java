package com.disney.wdpro.hawkeye.headless.api;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeConnectionRetryStrategyType;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: HawkeyeHeadless.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H¦@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH¦@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH¦@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010 J!\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00062\u0006\u0010\u000e\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00062\u0006\u0010\u000e\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0004\b%\u0010#J)\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b*\u0010)J1\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H¦@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b/\u0010)J)\u00100\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b0\u0010)J)\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00101\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b2\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "getReadyToQueryStatus", "()Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "findDevices", "()Lkotlinx/coroutines/flow/Flow;", "getPreviouslyBondedDevices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "hub", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "", "version", "", "firmwareFile", "", "updateFirmware", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scope", "device", "", "connectionTimeoutInMillis", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;", "retryStrategy", "connect", "(Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;JLcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;JLcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "getDeviceBatteryStatus", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getDeviceStatus", "", "enabled", "setHapticFeedbackEnabled", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInParkExperiencesEnabled", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "assetUpdateConfig", "startAssetUpdate", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setGestureAccessibility", "setReducedBrightness", "enable", "enableLeds", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeHeadless {
    Object connect(MagicBandPlusHub magicBandPlusHub, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object connect(CoroutineScope coroutineScope, HawkeyeDevice hawkeyeDevice, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation<? super HawkeyeResult<? extends MagicBandPlusHub>> continuation);

    Object enableLeds(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Flow<HawkeyeResult<List<HawkeyeDevice>>> findDevices();

    Object getDeviceBatteryStatus(MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyeResult<HawkeyePeripheralBatteryStatus>> continuation);

    Object getDeviceStatus(MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyeResult<HawkeyePeripheralDeviceStatus>> continuation);

    Object getPreviouslyBondedDevices(Continuation<? super HawkeyeResult<? extends List<HawkeyeDevice>>> continuation);

    HawkeyeReadyToQueryStatus getReadyToQueryStatus();

    Object setGestureAccessibility(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object setHapticFeedbackEnabled(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object setInParkExperiencesEnabled(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object setReducedBrightness(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object startAssetUpdate(MagicBandPlusHub magicBandPlusHub, CoroutineScope coroutineScope, HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, Continuation<? super HawkeyeResult<Unit>> continuation);

    Object updateFirmware(MagicBandPlusHub magicBandPlusHub, CoroutineScope coroutineScope, String str, byte[] bArr, Continuation<? super HawkeyeResult<Unit>> continuation);

    /* JADX INFO: compiled from: HawkeyeHeadless.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object connect$default(HawkeyeHeadless hawkeyeHeadless, CoroutineScope coroutineScope, HawkeyeDevice hawkeyeDevice, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
            }
            if ((i & 4) != 0) {
                j = 30000;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                hawkeyeConnectionRetryStrategyType = HawkeyeConnectionRetryStrategyType.NoRetries.INSTANCE;
            }
            return hawkeyeHeadless.connect(coroutineScope, hawkeyeDevice, j2, hawkeyeConnectionRetryStrategyType, continuation);
        }

        public static /* synthetic */ Object connect$default(HawkeyeHeadless hawkeyeHeadless, MagicBandPlusHub magicBandPlusHub, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
            }
            if ((i & 2) != 0) {
                j = 30000;
            }
            long j2 = j;
            if ((i & 4) != 0) {
                hawkeyeConnectionRetryStrategyType = HawkeyeConnectionRetryStrategyType.NoRetries.INSTANCE;
            }
            return hawkeyeHeadless.connect(magicBandPlusHub, j2, hawkeyeConnectionRetryStrategyType, continuation);
        }
    }
}
