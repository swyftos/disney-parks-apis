package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.analytics.managers.SelectPaymentAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectedGuestsWithPaymentOptionAdapter;
import com.disney.wdpro.apcommerce.ui.decorators.GeneralItemMarginDecorator;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.ui.model.TextItem;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SelectPaymentOptionFragment extends APCommerceBaseFragment implements BasePaymentOptionAdapter.PaymentOptionAdapterListener, View.OnClickListener {
    private static final String KEY_ANALYTICS_COMMERCE_FLOW = "analyticsCommerceFlow";
    private static final String KEY_ANALYTICS_TRACK_STATE = "trackState";
    private static final String SHOW_SAVINGS = "showSavings";
    private static final String TAG = "SelectPaymentOptionFragment";
    private SelectedGuestsWithPaymentOptionAdapter adapter;
    private SelectPaymentAnalyticsManager analyticsManager;
    private Button continueButton;
    private RecyclerView recyclerView;
    private TextItem savingDisclaimerTextItem;
    private SelectPaymentOptionDataAccessor selectPaymentOptionDataAccessor;
    private SelectPaymentOptionNavigationListener selectPaymentOptionNavigationListener;

    public interface SelectPaymentOptionNavigationListener {
        void onContinueClicked();
    }

    private void initPurchaseButton() {
        Button button = (Button) getView().findViewById(R.id.ap_select_payment_continue_btn);
        this.continueButton = button;
        button.setOnClickListener(this);
        AnalyticsCommerceFlow analyticsCommerceFlow = getArguments() != null ? (AnalyticsCommerceFlow) getArguments().get(KEY_ANALYTICS_COMMERCE_FLOW) : null;
        if (analyticsCommerceFlow == AnalyticsCommerceFlow.AP_RENEW) {
            this.continueButton.setText(this.passesResourceManager.getRenewalsPassDetails("continueButton"));
        } else if (analyticsCommerceFlow == AnalyticsCommerceFlow.AP_UPGRADE) {
            this.continueButton.setText(this.passesResourceManager.getUpgradesPassDetails("continueButton"));
        } else {
            this.continueButton.setText(this.passesResourceManager.getSalesPassDetails("continueButton"));
        }
        setPurchaseAndReviewContentDescription(false);
    }

    private void initRecyclerView() {
        RecyclerView recyclerViewFindViewById = getView().findViewById(R.id.select_payment_option_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        SelectedGuestsWithPaymentOptionAdapter selectedGuestsWithPaymentOptionAdapter = new SelectedGuestsWithPaymentOptionAdapter(this, this.passesResourceManager, getArguments() != null ? (AnalyticsCommerceFlow) getArguments().get(KEY_ANALYTICS_COMMERCE_FLOW) : null);
        this.adapter = selectedGuestsWithPaymentOptionAdapter;
        this.recyclerView.setAdapter(selectedGuestsWithPaymentOptionAdapter);
        this.recyclerView.addItemDecoration(new GeneralItemMarginDecorator(getContext(), R.dimen.zero_dimen, R.dimen.margin_normal, R.dimen.margin_large, R.dimen.margin_xxlarge));
    }

    private void loadData() {
        this.adapter.initSelectedPassItems(this.selectPaymentOptionDataAccessor.getSelectedItems());
        if (getArguments() != null ? ((Boolean) getArguments().get(SHOW_SAVINGS)).booleanValue() : false) {
            this.adapter.initSavingsDisclaimer(this.savingDisclaimerTextItem);
        }
        this.adapter.initPaymentOptions((MultiplePaymentOption) this.selectPaymentOptionDataAccessor.getPaymentOptionItem());
    }

    public static SelectPaymentOptionFragment newInstance(AnalyticsCommerceFlow analyticsCommerceFlow, String str, boolean z) {
        SelectPaymentOptionFragment selectPaymentOptionFragment = new SelectPaymentOptionFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_ANALYTICS_COMMERCE_FLOW, analyticsCommerceFlow);
        bundle.putString(KEY_ANALYTICS_TRACK_STATE, str);
        bundle.putBoolean(SHOW_SAVINGS, z);
        selectPaymentOptionFragment.setArguments(bundle);
        return selectPaymentOptionFragment;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter.PaymentOptionAdapterListener
    public void enablePurchaseAndReview(boolean z) {
        this.continueButton.setEnabled(z);
        setPurchaseAndReviewContentDescription(z);
    }

    public String getHeaderTitle() {
        AnalyticsCommerceFlow analyticsCommerceFlow = getArguments() != null ? (AnalyticsCommerceFlow) getArguments().get(KEY_ANALYTICS_COMMERCE_FLOW) : null;
        if (analyticsCommerceFlow == AnalyticsCommerceFlow.AP_RENEW) {
            return this.passesResourceManager.getRenewalsPassDetails("navigationTitle");
        }
        return analyticsCommerceFlow == AnalyticsCommerceFlow.AP_UPGRADE ? this.passesResourceManager.getUpgradesPassDetails("navigationTitle") : this.passesResourceManager.getSalesPassDetails("navigationTitle");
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
        this.savingDisclaimerTextItem = new TextItem(this.apCommerceResourceProvider.provideSavingsDisclaimer(), RecyclerViewConstants.SAVINGS_DISCLAIMER_ITEM);
        initRecyclerView();
        initPurchaseButton();
        loadData();
        AnalyticsCommerceFlow analyticsCommerceFlow = getArguments() != null ? (AnalyticsCommerceFlow) getArguments().get(KEY_ANALYTICS_COMMERCE_FLOW) : null;
        SelectPaymentAnalyticsManager selectPaymentAnalyticsManager = new SelectPaymentAnalyticsManager(this.analyticsHelper, getArguments() != null ? (String) getArguments().get(KEY_ANALYTICS_TRACK_STATE) : null, TAG, analyticsCommerceFlow != null ? analyticsCommerceFlow.getCategory() : null);
        this.analyticsManager = selectPaymentAnalyticsManager;
        selectPaymentAnalyticsManager.trackState(this.selectPaymentOptionDataAccessor, false);
        getActivity().announceScreenName(getScreenContentDescription());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.selectPaymentOptionNavigationListener = (SelectPaymentOptionNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement SelectPaymentOptionNavigationListener");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.selectPaymentOptionDataAccessor.setPayMonthly(this.adapter.isPayMonthly());
        this.selectPaymentOptionNavigationListener.onContinueClicked();
        this.analyticsManager.trackActionReviewAndPurchase(this.adapter.isPayMonthly());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_select_payment_option, viewGroup, false);
    }

    public void setPurchaseAndReviewContentDescription(boolean z) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.f(this.continueButton.getText().toString());
        if (!z) {
            dVar.k(R.string.ap_explanation_disabled_button);
        }
        this.continueButton.setContentDescription(dVar.toString());
    }

    public static SelectPaymentOptionFragment newInstance(AnalyticsCommerceFlow analyticsCommerceFlow, String str) {
        return newInstance(analyticsCommerceFlow, str, false);
    }
}
