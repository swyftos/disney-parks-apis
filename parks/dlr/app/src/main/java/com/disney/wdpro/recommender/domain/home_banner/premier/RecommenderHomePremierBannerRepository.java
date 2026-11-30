package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;", "", "shouldShowPremierPurchaseBanner", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPremierPassHomeBanner", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "request", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "(Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderHomePremierBannerRepository {
    @Nullable
    Object getPremierPassHomeBanner(@NotNull GetPremierPassHomeBannerRequest getPremierPassHomeBannerRequest, @NotNull Continuation<? super Result<RecommenderPremierPassHomeBannerDisplayData>> continuation);

    @Nullable
    Object shouldShowPremierPurchaseBanner(@NotNull Continuation<? super Boolean> continuation);
}
