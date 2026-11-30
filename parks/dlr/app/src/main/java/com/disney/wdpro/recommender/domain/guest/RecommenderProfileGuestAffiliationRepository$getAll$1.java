package com.disney.wdpro.recommender.domain.guest;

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
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.guest.RecommenderProfileGuestAffiliationRepository", f = "RecommenderGuestAffiliationRepository.kt", i = {0, 0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_CHANGED_PARK_PASS}, m = "getAll-gIAlu-s", n = {"swid", "$i$a$-runCatching-RecommenderProfileGuestAffiliationRepository$getAll$2"}, s = {"L$0", "I$0"}, v = 1)
final class RecommenderProfileGuestAffiliationRepository$getAll$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderProfileGuestAffiliationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderProfileGuestAffiliationRepository$getAll$1(RecommenderProfileGuestAffiliationRepository recommenderProfileGuestAffiliationRepository, Continuation<? super RecommenderProfileGuestAffiliationRepository$getAll$1> continuation) {
        super(continuation);
        this.this$0 = recommenderProfileGuestAffiliationRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo282getAllgIAlus = this.this$0.mo282getAllgIAlus(null, this);
        return objMo282getAllgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo282getAllgIAlus : Result.box-impl(objMo282getAllgIAlus);
    }
}
