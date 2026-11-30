package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.AnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesFragmentDataEvent;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoader;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderBlocking;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderNonBlocking;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesFragmentDataRequestParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketProductServiceResponse;
import com.google.common.base.y;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes34.dex */
public abstract class BaseSelectionFragment extends SalesBaseFragment {
    private static final boolean IS_TRANSACTIONAL = true;
    private static final String KEY_SELECTED_TICKET = "key_selected_ticket";
    private static final String KEY_SELECTED_TICKET_VIEW_LOCATION = "key_selected_ticket_view_location";
    private static final long PROGRESS_DELAY_MS = 800;
    private static final boolean RETRY_ALLOWED = true;
    private static final String TASK_LOAD_AFFILIATION_DATA = "TASK_LOAD_AFFILIATION_DATA";
    private static final String TASK_LOAD_FRAGMENT_DATA = "TASK_LOAD_FRAGMENT_DATA";
    private SalesActions actionListener;
    private TicketOptionListAdapter adapter;
    private ArrayList<String> affiliationType;
    private TicketOptionListAdapter.CheckoutButtonListener checkoutButtonListener;
    private DestinationId destinationId;
    private FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;
    private boolean productSelectionActionPending;
    private ProgressHelper progressHelper;
    private ProgressLoaderBlocking progressLoaderBlocking;
    private ProgressLoaderNonBlocking progressLoaderNonBlocking;
    private long requestId;

    @Inject
    protected ResidentOfferManager residentOfferManager;
    private Error salesChatErrorInformation;
    private SelectedTicketProducts selectedTicket;
    private int selectedTicketViewLocation;
    private Calendar sellableOnDate;
    private TicketProductServiceResponse serviceResponse;
    private String sessionId;
    private ListView ticketOptionListView;
    private TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent;
    protected TicketSalesLayoutProvider ticketSalesLayoutProvider;

    @Inject
    protected x time;
    private TextView troubleLoadingDataMessage;
    private View troubleLoadingTicketsView;
    private WebStoreId webStoreId;

    public interface SalesActions {
        void goToHome();

        void showOrderSummaryScreen(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str);

        void showSignInActivity();
    }

