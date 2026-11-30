package com.disney.wdpro.dine.mvvm.modify.confirm;

import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigator;", "", "toConfirmationScreen", "", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningAsset", "", "diningItemsOrder", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "dineOrderConfirmation", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "toGuestPolicies", "guestPoliciesModel", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "navigateBackToBeginning", "navigateToLogIn", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ModifyConfirmNavigator {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void toConfirmationScreen$default(ModifyConfirmNavigator modifyConfirmNavigator, DiningItem diningItem, String str, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toConfirmationScreen");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            diningItemsOrder = null;
        }
        if ((i & 8) != 0) {
            dineOrderConfirmation = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        modifyConfirmNavigator.toConfirmationScreen(diningItem, str, diningItemsOrder, dineOrderConfirmation, str2);
    }

    void navigateBackToBeginning();

    void navigateToLogIn();

    void toConfirmationScreen(@NotNull DiningItem diningItem, @Nullable String diningAsset, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink);

    void toGuestPolicies(@NotNull GuestPoliciesModel guestPoliciesModel);
}
