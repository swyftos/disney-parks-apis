package com.disney.wdpro.apcommerce.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.AddOnsAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.adapters.addoptions.APRenewalsAndUpgradesAddonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.addoptions.AddOnsGuestSelectionAdapter;
import com.disney.wdpro.apcommerce.ui.decorators.GeneralItemMarginDecorator;
import com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor;
import com.google.common.base.s;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ApRenewalAddOnSelectionFragment extends ApBaseAddOnSelectionFragment {
    private static final String TAG_PAGE_NAME = "ApRenewalAddOnSelectionFragment";
    private AddOnsGuestSelectionAdapter.OnCheckSelectableGuestAddonItemListener guestAddonItemListener = new AddOnsGuestSelectionAdapter.OnCheckSelectableGuestAddonItemListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.ApRenewalAddOnSelectionFragment.1
        @Override // com.disney.wdpro.apcommerce.ui.adapters.addoptions.AddOnsGuestSelectionAdapter.OnCheckSelectableGuestAddonItemListener
        public void onAddonUpdated(String str, Set<String> set) {
            ApRenewalAddOnSelectionFragment.this.renewalAddonAccessor.updateProductInstanceIdWithAddons(str, set);
        }
    };
    private RenewalsAndUpgradesAddonAccessor renewalAddonAccessor;

    private void loadData() {
        this.addOnsAnalyticsManager.trackStateLanding(this.selectedPasses, false);
        this.recyclerView.setAdapter(new APRenewalsAndUpgradesAddonAdapter(this.renewalAddonAccessor.getAddonDataToGuestItemListMap(), this.optionDetailsLinkClickListener, this.guestAddonItemListener, this.apCommerceResourceProvider, this.passesResourceManager, this.commonsEnvironment.getWebBaseUrl(), false));
        this.continueButton.setText(this.passesResourceManager.getRenewalsAddOptions("continueButton"));
    }

    public static ApRenewalAddOnSelectionFragment newInstance(String str, int i) {
        s.t(str, "trackState cannot be null.");
        ApRenewalAddOnSelectionFragment apRenewalAddOnSelectionFragment = new ApRenewalAddOnSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("trackState", str);
        bundle.putInt("selectedPasses", i);
        apRenewalAddOnSelectionFragment.setArguments(bundle);
        return apRenewalAddOnSelectionFragment;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment
    protected String getHeaderTitle() {
        return this.passesResourceManager.getRenewalsAddOptions("navigationTitle");
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getScreenContentDescription() {
        return getHeaderTitle();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        s.z(this.apCommerceDataManagerProvider.provideAPCommerceDataManager() instanceof RenewalsAndUpgradesAddonAccessor, "A Fragment tried to cast a DataManager to the wrong accessor");
        if (getActivity() != null) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getHeaderTitle());
            getActivity().getStackComponent().hideDismissNavigation();
        }
        RenewalsAndUpgradesAddonAccessor renewalsAndUpgradesAddonAccessor = (RenewalsAndUpgradesAddonAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
        this.renewalAddonAccessor = renewalsAndUpgradesAddonAccessor;
        this.addOnsAnalyticsManager = new AddOnsAnalyticsManager(this.analyticsHelper, AnalyticsContextDataConstants.LINK_CATEGORY_AP_RENEWAL_ADDON, TrackStates.RENEWALS_ADDONS_STEM, TAG_PAGE_NAME, renewalsAndUpgradesAddonAccessor);
        getActivity().announceScreenName(getScreenContentDescription());
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_add_on_selection, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.ap_commerce_addon_section_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.addItemDecoration(new GeneralItemMarginDecorator(getContext(), R.dimen.zero_dimen, R.dimen.margin_normal, R.dimen.margin_large, R.dimen.margin_xxlarge));
        Button button = (Button) viewInflate.findViewById(R.id.button_continue);
        this.continueButton = button;
        button.setOnClickListener(this.onContinueButtonClickListener);
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        loadData();
    }
}
