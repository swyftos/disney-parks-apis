package com.disney.wdpro.secommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponentProvider;
import com.disney.wdpro.secommerce.mvp.presenters.SpecialEventsConfigurationPresenter;
import com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView;
import com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCellMap;
import com.disney.wdpro.secommerce.ui.delegates.EventDateDelegateAdapter;
import com.disney.wdpro.secommerce.ui.fragments.providers.ChatInformationProvider;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.CalendarItem;
import com.disney.wdpro.secommerce.ui.model.EventDateItem;
import com.disney.wdpro.secommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.secommerce.ui.model.PricePerCountListItem;
import com.disney.wdpro.secommerce.ui.model.SingleDateItem;
import com.disney.wdpro.secommerce.ui.model.SpecialEventPartyMixItem;
import com.disney.wdpro.secommerce.ui.model.SubtotalItem;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.LoaderReportModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderTextModel;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsConfigurationFragment extends SpecialEventCommerceBaseFragment implements SpecialEventsConfigurationView, ChatInformationProvider {
    private static final String BRICK_ITEM = "brick_item";
    private static final String PRODUCT_TYPE = "product_type";
    private static final String SELECTED_VIEW_Y_POSITION = "selected_view_y_position";
    private static final String TAG = "SpecialEventsConfigurationFragment";
    private SpecialEventsConfigurationAdapter adapter;

    @Inject
    protected CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private boolean clickContinue;

    @Inject
    protected SpecialEventCommerceConfiguration configuration;
    private Context context;
    private LinearLayout loader;
    private NavigationListener navigationListener;

    @Inject
    protected SpecialEventsConfigurationPresenter presenter;
    private SpecialEventCommerceResourceProvider resourceProvider;
    private Error salesChatErrorInformation;
    private BrickItem selectedBrickItem;
    private String seletedProductType;

    @Inject
    protected UniversalCheckoutDataManager universalCheckoutDataManager;
    private VistaRadialLoader vistaRadialLoader;
    private SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener configurationListener = new SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener() { // from class: com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment.2
        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener
        public void onAuthenticationCTASelected() {
            SpecialEventsConfigurationFragment.this.clickContinue = false;
            SpecialEventsConfigurationFragment.this.presenter.trackSeeAdditionalPricingAction();
            ((f) SpecialEventsConfigurationFragment.this).childNavigator.o(LightBoxNavigationEntry.getBuilderForSecondarySignIn(this).build());
        }

        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener
        public void onCalendarDateSelected(Calendar calendar) {
            SpecialEventsConfigurationFragment.this.presenter.onCalendarDateSelected(calendar);
        }

        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener
        public void onClickImportantDetails() {
            SpecialEventsConfigurationFragment.this.presenter.trackSeeImportantDetailsAction();
            SpecialEventsConfigurationFragment.this.navigationListener.navigateToImportantDetailsScreen(DateTimeUtil.getFormattedStringDate(SpecialEventsConfigurationFragment.this.presenter.getCurrentSelectedDateString(), "MMMM dd, yyyy", DateTimeUtil.MONTH_DAY_YEAR_FORMAT_2, SpecialEventsConfigurationFragment.this.configuration.getThemePark().getLocale()));
        }

        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener
        public void onClickLearnMore() {
            SpecialEventsConfigurationFragment.this.presenter.trackLearnMoreAction();
            SpecialEventsConfigurationFragment.this.navigationListener.navigateToLearnMoreScreen();
        }

        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener
        public void onContinueToReviewAndPurchase() {
            if (SpecialEventsConfigurationFragment.this.presenter.enableContinueButton()) {
                SpecialEventsConfigurationFragment.this.clickContinue = true;
                if (((f) SpecialEventsConfigurationFragment.this).authenticationManager.isUserAuthenticated()) {
                    SpecialEventsConfigurationFragment.this.presenter.onContinueToReviewAndPurchase();
                } else {
                    ((f) SpecialEventsConfigurationFragment.this).childNavigator.o(LightBoxNavigationEntry.getBuilderForSecondarySignIn(this).build());
                }
            }
        }

        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsConfigurationAdapter.SpecialEventsConfigurationListener
        public void onItemPickerValueChanged(SpecialEventPartyMixItem specialEventPartyMixItem, int i) {
            SpecialEventsConfigurationFragment.this.presenter.onItemPickerValueChanged(specialEventPartyMixItem, i);
        }
    };
    private EventDateDelegateAdapter.EventDateListener eventDateListener = new EventDateDelegateAdapter.EventDateListener() { // from class: com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment.3
        @Override // com.disney.wdpro.secommerce.ui.delegates.EventDateDelegateAdapter.EventDateListener
        public void onEventDateSelected(int i) {
            SpecialEventsConfigurationFragment.this.presenter.onSelectedEventDate(SpecialEventsConfigurationFragment.this.adapter.setSelectedEventDate(i));
        }
    };

    public interface NavigationListener {
        void navigateToConfirmAndPurchaseScreen(Object obj, String str);

        void navigateToImportantDetailsScreen(String str);

        void navigateToLearnMoreScreen();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void fetchData() throws NoWhenBranchMatchedException {
        try {
            BrickItem brickItem = this.selectedBrickItem;
            if (brickItem != null) {
                this.presenter.displayBrickItem(brickItem);
                this.presenter.fetchImportantDetails(this.seletedProductType);
            } else {
                this.presenter.updateProductTypes();
                this.presenter.updateAffiliation();
                this.presenter.fetchAllowedAffiliationsList(this.seletedProductType);
            }
        } catch (Exception e) {
            e.getMessage();
            showErrorBanner(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
        }
    }

    public static SpecialEventsConfigurationFragment newInstance(BrickItem brickItem, int i) {
        SpecialEventsConfigurationFragment specialEventsConfigurationFragment = new SpecialEventsConfigurationFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(BRICK_ITEM, brickItem);
        bundle.putInt(SELECTED_VIEW_Y_POSITION, i);
        specialEventsConfigurationFragment.setArguments(bundle);
        return specialEventsConfigurationFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void setLoaderVisibility(int i) throws NoWhenBranchMatchedException {
        this.loader.setVisibility(i);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            if (i == 0) {
                vistaRadialLoader.u();
            } else {
                vistaRadialLoader.stop();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void setupVistaRadialLoader() throws NoWhenBranchMatchedException {
        this.vistaRadialLoader.i(new VistaRadialLoaderModel(VistaRadialLoaderModel.DEFAULT_LOTTIE_PATH, new VistaRadialLoaderTextModel(this.cbCommerceSpecialEventsManager.getLoadingString(CBSpecialEventsConstants.LOADING_SPECIAL_EVENTS), "", null), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, null, null), new LoaderReportModel(LoadingView.DEFAULT_TRACKING_TAG, SpecialEventsConfigurationFragment.class.getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void addCalendar(CalendarItem calendarItem) {
        this.adapter.addCalendar(calendarItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void addEventDates(List<EventDateItem> list) {
        this.adapter.addEventDates(list);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void addEventDatesTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.addEventDatesTitle(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void addImportantDetails() {
        this.adapter.addImportantDetails();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void addSingleDate(SingleDateItem singleDateItem) {
        this.adapter.addSingleDate(singleDateItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void addSubtotal(SubtotalItem subtotalItem) {
        this.adapter.addSubtotal(subtotalItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void displayAuthenticationCTA(AuthenticationCTAItem authenticationCTAItem) {
        this.adapter.displayAuthenticationCTA(authenticationCTAItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void displayContinueButton() {
        this.adapter.displayContinueButton();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void displayErrorLoader() {
        if (this.context != null) {
            this.adapter.addErrorLoader(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.SPECIAL_EVENTS_ERROR));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void displaySelectedBrick(BrickItem brickItem) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        this.adapter.displaySelectedBrick(brickItem);
        this.selectedBrickItem = brickItem;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public CalendarItem getCalendarItem() {
        return this.adapter.getCalendarItem();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public int getCalendarItemPosition() {
        return this.adapter.getCalendarItemPosition();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public int getEventDatesItemPosition() {
        return this.adapter.getEventDatesItemPosition();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public List<SpecialEventPartyMixItem> getPartyMixItems() {
        return this.adapter.getPartyMixItems();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public PricePerCountListItem getPricePerCountItems() {
        return this.adapter.getPricePerCountItems();
    }

    @Override // com.disney.wdpro.secommerce.ui.fragments.providers.ChatInformationProvider
    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment
    public String getScreenContentDescription() {
        return this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.TITLE);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public int getSelectedTicketTitleItemPosition() {
        return this.adapter.getSelectedTicketTitleItemPosition();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public int getSingleDateItemPosition() {
        return this.adapter.getSingleDateItemPosition();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public String getSubtotalDisclaimers() {
        return this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.TOTAL_DUE_DISCLAIMER);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public SubtotalItem getSubtotalItem() {
        return this.adapter.getSubtotalItem();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public String getTicketSummaryTitle() {
        return this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.CURRENT_SELECTIONS_LABEL);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void navigateToReviewAndPurchaseScreen(Object obj) {
        this.navigationListener.navigateToConfirmAndPurchaseScreen(obj, this.presenter.getSelectedEventNameAcronym().toLowerCase());
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.presenter.attachView(this);
        this.presenter.setScreenTitle();
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.context = context;
            this.navigationListener = (NavigationListener) NavigationListener.class.cast(context);
        } catch (Exception e) {
            throw new RuntimeException(context.toString() + " must implement NavigationListener", e);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey(BRICK_ITEM)) {
                BrickItem brickItem = (BrickItem) arguments.getParcelable(BRICK_ITEM);
                this.selectedBrickItem = brickItem;
                this.seletedProductType = brickItem.getEventID();
            }
            if (arguments.containsKey("product_type")) {
                this.seletedProductType = arguments.getString("product_type");
            }
        }
        if (getActivity() != null) {
            this.context = getActivity();
            SpecialEventCommerceComponentProvider specialEventCommerceComponentProvider = (SpecialEventCommerceComponentProvider) getActivity().getApplication();
            specialEventCommerceComponentProvider.getSpecialEventCommerceComponent().inject(this);
            this.resourceProvider = specialEventCommerceComponentProvider.getSpecialEventCommerceComponent().getSpecialEventCommerceResourceProvider();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoWhenBranchMatchedException {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_special_events_configuration, viewGroup, false);
        this.adapter = new SpecialEventsConfigurationAdapter(this.configuration, this.resourceProvider, this.cbCommerceSpecialEventsManager, this.configurationListener, this.eventDateListener, this.presenter.getSelectedAffiliation());
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.special_event_configuration_recycler_view);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setItemAnimator((RecyclerView.n) null);
        recyclerViewFindViewById.setAdapter(this.adapter);
        this.loader = (LinearLayout) viewInflate.findViewById(R.id.loader);
        this.vistaRadialLoader = (VistaRadialLoader) viewInflate.findViewById(R.id.vista_radial_loader);
        setupVistaRadialLoader();
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.navigationListener = null;
        this.presenter.clearImportantDetailsMap();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Subscribe
    public void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) throws NoWhenBranchMatchedException {
        if (!loginDataEvent.isSuccess()) {
            showErrorBanner(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
            return;
        }
        this.selectedBrickItem = null;
        this.presenter.setShouldFetchAffiliationList();
        if (this.clickContinue) {
            this.presenter.onContinueToReviewAndPurchase();
        } else {
            setLoaderVisibility(0);
            this.presenter.attachView(this);
            this.presenter.clearData();
        }
        fetchData();
        this.universalCheckoutDataManager.setJwt((String) null);
        this.universalCheckoutDataManager.fetchJwtToken();
    }

    public void onPause() {
        super.onPause();
        this.presenter.detachView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onResume() throws NoWhenBranchMatchedException {
        super.onResume();
        this.presenter.attachView(this);
        fetchData();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void removeContinueButton() {
        this.adapter.removeContinueButton();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void removeErrorLoader() {
        this.adapter.removeErrorLoader();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void removeItemViewPosition(int i) {
        this.adapter.removeItemViewPosition(i);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void removeProductTypes() {
        this.adapter.removeProductTypeList();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void removeTicketSummary() {
        this.adapter.removeTicketSummary();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void removedCalendarEvents() {
        this.adapter.removedCalendarEvents();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setBufferSpacing(boolean z) {
        this.adapter.setBufferSpacing(z);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setCalendarTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem, boolean z) {
        this.adapter.setCalendarTitle(headerTitleAndDescriptionItem, z);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setCalendarViewDateRange(Calendar calendar, Calendar calendar2) {
        this.adapter.setCalendarStartEndDate(calendar, calendar2);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setPartyMix(List<SpecialEventPartyMixItem> list) {
        this.adapter.setPartyMix(list);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setSelectedTicketPricePerCount(PricePerCountListItem pricePerCountListItem) {
        this.adapter.setSelectedTicketPricePerCount(pricePerCountListItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setSelectedTicketTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.setSelectedTicketTitle(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void setSpecialEventConfigureScreenTitle(String str) {
        setScreenTitle(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void showErrorBanner(Throwable th) throws NoWhenBranchMatchedException {
        if (isErrorBannerDismissed()) {
            setLoaderVisibility(8);
            super.showErrorBanner(TAG, th, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment.1
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerDismiss(String str) {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerRetry(String str) throws NoWhenBranchMatchedException {
                    SpecialEventsConfigurationFragment.this.removeErrorLoader();
                    SpecialEventsConfigurationFragment.this.setLoaderVisibility(0);
                    if (y.b(SpecialEventsConfigurationFragment.this.seletedProductType)) {
                        SpecialEventsConfigurationFragment specialEventsConfigurationFragment = SpecialEventsConfigurationFragment.this;
                        specialEventsConfigurationFragment.presenter.fetchAllowedAffiliationsList(specialEventsConfigurationFragment.selectedBrickItem.getEventID());
                    } else {
                        SpecialEventsConfigurationFragment specialEventsConfigurationFragment2 = SpecialEventsConfigurationFragment.this;
                        specialEventsConfigurationFragment2.presenter.fetchAllowedAffiliationsList(specialEventsConfigurationFragment2.seletedProductType);
                    }
                }
            });
            this.salesChatErrorInformation = new Error(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.SPECIAL_EVENTS_ERROR));
        }
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void updateCalendarPrices(PriceCellMap priceCellMap, boolean z) {
        this.adapter.updateCalendarPrices(priceCellMap, z);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void updatePartyMix(List<SpecialEventPartyMixItem> list) {
        this.adapter.updatePartyMix(list);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void updateSelectedAffiliation(String str) {
        this.adapter.updateSelectedAffiliation(str);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void updateSelectedTicketPricePerCount(PricePerCountListItem pricePerCountListItem) {
        this.adapter.updateSelectedTicketPricePerCount(pricePerCountListItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void updateSelectedTicketTitle(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        this.adapter.updateSelectedTicketTitle(headerTitleAndDescriptionItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView
    public void updateSubtotal(SubtotalItem subtotalItem) {
        this.adapter.updateSubtotal(subtotalItem);
    }

    public static SpecialEventsConfigurationFragment newInstance(String str) {
        SpecialEventsConfigurationFragment specialEventsConfigurationFragment = new SpecialEventsConfigurationFragment();
        Bundle bundle = new Bundle();
        bundle.putString("product_type", str);
        specialEventsConfigurationFragment.setArguments(bundle);
        return specialEventsConfigurationFragment;
    }
}
