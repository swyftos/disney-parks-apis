package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.RestaurantClosedErrorPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/di/RestaurantClosedErrorSubComponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "presenter", "Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorPresenter;", "getPresenter", "()Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorPresenter;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RestaurantClosedErrorSubComponent {
    @NotNull
    RestaurantClosedErrorPresenter getPresenter();
}
