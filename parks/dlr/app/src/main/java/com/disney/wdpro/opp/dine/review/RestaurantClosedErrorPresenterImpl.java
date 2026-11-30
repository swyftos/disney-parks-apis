package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.common.MvpPresenterImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorPresenterImpl;", "Lcom/disney/wdpro/opp/dine/common/MvpPresenterImpl;", "Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorView;", "Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorPresenter;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "getCopyProvider", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "displayErrorMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RestaurantClosedErrorPresenterImpl extends MvpPresenterImpl<RestaurantClosedErrorView> implements RestaurantClosedErrorPresenter {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public RestaurantClosedErrorPresenterImpl(@NotNull StickyEventBus stickyEventBus, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        super(stickyEventBus);
        Intrinsics.checkNotNullParameter(stickyEventBus, "eventBus");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.copyProvider = mobileOrderCopyProvider;
    }

    @Override // com.disney.wdpro.opp.dine.review.RestaurantClosedErrorPresenter
    public void displayErrorMessage() {
        String buildYourOrderRestaurantClosedError = this.copyProvider.getBuildYourOrderRestaurantClosedError();
        String menuCategoriesEmptySubCategoryCta = this.copyProvider.getMenuCategoriesEmptySubCategoryCta();
        RestaurantClosedErrorView restaurantClosedErrorView = (RestaurantClosedErrorView) ((MvpPresenterImpl) this).view;
        if (restaurantClosedErrorView != null) {
            restaurantClosedErrorView.displayErrorMessage(new MenuErrorRecyclerModel(3, buildYourOrderRestaurantClosedError, menuCategoriesEmptySubCategoryCta, (String) null));
        }
    }

    @NotNull
    public final MobileOrderCopyProvider getCopyProvider() {
        return this.copyProvider;
    }
}
