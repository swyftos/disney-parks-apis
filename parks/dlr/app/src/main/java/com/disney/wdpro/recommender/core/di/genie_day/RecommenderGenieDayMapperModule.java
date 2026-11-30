package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderServiceToDomainItineraryAlertsMapper;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.mapper.RecommenderServiceToDomainHomeBannerMapper;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.mapper.RecommenderServiceToDomainLLBundleBannerMapper;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.domain.premier_pass_banner.RecommenderPremierPassBannerDisplayData;
import com.disney.wdpro.recommender.domain.premier_pass_banner.mapper.RecommenderServiceToDomainLLPremierPassBannerMapper;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.recommender.domain.recommended_activities.mapper.RecommenderServiceToDomainRecommendedActivitiesMapper;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.ItineraryAlertIndicator;
import com.disney.wdpro.recommender.services.model.ItineraryLightningLaneBannerDisplayResponse;
import com.disney.wdpro.recommender.services.model.ItineraryRecommendedActivityResponse;
import com.disney.wdpro.recommender.services.model.PremierPassBannerResponse;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J,\u0010\u000b\u001a\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u00052\u0006\u0010\t\u001a\u00020\u000eH\u0007J\"\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u00052\u0006\u0010\t\u001a\u00020\u0012H\u0007J\"\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00060\u00052\u0006\u0010\t\u001a\u00020\u0016H\u0007J(\u0010\u0017\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00060\u00052\u0006\u0010\t\u001a\u00020\u001aH\u0007J\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00052\u0006\u0010\t\u001a\u00020\u001eH\u0007¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderGenieDayMapperModule;", "", "<init>", "()V", "serviceToDomainRecommendedActivitiesMapperBinding", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities;", "mapper", "Lcom/disney/wdpro/recommender/domain/recommended_activities/mapper/RecommenderServiceToDomainRecommendedActivitiesMapper;", "serviceToDomainItineraryAlertsMapperBinding", "Lcom/disney/wdpro/recommender/services/model/ItineraryAlertIndicator;", "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderItineraryAlertIndicator;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainItineraryAlertsMapper;", "parkHoppingHoursResponseToRecommenderParkHoppingMapperBinding", "Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper;", "serviceToDomainLLBundleBannerMapperBinding", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/mapper/RecommenderServiceToDomainLLBundleBannerMapper;", "serviceToDomainLLPremierBannerMapperBinding", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse;", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/mapper/RecommenderServiceToDomainLLPremierPassBannerMapper;", "serviceToDomainHomeBannerMapperBinding", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "Lcom/disney/wdpro/recommender/domain/home_banner/mapper/RecommenderServiceToDomainHomeBannerMapper;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGenieDayMapperModule {
    public static final int $stable = 0;

    @NotNull
    public final ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>> parkHoppingHoursResponseToRecommenderParkHoppingMapperBinding(@NotNull RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> serviceToDomainHomeBannerMapperBinding(@NotNull RecommenderServiceToDomainHomeBannerMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<List<ItineraryAlertIndicator>, List<RecommenderItineraryAlertIndicator>> serviceToDomainItineraryAlertsMapperBinding(@NotNull RecommenderServiceToDomainItineraryAlertsMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>> serviceToDomainLLBundleBannerMapperBinding(@NotNull RecommenderServiceToDomainLLBundleBannerMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<List<PremierPassBannerResponse>, List<RecommenderPremierPassBannerDisplayData>> serviceToDomainLLPremierBannerMapperBinding(@NotNull RecommenderServiceToDomainLLPremierPassBannerMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<List<ItineraryRecommendedActivityResponse>, List<RecommenderRecommendedActivities>> serviceToDomainRecommendedActivitiesMapperBinding(@NotNull RecommenderServiceToDomainRecommendedActivitiesMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }
}
