package com.disney.wdpro.ma.orion.ui.pam_party_model.navigation;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J \u0010\t\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/navigation/PamPurchasedPartyModelScreenNavigator;", "", "navigateWithDeepLink", "", "deeplink", "", "navigateToModBundleProductFlow", OrionDeepLinkConstants.ORDER_ID_KEY, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "navigateToJamPurchase", "modifiableOrders", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamPurchasedPartyModelScreenNavigator {
    void navigateToJamPurchase(@Nullable List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState);

    void navigateToModBundleProductFlow(@NotNull String orderId, @NotNull String orderItemId);

    void navigateWithDeepLink(@NotNull String deeplink);
}
