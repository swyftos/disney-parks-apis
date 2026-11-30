package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.recommender.ui.common.factory.RecommenderUIStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderMyDayStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory.RecommenderLLPremierBannerUIItemFactory;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory.RecommenderLLPremierBannerUIItemFactoryImpl;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH!¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\rH!¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H!¢\u0006\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderGenieDayFactoryBindings;", "", "<init>", "()V", "bindRecommenderGpPurchaseReminderSectionContentFactory", "Lcom/disney/wdpro/recommender/ui/common/factory/RecommenderUIStateFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory$RecommenderMyDayStateConfig;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState;", "impl", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayStateFactory;", "bindRecommenderGpPurchaseReminderSectionContentFactory$recommender_lib_release", "bindRecommenderRAUIRecommenderItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory;", "bindRecommenderRAUIRecommenderItemFactory$recommender_lib_release", "bindRecommenderLLPremierBannerUIItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderLLPremierBannerUIItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderLLPremierBannerUIItemFactoryImpl;", "bindRecommenderLLPremierBannerUIItemFactory$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderGenieDayFactoryBindings {
    public static final int $stable = 0;

    @NotNull
    public abstract RecommenderUIStateFactory<RecommenderMyDayStateFactory.RecommenderMyDayStateConfig, RecommenderMyDayState> bindRecommenderGpPurchaseReminderSectionContentFactory$recommender_lib_release(@NotNull RecommenderMyDayStateFactory impl);

    @NotNull
    public abstract RecommenderLLPremierBannerUIItemFactory bindRecommenderLLPremierBannerUIItemFactory$recommender_lib_release(@NotNull RecommenderLLPremierBannerUIItemFactoryImpl impl);

    @NotNull
    public abstract RecommenderRAUIItemFactory bindRecommenderRAUIRecommenderItemFactory$recommender_lib_release(@NotNull RecommenderRAUIRecommenderItemFactory impl);
}
