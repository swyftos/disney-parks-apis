package com.disney.wdpro.recommender.domain.recommended_activities;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086B¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderClearRAInteractionsUseCase;", "", "raInteractionsRepository", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;", "<init>", "(Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;)V", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderClearRAInteractionsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderRAInteractionRepository raInteractionsRepository;

    @Inject
    public RecommenderClearRAInteractionsUseCase(@NotNull RecommenderRAInteractionRepository recommenderRAInteractionRepository) {
        Intrinsics.checkNotNullParameter(recommenderRAInteractionRepository, "raInteractionsRepository");
        this.raInteractionsRepository = recommenderRAInteractionRepository;
    }

    @Nullable
    public final Object invoke(@NotNull Continuation<? super Unit> continuation) {
        Object objClear = this.raInteractionsRepository.clear(continuation);
        return objClear == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClear : Unit.INSTANCE;
    }
}
