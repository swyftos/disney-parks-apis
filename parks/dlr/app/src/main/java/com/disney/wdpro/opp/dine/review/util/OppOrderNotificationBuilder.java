package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.opp.dine.campaign.model.OppOrderCampaign;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/util/OppOrderNotificationBuilder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildImHereCampaign", "Lcom/disney/wdpro/opp/dine/campaign/model/OppOrderCampaign;", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "arrivalWindowTimeInfo", "Lcom/disney/wdpro/opp/dine/review/util/OppArrivalWindowTimeInfo;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OppOrderNotificationBuilder {
    @NotNull
    OppOrderCampaign buildImHereCampaign(@NotNull OppOrder oppOrder, @Nullable OppArrivalWindowTimeInfo arrivalWindowTimeInfo);
}
