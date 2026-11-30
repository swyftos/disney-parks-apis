package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.analytics.managers.ConfirmationAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassConfirmationView;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.PhotoPassSummaryDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.google.common.base.l;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\f\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/PhotoPassConfirmationSummaryPresenter;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/BaseConfirmationPresenter;", "bus", "Lcom/squareup/otto/Bus;", "moduleView", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/photopass/PhotoPassConfirmationView;", "photoPassSummaryDelegate", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/delegate/PhotoPassSummaryDelegate;", "checkoutResourceManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "commerceCheckoutDataManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "analyticsManager", "Lcom/disney/wdpro/commercecheckout/analytics/managers/ConfirmationAnalyticsManager;", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/photopass/PhotoPassConfirmationView;Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/delegate/PhotoPassSummaryDelegate;Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;Lcom/disney/wdpro/commercecheckout/analytics/managers/ConfirmationAnalyticsManager;)V", "onViewInflated", "", "getView", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/ConfirmationBaseView;", "trackAnalyticsState", "expressCheckoutResponse", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "importantDetailsClick", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassConfirmationSummaryPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassConfirmationSummaryPresenter.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/PhotoPassConfirmationSummaryPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1#2:69\n1869#3:70\n1869#3,2:71\n1870#3:73\n*S KotlinDebug\n*F\n+ 1 PhotoPassConfirmationSummaryPresenter.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/PhotoPassConfirmationSummaryPresenter\n*L\n50#1:70\n51#1:71,2\n50#1:73\n*E\n"})
public final class PhotoPassConfirmationSummaryPresenter extends BaseConfirmationPresenter {

    @NotNull
    private final ConfirmationAnalyticsManager analyticsManager;

    @NotNull
    private final CheckoutResourceManager checkoutResourceManager;

    @NotNull
    private final CommerceCheckoutDataManager commerceCheckoutDataManager;

    @NotNull
    private final PhotoPassConfirmationView moduleView;

    @NotNull
    private final PhotoPassSummaryDelegate photoPassSummaryDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPassConfirmationSummaryPresenter(@Nullable Bus bus, @NotNull PhotoPassConfirmationView photoPassConfirmationView, @NotNull PhotoPassSummaryDelegate photoPassSummaryDelegate, @NotNull CheckoutResourceManager checkoutResourceManager, @NotNull CommerceCheckoutDataManager commerceCheckoutDataManager, @NotNull ConfirmationAnalyticsManager confirmationAnalyticsManager) {
        super(bus);
        Intrinsics.checkNotNullParameter(photoPassConfirmationView, "moduleView");
        Intrinsics.checkNotNullParameter(photoPassSummaryDelegate, "photoPassSummaryDelegate");
        Intrinsics.checkNotNullParameter(checkoutResourceManager, "checkoutResourceManager");
        Intrinsics.checkNotNullParameter(commerceCheckoutDataManager, "commerceCheckoutDataManager");
        Intrinsics.checkNotNullParameter(confirmationAnalyticsManager, "analyticsManager");
        this.moduleView = photoPassConfirmationView;
        this.photoPassSummaryDelegate = photoPassSummaryDelegate;
        this.checkoutResourceManager = checkoutResourceManager;
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.analyticsManager = confirmationAnalyticsManager;
        photoPassSummaryDelegate.init();
        photoPassConfirmationView.init(this, checkoutResourceManager);
    }

    private final void trackAnalyticsState(ExpressCheckoutModel expressCheckoutResponse) {
        String strE;
        ExpressCheckoutModel.PaymentUsed paymentUsed = expressCheckoutResponse.getPaymentUsed();
        if (paymentUsed != null) {
            strE = y.e(paymentUsed.getCardSubType());
            Intrinsics.checkNotNullExpressionValue(strE, "nullToEmpty(...)");
        } else {
            strE = "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = expressCheckoutResponse.getOrderItems().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ExpressCheckoutModel.OrderItem) it.next()).getNewEntitlementIds().iterator();
            while (it2.hasNext()) {
                arrayList.add((String) it2.next());
            }
        }
        String strS = e0.p(arrayList).k(u.j()).s(l.k(StringUtils.COMMA_SPACE_DELIMITER));
        this.analyticsManager.setPaymentMethod(strE);
        this.analyticsManager.setPurchaseId(((ExpressCheckoutModel.OrderItem) expressCheckoutResponse.getOrderItems().get(0)).getConfirmationNumber());
        this.analyticsManager.setBookingOrderId(expressCheckoutResponse.getOrderId());
        this.analyticsManager.setVisualId(strS);
        this.analyticsManager.trackStateForTimedTrackedAction(null);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    @NotNull
    public ConfirmationBaseView<?> getView() {
        return this.moduleView;
    }

    public final void importantDetailsClick() {
        this.photoPassSummaryDelegate.navigateToImportantDetails();
        this.analyticsManager.trackSeeImportantDetailsAction();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        this.photoPassSummaryDelegate.setupView(this.moduleView);
        ExpressCheckoutModel expressCheckoutModel = this.commerceCheckoutDataManager.getExpressCheckoutModel();
        if (expressCheckoutModel != null) {
            trackAnalyticsState(expressCheckoutModel);
        }
    }
}
