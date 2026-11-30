package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponent;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeParkPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView;
import com.disney.wdpro.ticketcommerce.ui.adapters.ChangeParkAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.ChangeDatesMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeParkFragment extends ModificationsBaseFragment implements ChangeParkView, ChangeParkAdapter.AddChangeParkAdapterListener {
    private static final String TAG = "ChangeParkFragment";
    private ChangeParkAdapter adapter;
    private NavigationListener navigationListener;

    @Inject
    protected ChangeParkPresenter presenter;
    private RecyclerView recyclerView;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @Inject
    protected x time;

    public interface NavigationListener {
        void navigateBack();

        void navigateBackToHubFromParkFlow();

        void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

        void navigateToReviewAndPurchaseFragment(Object obj);
    }

    private void initRecyclerView(View view) {
        if (this.adapter == null) {
            this.adapter = new ChangeParkAdapter(this, this.ticketCommerceResourceProvider, this.time, "");
        }
        this.recyclerView = view.findViewById(R.id.change_park_recycler_view);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        this.recyclerView.setItemAnimator((RecyclerView.n) null);
        RecyclerView recyclerView = this.recyclerView;
        Context context = getContext();
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.margin_large;
        recyclerView.addItemDecoration(new ChangeDatesMarginDecorator(context, i, i2, i, i, R.dimen.zero_dimen, R.dimen.calendar_drawer_margin_top, i, i2, R.dimen.calendar_margin_top, R.dimen.description_margin_bottom));
    }

    public static ChangeParkFragment newInstance(ModsDataContainer modsDataContainer, String str) {
        ChangeParkFragment changeParkFragment = new ChangeParkFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("MODS_DATA_CONTAINER", modsDataContainer);
        bundle.putString("VALIDITY_START_DATE", str);
        changeParkFragment.setArguments(bundle);
        return changeParkFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addChangeParkDescription(TextItem textItem) {
        this.adapter.addChangeParkDescription(textItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addChangeParkItem(ChangeParkItem changeParkItem) {
        this.adapter.addParkSelection(changeParkItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addCheckoutButton(ButtonItem buttonItem) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.addCheckoutButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addDividingLine() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addMakeMoreChangesButton(ButtonItem buttonItem) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.addMakeMoreChangesButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addNoMarginDividingLine() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.addNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addPrice(TotalModuleItem totalModuleItem) {
        this.adapter.addPrice(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.addSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.addSelectedTicketPricePerCount(list);
    }

    public String getAnalyticsLinkCategory() {
        return AnalyticsContextData.CHANGE_PARK_CATEGORY_MOD;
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
        return this.presenter.getScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDateItem() {
        return this.adapter.getSelectedTicketNameAndValidDateItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public TotalModuleItem getTotalModuleItem() {
        return this.adapter.getTotalModuleItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void hideLoader() {
        this.adapter.hideLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void navigateBack() {
        this.navigationListener.navigateBack();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void navigateBackToHubFromParkFlow() {
        this.navigationListener.navigateBackToHubFromParkFlow();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void navigateToCheckout(Object obj) {
        this.navigationListener.navigateToReviewAndPurchaseFragment(obj);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void navigateToPricingModal(KPricingModalInfo kPricingModalInfo) {
        this.navigationListener.navigateToPricingModal(kPricingModalInfo);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        ModsDataContainer modsDataContainer = (ModsDataContainer) getArguments().get("MODS_DATA_CONTAINER");
        this.presenter.setValidityStartDate(getArguments().getString("VALIDITY_START_DATE"));
        this.presenter.attachView(this);
        this.presenter.init(modsDataContainer);
        setScreenTitle();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        if (getActivity() != null && i == 9687 && i2 == 6) {
            getActivity().getSupportFragmentManager().K1(TicketCommerceConstants.CHANGES_REJECTED_IN_MODAL, new Bundle());
            this.navigationListener.navigateBack();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        TicketCommerceComponent ticketCommerceComponent = ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent();
        ticketCommerceComponent.inject(this);
        if (!(context instanceof NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.ticketCommerceResourceProvider = ticketCommerceComponent.getTicketCommerceResourceProvider();
        this.navigationListener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeParkAdapter.AddChangeParkAdapterListener
    public void onCheckoutButtonSelected() {
        this.presenter.onCheckoutButtonSelected();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_change_park, viewGroup, false);
        initRecyclerView(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeParkAdapter.AddChangeParkAdapterListener
    public void onMakeMoreChangesButtonSelected() {
        this.presenter.onMakeMoreChangesButtonSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeParkAdapter.AddChangeParkAdapterListener
    public void onParkSelected(ParkItem parkItem) {
        this.presenter.onParkSelected(parkItem);
    }

    public void onPause() {
        super.onPause();
        this.presenter.detachView();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        this.presenter.attachView(this);
        this.presenter.updateCheckoutButton();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void removeLastDividingLine() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.removeLastDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void removeNoMarginDividingLine() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.removeNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void removePrice() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.removePrice();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void removeSelectedTicketNameAndValidDate() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.removeSelectedTicketNameAndValidDate();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void removeSelectedTicketPricePerCount() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.removeSelectedTicketPricePerCount();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void showErrorBanner(Throwable th) {
        if (isErrorBannerDismissed()) {
            showErrorBanner(TAG, th, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment.1
                public void onErrorBannerDismiss(String str) {
                    ChangeParkFragment.this.navigateBack();
                }

                public void onErrorBannerRetry(String str) {
                    ChangeParkFragment.this.presenter.fetchData();
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void showLoader() {
        this.adapter.showLoader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void updateCheckoutButton(boolean z, String str) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.updateCheckoutButton(z, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void updateMakeMoreChangesButton(boolean z) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.updateMakeMoreChangesButton(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void updatePrice(TotalModuleItem totalModuleItem) {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.updatePrice(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView
    public void updateSelectedTicketNameAndDescription() {
        this.adapter.updateSelectedTicketTitleAndDescription();
    }
}
