package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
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
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository", f = "RecommenderRAInteractionRepository.kt", i = {0, 0, 0, 0}, l = {39}, m = "get-BWLJW6A", n = {"swid", "itineraryDate", RecommenderThemerConstants.TYPE, "$i$a$-runCatching-RecommenderSharedPreferencesRAInteractionRepository$get$2"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
final class RecommenderSharedPreferencesRAInteractionRepository$get$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderSharedPreferencesRAInteractionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderSharedPreferencesRAInteractionRepository$get$1(RecommenderSharedPreferencesRAInteractionRepository recommenderSharedPreferencesRAInteractionRepository, Continuation<? super RecommenderSharedPreferencesRAInteractionRepository$get$1> continuation) {
        super(continuation);
        this.this$0 = recommenderSharedPreferencesRAInteractionRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo309getBWLJW6A = this.this$0.mo309getBWLJW6A(null, null, null, this);
        return objMo309getBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo309getBWLJW6A : Result.box-impl(objMo309getBWLJW6A);
    }
}
