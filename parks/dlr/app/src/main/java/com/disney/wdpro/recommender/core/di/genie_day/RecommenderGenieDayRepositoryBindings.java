package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPreArrivalCommonContentDAO;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPreArrivalCommonContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPremierCommonContentDAO;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPremierCommonContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentDAO;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentDAO;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseMultiPassBannerContentDAO;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseMultiPassBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.post_purchase.premier.RecommenderPostPurchasePremierBannerContentDAO;
import com.disney.wdpro.recommender.cms.passes.post_purchase.premier.RecommenderPostPurchasePremierBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass.RecommenderPrePurchaseMultiPassBannerContentDAO;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass.RecommenderPrePurchaseMultiPassBannerContentRepository;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentDAO;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentRepository;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDayRepository;
import com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache;
import com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderSharedPreferencesBuildItineraryCache;
import com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderReminderRepository;
import com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderVASReminderRepository;
import com.disney.wdpro.recommender.domain.guest.RecommenderGuestAffiliationRepository;
import com.disney.wdpro.recommender.domain.guest.RecommenderProfileGuestAffiliationRepository;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBundleBannerInteractionRepository;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository;
import com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepository;
import com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepositoryImpl;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRAInteractionRepository;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH!¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H!¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H!¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0019H!¢\u0006\u0002\b\u001aJ\u0015\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001dH!¢\u0006\u0002\b\u001eJ\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H!¢\u0006\u0002\b#J\u0015\u0010$\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020&H!¢\u0006\u0002\b'J\u0015\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H!¢\u0006\u0002\b,J\u0015\u0010-\u001a\u00020.2\u0006\u0010\u0014\u001a\u00020/H!¢\u0006\u0002\b0J\u0015\u00101\u001a\u0002022\u0006\u0010\u0014\u001a\u000203H!¢\u0006\u0002\b4J\u0015\u00105\u001a\u0002062\u0006\u0010\u0014\u001a\u000207H!¢\u0006\u0002\b8J\u0015\u00109\u001a\u00020:2\u0006\u0010\u0014\u001a\u00020;H!¢\u0006\u0002\b<J\u0015\u0010=\u001a\u00020>2\u0006\u0010\u0014\u001a\u00020?H!¢\u0006\u0002\b@J\u0015\u0010A\u001a\u00020B2\u0006\u0010\u0014\u001a\u00020CH!¢\u0006\u0002\bDJ\u0015\u0010E\u001a\u00020F2\u0006\u0010\u0014\u001a\u00020GH!¢\u0006\u0002\bH¨\u0006I"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderGenieDayRepositoryBindings;", "", "<init>", "()V", "bindRecommenderGenieDayRepository", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDayRepository;", "vasGenieDayRepository", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderAggregatorGenieDayRepository;", "bindRecommenderGenieDayRepository$recommender_lib_release", "bindRecommenderRARepository", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentRepository;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentDAO;", "bindRecommenderRARepository$recommender_lib_release", "bindRAInteractionRepository", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;", "sharedPreferencesRAInteractionRepository", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository;", "bindRAInteractionRepository$recommender_lib_release", "bindReminderRepository", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderReminderRepository;", "impl", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderVASReminderRepository;", "bindReminderRepository$recommender_lib_release", "bindGuestAffiliationRepository", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderProfileGuestAffiliationRepository;", "bindGuestAffiliationRepository$recommender_lib_release", "bindBuildItineraryCache", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderBuildItineraryCache;", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderSharedPreferencesBuildItineraryCache;", "bindBuildItineraryCache$recommender_lib_release", "bindRecommenderParkHoppingHoursRepository", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepository;", "vasParkHoppingRepository", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepositoryImpl;", "bindRecommenderParkHoppingHoursRepository$recommender_lib_release", "bindRecommenderPurchaseLLBundleContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentRepository;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentDAO;", "bindRecommenderPurchaseLLBundleContentRepository$recommender_lib_release", "bindLLBundleBannerInteractionRepository", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;", "sharedPreferencesLLBundleBannerInteractionRepository", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderSharedPreferencesLLBundleBannerInteractionRepository;", "bindLLBundleBannerInteractionRepository$recommender_lib_release", "bindRecommenderPremierBannerContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentRepository;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentDAO;", "bindRecommenderPremierBannerContentRepository$recommender_lib_release", "bindRecommenderPrePurchaseMultiPassBannerContentRepository", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentRepository;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentDAO;", "bindRecommenderPrePurchaseMultiPassBannerContentRepository$recommender_lib_release", "bindRecommenderRecommenderPremierCommonContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentRepository;", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentDAO;", "bindRecommenderRecommenderPremierCommonContentRepository$recommender_lib_release", "bindRecommenderPreArrivalCommonContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentRepository;", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentDAO;", "bindRecommenderPreArrivalCommonContentRepository$recommender_lib_release", "bindRecommenderPlanDataRepository", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataDAO;", "bindRecommenderPlanDataRepository$recommender_lib_release", "bindRecommenderPostPurchaseMultiPassBannerContentRepository", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentRepository;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentDAO;", "bindRecommenderPostPurchaseMultiPassBannerContentRepository$recommender_lib_release", "bindRecommenderPostPurchasePremierBannerContentRepository", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentRepository;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentDAO;", "bindRecommenderPostPurchasePremierBannerContentRepository$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderGenieDayRepositoryBindings {
    public static final int $stable = 0;

    @NotNull
    public abstract RecommenderBuildItineraryCache bindBuildItineraryCache$recommender_lib_release(@NotNull RecommenderSharedPreferencesBuildItineraryCache impl);

    @NotNull
    public abstract RecommenderGuestAffiliationRepository bindGuestAffiliationRepository$recommender_lib_release(@NotNull RecommenderProfileGuestAffiliationRepository impl);

    @NotNull
    public abstract RecommenderLLBundleBannerInteractionRepository bindLLBundleBannerInteractionRepository$recommender_lib_release(@NotNull RecommenderSharedPreferencesLLBundleBannerInteractionRepository sharedPreferencesLLBundleBannerInteractionRepository);

    @NotNull
    public abstract RecommenderRAInteractionRepository bindRAInteractionRepository$recommender_lib_release(@NotNull RecommenderSharedPreferencesRAInteractionRepository sharedPreferencesRAInteractionRepository);

    @NotNull
    public abstract RecommenderGenieDayRepository bindRecommenderGenieDayRepository$recommender_lib_release(@NotNull RecommenderAggregatorGenieDayRepository vasGenieDayRepository);

    @NotNull
    public abstract RecommenderParkHoppingHoursRepository bindRecommenderParkHoppingHoursRepository$recommender_lib_release(@NotNull RecommenderParkHoppingHoursRepositoryImpl vasParkHoppingRepository);

    @NotNull
    public abstract RecommenderPlanDataRepository bindRecommenderPlanDataRepository$recommender_lib_release(@NotNull RecommenderPlanDataDAO impl);

    @NotNull
    public abstract RecommenderPostPurchaseMultiPassBannerContentRepository bindRecommenderPostPurchaseMultiPassBannerContentRepository$recommender_lib_release(@NotNull RecommenderPostPurchaseMultiPassBannerContentDAO impl);

    @NotNull
    public abstract RecommenderPostPurchasePremierBannerContentRepository bindRecommenderPostPurchasePremierBannerContentRepository$recommender_lib_release(@NotNull RecommenderPostPurchasePremierBannerContentDAO impl);

    @NotNull
    public abstract RecommenderPreArrivalCommonContentRepository bindRecommenderPreArrivalCommonContentRepository$recommender_lib_release(@NotNull RecommenderPreArrivalCommonContentDAO impl);

    @NotNull
    public abstract RecommenderPrePurchaseMultiPassBannerContentRepository bindRecommenderPrePurchaseMultiPassBannerContentRepository$recommender_lib_release(@NotNull RecommenderPrePurchaseMultiPassBannerContentDAO impl);

    @NotNull
    public abstract RecommenderPremierBannerContentRepository bindRecommenderPremierBannerContentRepository$recommender_lib_release(@NotNull RecommenderPremierBannerContentDAO impl);

    @NotNull
    public abstract RecommenderLLBundleBannerContentRepository bindRecommenderPurchaseLLBundleContentRepository$recommender_lib_release(@NotNull RecommenderLLBundleBannerContentDAO impl);

    @NotNull
    public abstract RecommenderRAContentRepository bindRecommenderRARepository$recommender_lib_release(@NotNull RecommenderRAContentDAO vasGenieDayRepository);

    @NotNull
    public abstract RecommenderPremierCommonContentRepository bindRecommenderRecommenderPremierCommonContentRepository$recommender_lib_release(@NotNull RecommenderPremierCommonContentDAO impl);

    @NotNull
    public abstract RecommenderReminderRepository bindReminderRepository$recommender_lib_release(@NotNull RecommenderVASReminderRepository impl);
}
