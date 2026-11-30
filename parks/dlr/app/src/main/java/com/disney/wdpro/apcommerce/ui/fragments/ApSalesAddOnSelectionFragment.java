package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.AddOnsAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.addoptions.APSalesAddonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.addoptions.SelectableAddonDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.decorators.SelectPaymentItemDecorator;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SalesAddonAccessor;
import com.google.common.base.s;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ApSalesAddOnSelectionFragment extends ApBaseAddOnSelectionFragment {
    private static final String TAG_PAGE_NAME = "ApSalesAddOnSelectionFragment";
    private APSalesAddonAdapter adapter;
    private SalesAddonAccessor salesAddonAccessor;
    private BaseCardDelegateAdapter.AnnualPassCardListener cardListener = new BaseCardDelegateAdapter.AnnualPassCardListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.ApSalesAddOnSelectionFragment.1
        @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
        public void onBackCardFlipped(int i) {
            ApSalesAddOnSelectionFragment.this.addOnsAnalyticsManager.trackActionOpenTileInfo();
        }

        @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
        public void onCardPositionClicked(int i) {
        }

        @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
        public void onFrontCardFlipped(int i) {
        }

        @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
        public void onLinkClicked(Uri uri) {
            Object context = ApSalesAddOnSelectionFragment.this.getContext();
            if (context != null) {
                ((APSalesLandingFragment.APSalesFragmentNavigationListener) context).goToBrowserAP(uri);
            }
        }
    };
    private SelectableAddonDelegateAdapter.OnCheckSelectableAddonItemListener addonItemListener = new SelectableAddonDelegateAdapter.OnCheckSelectableAddonItemListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.ApSalesAddOnSelectionFragment.2
        @Override // com.disney.wdpro.apcommerce.ui.adapters.addoptions.SelectableAddonDelegateAdapter.OnCheckSelectableAddonItemListener
        public void onAddonUpdated(Set<String> set) {
            ApSalesAddOnSelectionFragment.this.salesAddonAccessor.updateProductInstanceIdWithAddons(null, set);
        }
    };

    private void loadData() {
        this.addOnsAnalyticsManager.trackStateLanding(getArguments().getInt("selectedPasses"), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false));
        this.adapter.clearItemsAndNotify();
        this.adapter.addAnnualPass(this.salesAddonAccessor.getBaseAnnualPass());
        this.adapter.addAddonListTitle(this.passesResourceManager.getSalesAddOptions(PassesResourceConstants.SalesAddOptions.UPGRADES_AND_OPTIONS));
        this.adapter.initAddonItems(this.salesAddonAccessor.getSelectableAddonItemList());
        this.continueButton.setText(this.passesResourceManager.getSalesAddOptions("continueButton"));
    }

    public static ApSalesAddOnSelectionFragment newInstance(String str, int i) {
        s.t(str, "trackState cannot be null.");
        ApSalesAddOnSelectionFragment apSalesAddOnSelectionFragment = new ApSalesAddOnSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("trackState", str);
        bundle.putInt("selectedPasses", i);
        apSalesAddOnSelectionFragment.setArguments(bundle);
        return apSalesAddOnSelectionFragment;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getPageStem() {
        return this.addOnsAnalyticsManager.getPageStem();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getScreenContentDescription() {
        return getHeaderTitle();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        s.z(this.apCommerceDataManagerProvider.provideAPCommerceDataManager() instanceof SalesAddonAccessor, "A Fragment tried to cast a DataManager to the wrong accessor");
        if (getActivity() != null) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getHeaderTitle());
            getActivity().getStackComponent().hideDismissNavigation();
        }
        SalesAddonAccessor salesAddonAccessor = (SalesAddonAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
        this.salesAddonAccessor = salesAddonAccessor;
        this.addOnsAnalyticsManager = new AddOnsAnalyticsManager(this.analyticsHelper, AnalyticsContextDataConstants.LINK_CATEGORY_AP_SALES_ADDON, TrackStates.SALES_ADDONS_STEM, TAG_PAGE_NAME, salesAddonAccessor);
        getActivity().announceScreenName(getScreenContentDescription());
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_sales_add_on_selection, viewGroup, false);
        this.recyclerView = viewInflate.findViewById(R.id.ap_sale_addon_section_recycler_view);
        Button button = (Button) viewInflate.findViewById(R.id.ap_sale_addon_continue_btn);
        this.continueButton = button;
        button.setOnClickListener(this.onContinueButtonClickListener);
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        loadData();
    }

    public void onViewCreated(View view, Bundle bundle) {
        this.adapter = new APSalesAddonAdapter(this.cardListener, this.apCommerceResourceProvider, this.addonItemListener, this.optionDetailsLinkClickListener, this.passesResourceManager, this.remoteConfiguration);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_normal;
        recyclerView.addItemDecoration(new SelectPaymentItemDecorator(context, i, i, R.dimen.zero_dimen, R.dimen.margin_xxlarge));
    }
}
