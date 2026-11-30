package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.SelectPaymentAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter;
import com.disney.wdpro.apcommerce.ui.decorators.SelectPaymentItemDecorator;
import com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.PartyMixDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.PaymentOptionItem;
import com.disney.wdpro.apcommerce.ui.model.QuantitySelectorItem;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesPaymentOptionFragment extends APCommerceBaseFragment implements BasePaymentOptionAdapter.PaymentOptionAdapterListener, BaseCardDelegateAdapter.AnnualPassCardListener, AnnualPassPaymentOptionAdapter.AnnualPassPaymentOptionListener, View.OnClickListener {
    private static final String TAG = "APSalesPaymentOptionFragment";
    private AnnualPassPaymentOptionAdapter adapter;
    private AffiliationsDataAccessor affiliationsDataAccessor;
    private SelectPaymentAnalyticsManager analyticsManager;
    private Button continueButton;
    private PartyMixDataAccessor partyMixDataAccessor;
    private RecyclerView recyclerView;
    private ReviewImportantDetailsDataAccessor reviewImportantDetailsDataAccessor;
    private SalesPaymentOptionNavigationListener salesPaymentOptionNavigationListener;
    private SelectPaymentOptionDataAccessor selectPaymentOptionDataAccessor;

    public interface SalesPaymentOptionNavigationListener {
        void navigateToReviewImportantDetails();

        void onContinue();
    }

    private void initReviewImportantDetailsCheckboxIfNeeded() {
        if (this.apCommerceConfiguration.getThemePark() != DisneyThemePark.DLR) {
            return;
        }
        String salesPassDetails = this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.REVIEW_IMPORTANT_DETAILS_CHECKBOX);
        String salesPassDetails2 = this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.REVIEW_IMPORTANT_DETAILS_CHECKBOX_LINK_RANGE);
        if (TextUtils.isEmpty(salesPassDetails) || TextUtils.isEmpty(salesPassDetails2)) {
            return;
        }
        this.adapter.initReviewImportantDetailsCheckbox(salesPassDetails, salesPassDetails2);
    }

    private void loadData() {
        List<QuantitySelectorItem> partyMixItems = this.partyMixDataAccessor.getPartyMixItems();
        PaymentOptionItem paymentOptionItem = this.selectPaymentOptionDataAccessor.getPaymentOptionItem();
        this.adapter.setAffiliationId(this.affiliationsDataAccessor.getSelectedAffiliationId());
        this.adapter.addAnnualPass(this.partyMixDataAccessor.getAnnualPass());
        this.adapter.initPartyMix(partyMixItems);
        this.adapter.initPaymentOptions(paymentOptionItem);
        initReviewImportantDetailsCheckboxIfNeeded();
        this.adapter.refreshContinueButtonState();
    }

    public static APSalesPaymentOptionFragment newInstance() {
        return new APSalesPaymentOptionFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter.PaymentOptionAdapterListener
    public void enablePurchaseAndReview(boolean z) {
        this.continueButton.setEnabled(z);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageDetailName() {
        return AnalyticsContextDataConstants.SALES_PAYMENT_OPTION_PAGE_DETAIL_NAME;
    }

    public String getHeaderTitle() {
        return this.passesResourceManager.getSalesPassDetails("navigationTitle");
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getPageStem() {
        return this.analyticsManager.getPageStem();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getScreenContentDescription() {
        return getHeaderTitle();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getHeaderTitle());
            getActivity().getStackComponent().hideDismissNavigation();
        }
        if (this.selectPaymentOptionDataAccessor == null) {
            try {
                this.selectPaymentOptionDataAccessor = this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e) {
                e.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e.getCause());
            }
        }
        if (this.partyMixDataAccessor == null) {
            try {
                this.partyMixDataAccessor = (PartyMixDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e2) {
                e2.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e2.getCause());
            }
        }
        if (this.affiliationsDataAccessor == null) {
            try {
                this.affiliationsDataAccessor = (AffiliationsDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e3) {
                e3.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e3.getCause());
            }
        }
        if (this.reviewImportantDetailsDataAccessor == null) {
            try {
                this.reviewImportantDetailsDataAccessor = (ReviewImportantDetailsDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e4) {
                e4.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e4.getCause());
            }
        }
        loadData();
        getActivity().announceScreenName(getScreenContentDescription());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.salesPaymentOptionNavigationListener = (SalesPaymentOptionNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement SalesPaymentOptionNavigationListener");
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onBackCardFlipped(int i) {
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onCardPositionClicked(int i) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.selectPaymentOptionDataAccessor.setPayMonthly(this.adapter.isPayMonthly());
        this.analyticsManager.trackActionReviewAndPurchase(this.adapter.isPayMonthly());
        this.salesPaymentOptionNavigationListener.onContinue();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_sales_select_payment, viewGroup, false);
        this.recyclerView = viewInflate.findViewById(R.id.select_payment_option_recycler_view);
        Button button = (Button) viewInflate.findViewById(R.id.ap_select_payment_continue_btn);
        this.continueButton = button;
        button.setOnClickListener(this);
        SelectPaymentAnalyticsManager selectPaymentAnalyticsManager = new SelectPaymentAnalyticsManager(this.analyticsHelper, TrackStates.PAYMENT_OPTION_AP_SALES_STEM, TAG, AnalyticsCommerceFlow.AP_SALES.getCategory());
        this.analyticsManager = selectPaymentAnalyticsManager;
        selectPaymentAnalyticsManager.trackState(null, this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false));
        return viewInflate;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onFrontCardFlipped(int i) {
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onLinkClicked(Uri uri) {
        Object context = getContext();
        if (context != null) {
            ((APSalesLandingFragment.APSalesFragmentNavigationListener) context).goToBrowserAP(uri);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter.AnnualPassPaymentOptionListener
    public void onPartyTicketSelectorChange(QuantitySelectorItem quantitySelectorItem) {
        this.partyMixDataAccessor.updatePartyMix(quantitySelectorItem);
        this.adapter.updatePrice(this.selectPaymentOptionDataAccessor.getPaymentOptionItem());
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter.AnnualPassPaymentOptionListener
    public void onPaymentTypeChanged(boolean z) {
        this.selectPaymentOptionDataAccessor.setPayMonthly(z);
        this.recyclerView.smoothScrollToPosition(this.adapter.getItemCount() - 1);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter.AnnualPassPaymentOptionListener
    public void onResidentCheckboxCheckedChange(boolean z) {
        this.reviewImportantDetailsDataAccessor.setResidentCheckboxAccepted(z);
        this.recyclerView.smoothScrollToPosition(this.adapter.getItemCount() - 1);
    }

    public void onResume() {
        ReviewImportantDetailsDataAccessor reviewImportantDetailsDataAccessor;
        super.onResume();
        AnnualPassPaymentOptionAdapter annualPassPaymentOptionAdapter = this.adapter;
        if (annualPassPaymentOptionAdapter == null || (reviewImportantDetailsDataAccessor = this.reviewImportantDetailsDataAccessor) == null) {
            return;
        }
        annualPassPaymentOptionAdapter.setReviewImportantDetailsAccepted(reviewImportantDetailsDataAccessor.isReviewImportantDetailsAccepted());
        this.adapter.setResidentCheckboxAccepted(this.reviewImportantDetailsDataAccessor.isResidentCheckboxAccepted());
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter.AnnualPassPaymentOptionListener
    public void onReviewImportantDetailsCheckedChange(boolean z) {
        this.reviewImportantDetailsDataAccessor.setReviewImportantDetailsAccepted(z);
        if (z) {
            this.salesPaymentOptionNavigationListener.navigateToReviewImportantDetails();
        } else {
            this.reviewImportantDetailsDataAccessor.setImportantDetailsReviewed(false);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter.AnnualPassPaymentOptionListener
    public void onReviewImportantDetailsLinkClick() {
        this.salesPaymentOptionNavigationListener.navigateToReviewImportantDetails();
    }

    public void onViewCreated(View view, Bundle bundle) {
        this.adapter = new AnnualPassPaymentOptionAdapter(this, this, this.apCommerceResourceProvider, this.passesResourceManager, this.remoteConfiguration, this.appVersionUtils, this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_normal;
        recyclerView.addItemDecoration(new SelectPaymentItemDecorator(context, i, i, R.dimen.zero_dimen, R.dimen.margin_xxlarge));
        this.continueButton.setText(this.passesResourceManager.getSalesPassDetails("continueButton"));
    }
}
