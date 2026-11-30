package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentRepository;", "", "getLLBundleBannerData", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", RecommenderThemerConstants.TYPE, "", "facilityId", "", "productContentId", "isDayOf", "", "getLLBundleBannerData-yxL6bBk", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderLLBundleBannerContentRepository {
    @Nullable
    /* JADX INFO: renamed from: getLLBundleBannerData-yxL6bBk */
    Object mo13getLLBundleBannerDatayxL6bBk(@NotNull String str, @Nullable List<String> list, @Nullable String str2, boolean z, @NotNull Continuation<? super Result<RecommenderLLBundleBannerSectionContent>> continuation);
}