    private void displayErrorAndCloseFragment(String str, String str2, boolean z) {
        showAlert(str, str2, false, z, getString(R.string.common_ok), null, new MessageController.MessageListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.4
            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController.MessageListener
            public void onNegativeButtonClick() {
                BaseSelectionFragment.this.actionListener.goToHome();
            }

            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController.MessageListener
            public void onPositiveButtonClick() {
                BaseSelectionFragment.this.actionListener.goToHome();
            }
        });
    }

    private void hideContentAndShowAffiliationLoadingView() {
        this.ticketOptionListView.setVisibility(8);
        taskStarted(TASK_LOAD_AFFILIATION_DATA);
    }

    private void launchOrderSummary() {
        if (this.selectedTicket == null) {
            return;
        }
        if (!this.networkUtils.isAnyNetworkAvailable()) {
            sendConnectionAnalyticsAndDisplayError();
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(PolicyGroup.GUEST_POLICY);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(PolicyGroup.PolicySubGroup.MOBILE_RESTRICTION);
        y0 matchingPolicies = this.selectedTicket.getMatchingPolicies(hashSet, hashSet2);
        StringBuilder sb = new StringBuilder();
        if (matchingPolicies != null && !matchingPolicies.isEmpty()) {
            i3 it = matchingPolicies.iterator();
            while (it.hasNext()) {
                String str = (String) ((Policy) it.next()).getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.GUEST_POLICY_DESCRIPTION);
                if (!y.b(str)) {
                    sb.append(str);
                }
            }
        }
        this.actionListener.showOrderSummaryScreen(this.selectedTicket, this.selectedTicketViewLocation, this.sellableOnDate, this.time, sb.toString());
    }

    private void makeInjection(Context context) {
        ((TicketSalesUIComponentProvider) context.getApplicationContext()).getTicketSalesUIComponent().inject(this);
    }

    private void sendConnectionAnalyticsAndDisplayError() {
        this.troubleLoadingTicketsView.setVisibility(8);
        String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_check_connection);
        String stringResolvingGlueText2 = getStringResolvingGlueText(R.string.ticket_sales_no_internet_connection);
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(AnalyticsConstants.ERROR_DIALOG_ALERT_TITLE, stringResolvingGlueText);
        defaultContext.put(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, stringResolvingGlueText2);
        this.ticketSalesAnalyticsHelper.trackAction(AnalyticsConstants.ACTION_CONNECTION_ERROR, defaultContext);
        displayErrorAndCloseFragment(stringResolvingGlueText, stringResolvingGlueText2, false);
    }

    private void taskStarted(String str) {
        this.progressHelper.taskStarted(str, ProgressHelper.newProgressSpinnerBuilder(str).withInitialDelayMillis(Long.valueOf(PROGRESS_DELAY_MS)).build());
    }

    protected abstract void cleanDateSelection();

    protected abstract void cleanGuestSelection();

    public void clearProductSelectionActionPending() {
        this.productSelectionActionPending = false;
    }

    protected final void displayCancelRetryDialog(String str, String str2) {
        showAlert(str, str2, true, false, getString(R.string.retry_button), getString(android.R.string.cancel), new MessageController.MessageListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.5
            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController.MessageListener
            public void onNegativeButtonClick() {
                BaseSelectionFragment.this.actionListener.goToHome();
            }

            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController.MessageListener
            public void onPositiveButtonClick() {
                BaseSelectionFragment.this.processNextLoadingStep();
            }
        });
    }

    protected void displayErrorLoadingMessage(String str) {
        this.troubleLoadingTicketsView.setVisibility(0);
        this.troubleLoadingDataMessage.setText(str);
    }

    protected TicketOptionListAdapter getAdapter() {
        BaseSelectionFragment baseSelectionFragment;
        if (this.adapter == null) {
            baseSelectionFragment = this;
            baseSelectionFragment.adapter = baseSelectionFragment.getNewAdapter(getActivity(), this.ticketSalesLayoutProvider.getBrickListItemLayoutID().intValue(), this.ticketSalesConfigManager, this.ticketSalesAnalyticsHelper, this.flippedViewVisibilityNotifier, this.checkoutButtonListener);
        } else {
            baseSelectionFragment = this;
        }
        return baseSelectionFragment.adapter;
    }

    protected ArrayList<String> getAffiliationType() {
        return this.affiliationType;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected int getDataNotLoadedMessageResource() {
        return R.string.ticket_sales_data_not_loaded_message;
    }

    protected final DestinationId getDestinationId() {
        return this.destinationId;
    }

    protected abstract TicketSalesLayoutProvider getLayoutProvider(WebStoreId webStoreId);

    protected final ListView getListView() {
        return this.ticketOptionListView;
    }

    protected abstract TicketOptionListAdapter getNewAdapter(Context context, int i, TicketSalesConfigManager ticketSalesConfigManager, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketOptionListAdapter.CheckoutButtonListener checkoutButtonListener);

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected ProgressLoader getProgressLoaderBlocking() {
        return this.progressLoaderBlocking;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected ProgressLoader getProgressLoaderNonBlocking() {
        return this.progressLoaderNonBlocking;
    }

    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    protected final Calendar getSellableOnDate() {
        return this.sellableOnDate;
    }

    protected final TicketProductServiceResponse getServiceResponse() {
        return this.serviceResponse;
    }

    protected final String getSessionId() {
        return this.sessionId;
    }

    protected abstract View getTicketOptionListFooterView(LayoutInflater layoutInflater);

    protected abstract View getTicketOptionListHeaderView(LayoutInflater layoutInflater, ListView listView);

    protected final WebStoreId getWebStoreId() {
        return this.webStoreId;
    }

    public boolean isProductSelectionActionPending() {
        return this.productSelectionActionPending;
    }

    protected void launchCheckoutFlow() {
        this.productSelectionActionPending = false;
        if (((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            launchOrderSummary();
        } else {
            showSignInActivity();
            this.productSelectionActionPending = true;
        }
    }

    protected final void loadFragmentData() {
        if (this.progressHelper.isTaskRunning(TASK_LOAD_FRAGMENT_DATA)) {
            return;
        }
        requestAndLoadData();
        taskStarted(TASK_LOAD_FRAGMENT_DATA);
        this.troubleLoadingTicketsView.setVisibility(8);
    }

    protected abstract void loadTicketSalesFragmentData(TicketSalesFragmentDataRequestParameters ticketSalesFragmentDataRequestParameters);

    protected final void loadTicketsProducts() {
        TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent = this.ticketSalesFragmentDataEvent;
        if (ticketSalesFragmentDataEvent == null) {
            loadFragmentData();
            return;
        }
        if (ticketSalesFragmentDataEvent.isSuccess()) {
            this.serviceResponse = (TicketProductServiceResponse) this.ticketSalesFragmentDataEvent.getPayload();
            processNextLoadingStep();
            return;
        }
        stopProgressLoadFragmentData();
        displayErrorLoadingMessage(getStringResolvingGlueText(getDataNotLoadedMessageResource()));
        String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
        String str = this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource()));
        trackReportServiceError(stringResolvingGlueText, str, this.ticketSalesFragmentDataEvent);
        displayCancelRetryDialog(stringResolvingGlueText, str);
        this.salesChatErrorInformation = new Error(str);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        restoreGuestSelection();
        this.flippedViewVisibilityNotifier = new FlipCardAnimationUtils.FlippedViewVisibilityNotifier() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.1
            @Override // com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils.FlippedViewVisibilityNotifier
            public void onViewVisibilityChanged(View view, FlipCardAnimationUtils.CurrentVisibleSide currentVisibleSide) {
                int positionForView;
                if (BaseSelectionFragment.this.ticketOptionListView == null || view.getParent() == null || (positionForView = BaseSelectionFragment.this.ticketOptionListView.getPositionForView(view) - BaseSelectionFragment.this.ticketOptionListView.getHeaderViewsCount()) == -1) {
                    return;
                }
                BaseSelectionFragment.this.adapter.updateVisibleSide(positionForView, currentVisibleSide);
            }
        };
        this.checkoutButtonListener = new TicketOptionListAdapter.CheckoutButtonListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.2
            @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketOptionListAdapter.CheckoutButtonListener
            public void onCheckoutButtonClicked(View view, SelectedTicketProducts selectedTicketProducts) {
                BaseSelectionFragment.this.selectedTicketViewLocation = view.getTop();
                BaseSelectionFragment.this.selectedTicket = selectedTicketProducts;
                BaseSelectionFragment baseSelectionFragment = BaseSelectionFragment.this;
                baseSelectionFragment.sendAnalyticCardCheckout("back", baseSelectionFragment.selectedTicket);
                BaseSelectionFragment.this.launchCheckoutFlow();
            }
        };
        TicketOptionListAdapter adapter = getAdapter();
        this.adapter = adapter;
        adapter.clear();
        this.ticketOptionListView.setAdapter((ListAdapter) this.adapter);
    }

    public void onAttach(Context context) {
        makeInjection(context);
        super.onAttach(context);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = true;
        if (bundle != null) {
            try {
                this.selectedTicket = bundle.getSerializable(KEY_SELECTED_TICKET);
            } catch (AssertionError | Exception unused) {
                this.selectedTicket = null;
            }
            this.selectedTicketViewLocation = bundle.getInt(KEY_SELECTED_TICKET_VIEW_LOCATION);
            this.webStoreId = Enum.valueOf(WebStoreId.class, bundle.getString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID));
            this.sellableOnDate = (Calendar) bundle.getSerializable(TicketSalesConstants.KEY_ARG_SELLABLE_ON_DATE);
            this.affiliationType = bundle.getStringArrayList(TicketSalesConstants.KEY_ARG_AFFILIATION_TYPE);
            this.sessionId = bundle.getString(TicketSalesConstants.KEY_ARG_SESSION_ID);
            this.destinationId = bundle.getSerializable(TicketSalesConstants.KEY_ARG_DESTINATION_ID);
        } else if (arguments != null) {
            this.webStoreId = Enum.valueOf(WebStoreId.class, arguments.getString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID));
            this.sellableOnDate = (Calendar) arguments.getSerializable(TicketSalesConstants.KEY_ARG_SELLABLE_ON_DATE);
            this.affiliationType = q1.l(y.e(arguments.getString(TicketSalesConstants.KEY_ARG_AFFILIATION_TYPE)));
            this.sessionId = y.e(arguments.getString(TicketSalesConstants.KEY_ARG_SESSION_ID));
            this.destinationId = arguments.getSerializable(TicketSalesConstants.KEY_ARG_DESTINATION_ID);
            if (this.residentOfferManager.isResidentOffersEnabled()) {
                this.residentOfferManager.initializeManagerData();
            }
        } else {
            z = false;
        }
        WebStoreId webStoreId = this.webStoreId;
        if (webStoreId == null || this.affiliationType == null || this.sessionId == null || !z) {
            throw new IllegalStateException(bundle != null ? "TicketSalesFragment args not saved in onSavedInstanceState." : "TicketSalesFragment launched without arguments. Please call TicketSalesFragment.newInstance() ");
        }
        this.ticketSalesLayoutProvider = getLayoutProvider(webStoreId);
        this.ticketSalesAnalyticsHelper.initHelper(this.webStoreId);
        this.progressHelper = new ProgressHelper(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_home, viewGroup, false);
        ListView listView = (ListView) viewInflate.findViewById(R.id.ticket_option_list_view);
        this.ticketOptionListView = listView;
        View ticketOptionListHeaderView = getTicketOptionListHeaderView(layoutInflater, listView);
        if (ticketOptionListHeaderView != null) {
            this.ticketOptionListView.addHeaderView(ticketOptionListHeaderView, null, false);
        }
        View ticketOptionListFooterView = getTicketOptionListFooterView(layoutInflater);
        if (ticketOptionListFooterView != null) {
            this.ticketOptionListView.addFooterView(ticketOptionListFooterView);
        }
        this.progressLoaderNonBlocking = (ProgressLoaderNonBlocking) viewInflate.findViewById(R.id.progress_loader_non_blocking);
        this.progressLoaderBlocking = (ProgressLoaderBlocking) viewInflate.findViewById(R.id.progress_loader_blocking);
        this.troubleLoadingTicketsView = viewInflate.findViewById(R.id.trouble_loading_tickets);
        this.troubleLoadingDataMessage = (TextView) viewInflate.findViewById(R.id.trouble_loading_data_message);
        return viewInflate;
    }

    @Subscribe
    public void onFragmentDataCompletedEvent(TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
        if (ticketSalesFragmentDataEvent.getId() != this.requestId) {
            return;
        }
        stopProgressLoadFragmentData();
        this.ticketSalesFragmentDataEvent = ticketSalesFragmentDataEvent;
        processNextLoadingStep();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onPause() {
        super.onPause();
        saveGuestSelection();
        this.progressHelper.onPause();
        this.progressHelper.taskEnded(TASK_LOAD_FRAGMENT_DATA);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onResume() {
        super.onResume();
        this.progressHelper.onResume();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_SELLABLE_ON_DATE, this.sellableOnDate);
        bundle.putStringArrayList(TicketSalesConstants.KEY_ARG_AFFILIATION_TYPE, this.affiliationType);
        bundle.putString(TicketSalesConstants.KEY_ARG_SESSION_ID, this.sessionId);
        bundle.putSerializable(KEY_SELECTED_TICKET, this.selectedTicket);
        bundle.putInt(KEY_SELECTED_TICKET_VIEW_LOCATION, this.selectedTicketViewLocation);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_DESTINATION_ID, this.destinationId);
        bundle.putString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID, this.webStoreId.name());
        super.onSaveInstanceState(bundle);
    }

    public void onSignInSuccess() {
        launchOrderSummary();
        this.progressHelper.onResume();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onVisible() {
        processNextLoadingStep();
    }

    protected final void postEventProcessing() {
        this.ticketSalesFragmentDataEvent = null;
    }

    protected final void processNextLoadingStep() {
        if (!showSalesDownScreenIfNeeded()) {
            if (this.residentOfferManager.isFetchingAffiliationsNeeded() && ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.equals(this.productCategoryDetails.getProductCategoryType())) {
                if (this.residentOfferManager.fetchAffiliations()) {
                    hideContentAndShowAffiliationLoadingView();
                } else {
                    showContentAndHideLoadingViews();
                    showGenericErrorDialogAndClose();
                }
            } else if (getServiceResponse() == null) {
                loadTicketsProducts();
            } else {
                showContentAndHideLoadingViews();
                updateUI();
                if (this.residentOfferManager.isResidentOffersEnabled()) {
                    saveGuestDaySelection();
                    restoreGuestSelection();
                    setupDateOptionsSelection();
                }
                this.ticketOptionListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                        BaseSelectionFragment.this.selectedTicketViewLocation = view.getTop();
                        BaseSelectionFragment.this.selectedTicket = (SelectedTicketProducts) adapterView.getItemAtPosition(i);
                        BaseSelectionFragment baseSelectionFragment = BaseSelectionFragment.this;
                        baseSelectionFragment.sendAnalyticCardCheckout("front", baseSelectionFragment.selectedTicket);
                        BaseSelectionFragment.this.launchCheckoutFlow();
                    }
                });
                sendAnalyticsTrackState();
            }
        }
        postEventProcessing();
    }

    protected final void processNextLoadingStepWithUpdatedAffiliations() {
        this.affiliationType = (ArrayList) this.residentOfferManager.getProductAffiliationList();
        this.serviceResponse = null;
        processNextLoadingStep();
    }

    protected final void requestAndLoadData() {
        this.requestId = SystemClock.elapsedRealtime();
        loadTicketSalesFragmentData(TicketSalesFragmentDataRequestParameters.builder().setProductCategory(this.productCategoryDetails).setWebStoreId(getWebStoreId()).setDestinationId(getDestinationId()).setAffiliationType(getAffiliationType()).setSessionId(getSessionId()).setSellableOnDate(getSellableOnDate()).setRequestId(this.requestId).build());
    }

    protected abstract void restoreGuestSelection();

    protected abstract void saveGuestDaySelection();

    protected abstract void saveGuestSelection();

    protected abstract void sendAnalyticCardCheckout(String str, SelectedTicketProducts selectedTicketProducts);

    protected abstract void sendAnalyticsTrackState();

    protected abstract void setupDateOptionsSelection();

    protected void showContentAndHideLoadingViews() {
        this.ticketOptionListView.setVisibility(0);
        this.progressHelper.taskEnded(TASK_LOAD_FRAGMENT_DATA);
        this.progressHelper.taskEnded(TASK_LOAD_AFFILIATION_DATA);
    }

    protected final void showSignInActivity() {
        this.actionListener.showSignInActivity();
    }

    protected final void stopProgressLoadFragmentData() {
        this.progressHelper.taskEnded(TASK_LOAD_FRAGMENT_DATA);
    }

    protected void trackReportServiceError(String str, String str2, TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
    }

    protected abstract void updateUI();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (SalesActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement TicketSalesActions");
        }
    }
}
