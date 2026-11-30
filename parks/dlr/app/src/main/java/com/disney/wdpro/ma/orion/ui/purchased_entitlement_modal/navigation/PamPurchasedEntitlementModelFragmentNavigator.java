package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation;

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
import com.disney.wdpro.ma.orion.ui.pam_party_model.PamPurchasedPartyModelActivity;
import com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyModalNavData;
import com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyType;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.support.anim.c;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012H\u0016J \u0010\u0013\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J2\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0012H\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelFragmentNavigator;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;", "context", "Landroid/content/Context;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "orionPamDeepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;)V", "navigateWithDeepLink", "", "deeplink", "", "navigateToModBundleProductFlow", OrionDeepLinkConstants.ORDER_ID_KEY, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "navigateToJamPurchase", "modifiableOrders", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "navigateToShowPartyModel", "titleText", "titleAccessibility", "startDate", "Ljava/time/LocalDate;", "showPartyGuests", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "navigateToPremierRedeemFlow", OrionDeepLinkConstants.PLAN_ID_KEY, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementModelFragmentNavigator implements PamPurchasedEntitlementModelScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper helper;

    @NotNull
    private final OrionPamDeepLinkFactory orionPamDeepLinkFactory;

    public PamPurchasedEntitlementModelFragmentNavigator(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionPamDeepLinkFactory orionPamDeepLinkFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "helper");
        Intrinsics.checkNotNullParameter(orionPamDeepLinkFactory, "orionPamDeepLinkFactory");
        this.context = context;
        this.helper = screenNavigationHelper;
        this.orionPamDeepLinkFactory = orionPamDeepLinkFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator
    public void navigateToJamPurchase(@Nullable List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionPamJamPurchaseActivity.INSTANCE.createNavigationEntry(this.context, new OrionPamJamPurchaseNavData(modifyState, modifiableOrders))).w(d.STACK).withAnimations(new c()).m();
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator
    public void navigateToModBundleProductFlow(@NotNull String orderId, @NotNull String orderItemId, @Nullable List<String> onboardedGuestIds) {
        Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
        Intrinsics.checkNotNullParameter(orderItemId, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            IntentNavigationEntry navigationEntry = this.orionPamDeepLinkFactory.getNavigationEntry(new OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct(orderId, orderItemId, onboardedGuestIds));
            Intrinsics.checkNotNull(navigationEntry, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
            navigator.o(navigationEntry);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator
    public void navigateToPremierRedeemFlow(@NotNull String planId) {
        Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            IntentNavigationEntry navigationEntry = this.orionPamDeepLinkFactory.getNavigationEntry(new OrionInternalDeepLinks.Links.Pam.PremierRedeem(planId));
            Intrinsics.checkNotNull(navigationEntry, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
            navigator.o(navigationEntry);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator
    public void navigateToShowPartyModel(@NotNull String titleText, @NotNull String titleAccessibility, @Nullable LocalDate startDate, @Nullable List<ShowPartyGuests> showPartyGuests) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(PamPurchasedPartyModelActivity.INSTANCE.createIntent(this.context, new PamPurchasedPartyModalNavData(new PamPurchasedPartyType.Bundle(titleText, titleAccessibility, startDate, showPartyGuests)))).w(d.STACK).withAnimations(new c()).m();
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator
    public void navigateWithDeepLink(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(deeplink).k();
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(deepLinkNavigationEntryK);
        }
    }
}
