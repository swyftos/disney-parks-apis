package com.go.disney.disneycruise.athome.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.activity.DclWebViewActivity;
import com.go.disney.disneycruise.athome.adapter.ViewAllAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardsManager;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.reservation.DineSeatingPreference;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PrepaidGratuities;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.reservation.SpecialRequestsOrServices;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.viewmodel.DashboardSharedViewModel;
import com.go.disney.disneycruise.athome.viewmodel.DashboardSharedViewModelFactory;
import com.go.disney.disneycruise.athome.views.CloseHeaderView;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.navigation.DclRouter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ViewAllCardsFragment extends AtHomeBaseFragment implements SecondaryCardListener, PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener, PaymentSummaryFragment.TaxesFeesListener, PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener, PrimaryCardOLCIDelegate.PrimaryCardCheckInListener, DelegateClickEventListener, ProhibitedItemsAcknowledgeListener {
    private ArrayList<Integer> ackRecords;
    private ViewAllAdapter adapter;
    private boolean awaitingLoadingRefresh;
    private CustomCardData cardData;
    private List<Card> cardItems;
    private CardsManager cardsManager;
    private DashboardSharedViewModel dashboardSharedViewModel;

    @Inject
    DashboardSharedViewModelFactory dashboardSharedViewModelFactory;

    @Inject
    @Named(Constants.AT_HOME_DCL_ROUTER)
    DclRouter dclRouter;
    private Pair<Item, List<ResProfile>> pendingReservationData;
    private List<ResProfile> profiles;
    private Item selectedItem;
    private RecyclerView vRecyclerView;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static ViewAllCardsFragment newInstance(ArrayList<Integer> ackRecords, CustomCardData customCardData, Item item, List<ResProfile> profiles) {
        Bundle bundle = new Bundle();
        bundle.putIntegerArrayList(Constants.ACK_CARDS, ackRecords);
        bundle.putSerializable(Constants.CARD_MAPPING, customCardData);
        bundle.putSerializable(Constants.SELECTED_ITEM, item);
        bundle.putSerializable(Constants.USER_PROFILE, new ArrayList(profiles));
        ViewAllCardsFragment viewAllCardsFragment = new ViewAllCardsFragment();
        viewAllCardsFragment.setArguments(bundle);
        return viewAllCardsFragment;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((AtHomeComponentProvider) getActivity().getApplication()).getAtHomeComponent().inject(this);
        this.dashboardSharedViewModel = (DashboardSharedViewModel) new ViewModelProvider(getActivity(), this.dashboardSharedViewModelFactory).get(DashboardSharedViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_view_all_cards, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CloseHeaderView closeHeaderView = (CloseHeaderView) view.findViewById(R.id.toolbar);
        closeHeaderView.findViewById(R.id.header_left_icon).setVisibility(8);
        closeHeaderView.setHeaderTitle(getString(R.string.next_steps));
        this.vRecyclerView = view.findViewById(R.id.recy_view_all_cards);
        if (getArguments() != null) {
            this.selectedItem = (Item) getArguments().getSerializable(Constants.SELECTED_ITEM);
            this.cardData = (CustomCardData) getArguments().getSerializable(Constants.CARD_MAPPING);
            this.profiles = (ArrayList) getArguments().getSerializable(Constants.USER_PROFILE);
            this.ackRecords = getArguments().getIntegerArrayList(Constants.ACK_CARDS);
            this.cardItems = new ArrayList();
            CardsManager cardsManager = new CardsManager(this.ackRecords, this.cardData, this.athomeConfigPreference);
            this.cardsManager = cardsManager;
            this.cardItems.addAll(cardsManager.getCards(this.atHomeAnalytics, this.athomeConfigPreference));
            initAdapter(this.cardItems);
            getReservationViewModel().getCurrentReservationData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment$$ExternalSyntheticLambda0
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onViewCreated$0((Pair) obj);
                }
            });
            getReservationViewModel().getProgressDialog().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment$$ExternalSyntheticLambda1
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onViewCreated$1((Boolean) obj);
                }
            });
            getReservationViewModel().getForceBackNavigation().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment$$ExternalSyntheticLambda2
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onViewCreated$2((Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(Pair pair) {
        if (pair == null) {
            requireActivity().navigateBackToReservationList();
        } else if (getReservationViewModel().get_reservationsServiceExecuting()) {
            this.pendingReservationData = pair;
            this.awaitingLoadingRefresh = true;
        } else {
            applyReservationData(pair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(Boolean bool) {
        Pair<Item, List<ResProfile>> pair;
        if (Boolean.FALSE.equals(bool) && this.awaitingLoadingRefresh && (pair = this.pendingReservationData) != null) {
            this.awaitingLoadingRefresh = false;
            this.pendingReservationData = null;
            applyReservationData(pair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        onBackPressed();
    }

    private void initAdapter(List<Card> items) {
        ViewAllAdapter viewAllAdapter = new ViewAllAdapter(this.cardData, this.selectedItem, this.profiles, this, this, this, this, this.atHomeAnalytics, this.athomeConfigPreference, this, getContext());
        this.adapter = viewAllAdapter;
        viewAllAdapter.addItems(items, this.dashboardSharedViewModel.isProhibitedItemsAcknowledge(this.selectedItem.getConfirmationNumber()));
        this.vRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.vRecyclerView.setAdapter(this.adapter);
    }

    public void primaryCardClicked(int delegateType) {
        if (delegateType == 11) {
            makePassportTokenCall(this.selectedItem.getConfirmationNumber(), this.selectedItem.getOnlineCheckin().isOlciDisabled().booleanValue());
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().trackState(AnalyticsConstants.VIEW_ALL_STATE);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        getReservationViewModel().loadReservationData(this.selectedItem.getId());
    }

    private void applyReservationData(Pair<Item, List<ResProfile>> pair) {
        if (this.selectedItem.getConfirmationNumber().equals(((Item) pair.getFirst()).getConfirmationNumber())) {
            this.selectedItem = mergeReservationItem(this.selectedItem, (Item) pair.getFirst());
            this.profiles = (List) pair.getSecond();
        }
        refreshUi();
    }

    private void refreshUi() {
        UserData userData = this.atHomeGuestData.getUserData();
        this.cardData = CardUtils.populateSecondaryCardModel(this.selectedItem, userData != null && Boolean.TRUE.equals(userData.isAdult()));
        this.cardItems = new ArrayList();
        this.cardsManager = new CardsManager(this.ackRecords, this.cardData, this.athomeConfigPreference);
        this.adapter.setSelectedItem(this.selectedItem);
        this.adapter.setCardData(this.cardData);
        this.adapter.setProfiles(this.profiles);
        this.cardItems.addAll(this.cardsManager.getCards(this.atHomeAnalytics, this.athomeConfigPreference));
        this.adapter.addItems(this.cardItems, this.dashboardSharedViewModel.isProhibitedItemsAcknowledge(this.selectedItem.getConfirmationNumber()));
        if (getArguments() != null) {
            getArguments().putSerializable(Constants.SELECTED_ITEM, this.selectedItem);
            getArguments().putSerializable(Constants.USER_PROFILE, new ArrayList(this.profiles));
            getArguments().putSerializable(Constants.CARD_MAPPING, this.cardData);
            getArguments().putSerializable(Constants.ACK_CARDS, this.ackRecords);
        }
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener
    public void onCardActionYes(int cardType, String actionText, String actionSecondaryText) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("viewall", AnalyticsModel.getEntityType(cardType), AnalyticsModel.getEntityType(cardType), AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        if (cardType != 40) {
            switch (cardType) {
                case 14:
                    if (this.athomeConfigPreference.isDiningWaitlistFeatureEnabled()) {
                        startWebFlow(cardType, "dining", actionText, actionSecondaryText);
                    } else {
                        startWebFlow(cardType, WebConstants.ENTRY_POINT_ID_DINING_LEGACY, actionText, actionSecondaryText);
                    }
                    break;
                case 15:
                    startWebFlow(cardType, WebConstants.ENTRY_POINT_ID_MODIFY_INSURANCE, actionText, actionSecondaryText);
                    break;
                case 16:
                    startWebFlow(cardType, WebConstants.ENTRY_POINT_ID_GROUND_TRANSFER, actionText, actionSecondaryText);
                    break;
                case 17:
                    if (Constants.VIEW_DETAILS.equalsIgnoreCase(actionText)) {
                        startWebFlow(cardType, WebConstants.ENTRY_POINT_ID_AIR_VIEW_DETAILS, actionText, actionSecondaryText);
                    } else {
                        Utils.openInBrowserDialog(getString(R.string.url_air_learn_more), requireContext());
                    }
                    break;
                case 18:
                    startWebFlow(cardType, WebConstants.ENTRY_POINT_ID_SPECIAL_REQUEST, actionText, actionSecondaryText);
                    break;
            }
            return;
        }
        startWebFlow(cardType, WebConstants.ENTRY_POINT_ID_PREPAID_GRATUITY, actionText, actionSecondaryText);
    }

    private void startWebFlow(int cardType, String entryPointId, String buttonActionText, String actionText) {
        Intent intentCreateIntent = DclWebViewActivity.INSTANCE.createIntent((Context) requireActivity(), this.selectedItem, entryPointId);
        intentCreateIntent.putExtra(WebConstants.CARD_TYPE_ID, cardType);
        intentCreateIntent.putExtra(WebConstants.CARD_BUTTON_ACTION_ID, buttonActionText);
        intentCreateIntent.putExtra(WebConstants.CARD_TEXT_ACTION_ID, actionText);
        IntentNavigationEntry.Builder builderWithRequestCode = getNavigator().to(intentCreateIntent).withRequestCode(WebConstants.WEB_REQUEST);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
    }

    private Navigator getNavigator() {
        return requireActivity().getNavigator();
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener
    public void onCardAcknowledged(int cardType, String actionText) {
        this.dashboardSharedViewModel.acknowledgedDbChanged();
        doAcknowledgeCard(cardType);
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("viewall", AnalyticsModel.getEntityType(cardType), null, null, null)).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
    }

    public void doAcknowledgeCard(int cardType) {
        cardAcknowledged(cardType);
        if (getArguments() == null || this.ackRecords == null) {
            return;
        }
        getArguments().putIntegerArrayList(Constants.ACK_CARDS, this.ackRecords);
    }

    public void doRemoveAcknowledgeCard(int cardType) {
        removeCardAcknowledged(cardType);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener
    public void onMakePaymentClicked() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("viewall", AnalyticsConstants.BALANCE, AnalyticsConstants.MAKE_PAYMENT, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsConstants.MAKE_PAYMENT);
        IntentNavigationEntry.Builder builderWithRequestCode = getNavigator().to(DclWebViewActivity.INSTANCE.createIntent((Context) requireActivity(), this.selectedItem, WebConstants.ENTRY_POINT_ID_MAKE_PAYMENT)).withRequestCode(WebConstants.WEB_REQUEST);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener, com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener
    public void onViewSummaryClicked(Item item, List<ResProfile> profiles, String actionText) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("viewall", AnalyticsConstants.BALANCE, AnalyticsModel.filterAlphaNumericLowercase(actionText), AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        PaymentSummaryFragment paymentSummaryFragment = (PaymentSummaryFragment) PaymentSummaryFragment.newInstance(item, profiles);
        paymentSummaryFragment.setListener(this);
        stepToTheRight(paymentSummaryFragment);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener, com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate.PrimaryCardCheckInListener
    public void onOLCIClicked(String actionText) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("viewall", AnalyticsConstants.MY_ONLINE_CHECK_IN, AnalyticsConstants.MY_ONLINE_CHECK_IN, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        primaryCardClicked(11);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment.TaxesFeesListener
    public void taxesFeesClicked() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PAYMENT_SUMMARY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.TAXES_ACTION);
        stepToTheRight(PaymentSummaryTaxesFeesFragment.newInstance());
    }

    public void stepToTheRight(Fragment fragment) {
        this.foundationListener.stepToTheRight(fragment);
    }

    public void cardAcknowledged(int cardType) {
        ArrayList<Integer> arrayList = this.ackRecords;
        if (arrayList != null) {
            arrayList.add(Integer.valueOf(cardType));
        }
    }

    public void removeCardAcknowledged(int cardType) {
        ArrayList<Integer> arrayList = this.ackRecords;
        if (arrayList != null) {
            arrayList.remove(Integer.valueOf(cardType));
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof DclFoundationAtHomeActivity) {
            getActivity().deliverPendingViewAllAck(this);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onStop() {
        super.onStop();
        if (isRemoving() || !this.olciWebTriggered) {
            return;
        }
        this.olciWebTriggered = false;
        UserReservations.getInstance().onDataChanged();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onError(String title, String msg) {
        if (title != null && msg != null) {
            showErrorBanner(getView(), title, msg);
        } else if (msg != null) {
            showErrorBanner(getView(), null, msg);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onErrorWithRetry(String title, String message) {
        if (getView() != null) {
            showErrorBannerWithRetry(getView(), message, title);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        makeReservationsApiCall();
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        switch (actionEventId) {
            case 1127:
                this.atHomeAnalytics.trackProhibitedItemsAcknowledgedAction("viewall");
                openProhibitedItemsDetails();
                break;
            case 1128:
                this.atHomeAnalytics.trackProhibitedItemsDetailsAction("viewall");
                openProhibitedItemsDetails();
                break;
            case 1129:
                if (action instanceof String) {
                    primaryCardClicked(11);
                }
                break;
        }
    }

    private void openProhibitedItemsDetails() {
        Item item = this.selectedItem;
        if (item == null || item.getProhibitedItemsModel() == null) {
            return;
        }
        String confirmationNumber = this.selectedItem.getConfirmationNumber();
        String reviewContent = this.selectedItem.getProhibitedItemsModel().getReviewContent();
        if (confirmationNumber == null || reviewContent == null) {
            return;
        }
        requireActivity().openProhibitedItemsDetails(ProhibitedItemsDetailsFragment.newInstance(confirmationNumber, reviewContent), ProhibitedItemsDetailsFragment.TAG);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.ProhibitedItemsAcknowledgeListener
    public void onProhibitedItemsAcknowledged() {
        refreshUi();
    }

    private Item mergeReservationItem(Item previous, Item fresh) {
        if (previous == null) {
            return fresh;
        }
        if (previous.getMyOnlineCheckIn() != null && fresh.getMyOnlineCheckIn() == null) {
            fresh.setMyOnlineCheckIn(previous.getMyOnlineCheckIn());
        }
        fresh.setDineSeatingPreference(mergeDineSeatingPreference(previous.getDineSeatingPreference(), fresh.getDineSeatingPreference()));
        fresh.setPrepaidGratuities(mergePrepaidGratuities(previous.getPrepaidGratuities(), fresh.getPrepaidGratuities()));
        fresh.setSpecialRequestOrServices(mergeSpecialRequests(previous.getSpecialRequestOrServices(), fresh.getSpecialRequestOrServices()));
        return fresh;
    }

    private DineSeatingPreference mergeDineSeatingPreference(DineSeatingPreference previous, DineSeatingPreference fresh) {
        if (fresh == null) {
            return previous;
        }
        if (previous != null) {
            if (fresh.getDashboardCard() == null && previous.getDashboardCard() != null) {
                fresh.setDashboardCard(previous.getDashboardCard());
            }
            if (fresh.getAcknowledgedCard() == null && previous.getAcknowledgedCard() != null) {
                fresh.setAcknowledgedCard(previous.getAcknowledgedCard());
            }
        }
        return fresh;
    }

    private PrepaidGratuities mergePrepaidGratuities(PrepaidGratuities previous, PrepaidGratuities fresh) {
        if (fresh == null) {
            return previous;
        }
        if (previous == null) {
            return fresh;
        }
        return new PrepaidGratuities(fresh.getDashboardCard() != null ? fresh.getDashboardCard() : previous.getDashboardCard(), fresh.getAcknowledgedCard() != null ? fresh.getAcknowledgedCard() : previous.getAcknowledgedCard());
    }

    private SpecialRequestsOrServices mergeSpecialRequests(SpecialRequestsOrServices previous, SpecialRequestsOrServices fresh) {
        if (fresh == null) {
            return previous;
        }
        if (previous != null) {
            if (fresh.getDashboardCard() == null && previous.getDashboardCard() != null) {
                fresh.setDashboardCard(previous.getDashboardCard());
            }
            if (fresh.getAcknowledgedCard() == null && previous.getAcknowledgedCard() != null) {
                fresh.setAcknowledgedCard(previous.getAcknowledgedCard());
            }
        }
        return fresh;
    }
}
