package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.j0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.presenters.HubPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.HubView;
import com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.HubModuleMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.HubModuleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItemList;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class HubFragment extends ModificationsBaseFragment implements HubView, HubAdapter.HubAdapterListener {
    private static final String PARTY_MEMBER_LIST = "PARTY_MEMBER_LIST";
    private static final String TAG = "HubFragment";
    private HubAdapter adapter;

    @Inject
    protected HubPresenter hubPresenter;
    private boolean isTicketUpgradable;
    private NavigationListener navigationListener;
    private RecyclerView recyclerView;
    private Parcelable recyclerViewLastPosition;
    private boolean shouldUndoChanges = false;

    @Inject
    protected TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    public interface NavigationListener {
        void navigateToAnnualPasses(IntentNavigationEntry intentNavigationEntry);

        void navigateToAvailCalendar(String str);

        void navigateToChangeDates(ModsDataContainer modsDataContainer, boolean z);

        void navigateToChangeNumberOfDays(ModsDataContainer modsDataContainer);

        void navigateToChangePark(ModsDataContainer modsDataContainer, String str);

        void navigateToEditTicketType(ModsDataContainer modsDataContainer);

        void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

        void navigateToReviewAndPurchaseFragment(Object obj);
    }

    private void initRecyclerView(View view) {
        HubPresenter hubPresenter = this.hubPresenter;
        if (hubPresenter != null) {
            this.adapter = new HubAdapter(hubPresenter.getTicketCommerceConfiguration(), this, getContext(), "");
        }
        this.recyclerView = view.findViewById(R.id.hub_recycler_view);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_large;
        recyclerView.addItemDecoration(new HubModuleMarginDecorator(context, i, R.dimen.margin_normal, i, i, R.dimen.zero_dimen));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(String str, Bundle bundle) {
        onUndoChangesButtonClicked(false);
    }

    public static HubFragment newInstance(List<PartyMemberItem> list, ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        HubFragment hubFragment = new HubFragment();
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayListI = q1.i();
        arrayListI.addAll(list);
        bundle.putParcelableArrayList(PARTY_MEMBER_LIST, arrayListI);
        bundle.putParcelable("MODS_DATA_CONTAINER", modsDataContainer);
        bundle.putSerializable(ModificationsBaseFragment.LIST_OF_ENTITLEMENT_RESPONSE, listOfEntitlementsResponse);
        bundle.putString(ModificationsBaseFragment.SELECTED_ENTITLEMENT, str);
        hubFragment.setArguments(bundle);
        return hubFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addAnnualPassesModule(HubModuleItem hubModuleItem) {
        this.adapter.addAnnualPassesModule(hubModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addChangeForPartyModule(PartyMemberItemList partyMemberItemList) {
        this.adapter.addChangeForPartyModule(partyMemberItemList);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addChangeParkDividingLine() {
        this.adapter.addChangeParkDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addChangeParkModule(HubModuleItem hubModuleItem) {
        this.adapter.addChangeParkModule(hubModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addCheckoutButton(ButtonItem buttonItem) {
        this.adapter.addCheckoutButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addDividingLine() {
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addDividingLineSubTotalModule() {
        this.adapter.addDividingLineSubTotalModule();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addImportantInformation(ImportantInformationSectionItem importantInformationSectionItem) {
        this.adapter.addImportantInformation(importantInformationSectionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addNoMarginDividingLine() {
        this.adapter.addNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addNumberOfDaysModule(HubModuleItem hubModuleItem) {
        this.adapter.addNumberOfDaysModule(hubModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addTicketTypeModule(HubModuleItem hubModuleItem) {
        this.adapter.addTicketTypeModule(hubModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addTotalModule(TotalModuleItem totalModuleItem) {
        this.adapter.addTotalModuleItem(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addUndoChangesButton(ButtonItem buttonItem) {
        this.adapter.addUndoChangesButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addValidTicketDatesModule(HubModuleItem hubModuleItem) {
        this.adapter.addValidTicketModule(hubModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void addWarningText(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.addWarningText(headerTitleAndDescriptionItem);
    }

    public String getAnalyticsLinkCategory() {
        return this.ticketModsUpgradesDataManager.isUpgradable() ? AnalyticsContextData.CATEGORY_TKT_UPGRADE : AnalyticsContextData.CATEGORY_TKT_MOD;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public HubModuleItem getChangeParkModule() {
        return this.adapter.getChangeParkModule();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.hubPresenter.getScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void hideLoader() {
        this.adapter.hideLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToAnnualPasses(IntentNavigationEntry intentNavigationEntry) {
        this.navigationListener.navigateToAnnualPasses(intentNavigationEntry);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToChangeDates(ModsDataContainer modsDataContainer, boolean z) {
        this.navigationListener.navigateToChangeDates(modsDataContainer, z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToChangeNumberOfDays(ModsDataContainer modsDataContainer) {
        this.navigationListener.navigateToChangeNumberOfDays(modsDataContainer);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToChangePark(ModsDataContainer modsDataContainer, String str) {
        this.navigationListener.navigateToChangePark(modsDataContainer, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToCheckout(Object obj) {
        this.navigationListener.navigateToReviewAndPurchaseFragment(obj);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToEditTicketType(ModsDataContainer modsDataContainer) {
        this.navigationListener.navigateToEditTicketType(modsDataContainer);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void navigateToPricingModal(KPricingModalInfo kPricingModalInfo) {
        this.navigationListener.navigateToPricingModal(kPricingModalInfo);
    }

    public void onActivityCreated(Bundle bundle) {
        ArrayList parcelableArrayList;
        String string;
        ModsDataContainer modsDataContainer;
        ListOfEntitlementsResponse listOfEntitlementsResponse;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        if (getArguments() != null) {
            parcelableArrayList = getArguments().getParcelableArrayList(PARTY_MEMBER_LIST);
            modsDataContainer = (ModsDataContainer) getArguments().get("MODS_DATA_CONTAINER");
            listOfEntitlementsResponse = (ListOfEntitlementsResponse) getArguments().getSerializable(ModificationsBaseFragment.LIST_OF_ENTITLEMENT_RESPONSE);
            string = getArguments().getString(ModificationsBaseFragment.SELECTED_ENTITLEMENT);
        } else {
            parcelableArrayList = null;
            string = "";
            modsDataContainer = null;
            listOfEntitlementsResponse = null;
        }
        this.hubPresenter.attachView(this);
        if (parcelableArrayList != null) {
            this.hubPresenter.setPartyMembers(parcelableArrayList);
        }
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.hubPresenter.init(modsDataContainer, listOfEntitlementsResponse, string);
        setScreenTitle();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        if (getActivity() != null) {
            if (i == 2 && i2 == -1) {
                getActivity().setResult(-1);
                getActivity().finish();
            } else if (i == 9687 && i2 == 6) {
                this.shouldUndoChanges = true;
            }
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onAnnualPassesClicked() {
        this.hubPresenter.onAnnualPassesClicked(this.ticketModsUpgradesDataManager.getListOfEntitlementsResponse(), this.ticketModsUpgradesDataManager.getSelectedEntitlement(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent().inject(this);
        if (!(context instanceof NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.navigationListener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        this.hubPresenter.trackViewCalendarAction(str, str2);
        this.navigationListener.navigateToAvailCalendar(str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onChangeDatesClicked() {
        this.hubPresenter.onChangeDatesClicked();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onChangeParkClicked() {
        this.hubPresenter.onChangeParkClicked();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onCheckoutButtonClicked() {
        this.hubPresenter.onCheckoutButtonClicked();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requireActivity().getSupportFragmentManager().L1(TicketCommerceConstants.CHANGES_REJECTED_IN_MODAL, this, new j0() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.b
            public final void a(String str, Bundle bundle2) {
                this.a.lambda$onCreate$0(str, bundle2);
            }
        });
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_hub, viewGroup, false);
        initRecyclerView(viewInflate);
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        this.ticketModsUpgradesDataManager.setUnavailableDates(null);
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onNumberOfDaysClicked() {
        this.hubPresenter.onNumberOfDaysClicked();
    }

    public void onPause() {
        RecyclerView.q layoutManager = this.recyclerView.getLayoutManager();
        if (layoutManager != null) {
            this.recyclerViewLastPosition = layoutManager.onSaveInstanceState();
        }
        this.hubPresenter.detachView();
        super.onPause();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        this.hubPresenter.attachView(this);
        super.onResume();
        if (this.shouldUndoChanges) {
            onUndoChangesButtonClicked(false);
            this.shouldUndoChanges = false;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onTicketTypeModuleClicked() {
        this.hubPresenter.onChangeTicketTypeClicked();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.HubAdapter.HubAdapterListener
    public void onUndoChangesButtonClicked(boolean z) {
        this.hubPresenter.onUndoChangesButtonClicked(z);
        this.adapter.undoChangesButtonClicked(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.ORIGINAL_TICKET, this.isTicketUpgradable), this.hubPresenter.isNumDaysEnabled(), this.hubPresenter.isTicketTypeEnabled(), this.hubPresenter.getPencilEnabledIcon(), this.hubPresenter.getPencilDisabledIcon());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void removeChangeParkDividingLine() {
        this.adapter.removeChangeParkDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void removeChangeParkModule() {
        this.adapter.removeChangeParkModule();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void scrollToLastPosition() {
        RecyclerView.q layoutManager = this.recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.onRestoreInstanceState(this.recyclerViewLastPosition);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void showErrorBanner(Throwable th) {
        String string = getString(R.string.ticket_sales_server_error, new Object[]{this.ticketCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber()});
        if (isErrorBannerDismissed()) {
            showErrorBannerWithCustomMessage(TAG, null, string, false, false, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.2
                public void onErrorBannerDismiss(String str) {
                }

                public void onErrorBannerRetry(String str) {
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void showErrorBannerWithCustomMessage(String str, String str2) {
        if (isErrorBannerDismissed()) {
            showErrorBannerWithCustomMessage(TAG, str, str2, false, false, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.1
                public void onErrorBannerDismiss(String str3) {
                }

                public void onErrorBannerRetry(String str3) {
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void showLoader() {
        this.adapter.showLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void updateCheckoutButton(boolean z) {
        this.adapter.updateCheckoutButton(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void updateDaysRemainingStickyBar(boolean z) {
        getActivity().updateDaysRemainingStickyBar(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.HubView
    public void updateUndoChangesButton(boolean z) {
        this.adapter.updateUndoChangesButton(z);
    }
}
