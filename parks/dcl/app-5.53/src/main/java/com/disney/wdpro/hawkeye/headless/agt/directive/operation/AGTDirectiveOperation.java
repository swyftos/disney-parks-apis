package com.disney.wdpro.hawkeye.headless.agt.directive.operation;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutor;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: AGTDirectiveOperation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J3\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH¤@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086Bø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/AGTDirectiveOperation;", "P", "R", "", "coroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "execute", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "parameters", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "directiveExecutor", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "(Ljava/lang/Object;Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AGTDirectiveOperation<P, R> {
    private final CoroutineDispatcher coroutineDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.operation.AGTDirectiveOperation$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AGTDirectiveOperation.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.operation.AGTDirectiveOperation", f = "AGTDirectiveOperation.kt", i = {}, l = {16}, m = "invoke", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ AGTDirectiveOperation<P, R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(AGTDirectiveOperation<? super P, R> aGTDirectiveOperation, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = aGTDirectiveOperation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return this.this$0.invoke(null, null, null, this);
        }
    }

    protected abstract Object execute(P p, Gadget gadget, HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor, Continuation<? super HawkeyeResult<? extends R>> continuation);

    public AGTDirectiveOperation(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.coroutineDispatcher = coroutineDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object invoke(P p, Gadget gadget, HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor, Continuation<? super HawkeyeResult<? extends R>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExecute);
                anonymousClass1.label = 1;
                objExecute = execute(p, gadget, hawkeyeAGTDirectiveExecutor, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
            }
            return (HawkeyeResult) objExecute;
        } catch (Exception e) {
            return new HawkeyeResult.Failure(new Exception(e));
        }
    }
}
