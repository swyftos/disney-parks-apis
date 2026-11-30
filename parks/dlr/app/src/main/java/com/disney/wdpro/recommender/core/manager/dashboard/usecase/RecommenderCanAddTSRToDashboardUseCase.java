package com.disney.wdpro.recommender.core.manager.dashboard.usecase;

import com.disney.wdpro.recommender.services.model.ItineraryItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006H¦\u0002¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;", "", "invoke", "", "itineraryItems", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itemToAdd", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderCanAddTSRToDashboardUseCase {
    boolean invoke(@NotNull List<ItineraryItem> itineraryItems, @NotNull ItineraryItem itemToAdd);
}
