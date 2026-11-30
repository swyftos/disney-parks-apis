package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeNumberOfDaysPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView;
import com.disney.wdpro.ticketcommerce.ui.adapters.ChangeNumberOfDaysAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.ChangeNumberOfDaysMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeNumberOfDaysFragment extends ModificationsBaseFragment implements ChangeNumberOfDaysView, ChangeNumberOfDaysAdapter.ChangeNumberOfDaysAdapterListener {
    private static final String NUMBER_OF_DAYS_SELECTED = "NumberOfDaysSelected";
    private static final String TAG = "ChangeNumberOfDaysFragment";
    private static final int ZERO = 0;
    private ChangeNumberOfDaysAdapter adapter;
    private LinearLayout buttonLayout;
    private TextView disabledCheckoutButton;
    private TextView disabledMakeMoreChangesButton;
    private Button makeMoreChangesButton;
    private ModsDataContainer modsDataContainer;
    private NavigationListener navigationListener;
    private int numberOfDaysSelected;

    @Inject
    protected ChangeNumberOfDaysPresenter presenter;

    @Inject
    protected TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @Inject
    protected TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    public interface NavigationListener {
        void navigateBackToHubFragment();

        void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

        void navigateToReviewAndPurchaseFragment(Object obj);
    }

    private void initButtonLayout(View view) {
        this.buttonLayout = (LinearLayout) view.findViewById(R.id.button_layout);
        this.disabledCheckoutButton = (TextView) view.findViewById(R.id.btn_checkout);
        TextView textView = (TextView) view.findViewById(R.id.btn_make_more_changes);
        this.disabledMakeMoreChangesButton = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$initButtonLayout$0(view2);
            }
        });
        this.disabledCheckoutButton.setEnabled(false);
        this.disabledMakeMoreChangesButton.setEnabled(false);
    }

    private void initRecyclerView(View view) {
        this.adapter = new ChangeNumberOfDaysAdapter(this, this.ticketCommerceResourceProvider, this.couchbaseResourceManager, "");
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.change_number_of_days_recycler_view);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        Context context = getContext();
        int i = R.dimen.margin_large;
        recyclerViewFindViewById.addItemDecoration(new ChangeNumberOfDaysMarginDecorator(context, i, R.dimen.margin_normal, i, i, R.dimen.zero_dimen));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initButtonLayout$0(View view) {
        this.presenter.onMakeMoreChangesButtonSelected();
    }

    public static ChangeNumberOfDaysFragment newInstance(ModsDataContainer modsDataContainer) {
        ChangeNumberOfDaysFragment changeNumberOfDaysFragment = new ChangeNumberOfDaysFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("MODS_DATA_CONTAINER", modsDataContainer);
        changeNumberOfDaysFragment.setArguments(bundle);
        return changeNumberOfDaysFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addCheckoutButton(ButtonItem buttonItem) {
        this.adapter.addCheckoutButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addDividingLine() {
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addMakeMoreChangesButton(ButtonItem buttonItem) {
        this.adapter.addMakeMoreChangesButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addNoMarginDividingLine() {
        this.adapter.addNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addNumberOfDays(NumberOfDaysItem numberOfDaysItem) {
        this.adapter.addNumberOfDays(numberOfDaysItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addNumberOfDaysDescription(TextItem textItem) {
        this.adapter.addNumberOfDaysDescription(textItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.addSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        this.adapter.addSelectedTicketPricePerCount(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void addTotalModule(TotalModuleItem totalModuleItem) {
        this.adapter.addTotalModule(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public String getAccessibilityAgeGroupText(String str) {
        return TicketCommerceAccessibilityUtils.getAgeGroupForAccessibility(getResources(), str);
    }

    public String getAnalyticsLinkCategory() {
        return this.ticketModsUpgradesDataManager.isUpgradable() ? AnalyticsContextData.NUM_DAYS_CATEGORY_UPGRADE : AnalyticsContextData.NUM_DAYS_CATEGORY_MOD;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public ButtonItem getCheckOutButtonItem() {
        return this.adapter.getCheckOutButtonItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public TotalModuleItem getModificationsTotalItem() {
        return this.adapter.getModificationsTotalItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.presenter.getScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public DayItem getSelectedDayItem() {
        return this.adapter.getSelectedDayItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void hideButtonLayout() {
        this.buttonLayout.setVisibility(8);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void hideErrorBanner() {
        super.hideErrorBanner();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void hideLoader() {
        this.adapter.hideLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void navigateBackToHub() {
        this.navigationListener.navigateBackToHubFragment();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void navigateToCheckout(Object obj) {
        this.navigationListener.navigateToReviewAndPurchaseFragment(obj);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void navigateToPricingModal(KPricingModalInfo kPricingModalInfo) {
        this.navigationListener.navigateToPricingModal(kPricingModalInfo);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.modsDataContainer = (ModsDataContainer) getArguments().get("MODS_DATA_CONTAINER");
        this.presenter.attachView(this);
        if (bundle != null) {
            this.numberOfDaysSelected = bundle.getInt(NUMBER_OF_DAYS_SELECTED);
        }
        int i = this.numberOfDaysSelected;
        if (i != 0) {
            this.presenter.init(this.modsDataContainer, i);
        } else {
            this.presenter.init(this.modsDataContainer);
        }
        setScreenTitle();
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
        if (!(context instanceof NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.navigationListener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeNumberOfDaysAdapter.ChangeNumberOfDaysAdapterListener
    public void onCheckoutButtonSelected() {
        this.numberOfDaysSelected = 0;
        this.presenter.onCheckoutButtonSelected();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_change_number_of_days, viewGroup, false);
        initRecyclerView(viewInflate);
        initButtonLayout(viewInflate);
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeNumberOfDaysAdapter.ChangeNumberOfDaysAdapterListener
    public void onMakeMoreChangesButtonSelected() {
        this.numberOfDaysSelected = 0;
        this.presenter.onMakeMoreChangesButtonSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeNumberOfDaysAdapter.ChangeNumberOfDaysAdapterListener
    public void onNumberOfDaysSelected(DayItem dayItem) {
        this.numberOfDaysSelected = dayItem.getNumberOfDays();
        this.presenter.onNumberOfDaysSelected(dayItem);
    }

    public void onPause() {
        super.onPause();
        this.presenter.detachView();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        this.presenter.attachView(this);
        this.presenter.updateDaysRemainingStickyBar();
        this.presenter.updateCheckoutButton();
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(NUMBER_OF_DAYS_SELECTED, this.numberOfDaysSelected);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeCheckoutButton() {
        this.adapter.removeCheckoutButton();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeDividingLine() {
        this.adapter.removeDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeMakeMoreChangesButton() {
        this.adapter.removeMakeMoreChangesButton();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeNoMarginDividingLine() {
        this.adapter.removeNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeSelectedTicketNameAndValidDate() {
        this.adapter.removeSelectedTicketValidNameAndDate();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        this.adapter.removeSelectedTicketPricePerCount(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void removeTotalModule() {
        this.adapter.removeTotalModule();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void showButtonLayout(boolean z) {
        this.disabledMakeMoreChangesButton.setEnabled(z);
        this.buttonLayout.setVisibility(0);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void showErrorBanner(Throwable th) {
        if (isErrorBannerDismissed()) {
            showErrorBanner(TAG, th, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment.1
                public void onErrorBannerDismiss(String str) {
                    ChangeNumberOfDaysFragment.this.navigateBackToHub();
                }

                public void onErrorBannerRetry(String str) {
                    ChangeNumberOfDaysFragment changeNumberOfDaysFragment = ChangeNumberOfDaysFragment.this;
                    changeNumberOfDaysFragment.presenter.fetchData(changeNumberOfDaysFragment.modsDataContainer);
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void showErrorBannerWithCustomMessage(String str, String str2) {
        if (isErrorBannerDismissed()) {
            showErrorBannerWithCustomMessage(TAG, str, str2, false, false, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment.2
                public void onErrorBannerDismiss(String str3) {
                }

                public void onErrorBannerRetry(String str3) {
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void showLoader() {
        this.adapter.showLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateCheckoutButton(boolean z, String str) {
        this.adapter.updateCheckoutButton(z, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateCheckoutButtonText(String str) {
        this.disabledCheckoutButton.setText(str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateDaysRemainingStickyBar(int i, boolean z) {
        getActivity().updateDaysRemainingStickyBar(i, z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateMakeMoreChangesButton(boolean z) {
        this.adapter.updateMakeMoreChangesButton(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.updateSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        this.adapter.updateSelectedTicketPricePerCount(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void updateTotalModule(TotalModuleItem totalModuleItem) {
        this.adapter.updateRecyclerViewType(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView
    public void initButtonLayout(String str, String str2) {
        this.disabledCheckoutButton.setText(str);
        this.disabledMakeMoreChangesButton.setText(str2);
        this.disabledCheckoutButton.setContentDescription(String.format(getString(R.string.selected_button_disabled), str));
        this.disabledMakeMoreChangesButton.setContentDescription(String.format(getString(R.string.selected_button_disabled), str2));
    }
}
