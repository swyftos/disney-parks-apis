package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.managers.AffiliationAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.adapters.affiliation.AffiliationAdapter;
import com.disney.wdpro.apcommerce.ui.decorators.GeneralItemMarginDecorator;
import com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AffiliationItem;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationFragment extends APCommerceBaseFragment implements AffiliationAdapter.AffiliationListener {
    private static final String KEY_TRACK_STATE = "trackState";
    private static final String TAG = "AffiliationFragment";
    private AffiliationAdapter adapter;
    private AffiliationsDataAccessor affiliationsDataAccessor;
    private AffiliationAnalyticsManager analyticsManager;
    private OnAffiliationSelectedListener onAffiliationSelectedListener;
    private RecyclerView recyclerView;
    private String selectedAffiliationId;
    private String trackState;
    private Button updateButton;

    public interface OnAffiliationSelectedListener {
        void onAffiliationSelected();
    }

    private String getHeaderTitle() {
        return this.passesResourceManager.getAffiliation("navigationTitle");
    }

    private void initRecyclerView(View view) {
        this.adapter = new AffiliationAdapter(this);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.affiliation_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_large;
        recyclerView.addItemDecoration(new GeneralItemMarginDecorator(context, i, R.dimen.margin_normal, i, i));
        this.recyclerView.setAdapter(this.adapter);
    }

    private void initUpdateProductsAndPricesButton(View view) {
        Button button = (Button) view.findViewById(R.id.button_update_product_and_prices);
        this.updateButton = button;
        button.setText(this.passesResourceManager.getAffiliation(PassesResourceConstants.AffiliationConstants.UPDATE_BUTTON));
        this.updateButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                AffiliationFragment.this.affiliationsDataAccessor.updateSelectedAffiliationId(AffiliationFragment.this.selectedAffiliationId);
                AffiliationFragment.this.onAffiliationSelectedListener.onAffiliationSelected();
                AffiliationFragment.this.analyticsManager.trackUpdateProductAction(AffiliationFragment.this.selectedAffiliationId);
            }
        });
    }

    public static AffiliationFragment newInstance(String str) {
        AffiliationFragment affiliationFragment = new AffiliationFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_TRACK_STATE, str);
        affiliationFragment.setArguments(bundle);
        return affiliationFragment;
    }

    private void showAffiliations() {
        this.adapter.addAffiliations(this.affiliationsDataAccessor.getAffiliations());
        this.selectedAffiliationId = this.affiliationsDataAccessor.getSelectedAffiliationId();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageDetailName() {
        return "ChangeAffiliation";
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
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
        try {
            this.onAffiliationSelectedListener = getActivity();
            try {
                this.affiliationsDataAccessor = (AffiliationsDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
                showAffiliations();
                this.analyticsManager.trackState(this.affiliationsDataAccessor.getSelectedAffiliationId(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false));
            } catch (ClassCastException e) {
                e.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e.getCause());
            }
        } catch (ClassCastException e2) {
            e2.getCause();
            throw new UnsupportedOperationException("The activity must implement " + OnAffiliationSelectedListener.class.getSimpleName(), e2.getCause());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.affiliation.AffiliationAdapter.AffiliationListener
    public void onAffiliationSelected(AffiliationItem affiliationItem) {
        this.selectedAffiliationId = affiliationItem.getId();
        getView().announceForAccessibility(new com.disney.wdpro.support.accessibility.d(getActivity()).f(affiliationItem.getTitle()).k(R.string.accessibility_selected).p());
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.trackState = getArguments().getString(KEY_TRACK_STATE);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_affiliation, viewGroup, false);
        this.analyticsManager = new AffiliationAnalyticsManager(this.analyticsHelper, this.trackState, TAG);
        initRecyclerView(viewInflate);
        initUpdateProductsAndPricesButton(viewInflate);
        return viewInflate;
    }
}
