package com.disney.cruise.disneycruise.fragments;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.viewmodels.FinderViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FinderFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.cruise.disneycruise.fragments.FinderFragment$onCreate$5$1", f = "FinderFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FinderFragment$onCreate$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FinderFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FinderFragment$onCreate$5$1(FinderFragment finderFragment, Continuation<? super FinderFragment$onCreate$5$1> continuation) {
        super(2, continuation);
        this.this$0 = finderFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FinderFragment$onCreate$5$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FinderViewModel finderViewModel = this.this$0.finderViewModel;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            finderViewModel.loadFilterTab();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
