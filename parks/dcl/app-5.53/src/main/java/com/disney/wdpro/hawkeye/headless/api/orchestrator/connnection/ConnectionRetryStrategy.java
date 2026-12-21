package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001JI\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionRetryStrategy;", "", "waitForConnection", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "T", "agtPeripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "onConnectionSuccess", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConnectionRetryStrategy {
    <T> Object waitForConnection(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super HawkeyeResult<? extends T>> continuation);
}
