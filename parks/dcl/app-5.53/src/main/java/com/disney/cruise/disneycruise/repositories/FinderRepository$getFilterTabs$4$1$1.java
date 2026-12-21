package com.disney.cruise.disneycruise.repositories;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.model.Filter;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FinderRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/cruise/disneycruise/model/Filter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$4$1$1", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FinderRepository$getFilterTabs$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Filter>>, Object> {
    final /* synthetic */ FinderRepository $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FinderRepository$getFilterTabs$4$1$1(FinderRepository finderRepository, Continuation<? super FinderRepository$getFilterTabs$4$1$1> continuation) {
        super(2, continuation);
        this.$this_run = finderRepository;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FinderRepository$getFilterTabs$4$1$1(this.$this_run, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Filter>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DCLDatabase frontDB = this.$this_run.databaseInstance.getFrontDB();
            final FinderRepository finderRepository = this.$this_run;
            return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$4$1$1$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return FinderRepository$getFilterTabs$4$1$1.invokeSuspend$lambda$0(finderRepository);
                }
            });
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$0(FinderRepository finderRepository) {
        return finderRepository.databaseInstance.getFrontDB().filterDao().getFilterTabs();
    }
}
