package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepository;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAllAvailability", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "parkId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FdsExperienceAvailabilityRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getAllAvailability$default(FdsExperienceAvailabilityRepository fdsExperienceAvailabilityRepository, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllAvailability");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return fdsExperienceAvailabilityRepository.getAllAvailability(str, continuation);
    }

    @Nullable
    Object getAllAvailability(@Nullable String str, @NotNull Continuation<? super Result<? extends List<DasExperienceAvailabilityResponse>>> continuation);
}
