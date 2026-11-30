package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1", f = "RecommenderLLBundleBannerInteractionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super RecommenderLLBundleBannerInteraction>, Object> {
    final /* synthetic */ LocalDate $itineraryDate;
    final /* synthetic */ String $swid;
    final /* synthetic */ String $type;
    int label;
    final /* synthetic */ RecommenderSharedPreferencesLLBundleBannerInteractionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1(RecommenderSharedPreferencesLLBundleBannerInteractionRepository recommenderSharedPreferencesLLBundleBannerInteractionRepository, String str, LocalDate localDate, String str2, Continuation<? super RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderSharedPreferencesLLBundleBannerInteractionRepository;
        this.$swid = str;
        this.$itineraryDate = localDate;
        this.$type = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1(this.this$0, this.$swid, this.$itineraryDate, this.$type, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Map allInteractions = this.this$0.getAllInteractions();
        if (allInteractions == null) {
            return null;
        }
        return (RecommenderLLBundleBannerInteraction) allInteractions.get(this.$swid + this.$itineraryDate + this.$type);
    }

    public final Object invoke(p0 p0Var, Continuation<? super RecommenderLLBundleBannerInteraction> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
