package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SingleCoroutineJobManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.MAStringMapSingleCoroutineJobManager$launchWithId$1$2", f = "SingleCoroutineJobManager.kt", i = {0}, l = {67, 68}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSingleCoroutineJobManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleCoroutineJobManager.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/MAStringMapSingleCoroutineJobManager$launchWithId$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
final class MAStringMapSingleCoroutineJobManager$launchWithId$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MAStringMapSingleCoroutineJobManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MAStringMapSingleCoroutineJobManager$launchWithId$1$2(MAStringMapSingleCoroutineJobManager mAStringMapSingleCoroutineJobManager, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MAStringMapSingleCoroutineJobManager$launchWithId$1$2> continuation) {
        super(2, continuation);
        this.this$0 = mAStringMapSingleCoroutineJobManager;
        this.$block = function2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MAStringMapSingleCoroutineJobManager$launchWithId$1$2 mAStringMapSingleCoroutineJobManager$launchWithId$1$2 = new MAStringMapSingleCoroutineJobManager$launchWithId$1$2(this.this$0, this.$block, continuation);
        mAStringMapSingleCoroutineJobManager$launchWithId$1$2.L$0 = obj;
        return mAStringMapSingleCoroutineJobManager$launchWithId$1$2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r10.invoke(r1, r9) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            Long l = this.this$0.debounceTime;
            if (l != null) {
                if (l.longValue() <= 0) {
                    l = null;
                }
                if (l != null) {
                    long jLongValue = l.longValue();
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(jLongValue, this) != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
        this.L$0 = null;
        this.label = 2;
    }
}
