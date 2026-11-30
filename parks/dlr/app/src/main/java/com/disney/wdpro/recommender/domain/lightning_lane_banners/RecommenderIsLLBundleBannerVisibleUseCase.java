package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦B¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCase;", "", "invoke", "", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "", "(Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderIsLLBundleBannerVisibleUseCase {
    @Nullable
    Object invoke(@NotNull LocalDate localDate, @NotNull String str, @NotNull Continuation<? super Boolean> continuation);
}
