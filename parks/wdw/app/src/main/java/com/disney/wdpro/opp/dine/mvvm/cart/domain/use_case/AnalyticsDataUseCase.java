package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityName", "getAppSessionId", "isDinePlanOnly", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AnalyticsDataUseCase {
    @NotNull
    String getAppSessionId();

    @NotNull
    Cart getCart();

    @NotNull
    String getFacilityId();

    @NotNull
    String getFacilityName();

    boolean isDinePlanOnly();
}
