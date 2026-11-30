package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH¦@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0003j\b\u0012\u0004\u0012\u00020\r`\u0005H¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProvider;", "", "getItineraryCache", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItineraryResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "forceRefresh", "", "planTypes", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItinerarySupportedTypes;", "(ZLjava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItineraryPLanData", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionTipBoardItineraryCacheProvider {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getItineraryCache$default(OrionTipBoardItineraryCacheProvider orionTipBoardItineraryCacheProvider, boolean z, Set set, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItineraryCache");
        }
        if ((i & 2) != 0) {
            set = SetsKt.setOf(new MAItinerary.MAItinerarySupportedTypes[]{MAItinerary.MAItinerarySupportedTypes.FLEX, MAItinerary.MAItinerarySupportedTypes.INDIVIDUAL, MAItinerary.MAItinerarySupportedTypes.VIRTUAL_QUEUE, MAItinerary.MAItinerarySupportedTypes.PREMIUM_ENTITLEMENT});
        }
        return orionTipBoardItineraryCacheProvider.getItineraryCache(z, set, continuation);
    }

    @Nullable
    Object getItineraryCache(boolean z, @NotNull Set<? extends MAItinerary.MAItinerarySupportedTypes> set, @NotNull Continuation<? super Result<MAItinerary.MAItineraryResponse>> continuation);

    @Nullable
    Object getItineraryPLanData(@NotNull Continuation<? super Result<MAPlanDataContent>> continuation);
}
