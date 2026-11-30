package com.disney.wdpro.recommender.cms.recommended_activities;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "", "getRecommendedActivityData", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "recommendedActivityType", "", "activities", "", "getRecommendedActivityData-gIAlu-s", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderRAContentRepository {
    @NotNull
    /* JADX INFO: renamed from: getRecommendedActivityData-gIAlu-s */
    Object mo30getRecommendedActivityDatagIAlus(@NotNull String recommendedActivityType, @Nullable List<String> activities);
}
