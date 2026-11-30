package com.disney.wdpro.recommender.domain.genie_day.cache;

import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH¦@¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderBuildItineraryCache;", "", "save", "", "swid", "", "itineraryDate", "myDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderMyDayCacheData;", "get-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderBuildItineraryCache {
    @Nullable
    Object clear(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    /* JADX INFO: renamed from: get-IoAF18A, reason: not valid java name */
    Object mo264getIoAF18A(@NotNull Continuation<? super Result<RecommenderMyDayCacheData>> continuation);

    @Nullable
    Object save(@NotNull String str, @NotNull String str2, @NotNull RecommenderGenieDay recommenderGenieDay, @NotNull Continuation<? super Unit> continuation);
}
