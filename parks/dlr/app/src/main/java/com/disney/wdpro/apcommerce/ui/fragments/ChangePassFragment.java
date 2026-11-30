package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.SelectPassAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.ChangePassAdapter;
import com.disney.wdpro.apcommerce.ui.decorators.GeneralItemMarginDecorator;
import com.disney.wdpro.apcommerce.ui.managers.accessors.ChangePassDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.LinkWithIconAndDescriptionSectionItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ChangePassFragment extends APCommerceBaseFragment implements ChangePassAdapter.ChangePassCheckboxListener, BaseChangePassAdapter.BaseChangePassAdapterListener {
    private static String KEY_VISUAL_ID = "visualId";
    public static final String TAG = "ChangePassFragment";
    private ChangePassAdapter adapter;
    private ChangePassDataAccessor changePassDataAccessor;
    private ChangePassFragmentNavigationListener changePassFragmentNavigationListener;
    private boolean checkboxSelected;
    private RecyclerView recyclerView;
    private SelectPassAnalyticsManager selectPassAnalyticsManager;
    private String textAlert;
    private String visualId;

    public interface ChangePassFragmentNavigationListener {
        void goToBrowserAP(Uri uri);

        void onBlockoutCalendar(String str, String str2);

        void onComparePasses(String str);

        void onPassSelect(String str, AnnualPassItem annualPassItem);
    }

    private void initAdapterData() {
        String renewalsLanding;
        this.adapter.emptyScreen();
        if (this.changePassDataAccessor.getChangePassTextAlert() != null) {
            this.textAlert = this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.PASS_NO_LONGER_AVAILABLE);
            renewalsLanding = this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.PASS_NO_LONGER_AVAILABLE_ANALYTICS);
            this.adapter.initTextAlert(this.textAlert);
        } else {
            renewalsLanding = null;
        }
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAnnualPassImportantDetails", String.class), false)) {
            int i = R.string.icon_annual_passholder;
            this.adapter.addViewLinkWithIconAndDescriptionSectionItem(new LinkWithIconAndDescriptionSectionItem(this.passesResourceManager.getRenewalsLanding("viewMagicKeyDetailsTitle"), this.passesResourceManager.getRenewalsLanding("viewMagicKeyDetailsDescription"), this.passesResourceManager.getRenewalsLanding("viewMagicKeyDetailsLink"), this.commonsEnvironment.getWebBaseUrl(), i, RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM));
            int i2 = R.string.icon_calendar_month;
            this.adapter.addViewLinkWithIconAndDescriptionSectionItem(new LinkWithIconAndDescriptionSectionItem(this.passesResourceManager.getRenewalsLanding("viewBlockoutDatesTitle"), this.passesResourceManager.getRenewalsLanding("viewBlockoutDatesDescription"), APCommerceConstants.KEY_BLOCKOUT_CALENDAR_URL, this.commonsEnvironment.getWebBaseUrl(), i2, RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM));
        }
        if (this.changePassDataAccessor.isCheckboxEnabled()) {
            this.adapter.initSelectAll(this.passesResourceManager.getRenewalsLanding("changePassCheckBoxTitle"), false);
        }
        this.adapter.initAnnualPassItems(this.changePassDataAccessor.getAnnualPassItems());
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAnnualPassImportantDetails", String.class), false)) {
            this.adapter.addDisclaimer(this.passesResourceManager.getRenewalsLanding("disclaimer"), this.commonsEnvironment.getWebBaseUrl());
        }
        this.recyclerView.scrollToPosition(0);
        this.selectPassAnalyticsManager.trackState(this.changePassDataAccessor, renewalsLanding);
    }

    private void initRecyclerView(View view) {
        this.adapter = new ChangePassAdapter(this, this, this.passesResourceManager, this.remoteConfiguration, this.appVersionUtils);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.change_pass_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_large;
        recyclerView.addItemDecoration(new GeneralItemMarginDecorator(context, i, R.dimen.margin_normal, i, i));
    }

    public static ChangePassFragment newInstance(String str) {
        ChangePassFragment changePassFragment = new ChangePassFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_VISUAL_ID, str);
        changePassFragment.setArguments(bundle);
        return changePassFragment;
    }

    public String getHeaderTitle() {
        return this.passesResourceManager.getRenewalsLanding("changePassNavigationTitle");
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
        if (this.changePassDataAccessor == null) {
            try {
                this.changePassDataAccessor = (ChangePassDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e) {
                e.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e.getCause());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.changePassFragmentNavigationListener = (ChangePassFragmentNavigationListener) context;
            this.selectPassAnalyticsManager = new SelectPassAnalyticsManager(this.analyticsHelper, TrackStates.CHANGE_PASS_APRENEW_STEM, getClass().getSimpleName(), AnalyticsContextDataConstants.LINK_CATEGORY_AP_RENEWAL, this.apCommerceConfiguration);
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement APRenewalGuestSelectionNavigationListener");
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onBlockoutCalendarClicked(String str) {
        this.selectPassAnalyticsManager.trackActionBlockoutCalendar();
        this.changePassFragmentNavigationListener.onBlockoutCalendar(TAG, str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onCardFlipped(boolean z, AnnualPassItem annualPassItem) {
        annualPassItem.setFlipped(!z);
        this.selectPassAnalyticsManager.trackActionCardFlipped(!z);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.ChangePassAdapter.ChangePassCheckboxListener
    public void onCheckbox(boolean z) {
        this.selectPassAnalyticsManager.trackActionCheckboxSelect(z);
        this.checkboxSelected = z;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onComparePassesClicked() {
        Toast.makeText(getContext(), "Compare Item Clicked", 0).show();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.visualId = getArguments().getString(KEY_VISUAL_ID);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_change_pass, viewGroup, false);
        initRecyclerView(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onLinkClicked(Uri uri) {
        this.changePassFragmentNavigationListener.goToBrowserAP(uri);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onPassItemSelected(AnnualPassItem annualPassItem) {
        if (annualPassItem.isSoldOut()) {
            return;
        }
        if (this.checkboxSelected) {
            this.changePassDataAccessor.selectProductForAllSelectedPasses(annualPassItem.getProductInstanceId());
        } else {
            this.changePassDataAccessor.selectProduct(annualPassItem.getProductInstanceId());
        }
        this.selectPassAnalyticsManager.trackActionPassSelected(annualPassItem);
        this.changePassFragmentNavigationListener.onPassSelect(TAG, annualPassItem);
    }

    public void onResume() {
        super.onResume();
        initAdapterData();
    }
}
