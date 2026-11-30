package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponent;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.presenters.PartySelectPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView;
import com.disney.wdpro.ticketcommerce.ui.adapters.PartySelectAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.PartySelectMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.google.common.base.y;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class PartySelectFragment extends ModificationsBaseFragment implements PartySelectView, PartySelectAdapter.OnGuestSectionListener {
    private static final String TAG = "PartySelectFragment";
    private PartySelectAdapter adapter;
    private Button continueButton;

    @Inject
    protected CouchbaseResourceManager couchbaseResourceManager;
    private ModificationsResourceProvider modificationsResourceProvider;
    private NavigationListener navigationListener;
    private PackageInfo packageInfo;

    @Inject
    protected PartySelectPresenter partySelectPresenter;
    private RecyclerView recyclerView;

    @Inject
    protected TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private boolean titleLoaded;

    public interface NavigationListener {
        void finishActivity();

        void navigateToBrowser(String str, boolean z);

        void navigateToHubFromPartySelect(List<PartyMemberItem> list, ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str);

        void navigateToModsDownFragment(boolean z);

        void navigateToUpdateAppScreen(boolean z);

        void persistModsCMSContent(GroupingResponse.ModsCMSContent modsCMSContent);
    }

    private void initRecyclerView(View view) {
        this.adapter = new PartySelectAdapter(this, this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.ANYONE_ELSE_HEADER_TITLE, this.ticketModsUpgradesDataManager.isUpgradable()), this.partySelectPresenter.getMaxPartySize(), this.couchbaseResourceManager, this.ticketModsUpgradesDataManager.isUpgradable(), "");
        this.recyclerView = view.findViewById(R.id.party_select_recycler_view);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_normal;
        recyclerView.addItemDecoration(new PartySelectMarginDecorator(context, i, R.dimen.margin_large, i, i, R.dimen.zero_dimen));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.partySelectPresenter.onContinueButtonClick();
    }

    public static PartySelectFragment newInstance() {
        return new PartySelectFragment();
    }

    public void clearPersistedPartySelectGuestList() {
        this.partySelectPresenter.clearPersistedPartySelectGuestList();
    }

    public String getAnalyticsLinkCategory() {
        return this.ticketModsUpgradesDataManager.isUpgradable() ? AnalyticsContextData.PARTY_SELECT_CATEGORY_UPGRADE : AnalyticsContextData.PARTY_SELECT_CATEGORY_MOD;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected final PackageInfo getAppPackageInfo() {
        try {
            if (getActivity() != null) {
                return getActivity().getPackageManager().getPackageInfo(getActivity().getPackageName(), 0);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public PackageInfo getPackageInfo() {
        return this.packageInfo;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.partySelectPresenter.getScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void hideLoader() {
        this.adapter.hideLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void navigateToBrowser(String str, boolean z) {
        this.navigationListener.navigateToBrowser(str, z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void navigateToHub(List<PartyMemberItem> list, ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        this.ticketModsUpgradesDataManager.setAddChangeGuest(this.partySelectPresenter.isDefaultGuestsChanged());
        this.navigationListener.persistModsCMSContent(this.partySelectPresenter.getModsCMSContent());
        this.navigationListener.navigateToHubFromPartySelect(list, modsDataContainer, listOfEntitlementsResponse, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void navigateToModsDownScreen(boolean z) {
        hideErrorBanner();
        this.navigationListener.navigateToModsDownFragment(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void navigateToUpdateAppScreen(boolean z) {
        this.navigationListener.navigateToUpdateAppScreen(z);
    }

    public void onActivityCreated(Bundle bundle) {
        ListOfEntitlementsResponse listOfEntitlementsResponse;
        String stringExtra;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        hideHeaderNoAnimation();
        getActivity().removeDaysRemainingStickyBar();
        if (getActivity() == null || getActivity().getIntent() == null) {
            listOfEntitlementsResponse = null;
            stringExtra = "";
        } else {
            listOfEntitlementsResponse = (ListOfEntitlementsResponse) getActivity().getIntent().getSerializableExtra(ModificationsBaseFragment.LIST_OF_ENTITLEMENT_RESPONSE);
            stringExtra = getActivity().getIntent().getStringExtra(ModificationsBaseFragment.SELECTED_ENTITLEMENT);
        }
        this.packageInfo = getAppPackageInfo();
        this.partySelectPresenter.attachView(this);
        this.partySelectPresenter.init(listOfEntitlementsResponse, stringExtra);
        if (this.titleLoaded) {
            setScreenTitle();
        } else {
            this.titleLoaded = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        TicketCommerceComponent ticketCommerceComponent;
        super.onAttach(context);
        if (getActivity() == null || getActivity().getApplication() == null || ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent() == null) {
            ticketCommerceComponent = null;
        } else {
            ticketCommerceComponent = ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent();
            ticketCommerceComponent.inject(this);
        }
        this.modificationsResourceProvider = ticketCommerceComponent.getModificationsResourceProvider();
        if (!(context instanceof NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.navigationListener = (NavigationListener) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_party_select, viewGroup, false);
        initRecyclerView(viewInflate);
        Button button = (Button) viewInflate.findViewById(R.id.button_continue);
        this.continueButton = button;
        button.setVisibility(4);
        this.continueButton.setEnabled(false);
        this.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.recyclerView.getLayoutParams();
        layoutParams.addRule(2, R.id.button_continue);
        this.recyclerView.setLayoutParams(layoutParams);
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.PartySelectAdapter.OnGuestSectionListener
    public void onGuestSelected(boolean z) {
        this.partySelectPresenter.setContinueButtonEnable(z);
        this.partySelectPresenter.setPartySelectDisclaimer();
    }

    public void onPause() {
        super.onPause();
        this.partySelectPresenter.detachView();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        this.partySelectPresenter.attachView(this);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.PartySelectAdapter.OnGuestSectionListener
    public void persistGuestSelectionState(SelectableGuestItem selectableGuestItem) {
        this.partySelectPresenter.updatePersistedPartySelectGuestList(selectableGuestItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void setContinueButtonEnable(boolean z) {
        this.continueButton.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void setContinueButtonText(String str) {
        this.continueButton.setVisibility(y.b(str) ? 4 : 0);
        this.continueButton.setText(str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void setPartySelectTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.setPartySelectTicketNameAndDescription(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void setScreenTitleText() {
        showHeader();
        setScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void setTicketDisclaimerDescription(String str, String str2) {
        this.adapter.setHeaderTitleAndDescriptionItem(str, str2);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void showErrorBanner(Throwable th) {
        if (isErrorBannerDismissed()) {
            setScreenTitleText();
            showErrorBanner(TAG, th, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.1
                public void onErrorBannerDismiss(String str) {
                    PartySelectFragment.this.navigationListener.finishActivity();
                }

                public void onErrorBannerRetry(String str) {
                    PartySelectFragment.this.partySelectPresenter.fetchData();
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void showErrorBannerCloseActivity(Throwable th) {
        if (isErrorBannerDismissed()) {
            setScreenTitleText();
            showErrorBanner(TAG, th, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.2
                public void onErrorBannerDismiss(String str) {
                    PartySelectFragment.this.navigationListener.finishActivity();
                }

                public void onErrorBannerRetry(String str) {
                    PartySelectFragment.this.navigationListener.finishActivity();
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void showGuests(List<SelectableGuestItem> list, List<SelectableGuestItem> list2) {
        this.adapter.initSelectableGuestItemsSection(list, list2);
        this.recyclerView.scrollToPosition(0);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView
    public void showLoader() {
        this.adapter.showLoader();
    }
}
