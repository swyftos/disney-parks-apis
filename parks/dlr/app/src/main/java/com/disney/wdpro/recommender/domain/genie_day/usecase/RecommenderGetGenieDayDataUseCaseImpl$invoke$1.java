package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.recommender.core.RecommenderConstants;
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
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetGenieDayDataUseCaseImpl", f = "RecommenderGetGenieDayDataUseCase.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_BOOK_DINE_EEC, PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_RESORT, 33}, m = "invoke-0E7RQCE", n = {RecommenderConstants.SELECTED_DATE, "currentLoggedInGuestSwid", "useCache", "$i$a$-runCatching-RecommenderGetGenieDayDataUseCaseImpl$invoke$2", RecommenderConstants.SELECTED_DATE, "currentLoggedInGuestSwid", "guestAffiliations", "useCache", "$i$a$-runCatching-RecommenderGetGenieDayDataUseCaseImpl$invoke$2", RecommenderConstants.SELECTED_DATE, "currentLoggedInGuestSwid", "regionIds", "guestAffiliations", "useCache", "$i$a$-runCatching-RecommenderGetGenieDayDataUseCaseImpl$invoke$2"}, s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0"}, v = 1)
final class RecommenderGetGenieDayDataUseCaseImpl$invoke$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderGetGenieDayDataUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderGetGenieDayDataUseCaseImpl$invoke$1(RecommenderGetGenieDayDataUseCaseImpl recommenderGetGenieDayDataUseCaseImpl, Continuation<? super RecommenderGetGenieDayDataUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = recommenderGetGenieDayDataUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo278invoke0E7RQCE = this.this$0.mo278invoke0E7RQCE(false, null, this);
        return objMo278invoke0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo278invoke0E7RQCE : Result.box-impl(objMo278invoke0E7RQCE);
    }
}
