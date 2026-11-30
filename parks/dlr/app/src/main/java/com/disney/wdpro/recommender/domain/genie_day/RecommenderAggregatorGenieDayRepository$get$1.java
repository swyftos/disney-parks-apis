package com.disney.wdpro.recommender.domain.genie_day;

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
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository", f = "RecommenderGenieDayRepository.kt", i = {0, 0, 0}, l = {58}, m = "get-0E7RQCE", n = {"params", "useCache", "$i$a$-runCatching-RecommenderAggregatorGenieDayRepository$get$2"}, s = {"L$0", "Z$0", "I$0"}, v = 1)
final class RecommenderAggregatorGenieDayRepository$get$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderAggregatorGenieDayRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderAggregatorGenieDayRepository$get$1(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, Continuation<? super RecommenderAggregatorGenieDayRepository$get$1> continuation) {
        super(continuation);
        this.this$0 = recommenderAggregatorGenieDayRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo260get0E7RQCE = this.this$0.mo260get0E7RQCE(null, false, this);
        return objMo260get0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo260get0E7RQCE : Result.box-impl(objMo260get0E7RQCE);
    }
}
