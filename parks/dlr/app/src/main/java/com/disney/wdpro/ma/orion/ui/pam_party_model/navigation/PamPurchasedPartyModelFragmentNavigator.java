package com.disney.wdpro.ma.orion.ui.pam_party_model.navigation;

import android.content.Context;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.support.anim.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016J \u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/navigation/PamPurchasedPartyModelFragmentNavigator;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/navigation/PamPurchasedPartyModelScreenNavigator;", "context", "Landroid/content/Context;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "orionPamDeepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;)V", "navigateWithDeepLink", "", "deeplink", "", "navigateToModBundleProductFlow", OrionDeepLinkConstants.ORDER_ID_KEY, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "navigateToJamPurchase", "modifiableOrders", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyModelFragmentNavigator implements PamPurchasedPartyModelScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper helper;

    @NotNull
    private final OrionPamDeepLinkFactory orionPamDeepLinkFactory;

    public PamPurchasedPartyModelFragmentNavigator(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionPamDeepLinkFactory orionPamDeepLinkFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "helper");
        Intrinsics.checkNotNullParameter(orionPamDeepLinkFactory, "orionPamDeepLinkFactory");
        this.context = context;
        this.helper = screenNavigationHelper;
        this.orionPamDeepLinkFactory = orionPamDeepLinkFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.navigation.PamPurchasedPartyModelScreenNavigator
    public void navigateToJamPurchase(@Nullable List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionPamJamPurchaseActivity.INSTANCE.createNavigationEntry(this.context, new OrionPamJamPurchaseNavData(modifyState, modifiableOrders))).w(d.STACK).withAnimations(new c()).m();
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.navigation.PamPurchasedPartyModelScreenNavigator
    public void navigateToModBundleProductFlow(@NotNull String orderId, @NotNull String orderItemId) {
        Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
        Intrinsics.checkNotNullParameter(orderItemId, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            IntentNavigationEntry navigationEntry = this.orionPamDeepLinkFactory.getNavigationEntry(new OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct(orderId, orderItemId, null, 4, null));
            Intrinsics.checkNotNull(navigationEntry, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
            navigator.o(navigationEntry);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.navigation.PamPurchasedPartyModelScreenNavigator
    public void navigateWithDeepLink(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(deeplink).l().k();
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(deepLinkNavigationEntryK);
        }
    }
}
