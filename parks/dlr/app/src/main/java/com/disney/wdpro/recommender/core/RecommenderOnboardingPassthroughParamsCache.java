package com.disney.wdpro.recommender.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCache;", "", "getOnboardingSelectedDate", "", "setOnboardingSelectedDate", "", "date", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeSelectedDate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderOnboardingPassthroughParamsCache {
    @Nullable
    String getOnboardingSelectedDate();

    @Nullable
    Object removeSelectedDate(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object setOnboardingSelectedDate(@Nullable String str, @NotNull Continuation<? super Unit> continuation);
}
