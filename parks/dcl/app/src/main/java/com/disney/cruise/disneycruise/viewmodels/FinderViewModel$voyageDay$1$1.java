package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveDataScope;
import com.disney.cruise.disneycruise.model.VoyageDayPort;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FinderViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/lifecycle/LiveDataScope;", "Lcom/disney/cruise/disneycruise/model/VoyageDayPort;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.FinderViewModel$voyageDay$1$1", f = "FinderViewModel.kt", i = {0}, l = {97, 98}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"})
final class FinderViewModel$voyageDay$1$1 extends SuspendLambda implements Function2<LiveDataScope<VoyageDayPort>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $newVoyageDay;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FinderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FinderViewModel$voyageDay$1$1(FinderViewModel finderViewModel, String str, Continuation<? super FinderViewModel$voyageDay$1$1> continuation) {
        super(2, continuation);
        this.this$0 = finderViewModel;
        this.$newVoyageDay = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FinderViewModel$voyageDay$1$1 finderViewModel$voyageDay$1$1 = new FinderViewModel$voyageDay$1$1(this.this$0, this.$newVoyageDay, continuation);
        finderViewModel$voyageDay$1$1.L$0 = obj;
        return finderViewModel$voyageDay$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LiveDataScope<VoyageDayPort> liveDataScope, Continuation<? super Unit> continuation) {
        return ((FinderViewModel$voyageDay$1$1) create(liveDataScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r1.emitSource((androidx.lifecycle.LiveData) r6, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LiveDataScope liveDataScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            liveDataScope = (LiveDataScope) this.L$0;
            FinderViewModel finderViewModel = this.this$0;
            String str = this.$newVoyageDay;
            this.L$0 = liveDataScope;
            this.label = 1;
            obj = finderViewModel.loadVoyageDay(str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            liveDataScope = (LiveDataScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        this.L$0 = null;
        this.label = 2;
    }
}
