package com.disney.wdpro.ap_commerce_checkout.fragments.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.squareup.otto.Subscribe;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public abstract class BaseResidencyValidationFragment extends APBaseOrderSummaryFragment {
    protected boolean mustCallCreateOrder;
    protected boolean mustCloseFlowFromWebView;
    protected ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;
    protected ProfileManager profileRemoteManager;
    protected ResidencyVerificationStatus residencyVerificationStatus;
    private String residentValidationEntryValue;

    /* JADX INFO: renamed from: com.disney.wdpro.ap_commerce_checkout.fragments.base.BaseResidencyValidationFragment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus;

        static {
            int[] iArr = new int[ResidencyVerificationStatus.values().length];
            $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus = iArr;
            try {
                iArr[ResidencyVerificationStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[ResidencyVerificationStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[ResidencyVerificationStatus.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void checkResidencyValidation() {
        this.residencyVerificationStatus = null;
        this.mustCloseFlowFromWebView = false;
        this.mustCallCreateOrder = false;
        this.apCommerceCheckoutManager.needsFLValidation(((f) this).authenticationManager.getUserSwid(), this.profileRemoteManager, this.ticketItems);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void createOrderOnServer() {
        if (this.mustCallCreateOrder) {
            super.createOrderOnServer();
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void moveToConfirmationScreen() {
        this.actionListener.showOrderConfirmationScreen(((BaseOrderSummaryFragment) this).selectedTicketProducts, Long.valueOf(getTicketOrderForm().getFormId()), this.passHolderDemographicDataManager.getPassholderItemList());
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onActivityResult(i, i2, intent);
        if (i == 1822) {
            if (i2 != -1 || !intent.hasExtra("ResidencyVerificationResponse")) {
                this.mustCloseFlowFromWebView = true;
                this.mustCallCreateOrder = false;
            } else {
                this.residencyVerificationStatus = intent.getSerializableExtra("ResidencyVerificationResponse").getStatus();
                this.mustCallCreateOrder = true;
                trackFinishIdMeFlow();
            }
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProfileUIComponentProvider application = getActivity().getApplication();
        this.profileRemoteManager = application.getProfileUiComponent().getProfileManager();
        this.profileNavEntriesBuilderProvider = application.getProfileUiComponent().getProfileConfiguration().getProfileNavEntriesBuilderProvider();
        checkResidencyValidation();
    }

    @Subscribe
    public void onNeedValidateResidenceResponse(APCommerceCheckoutManager.ResidencyVerificationEvent residencyVerificationEvent) {
        if (residencyVerificationEvent.isSuccess()) {
            trackStartIdMeFlow();
            navigate((String) null, this.profileNavEntriesBuilderProvider.getResidencyVerificationNavigationEntry(getContext()));
        } else {
            this.mustCallCreateOrder = true;
            createOrderOnServer();
        }
    }

    public void onResume() {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onResume();
        if (this.mustCloseFlowFromWebView) {
            this.actionListener.closeCheckoutFlow();
        }
    }

    protected void populateOrderSummaryHeader(LayoutInflater layoutInflater, View view) {
        try {
            super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.populateOrderSummaryHeader(layoutInflater, view);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    public void trackFinishIdMeFlow() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextDataConstants.LINK_CATEGORY, TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[this.residencyVerificationStatus.ordinal()];
        if (i == 1) {
            iVar.c("resident.validation", "success");
            ((f) this).analyticsHelper.b("FLResVerification_Finish", iVar.f());
        } else if (i == 2) {
            iVar.c("resident.validation", "fail");
            ((f) this).analyticsHelper.b("FLResVerification_Finish", iVar.f());
        } else {
            if (i != 3) {
                return;
            }
            iVar.c("resident.validation", CBDineDetailConstants.CANCEL);
            ((f) this).analyticsHelper.b("FLResVerification_Finish", iVar.f());
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void trackPurchase(SelectedTicketProducts selectedTicketProducts) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(AnalyticsContextDataConstants.LINK_CATEGORY, TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(selectedTicketProducts));
        defaultContext.put(AnalyticsContextDataConstants.PRODUCT_STRING_KEY, this.analyticsProductString);
        boolean zUserNeedsToValidateResidency = this.apCommerceCheckoutManager.userNeedsToValidateResidency();
        this.residentValidationEntryValue = null;
        if (zUserNeedsToValidateResidency) {
            ResidencyVerificationStatus residencyVerificationStatus = this.residencyVerificationStatus;
            if (residencyVerificationStatus != null) {
                int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[residencyVerificationStatus.ordinal()];
                if (i == 1) {
                    this.residentValidationEntryValue = "success";
                } else if (i == 2) {
                    this.residentValidationEntryValue = "fail";
                } else if (i == 3) {
                    this.residentValidationEntryValue = CBDineDetailConstants.CANCEL;
                }
            }
        } else {
            this.residentValidationEntryValue = "exists";
        }
        String str = this.residentValidationEntryValue;
        if (str != null) {
            ((SalesBaseFragment) this).profileManager.setResidentValidationEntryValue(str);
            defaultContext.put("resident.validation", this.residentValidationEntryValue);
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(((SalesBaseFragment) this).analyticsManager.getPurchaseAction(), defaultContext);
    }

    public void trackStartIdMeFlow() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(AnalyticsContextDataConstants.LINK_CATEGORY, TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        ((f) this).analyticsHelper.b("FLResVerification_Start", defaultContext);
    }
}
