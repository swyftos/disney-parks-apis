package com.disney.wdpro.recommender.domain.location;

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
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepositoryImpl", f = "RecommenderLocationRegionRepository.kt", i = {0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_DAY_OF}, m = "getAll-IoAF18A", n = {"$i$a$-runCatching-RecommenderLocationRegionRepositoryImpl$getAll$2"}, s = {"I$0"}, v = 1)
final class RecommenderLocationRegionRepositoryImpl$getAll$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderLocationRegionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderLocationRegionRepositoryImpl$getAll$1(RecommenderLocationRegionRepositoryImpl recommenderLocationRegionRepositoryImpl, Continuation<? super RecommenderLocationRegionRepositoryImpl$getAll$1> continuation) {
        super(continuation);
        this.this$0 = recommenderLocationRegionRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo298getAllIoAF18A = this.this$0.mo298getAllIoAF18A(this);
        return objMo298getAllIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo298getAllIoAF18A : Result.box-impl(objMo298getAllIoAF18A);
    }
}
