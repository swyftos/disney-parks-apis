package com.disney.wdpro.recommender.domain.recommended_activities;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteraction;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1", f = "RecommenderRAInteractionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends RecommenderRAInteraction>>, Object> {
    int label;
    final /* synthetic */ RecommenderSharedPreferencesRAInteractionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1(RecommenderSharedPreferencesRAInteractionRepository recommenderSharedPreferencesRAInteractionRepository, Continuation<? super RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderSharedPreferencesRAInteractionRepository;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Collection collectionValues;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Map allInteractions = this.this$0.getAllInteractions();
        if (allInteractions == null || (collectionValues = allInteractions.values()) == null) {
            return null;
        }
        return CollectionsKt.toList(collectionValues);
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<RecommenderRAInteraction>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
