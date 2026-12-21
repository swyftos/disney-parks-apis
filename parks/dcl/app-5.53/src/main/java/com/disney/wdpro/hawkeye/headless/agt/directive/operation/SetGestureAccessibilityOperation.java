package com.disney.wdpro.hawkeye.headless.agt.directive.operation;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutor;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponse;
import com.disney.wdpro.hawkeye.headless.agt.exceptions.HawkeyeAGTGeneralException;
import com.disney.wdpro.hawkeye.headless.agt.exceptions.HawkeyeAGTHandshakeIncompleteException;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: SetGestureAccessibilityOperation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J3\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/SetGestureAccessibilityOperation;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/AGTDirectiveOperation;", "", "", "coroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "execute", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "enabled", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "directiveExecutor", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "(ZLcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SetGestureAccessibilityOperation extends AGTDirectiveOperation<Boolean, Unit> {

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.operation.SetGestureAccessibilityOperation$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SetGestureAccessibilityOperation.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.operation.SetGestureAccessibilityOperation", f = "SetGestureAccessibilityOperation.kt", i = {}, l = {23}, m = "execute", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return SetGestureAccessibilityOperation.this.execute(false, (Gadget) null, (HawkeyeAGTDirectiveExecutor) null, (Continuation<? super HawkeyeResult<Unit>>) this);
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.operation.AGTDirectiveOperation
    public /* bridge */ /* synthetic */ Object execute(Boolean bool, Gadget gadget, HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
        return execute(bool.booleanValue(), gadget, hawkeyeAGTDirectiveExecutor, (Continuation<? super HawkeyeResult<Unit>>) continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetGestureAccessibilityOperation(CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    protected Object execute(boolean z, Gadget gadget, HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor, Continuation<? super HawkeyeResult<Unit>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            if (gadget == null) {
                return new HawkeyeResult.Failure(new HawkeyeAGTHandshakeIncompleteException());
            }
            if (hawkeyeAGTDirectiveExecutor != null) {
                HawkeyeAGTDirective.SetGestureAccessibility setGestureAccessibility = new HawkeyeAGTDirective.SetGestureAccessibility(gadget, z);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HawkeyeAGTDirectiveResponse.SetGestureAccessibilityAck.class);
                anonymousClass1.label = 1;
                objExecute = hawkeyeAGTDirectiveExecutor.execute(setGestureAccessibility, orCreateKotlinClass, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objExecute);
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objExecute;
        if (hawkeyeResult != null) {
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                return hawkeyeResult;
            }
            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                return new HawkeyeResult.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
    }
}
