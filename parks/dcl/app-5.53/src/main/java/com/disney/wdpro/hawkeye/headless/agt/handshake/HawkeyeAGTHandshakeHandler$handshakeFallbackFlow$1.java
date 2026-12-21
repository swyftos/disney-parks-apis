package com.disney.wdpro.hawkeye.headless.agt.handshake;

import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 1, 2, 3, 4}, l = {77, 82, 95, 97, 99}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
final class HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Gadget>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HawkeyeAGTHandshakeHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1(HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler, Continuation<? super HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeAGTHandshakeHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1 hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1 = new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1(this.this$0, continuation);
        hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1.L$0 = obj;
        return hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Gadget> flowCollector, Continuation<? super Unit> continuation) {
        return ((HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[PHI: r1
  PHI (r1v3 kotlinx.coroutines.flow.FlowCollector) = 
  (r1v1 kotlinx.coroutines.flow.FlowCollector)
  (r1v2 kotlinx.coroutines.flow.FlowCollector)
  (r1v4 kotlinx.coroutines.flow.FlowCollector)
  (r1v6 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:15:0x003b, B:37:0x00d8, B:43:0x00ee, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d8 -> B:16:0x0043). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ee -> B:16:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        HawkeyeHandshakeInfo hawkeyeHandshakeInfo;
        Gadget gadget;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    flowCollector = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    hawkeyeHandshakeInfo = (HawkeyeHandshakeInfo) obj;
                    if (hawkeyeHandshakeInfo != null) {
                        gadget = new Gadget(hawkeyeHandshakeInfo.getEndpointId(), hawkeyeHandshakeInfo.getMtu(), hawkeyeHandshakeInfo.getMaxTransactionalSize(), hawkeyeHandshakeInfo.getSerialNumber());
                    } else {
                        gadget = null;
                    }
                    this.this$0.logger.log(new HawkeyeAGTLogEvent.HandshakeEvent("Handshake fallback to cache"));
                    this.L$0 = flowCollector;
                    this.label = 3;
                    if (flowCollector.emit(gadget, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i == 4) {
                        flowCollector = (FlowCollector) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                this.L$0 = flowCollector;
                this.label = 5;
                if (flowCollector.emit((Object) null, this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
        }
        do {
            if (!JobKt.isActive(get$context()) && this.this$0.getGadgetState$hawkeye_headless_agt_release().getValue() == null) {
                Long l = this.this$0.timeSinceLastCharacteristicChangeInMillis;
                if (l == null) {
                    this.L$0 = flowCollector;
                    this.label = 1;
                } else if (new Date().getTime() - l.longValue() >= 10000 && this.this$0.getGadgetState$hawkeye_headless_agt_release().getValue() == null) {
                    CoroutineDispatcher io = Dispatchers.getIO();
                    HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1 hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1 = new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1(this.this$0, null);
                    this.L$0 = flowCollector;
                    this.label = 2;
                    obj = BuildersKt.withContext(io, hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1, this);
                    if (obj == coroutine_suspended) {
                        break;
                    }
                    hawkeyeHandshakeInfo = (HawkeyeHandshakeInfo) obj;
                    if (hawkeyeHandshakeInfo != null) {
                        gadget = new Gadget(hawkeyeHandshakeInfo.getEndpointId(), hawkeyeHandshakeInfo.getMtu(), hawkeyeHandshakeInfo.getMaxTransactionalSize(), hawkeyeHandshakeInfo.getSerialNumber());
                    } else {
                        gadget = null;
                    }
                    this.this$0.logger.log(new HawkeyeAGTLogEvent.HandshakeEvent("Handshake fallback to cache"));
                    this.L$0 = flowCollector;
                    this.label = 3;
                    if (flowCollector.emit(gadget, this) == coroutine_suspended) {
                        break;
                    }
                    if (!JobKt.isActive(get$context())) {
                    }
                } else {
                    this.L$0 = flowCollector;
                    this.label = 4;
                    if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                        break;
                    }
                    this.L$0 = flowCollector;
                    this.label = 5;
                    if (flowCollector.emit((Object) null, this) == coroutine_suspended) {
                        break;
                    }
                    if (!JobKt.isActive(get$context())) {
                    }
                }
            }
            return Unit.INSTANCE;
        } while (DelayKt.delay(1000L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
