package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.FinderFragment$observeLiveDataObjects$1$9$1", f = "FinderFragment.kt", l = {248}, m = "invokeSuspend")
final class FinderFragment$observeLiveDataObjects$1$9$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FinderFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FinderFragment$observeLiveDataObjects$1$9$1(FinderFragment finderFragment, Continuation continuation) {
        super(2, continuation);
        this.this$0 = finderFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FinderFragment$observeLiveDataObjects$1$9$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FinderFragment$observeLiveDataObjects$1$9$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderBottomSheetBehavior finderBottomSheetBehavior = this.this$0.listBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.setState(4);
        }
        return Unit.INSTANCE;
    }
}
