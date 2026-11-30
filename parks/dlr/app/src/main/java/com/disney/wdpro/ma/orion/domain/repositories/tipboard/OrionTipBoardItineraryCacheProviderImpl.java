package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ6\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u000fj\b\u0012\u0004\u0012\u00020\u0014`\u0011H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProviderImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProvider;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "maItinerary", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "maPlansData", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;Lcom/disney/wdpro/commons/x;)V", "", "forceRefresh", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItinerarySupportedTypes;", "planTypes", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItineraryResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getItineraryCache", "(ZLjava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "getItineraryPLanData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "getMaItinerary", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "getMaPlansData", "()Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "Lcom/disney/wdpro/commons/x;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardItineraryCacheProviderImpl implements OrionTipBoardItineraryCacheProvider {

    @NotNull
    private final MAItinerary maItinerary;

    @NotNull
    private final MAPlanDataRepository maPlansData;

    @NotNull
    private final x time;

    @Inject
    public OrionTipBoardItineraryCacheProviderImpl(@NotNull MAItinerary mAItinerary, @NotNull MAPlanDataRepository mAPlanDataRepository, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(mAItinerary, "maItinerary");
        Intrinsics.checkNotNullParameter(mAPlanDataRepository, "maPlansData");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.maItinerary = mAItinerary;
        this.maPlansData = mAPlanDataRepository;
        this.time = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getItineraryCache$lambda$0(OrionTipBoardItineraryCacheProviderImpl orionTipBoardItineraryCacheProviderImpl, ItineraryItem itineraryItem) {
        Date endDateTime;
        Date startDateTime;
        Calendar calendar = Calendar.getInstance(orionTipBoardItineraryCacheProviderImpl.time.F());
        Calendar calendar2 = Calendar.getInstance(orionTipBoardItineraryCacheProviderImpl.time.F());
        calendar2.add(5, 1);
        calendar2.set(11, 4);
        calendar2.set(12, 1);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return (itineraryItem == null || (endDateTime = itineraryItem.getEndDateTime()) == null || !endDateTime.after(calendar.getTime()) || (startDateTime = itineraryItem.getStartDateTime()) == null || !startDateTime.before(calendar2.getTime())) ? false : true;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardItineraryCacheProvider
    @Nullable
    public Object getItineraryCache(boolean z, @NotNull Set<? extends MAItinerary.MAItinerarySupportedTypes> set, @NotNull Continuation<? super Result<MAItinerary.MAItineraryResponse>> continuation) {
        return this.maItinerary.getPlansByFacilityIds(z, set, new t() { // from class: com.disney.wdpro.ma.orion.domain.repositories.tipboard.a
            public final boolean apply(Object obj) {
                return OrionTipBoardItineraryCacheProviderImpl.getItineraryCache$lambda$0(this.a, (ItineraryItem) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardItineraryCacheProvider
    @Nullable
    public Object getItineraryPLanData(@NotNull Continuation<? super Result<MAPlanDataContent>> continuation) {
        return this.maPlansData.getPlanData(continuation);
    }

    @NotNull
    public final MAItinerary getMaItinerary() {
        return this.maItinerary;
    }

    @NotNull
    public final MAPlanDataRepository getMaPlansData() {
        return this.maPlansData;
    }
}
