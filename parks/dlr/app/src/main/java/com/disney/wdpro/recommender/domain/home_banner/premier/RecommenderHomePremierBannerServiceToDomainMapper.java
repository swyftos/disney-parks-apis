package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierHomeBannerDisplayData;
import com.disney.wdpro.recommender.services.model.GetPremierPassAvailabilityDatesResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerServiceToDomainMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassAvailabilityDatesResponse;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierHomeBannerDisplayData;", "<init>", "()V", "map", "input", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderHomePremierBannerServiceToDomainMapper implements ModelMapper<GetPremierPassAvailabilityDatesResponse, RecommenderPremierHomeBannerDisplayData> {
    public static final int $stable = 0;

    @Inject
    public RecommenderHomePremierBannerServiceToDomainMapper() {
    }

    @NotNull
    public RecommenderPremierHomeBannerDisplayData map(@NotNull GetPremierPassAvailabilityDatesResponse input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List availableDates = input.getAvailableDates();
        if (availableDates == null) {
            availableDates = CollectionsKt.emptyList();
        }
        Boolean boolIsAvailable = input.isAvailable();
        return new RecommenderPremierHomeBannerDisplayData(availableDates, boolIsAvailable != null ? boolIsAvailable.booleanValue() : false);
    }
}
