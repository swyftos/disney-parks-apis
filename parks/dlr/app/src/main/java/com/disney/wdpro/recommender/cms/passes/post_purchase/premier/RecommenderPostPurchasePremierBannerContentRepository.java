package com.disney.wdpro.recommender.cms.passes.post_purchase.premier;

import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseBannerContent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentRepository;", "", "getContent", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;", "docID", "", "getContent-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderPostPurchasePremierBannerContentRepository {
    @Nullable
    /* JADX INFO: renamed from: getContent-gIAlu-s */
    Object mo25getContentgIAlus(@Nullable String str, @NotNull Continuation<? super Result<RecommenderPostPurchaseBannerContent>> continuation);
}
