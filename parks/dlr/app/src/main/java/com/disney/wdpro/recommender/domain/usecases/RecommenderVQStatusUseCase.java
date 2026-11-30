package com.disney.wdpro.recommender.domain.usecases;

import com.disney.wdpro.recommender.services.model.ItineraryItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "itineraryItem", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "invoke-IoAF18A", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderVQStatusUseCase {
    @NotNull
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    Object mo315invokeIoAF18A(@NotNull ItineraryItem itineraryItem);
}
