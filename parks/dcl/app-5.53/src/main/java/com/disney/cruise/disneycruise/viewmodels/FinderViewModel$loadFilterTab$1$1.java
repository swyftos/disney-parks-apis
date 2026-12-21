package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.MediatorLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FinderViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.FinderViewModel$loadFilterTab$1$1", f = "FinderViewModel.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
final class FinderViewModel$loadFilterTab$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ FinderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FinderViewModel$loadFilterTab$1$1(FinderViewModel finderViewModel, Continuation<? super FinderViewModel$loadFilterTab$1$1> continuation) {
        super(2, continuation);
        this.this$0 = finderViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FinderViewModel$loadFilterTab$1$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        MediatorLiveData mediatorLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediatorLiveData mediatorLiveData2 = this.this$0._filterTabLiveData;
            FinderRepository finderRepository = this.this$0.finderRepository;
            this.L$0 = mediatorLiveData2;
            this.label = 1;
            Object filterTabs = finderRepository.getFilterTabs(this);
            if (filterTabs == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = filterTabs;
            mediatorLiveData = mediatorLiveData2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediatorLiveData = (MediatorLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mediatorLiveData.postValue(obj);
        return Unit.INSTANCE;
    }
}
