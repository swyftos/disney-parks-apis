package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;", "", "get", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;", "swid", "", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "get-BWLJW6A", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "interaction", "(Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderLLBundleBannerInteractionRepository {
    @Nullable
    Object clear(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    /* JADX INFO: renamed from: get-BWLJW6A, reason: not valid java name */
    Object mo295getBWLJW6A(@NotNull String str, @NotNull LocalDate localDate, @NotNull String str2, @NotNull Continuation<? super Result<RecommenderLLBundleBannerInteraction>> continuation);

    @Nullable
    Object save(@NotNull RecommenderLLBundleBannerInteraction recommenderLLBundleBannerInteraction, @NotNull Continuation<? super Unit> continuation);
}
