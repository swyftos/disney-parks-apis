package com.urbanairship.featureflag;

import com.urbanairship.deferred.DeferredRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class FlagDeferredResolver$resolve$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ FeatureFlagInfo $flagInfo;
    final /* synthetic */ DeferredRequest $request;
    final /* synthetic */ String $requestId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FlagDeferredResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlagDeferredResolver$resolve$2(FlagDeferredResolver flagDeferredResolver, String str, DeferredRequest deferredRequest, FeatureFlagInfo featureFlagInfo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flagDeferredResolver;
        this.$requestId = str;
        this.$request = deferredRequest;
        this.$flagInfo = featureFlagInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlagDeferredResolver$resolve$2 flagDeferredResolver$resolve$2 = new FlagDeferredResolver$resolve$2(this.this$0, this.$requestId, this.$request, this.$flagInfo, continuation);
        flagDeferredResolver$resolve$2.L$0 = obj;
        return flagDeferredResolver$resolve$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FlagDeferredResolver$resolve$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x007c A[PHI: r12
  0x007c: PHI (r12v13 java.lang.Object) = (r12v10 java.lang.Object), (r12v0 java.lang.Object) binds: [B:17:0x0079, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        coroutineScope = (CoroutineScope) this.L$0;
        Deferred deferred = (Deferred) this.this$0.pendingTasks.get(this.$requestId);
        if (deferred != null) {
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = deferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, this.this$0.dispatcher, (CoroutineStart) null, new FlagDeferredResolver$resolve$2$execution$1(this.this$0, this.$request, this.$flagInfo, this.$requestId, null), 2, (Object) null);
        this.this$0.pendingTasks.put(this.$requestId, deferredAsync$default);
        this.L$0 = null;
        this.label = 2;
        obj = deferredAsync$default.await(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return obj;
        Deferred deferredAsync$default2 = BuildersKt.async$default(coroutineScope, this.this$0.dispatcher, (CoroutineStart) null, new FlagDeferredResolver$resolve$2$execution$1(this.this$0, this.$request, this.$flagInfo, this.$requestId, null), 2, (Object) null);
        this.this$0.pendingTasks.put(this.$requestId, deferredAsync$default2);
        this.L$0 = null;
        this.label = 2;
        obj = deferredAsync$default2.await(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return obj;
    }
}
