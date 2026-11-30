package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassCheckoutBody;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.analytics.managers.ConfirmationAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.FinishFlowExtraDataHandler;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.MaxPassConfirmationCTAModuleView;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.model.MaxPassExtraData;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\f\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030)H\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0006\u0010,\u001a\u00020+R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020(\u0018\u00010'0'X\u0082.¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/MaxPassConfirmationExitCTAPresenter;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/BaseConfirmationPresenter;", "bus", "Lcom/squareup/otto/Bus;", "navigationHandler", "Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "analyticsManager", "Lcom/disney/wdpro/commercecheckout/analytics/managers/ConfirmationAnalyticsManager;", "checkoutResourceManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "commerceCheckoutDataManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "view", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/MaxPassConfirmationCTAModuleView;", "exitCTA", "Lcom/disney/wdpro/commercecheckout/ui/config/ExitCtaAction;", "checkoutBody", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "maxPassNavigationHandler", "Lcom/disney/wdpro/commercecheckout/ui/FinishFlowExtraDataHandler;", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;Lcom/disney/wdpro/commercecheckout/analytics/managers/ConfirmationAnalyticsManager;Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/MaxPassConfirmationCTAModuleView;Lcom/disney/wdpro/commercecheckout/ui/config/ExitCtaAction;Lcom/disney/wdpro/bookingservices/model/CheckoutBody;Lcom/disney/wdpro/commercecheckout/ui/FinishFlowExtraDataHandler;)V", "getNavigationHandler", "()Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "getAnalyticsManager", "()Lcom/disney/wdpro/commercecheckout/analytics/managers/ConfirmationAnalyticsManager;", "getCheckoutResourceManager", "()Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "getCommerceCheckoutDataManager", "()Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "getView", "()Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/MaxPassConfirmationCTAModuleView;", "getExitCTA", "()Lcom/disney/wdpro/commercecheckout/ui/config/ExitCtaAction;", "getCheckoutBody", "()Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "getMaxPassNavigationHandler", "()Lcom/disney/wdpro/commercecheckout/ui/FinishFlowExtraDataHandler;", "entitlementIds", "", "", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/ConfirmationBaseView;", "onViewInflated", "", "maxPassCTAClicked", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaxPassConfirmationExitCTAPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaxPassConfirmationExitCTAPresenter.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/MaxPassConfirmationExitCTAPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1563#2:68\n1634#2,3:69\n*S KotlinDebug\n*F\n+ 1 MaxPassConfirmationExitCTAPresenter.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/MaxPassConfirmationExitCTAPresenter\n*L\n41#1:68\n41#1:69,3\n*E\n"})
public final class MaxPassConfirmationExitCTAPresenter extends BaseConfirmationPresenter {

    @NotNull
    private final ConfirmationAnalyticsManager analyticsManager;

    @NotNull
    private final CheckoutBody checkoutBody;

    @NotNull
    private final CheckoutResourceManager checkoutResourceManager;

    @NotNull
    private final CommerceCheckoutDataManager commerceCheckoutDataManager;
    private List<? extends List<String>> entitlementIds;

    @NotNull
    private final ExitCtaAction exitCTA;

    @NotNull
    private final FinishFlowExtraDataHandler maxPassNavigationHandler;

    @NotNull
    private final CheckoutNavigationHandler navigationHandler;

    @NotNull
    private final MaxPassConfirmationCTAModuleView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxPassConfirmationExitCTAPresenter(@NotNull Bus bus, @NotNull CheckoutNavigationHandler checkoutNavigationHandler, @NotNull ConfirmationAnalyticsManager confirmationAnalyticsManager, @NotNull CheckoutResourceManager checkoutResourceManager, @NotNull CommerceCheckoutDataManager commerceCheckoutDataManager, @NotNull MaxPassConfirmationCTAModuleView maxPassConfirmationCTAModuleView, @NotNull ExitCtaAction exitCtaAction, @NotNull CheckoutBody checkoutBody, @NotNull FinishFlowExtraDataHandler finishFlowExtraDataHandler) {
        super(bus);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(checkoutNavigationHandler, "navigationHandler");
        Intrinsics.checkNotNullParameter(confirmationAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(checkoutResourceManager, "checkoutResourceManager");
        Intrinsics.checkNotNullParameter(commerceCheckoutDataManager, "commerceCheckoutDataManager");
        Intrinsics.checkNotNullParameter(maxPassConfirmationCTAModuleView, "view");
        Intrinsics.checkNotNullParameter(exitCtaAction, "exitCTA");
        Intrinsics.checkNotNullParameter(checkoutBody, "checkoutBody");
        Intrinsics.checkNotNullParameter(finishFlowExtraDataHandler, "maxPassNavigationHandler");
        this.navigationHandler = checkoutNavigationHandler;
        this.analyticsManager = confirmationAnalyticsManager;
        this.checkoutResourceManager = checkoutResourceManager;
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.view = maxPassConfirmationCTAModuleView;
        this.exitCTA = exitCtaAction;
        this.checkoutBody = checkoutBody;
        this.maxPassNavigationHandler = finishFlowExtraDataHandler;
        if (!(checkoutBody instanceof MaxPassCheckoutBody)) {
            throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + MaxPassCheckoutBody.class.getSimpleName());
        }
        maxPassConfirmationCTAModuleView.init(this, checkoutResourceManager);
        ExpressCheckoutModel expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
        if (expressCheckoutModel != null) {
            List orderItems = expressCheckoutModel.getOrderItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(orderItems, 10));
            Iterator it = orderItems.iterator();
            while (it.hasNext()) {
                arrayList.add(((ExpressCheckoutModel.OrderItem) it.next()).getEntitlementIds());
            }
            this.maxPassNavigationHandler.updateFlowDataSuccess(new MaxPassExtraData(arrayList));
            this.entitlementIds = arrayList;
        }
    }

    @NotNull
    public final ConfirmationAnalyticsManager getAnalyticsManager() {
        return this.analyticsManager;
    }

    @NotNull
    public final CheckoutBody getCheckoutBody() {
        return this.checkoutBody;
    }

    @NotNull
    public final CheckoutResourceManager getCheckoutResourceManager() {
        return this.checkoutResourceManager;
    }

    @NotNull
    public final CommerceCheckoutDataManager getCommerceCheckoutDataManager() {
        return this.commerceCheckoutDataManager;
    }

    @NotNull
    public final ExitCtaAction getExitCTA() {
        return this.exitCTA;
    }

    @NotNull
    public final FinishFlowExtraDataHandler getMaxPassNavigationHandler() {
        return this.maxPassNavigationHandler;
    }

    @NotNull
    public final CheckoutNavigationHandler getNavigationHandler() {
        return this.navigationHandler;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    @NotNull
    public final MaxPassConfirmationCTAModuleView getView() {
        return this.view;
    }

    public final void maxPassCTAClicked() {
        CheckoutNavigationHandler checkoutNavigationHandler = this.navigationHandler;
        List<? extends List<String>> list = this.entitlementIds;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementIds");
            list = null;
        }
        checkoutNavigationHandler.finishCheckoutFlowSuccess(new MaxPassExtraData(list));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        this.view.setButtonText(this.exitCTA.getTextResource());
        this.view.setAccessibilityDescription(this.exitCTA.getTextResource());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    @NotNull
    public ConfirmationBaseView<?> getView() {
        return this.view;
    }
}
