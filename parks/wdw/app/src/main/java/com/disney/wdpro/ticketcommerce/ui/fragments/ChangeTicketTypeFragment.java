package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeTicketTypePresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView;
import com.disney.wdpro.ticketcommerce.ui.adapters.ChangeTicketTypeAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.ChangeTicketTypeMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeTicketTypeFragment extends ModificationsBaseFragment implements ChangeTicketTypeView, ChangeTicketTypeAdapter.ChangeTicketTypeAdapterListener, ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeListener {
    private static final String TAG = "ChangeTicketTypeFragment";
    private ChangeTicketTypeAdapter adapter;
    private NoAgeGroupAddonItem addonSelection;

    @Inject
    protected ChangeTicketTypePresenter changeTicketTypePresenter;
    private ModsDataContainer modsDataContainer;
    private NavigationListener navigationListener;

    @Inject
    protected TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    public interface NavigationListener {
        void navigateBackToHubFragment();

        void navigateToInformationFragment(GeneralDynamicDescription generalDynamicDescription);

        void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

        void navigateToReviewAndPurchaseFragment(Object obj);
    }

    private void initRecyclerView(View view) {
        if (this.adapter == null) {
            this.adapter = new ChangeTicketTypeAdapter(this, "");
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.edit_ticket_type_recycler_view);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        Context context = getContext();
        int i = R.dimen.margin_large;
        int i2 = R.dimen.margin_normal;
        int i3 = R.dimen.zero_dimen;
        int i4 = R.dimen.margin_xxlarge;
        int i5 = R.dimen.margin_xsmall;
        recyclerViewFindViewById.addItemDecoration(new ChangeTicketTypeMarginDecorator(context, i, i2, i, i, i3, i4, i5, i5, i2, i2));
        if (com.disney.wdpro.support.util.b.u(getContext()).x()) {
            recyclerViewFindViewById.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.3
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfo accessibilityNodeInfo) {
                    accessibilityNodeInfo.setCollectionInfo(null);
                    super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfo);
                }
            });
        }
    }

    public static ChangeTicketTypeFragment newInstance(ModsDataContainer modsDataContainer) {
        ChangeTicketTypeFragment changeTicketTypeFragment = new ChangeTicketTypeFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("MODS_DATA_CONTAINER", modsDataContainer);
        changeTicketTypeFragment.setArguments(bundle);
        return changeTicketTypeFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addAddonItems(List<NoAgeGroupAddonItem> list) {
        this.adapter.addAddonItems(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addChangeTicketTypeDescription(TextItem textItem) {
        this.adapter.addChangeTicketTypeDescription(textItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addCheckoutButton(boolean z, String str) {
        this.adapter.addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, str, z));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addDividingLine() {
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addMakeMoreChangesButton(boolean z, String str) {
        this.adapter.addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, str, z));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addNoMarginDividingLine() {
        this.adapter.addNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.addSelectedTicketTitleAndDescription(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        this.adapter.addSelectedTicketPricePerCount(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public String getAccessibilityAgeGroupText(String str) {
        return TicketCommerceAccessibilityUtils.getAgeGroupForAccessibility(getResources(), str);
    }

    public String getAnalyticsLinkCategory() {
        return this.ticketModsUpgradesDataManager.isUpgradable() ? AnalyticsContextData.TICKET_TYPE_CATEGORY_UPGRADE : AnalyticsContextData.TICKET_TYPE_CATEGORY_MOD;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.changeTicketTypePresenter.getScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public TotalModuleItem getTotalModuleItem() {
        return this.adapter.getTotalModuleItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void hideErrorBanner() {
        super.hideErrorBanner();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void hideLoader() {
        this.adapter.hideLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void navigateBackToHub() {
        this.navigationListener.navigateBackToHubFragment();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void navigateToCheckout(Object obj) {
        this.navigationListener.navigateToReviewAndPurchaseFragment(obj);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void navigateToPricingModal(KPricingModalInfo kPricingModalInfo) {
        this.navigationListener.navigateToPricingModal(kPricingModalInfo);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        if (this.modsDataContainer == null) {
            this.modsDataContainer = (ModsDataContainer) getArguments().get("MODS_DATA_CONTAINER");
        }
        this.changeTicketTypePresenter.attachView(this);
        this.changeTicketTypePresenter.init(this.modsDataContainer);
        setScreenTitle();
        selectAddonSelection();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        if (getActivity() != null && i == 9687 && i2 == 6) {
            getActivity().getSupportFragmentManager().K1(TicketCommerceConstants.CHANGES_REJECTED_IN_MODAL, new Bundle());
            this.navigationListener.navigateBackToHubFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent().inject(this);
        if (!(context instanceof ChangeNumberOfDaysFragment.NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.navigationListener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeTicketTypeAdapter.ChangeTicketTypeAdapterListener
    public void onCheckoutButtonSelected() {
        this.changeTicketTypePresenter.onCheckoutButtonSelected();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_ticket_type, viewGroup, false);
        initRecyclerView(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeTicketTypeAdapter.ChangeTicketTypeAdapterListener, com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeListener
    public void onDescriptionSelected(GeneralDynamicDescription generalDynamicDescription) {
        this.changeTicketTypePresenter.trackActionViewDetails();
        this.navigationListener.navigateToInformationFragment(generalDynamicDescription);
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.changeTicketTypePresenter.detachView();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeTicketTypeAdapter.ChangeTicketTypeAdapterListener, com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeListener
    public void onItemTicketTypeSelected(int i) {
        NoAgeGroupAddonItem currentAddonItem = this.adapter.setCurrentAddonItem(i);
        this.addonSelection = currentAddonItem;
        this.changeTicketTypePresenter.onAddonItemSelected(currentAddonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeTicketTypeAdapter.ChangeTicketTypeAdapterListener
    public void onMakeMoreChangesButtonSelected() {
        this.changeTicketTypePresenter.onMakeMoreChangesButtonSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        this.changeTicketTypePresenter.attachView(this);
        this.changeTicketTypePresenter.updateDaysRemainingStickyBar();
        this.changeTicketTypePresenter.updateCheckoutButton();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void removeDividingLine() {
        this.adapter.removeDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void removeNoMarginDividingLine() {
        this.adapter.removeNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void removePrice(boolean z, boolean z2) {
        this.adapter.removePrice(z, z2);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void removeSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        this.adapter.removeSelectedTicketPricePerCount(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void removeSelectedTicketTitleAndDescription() {
        this.adapter.removeSelectedTicketTitleAndDescription();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void selectAddonSelection() {
        NoAgeGroupAddonItem noAgeGroupAddonItem = this.addonSelection;
        if (noAgeGroupAddonItem != null) {
            this.changeTicketTypePresenter.onAddonSelectPrevious(noAgeGroupAddonItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void setPrice(TotalModuleItem totalModuleItem) {
        this.adapter.setPrice(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void showErrorBanner(Throwable th) {
        if (isErrorBannerDismissed()) {
            showErrorBanner(TAG, th, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.1
                public void onErrorBannerDismiss(String str) {
                    ChangeTicketTypeFragment.this.navigateBackToHub();
                }

                public void onErrorBannerRetry(String str) {
                    ChangeTicketTypeFragment.this.changeTicketTypePresenter.fetchData();
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void showErrorBannerWithCustomMessage(String str, String str2) {
        if (isErrorBannerDismissed()) {
            showErrorBannerWithCustomMessage(TAG, str, str2, false, false, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.2
                public void onErrorBannerDismiss(String str3) {
                }

                public void onErrorBannerRetry(String str3) {
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void showLoader() {
        this.adapter.showLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void updateCheckoutButton(boolean z, String str) {
        this.adapter.updateCheckoutButton(z, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void updateDaysRemainingStickyBar(boolean z) {
        getActivity().updateDaysRemainingStickyBar(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void updateMakeMoreChangesButton(boolean z, String str) {
        this.adapter.updateMakeMoreChangesButton(z, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void updatePrice(TotalModuleItem totalModuleItem) {
        this.adapter.updateRecyclerViewType(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView
    public void updateSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.updateSelectedTicketTitleAndDescription(headerTitleAndDescriptionItem);
    }
}
