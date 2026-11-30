package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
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
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository", f = "RecommenderLLBundleBannerInteractionRepository.kt", i = {0, 0, 0, 0}, l = {PriorityOrderConstantsGenieCards.NON_STANDARD_GNI_SINGLE_EXP_ORDER_LEVEL}, m = "get-BWLJW6A", n = {"swid", "itineraryDate", RecommenderThemerConstants.TYPE, "$i$a$-runCatching-RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
final class RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderSharedPreferencesLLBundleBannerInteractionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1(RecommenderSharedPreferencesLLBundleBannerInteractionRepository recommenderSharedPreferencesLLBundleBannerInteractionRepository, Continuation<? super RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1> continuation) {
        super(continuation);
        this.this$0 = recommenderSharedPreferencesLLBundleBannerInteractionRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo295getBWLJW6A = this.this$0.mo295getBWLJW6A(null, null, null, this);
        return objMo295getBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo295getBWLJW6A : Result.box-impl(objMo295getBWLJW6A);
    }
}
