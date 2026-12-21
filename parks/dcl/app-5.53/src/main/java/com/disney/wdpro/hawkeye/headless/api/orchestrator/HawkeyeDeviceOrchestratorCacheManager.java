package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HawkeyeDeviceOrchestratorCacheManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH¦@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManager;", "", "Ljava/util/UUID;", "hubId", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;", "getOrchestratorByHubId", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deviceAddress", "getOrchestratorByDeviceAddress", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orchestrator", "Lkotlinx/coroutines/CoroutineScope;", "apiScope", "", "addOrchestratorToCache", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeDeviceOrchestratorCacheManager {
    Object addOrchestratorToCache(HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator, CoroutineScope coroutineScope, Continuation<? super Unit> continuation);

    Object getOrchestratorByDeviceAddress(String str, Continuation<? super HawkeyeDeviceOrchestrator> continuation);

    Object getOrchestratorByHubId(UUID uuid, Continuation<? super HawkeyeDeviceOrchestrator> continuation);
}
