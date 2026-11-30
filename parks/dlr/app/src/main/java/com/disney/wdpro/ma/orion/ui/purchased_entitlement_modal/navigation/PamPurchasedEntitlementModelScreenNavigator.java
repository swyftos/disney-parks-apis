package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nH&J \u0010\u000b\u001a\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH&J2\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\nH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0005H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;", "", "navigateWithDeepLink", "", "deeplink", "", "navigateToModBundleProductFlow", OrionDeepLinkConstants.ORDER_ID_KEY, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "navigateToJamPurchase", "modifiableOrders", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "navigateToShowPartyModel", "titleText", "titleAccessibility", "startDate", "Ljava/time/LocalDate;", "showPartyGuests", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "navigateToPremierRedeemFlow", OrionDeepLinkConstants.PLAN_ID_KEY, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamPurchasedEntitlementModelScreenNavigator {
    void navigateToJamPurchase(@Nullable List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState);

    void navigateToModBundleProductFlow(@NotNull String orderId, @NotNull String orderItemId, @Nullable List<String> onboardedGuestIds);

    void navigateToPremierRedeemFlow(@NotNull String planId);

    void navigateToShowPartyModel(@NotNull String titleText, @NotNull String titleAccessibility, @Nullable LocalDate startDate, @Nullable List<ShowPartyGuests> showPartyGuests);

    void navigateWithDeepLink(@NotNull String deeplink);
}
