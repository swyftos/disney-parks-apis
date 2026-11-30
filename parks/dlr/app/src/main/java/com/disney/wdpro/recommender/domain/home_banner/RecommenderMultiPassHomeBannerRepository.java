package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerRequestV3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;", "", "getMultiPassHomeBanner", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "request", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;", "(Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderMultiPassHomeBannerRepository {
    @Nullable
    Object getMultiPassHomeBanner(@NotNull GetMultiPassHomeBannerRequestV3 getMultiPassHomeBannerRequestV3, @NotNull Continuation<? super Result<RecommenderMultiPassHomeBannerDisplayData>> continuation);
}
