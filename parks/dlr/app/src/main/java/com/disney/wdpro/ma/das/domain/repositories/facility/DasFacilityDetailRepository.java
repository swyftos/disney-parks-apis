package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepository;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getFacilityDetail", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "facilityType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasFacilityDetailRepository {
    @Nullable
    Object getFacilityDetail(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<DasFacilityDetail>> continuation);
}
