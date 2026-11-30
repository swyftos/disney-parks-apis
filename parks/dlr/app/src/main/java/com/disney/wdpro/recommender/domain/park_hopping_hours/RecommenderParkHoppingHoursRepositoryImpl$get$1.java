package com.disney.wdpro.recommender.domain.park_hopping_hours;

import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepositoryImpl", f = "RecommenderParkHoppingHoursRepository.kt", i = {0, 0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_BOOK_DINE_EEC}, m = "get-gIAlu-s", n = {"params", "$i$a$-runCatching-RecommenderParkHoppingHoursRepositoryImpl$get$2"}, s = {"L$0", "I$0"}, v = 1)
final class RecommenderParkHoppingHoursRepositoryImpl$get$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderParkHoppingHoursRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderParkHoppingHoursRepositoryImpl$get$1(RecommenderParkHoppingHoursRepositoryImpl recommenderParkHoppingHoursRepositoryImpl, Continuation<? super RecommenderParkHoppingHoursRepositoryImpl$get$1> continuation) {
        super(continuation);
        this.this$0 = recommenderParkHoppingHoursRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo300getgIAlus = this.this$0.mo300getgIAlus(null, this);
        return objMo300getgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo300getgIAlus : Result.box-impl(objMo300getgIAlus);
    }
}
