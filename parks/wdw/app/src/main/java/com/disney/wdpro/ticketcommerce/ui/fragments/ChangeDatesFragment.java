package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeDatesPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView;
import com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.ChangeDatesMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.ChangeDatesCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CheckboxOptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisclaimerItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.google.common.base.y;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesFragment extends ModificationsBaseFragment implements ChangeDatesView, ChangeDatesAdapter.ChangeDatesAdapterListener {
    private static final String CALENDAR_ITEM_SELECTED = "CALENDAR_ITEM_SELECTED";
    private static final String FLEX_SELECTED = "FLEX_SELECTED";
    private static final String TAG = "ChangeDatesFragment";
    private ChangeDatesAdapter adapter;
    private boolean isFlexSelected;
    private boolean isIotaTicket;
    private NavigationListener navigationListener;

    @Inject
    protected ChangeDatesPresenter presenter;
    private RecyclerView recyclerView;
    private Calendar selectedDate;

    @Inject
    protected x time;

    public interface NavigationListener {
        void navigateBackToHubFragment();

        void navigateToAvailCalendar(String str);

        void navigateToChangePark(ModsDataContainer modsDataContainer, String str);

        void navigateToImportantDetailsFragment(String str, List<ImportantDetails> list);

        void navigateToPricingModal(KPricingModalInfo kPricingModalInfo);

        void navigateToReviewAndPurchaseFragment(Object obj);
    }

    private void initRecyclerView(View view) {
        ChangeDatesFragment changeDatesFragment;
        if (this.adapter == null) {
            String string = getString(R.string.ticket_configure_calendar_accessibility_price_per_day);
            this.isIotaTicket = ((Boolean) getArguments().get("IS_IOTA_TICKET")).booleanValue();
            changeDatesFragment = this;
            changeDatesFragment.adapter = new ChangeDatesAdapter(changeDatesFragment, this.time, this.remoteConfiguration, this.appVersionUtils, string, com.disney.wdpro.support.util.b.u(getContext()).x(), this.isIotaTicket);
        } else {
            changeDatesFragment = this;
        }
        changeDatesFragment.recyclerView = view.findViewById(R.id.change_dates_recycler_view);
        changeDatesFragment.recyclerView.setLayoutManager(new LinearLayoutManager(changeDatesFragment.getContext()));
        changeDatesFragment.recyclerView.setAdapter(changeDatesFragment.adapter);
        changeDatesFragment.recyclerView.setItemAnimator((RecyclerView.n) null);
        RecyclerView recyclerView = changeDatesFragment.recyclerView;
        Context context = changeDatesFragment.getContext();
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.margin_large;
        recyclerView.addItemDecoration(new ChangeDatesMarginDecorator(context, i, i2, i, i, R.dimen.zero_dimen, R.dimen.calendar_drawer_margin_top, i, i2, R.dimen.calendar_margin_top, R.dimen.description_margin_bottom));
    }

    public static ChangeDatesFragment newInstance(ModsDataContainer modsDataContainer, boolean z) {
        ChangeDatesFragment changeDatesFragment = new ChangeDatesFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("MODS_DATA_CONTAINER", modsDataContainer);
        bundle.putBoolean("IS_IOTA_TICKET", z);
        changeDatesFragment.setArguments(bundle);
        return changeDatesFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addCalendar(CalendarItem calendarItem) {
        this.adapter.addCalendar(calendarItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addCalendarDrawer(ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem) {
        this.adapter.addCalendarDrawer(changeDatesCalendarDrawerItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addCalendarErrorDrawer(CalendarErrorDrawerItem calendarErrorDrawerItem) {
        this.adapter.addCalendarErrorDrawer(calendarErrorDrawerItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addCheckoutButton(ButtonItem buttonItem) {
        this.adapter.addCheckoutButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addDisclaimer(DisclaimerItem disclaimerItem) {
        this.adapter.addDisclaimer(disclaimerItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addDividingLine() {
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addFlexibleDatesOption(CheckboxOptionItem checkboxOptionItem) {
        this.adapter.addFlexibleDatesOption(checkboxOptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addImportantDetailsTitle(ImportantDetailsTitleItem importantDetailsTitleItem) {
        this.adapter.addImportantDetailsTitle(importantDetailsTitleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addImportantInformation(ImportantInformationSectionItem importantInformationSectionItem) {
        this.adapter.addImportantInformation(importantInformationSectionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addMakeMoreChangesButton(ButtonItem buttonItem) {
        this.adapter.addMakeMoreChangesButton(buttonItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addNoMarginDividingLine() {
        this.adapter.addNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addPrice(TotalModuleItem totalModuleItem) {
        this.adapter.addPrice(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addSelectedTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.addSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addSelectedTicketPricePerCount(List<PricePerCountItem> list) {
        this.adapter.addSelectedTicketPricePerCount(list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void addSubtitle(TextItem textItem) {
        this.adapter.addSubtitle(textItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public String getAccessibilityAgeGroupText(String str) {
        return TicketCommerceAccessibilityUtils.getAgeGroupForAccessibility(getResources(), str);
    }

    public String getAnalyticsLinkCategory() {
        return AnalyticsContextData.DATES_CATEGORY_MOD;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public ChangeDatesCalendarDrawerItem getCalendarDrawerItem() {
        return this.adapter.getCalendarDrawerItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public CalendarErrorDrawerItem getCalendarErrorDrawerItem() {
        return this.adapter.getCalendarErrorDrawerItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public CalendarItem getCalendarItem() {
        return this.adapter.getCalendarItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public ChangeDatesCalendarDrawerItem getChangeDatesCalendarDrawerItem() {
        return this.adapter.getChangeDatesCalendarDrawerItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public Calendar getDateSelected() {
        return this.selectedDate;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.presenter.getScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDateItem() {
        return this.adapter.getSelectedTicketNameAndValidDateItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public TotalModuleItem getTotalModuleItem() {
        return this.adapter.getTotalModuleItem();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void hideErrorBanner() {
        super.hideErrorBanner();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public boolean isFlexDateSelected() {
        return this.isFlexSelected;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void navigateBackToHub() {
        this.navigationListener.navigateBackToHubFragment();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void navigateToChangeParkSpoke(ModsDataContainer modsDataContainer, String str) {
        this.navigationListener.navigateToChangePark(modsDataContainer, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void navigateToCheckout(Object obj) {
        this.navigationListener.navigateToReviewAndPurchaseFragment(obj);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void navigateToImportantDetails(String str, List<ImportantDetails> list) {
        this.navigationListener.navigateToImportantDetailsFragment(str, list);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void navigateToPricingModal(KPricingModalInfo kPricingModalInfo) {
        this.navigationListener.navigateToPricingModal(kPricingModalInfo);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        if (bundle != null) {
            this.selectedDate = (Calendar) bundle.getSerializable(CALENDAR_ITEM_SELECTED);
            this.isFlexSelected = bundle.getBoolean(FLEX_SELECTED);
        }
        ModsDataContainer modsDataContainer = (ModsDataContainer) getArguments().get("MODS_DATA_CONTAINER");
        this.presenter.attachView(this);
        this.presenter.init(modsDataContainer);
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
        if (!(context instanceof ChangeNumberOfDaysFragment.NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.navigationListener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        this.presenter.trackViewCalendarAction(str, str2);
        this.navigationListener.navigateToAvailCalendar(str);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onCalendarDateSelected(Calendar calendar) {
        this.selectedDate = calendar;
        this.presenter.onCalendarDateSelected(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onChangedMonth(Calendar calendar) {
        this.presenter.onChangedMonth(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onCheckoutButtonSelected() {
        this.presenter.onCheckoutButtonSelected();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_change_dates, viewGroup, false);
        initRecyclerView(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onFlexibleOptionSelected(boolean z) {
        this.presenter.onFlexibleOptionSelected(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onImportantDetailsSelected() {
        this.presenter.onImportantDetailsSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onMakeMoreChangesButtonSelected() {
        this.presenter.onMakeMoreChangesButtonSelected();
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

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable(CALENDAR_ITEM_SELECTED, this.selectedDate);
        bundle.putBoolean(FLEX_SELECTED, this.adapter.isFlexSelected());
        super.onSaveInstanceState(bundle);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ChangeDatesAdapter.ChangeDatesAdapterListener
    public void onTrayLinkClicked() {
        this.presenter.onTrayLinkClick();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void openLinkOnBrowser(String str) {
        if (y.b(str)) {
            return;
        }
        requireActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeCalendarDrawer() {
        this.adapter.removeCalendarDrawer();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeCalendarErrorDrawer() {
        this.adapter.removeCalendarErrorDrawer();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeLastDividingLine() {
        this.adapter.removeLastDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeNoMarginDividingLine() {
        this.adapter.removeNoMarginDividingLine();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removePrice() {
        this.adapter.removePrice();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeSelectedTicketNameAndValidDate() {
        this.adapter.removeSelectedTicketNameAndValidDate();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeSelectedTicketPricePerCount() {
        this.adapter.removeSelectedTicketPricePerCount();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void removeViewsBelowCalendar() {
        this.adapter.removeViewsBelowCalendar();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void showCalendarLoading() {
        CalendarItem calendarItem = this.adapter.getCalendarItem();
        if (calendarItem != null) {
            calendarItem.startLoading();
            this.adapter.updateCalendar();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void showErrorBanner(Throwable th) {
        if (isErrorBannerDismissed()) {
            super.showErrorBanner(TAG, th, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.1
                public void onErrorBannerDismiss(String str) {
                    ChangeDatesFragment.this.navigateBackToHub();
                }

                public void onErrorBannerRetry(String str) {
                    ChangeDatesFragment.this.presenter.retryFetchCalendarPrices();
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void showErrorBannerWithCustomMessage(String str, String str2) {
        if (isErrorBannerDismissed()) {
            showErrorBannerWithCustomMessage(TAG, str, str2, false, false, new p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.2
                public void onErrorBannerDismiss(String str3) {
                }

                public void onErrorBannerRetry(String str3) {
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updateCalendar() {
        if (this.recyclerView.isComputingLayout()) {
            return;
        }
        this.adapter.updateCalendar();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updateCalendarDrawer() {
        this.adapter.updateCalendarDrawer();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updateCalendarErrorDrawer() {
        this.adapter.updateCalendarErrorDrawer();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updateCheckoutButton(boolean z, String str) {
        this.adapter.updateCheckoutButton(z, str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updateMakeMoreChangesButton(boolean z) {
        this.adapter.updateMakeMoreChangesButton(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updatePrice(TotalModuleItem totalModuleItem) {
        this.adapter.updatePrice(totalModuleItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void updateSelectedTicketNameAndValidDate() {
        this.adapter.updateSelectedTicketNameAndValidDate();
    }
}
