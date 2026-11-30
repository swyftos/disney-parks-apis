package com.disney.wdpro.opp.dine.review;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.common.view.OppErrorViewBuilder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogKt;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.review.adapter.AlcoholCheckDA;
import com.disney.wdpro.opp.dine.review.adapter.PaymentSheetErrorMessageDA;
import com.disney.wdpro.opp.dine.review.adapter.PromotionsActions;
import com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseFooterDA;
import com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseLowerViewAdapter;
import com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseTermsAndConditionsDA;
import com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseUpperViewAdapter;
import com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseViewAdaptersCoordinator;
import com.disney.wdpro.opp.dine.review.adapter.ReviewItemBaseAnimator;
import com.disney.wdpro.opp.dine.review.adapter.SipAndSavorDA;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseSubComponent;
import com.disney.wdpro.opp.dine.ui.adapter.ExpandableSelectorViewHolder;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromoCodesRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseViewModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.ui.widget.LockableNestedScrollView;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.Loader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewAndPurchaseFragment extends BuyFlowBaseFragment<ReviewAndPurchasePresenter> implements ReviewAndPurchaseView, ReviewAndPurchaseTermsAndConditionsDA.Listener, ReviewAndPurchaseFooterDA.Listener, PromotionsActions, AlcoholCheckDA.Listener, BasePromoLineItemDA.ActionListener, ExpandableSelectorViewHolder.ActionListener, PaymentSheetErrorMessageDA.PaymentSheetErrorActions, SipAndSavorDA.ActionListener {
    private static final String BANNER_TAG = "ReviewAndPurchaseFragmentErrorBannerTag";
    private ReviewAndPurchaseViewAdaptersCoordinator adapterCoordinator;
    ComposeView composeView;
    private View disableView;
    private Listener listener;
    private Loader loader;
    private LockableNestedScrollView lockableNestedScrollView;
    private RecyclerView lowerRecyclerView;
    private MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    OppErrorView oppErrorView;
    private FrameLayout paymentFragmentContainer;
    private String placeOrderLoaderText;
    private View promoLoader;
    private View recyclerViewContainer;
    private boolean showAnimationToOrderDetail;
    private RecyclerView upperRecyclerView;
    private Loader whiteLoader;

    public interface Listener {
        ReviewAndPurchaseSubComponent getReviewAndPurchaseSubComponent();

        void goToMenuScreenFromReview();

        void goToMyOrdersFromReviewAndPurchaseWithErrorMessage(String str);

        void goToTermsAndConditions();

        void navigateToCartFromRnP();

        void navigateToCartReview();

        void navigateToDiscountFaq(String str, String str2);

        void navigateToOrdersLimitReachedScreenAndCleanStack();

        void navigateToPromotionDetails(PromoDetails promoDetails);

        void navigateToRestaurantClosedErrorScreenAndCleanStack();

        void showArrivalWindowTimesUpScreen(String str, String str2);

        void showCurrentPromotions();

        void showDuplicateOrderDetails(String str);

        void showPlacedOrderDetails(OppOrder oppOrder, boolean z);

        void showSipAndSavorLearnMore();
    }

    public static FragmentNavigationEntry createNavigationEntry() {
        return new FragmentNavigationEntry.b(new ReviewAndPurchaseFragment()).withAnimations(new com.disney.wdpro.support.anim.e()).withLoginCheck().k();
    }

    private void disableScreen() {
        this.disableView.setVisibility(0);
        this.lockableNestedScrollView.setScrollingEnabled(false);
    }

    private void enableScreen() {
        this.disableView.setVisibility(8);
        this.lockableNestedScrollView.setScrollingEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$displayInventoryCheckDialog$3(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, Boolean bool) {
        ((ReviewAndPurchasePresenter) getPresenter()).onDismissInventoryCheckDialog(mobileOrderInventoryCheckDialogModel.getNumberOfItemsUnavailable(), bool.booleanValue());
        ((ReviewAndPurchasePresenter) getPresenter()).navigateBackToCartIfNeededAfterInventoryCheck();
        onDismissHalfStackDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$displayInventoryCheckDialog$4(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
        ((ReviewAndPurchasePresenter) getPresenter()).onDismissInventoryCheckDialog(mobileOrderInventoryCheckDialogModel.getNumberOfItemsUnavailable(), false);
        onDismissHalfStackDialog();
        ((ReviewAndPurchasePresenter) getPresenter()).onPlaceOrderButtonClickedFromInventoryCheck();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$displayInventoryCheckDialog$5(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
        ((ReviewAndPurchasePresenter) getPresenter()).onInventoryCheckGoBack();
        onDismissHalfStackDialog();
        this.listener.goToMenuScreenFromReview();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$displayInventoryCheckDialog$6(MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction inventoryCheckHalfStackAction) {
        ((ReviewAndPurchasePresenter) getPresenter()).recordInventoryCheckHalfStackEvent(inventoryCheckHalfStackAction.getAction());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showAppSessionIdChangedError$0() {
        this.listener.navigateToCartReview();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showEntitlementRedemptionError$2() {
        ((ReviewAndPurchasePresenter) getPresenter()).onGoToMyOrderClick();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showOrderTotalError$1() {
        com.disney.wdpro.support.dialog.c.e();
        ((ReviewAndPurchasePresenter) getPresenter()).retryOrderTotal();
        return Unit.INSTANCE;
    }

    private void onDismissHalfStackDialog() {
        com.disney.wdpro.fnb.commons.util.g.a(this.composeView);
        enableScreenNavigationActions();
    }

    private static Bundle removeFragmentRestoreFrom(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        return bundle;
    }

    private void setReviewAndPurchaseModelAndNotify(ReviewAndPurchaseViewModel reviewAndPurchaseViewModel) {
        hideErrorView();
        this.paymentFragmentContainer.setVisibility(0);
        this.adapterCoordinator.setReviewAndPurchaseDetails(reviewAndPurchaseViewModel, this.mobileOrderLiveConfigurations.isEnableDineMobileOrderPickupInstructions());
    }

    private void setupRecyclerViews() {
        this.upperRecyclerView.setAdapter(this.adapterCoordinator.getUpperViewAdapter());
        this.lowerRecyclerView.setAdapter(this.adapterCoordinator.getLowerViewAdapter());
        this.upperRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.lowerRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.upperRecyclerView.setItemAnimator(new ReviewItemBaseAnimator(getContext(), null));
        this.lowerRecyclerView.setItemAnimator(new ReviewItemBaseAnimator(getContext(), null));
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void disableScreenForPromos(boolean z) {
        disableScreen();
        this.promoLoader.setVisibility(z ? 0 : 8);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void disableScreenNavigationActions() {
        disableScreen();
        ((OPPBaseFragment) this).activityActions.disableHeader();
        ((OPPBaseFragment) this).activityActions.blockBackPress(true);
        this.loader.setVisibility(0);
    }

    public void displayErrorBanner(String str, int i, boolean z, ErrorBannerFragment.d dVar, String str2) {
        if (i == 102 || i == 201) {
            z = false;
        }
        displayErrorBanner(str, z, dVar, str2);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayInventoryCheckDialog(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
        Function2 function2 = new Function2() { // from class: com.disney.wdpro.opp.dine.review.c
            public final Object invoke(Object obj, Object obj2) {
                return this.a.lambda$displayInventoryCheckDialog$3((MobileOrderInventoryCheckDialogModel) obj, (Boolean) obj2);
            }
        };
        MobileOrderInventoryCheckDialogKt.displayInventoryCheckHalfStackDialog(this.composeView, mobileOrderInventoryCheckDialogModel, new Function1() { // from class: com.disney.wdpro.opp.dine.review.d
            public final Object invoke(Object obj) {
                return this.a.lambda$displayInventoryCheckDialog$4((MobileOrderInventoryCheckDialogModel) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.opp.dine.review.e
            public final Object invoke(Object obj) {
                return this.a.lambda$displayInventoryCheckDialog$5((MobileOrderInventoryCheckDialogModel) obj);
            }
        }, function2, new Function1() { // from class: com.disney.wdpro.opp.dine.review.f
            public final Object invoke(Object obj) {
                return this.a.lambda$displayInventoryCheckDialog$6((MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction) obj);
            }
        });
        enableScreenNavigationActions();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayLoader() {
        hideErrorView();
        this.loader.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayPromotion(PromotionItemRecyclerModel promotionItemRecyclerModel) {
        this.adapterCoordinator.displayPromo(promotionItemRecyclerModel);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayPromotionsLoader() {
        this.adapterCoordinator.displayPromosLoader();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayRestaurantClosedError() {
        this.listener.navigateToRestaurantClosedErrorScreenAndCleanStack();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayReviewAndPurchaseDetails(ReviewAndPurchaseViewModel reviewAndPurchaseViewModel) {
        setReviewAndPurchaseModelAndNotify(reviewAndPurchaseViewModel);
        PaymentFragmentDataWrapper unifiedPaymentSheetModel = reviewAndPurchaseViewModel.getUnifiedPaymentSheetModel();
        r activity = getActivity();
        if (unifiedPaymentSheetModel == null || activity == null) {
            return;
        }
        getChildFragmentManager().r().v(this.paymentFragmentContainer.getId(), ((BuyFlowBaseFragment) this).buyFlowActions.getPaymentFragmentOrUpdatePrice(unifiedPaymentSheetModel)).k();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayVisaReminder() {
        this.adapterCoordinator.displayVisaReminder();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayVisaRemovalWarning() {
        this.adapterCoordinator.displayVisaRemovalWarning();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void displayWhiteBackgroundLoader() {
        this.whiteLoader.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void enableBackButtonAndGoToMyOrder() {
        ((OPPBaseFragment) this).activityActions.blockBackPress(false);
        this.listener.navigateToCartFromRnP();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void enableScreenNavigationActions() {
        enableScreen();
        ((OPPBaseFragment) this).activityActions.enableHeader();
        ((OPPBaseFragment) this).activityActions.blockBackPress(false);
        this.promoLoader.setVisibility(8);
        this.loader.setVisibility(8);
        this.whiteLoader.setVisibility(8);
    }

    protected int getContentViewResId() {
        return R.layout.opp_dine_fragment_review_purchase;
    }

    public RecyclerView getRecyclerView() {
        return this.upperRecyclerView;
    }

    public void hideErrorView() {
        hideLoader();
        this.oppErrorView.hide();
        this.oppErrorView.setVisibility(8);
        this.recyclerViewContainer.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void hideLoader() {
        this.loader.setVisibility(8);
        this.whiteLoader.setVisibility(8);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void hidePromotionsLoader() {
        this.adapterCoordinator.hidePromosLoader();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void hideVisaRemovalWarning() {
        this.adapterCoordinator.hideVisaRemovalWarning();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void hideWhiteBackgroundLoader() {
        this.whiteLoader.setVisibility(8);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void launchOnAddSipAndSavorCardFlow() {
        PaymentFragment paymentFragment = ((BuyFlowBaseFragment) this).buyFlowActions.getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.launchGiftCardActivity();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void navigateBackToCart() {
        this.listener.navigateToCartReview();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void navigateToDiscountFaq(String str, String str2) {
        this.listener.navigateToDiscountFaq(str, str2);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void navigateToOfferDetails(PromoDetails promoDetails) {
        this.listener.navigateToPromotionDetails(promoDetails);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void navigateToOrdersLimitReachedScreen() {
        this.listener.navigateToOrdersLimitReachedScreenAndCleanStack();
    }

    public void onActivityCreated(Bundle bundle) {
        super/*com.disney.wdpro.opp.dine.common.OPPBaseFragment*/.onActivityCreated(bundle);
        ((OPPBaseFragment) this).activityActions.removeAllHeaderRightViews();
        ((OPPBaseFragment) this).activityActions.setHeaderTitle(getString(R.string.opp_dine_review_and_purchase_header_txt));
        this.mobileOrderLiveConfigurations = this.listener.getReviewAndPurchaseSubComponent().getMobileOrderLiveConfigurations();
        ((ReviewAndPurchasePresenter) getPresenter()).fetchOrderDetails(((BuyFlowBaseFragment) this).buyFlowActions.getSession());
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.AlcoholCheckDA.Listener
    public void onAlcoholCheckChanged(boolean z) {
        ((ReviewAndPurchasePresenter) getPresenter()).onAlcoholCheckChanged(z);
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.SipAndSavorDA.ActionListener
    public void onApplySipAndSavorCardClicked() {
        ((ReviewAndPurchasePresenter) getPresenter()).onApplySipAndSavorCardClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement ReviewAndPurchaseFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public void onCreate(Bundle bundle) {
        super/*com.disney.wdpro.opp.dine.common.OPPBaseFragment*/.onCreate(removeFragmentRestoreFrom(bundle));
        this.adapterCoordinator = new ReviewAndPurchaseViewAdaptersCoordinator(new ReviewAndPurchaseUpperViewAdapter(((ReviewAndPurchasePresenter) getPresenter()).getTimeReference(), this, this, this, this, this), new ReviewAndPurchaseLowerViewAdapter(getContext(), this, this, this));
        this.listener.getReviewAndPurchaseSubComponent().inject(this);
        this.placeOrderLoaderText = getString(R.string.opp_dine_place_order_loader_text);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return this.showAnimationToOrderDetail ? AnimationUtils.loadAnimation(getContext(), R.anim.slide_out_to_left) : super/*androidx.fragment.app.Fragment*/.onCreateAnimation(i, z, i2);
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.DiscountsFaqLinkDA.ActionListener
    public void onDiscountsFaqLinkClicked() {
        ((ReviewAndPurchasePresenter) getPresenter()).onDiscountsFaqLinkClick();
    }

    public void onExpandableSelectorButton(String str) {
        ((ReviewAndPurchasePresenter) getPresenter()).onExpandableSelectorButtonClicked(str);
    }

    public void onExpandableSelectorClicked() {
        ((ReviewAndPurchasePresenter) getPresenter()).onSelectorClicked();
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.SipAndSavorDA.ActionListener
    public void onLearnMoreLinkClicked() {
        ((ReviewAndPurchasePresenter) getPresenter()).onLearnMoreLinkClick();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void onPlaceOrder() {
        onPlaceOrderButtonClicked();
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseFooterDA.Listener
    public void onPlaceOrderButtonClicked() {
        this.recyclerViewContainer.setVisibility(0);
        showPlaceOrderInProgressLoader();
        ((ReviewAndPurchasePresenter) getPresenter()).onPlaceOrderButtonClickedWithInventoryGate();
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.PromotionsDA.ActionListener
    public void onPromoCodeEntered(String str) {
        ((ReviewAndPurchasePresenter) getPresenter()).applyPromoCode(str, MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.EnterPromoCode);
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.PromotionItemDA.ActionListener
    public void onPromotionSelectionChange(String str, boolean z) {
        ((ReviewAndPurchasePresenter) getPresenter()).onPromotionSelectionChange(str, z);
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.PaymentSheetErrorMessageDA.PaymentSheetErrorActions
    public void onRetry(int i) {
        ((BuyFlowBaseFragment) this).buyFlowActions.retryPaymentSheetInitialization(i);
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.CurrentPromotionsLinkDA.ActionListener
    public void onSeeCurrentPromotionsLinkClicked() {
        ((ReviewAndPurchasePresenter) getPresenter()).onCurrentPromotionsLinkClick();
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.PromotionItemDA.ActionListener
    public void onSeeOfferDetails(String str) {
        ((ReviewAndPurchasePresenter) getPresenter()).onSeeOfferDetailsLinkClick(str);
    }

    public void onStart() {
        setupRecyclerViews();
        super/*com.disney.wdpro.opp.dine.common.OPPBaseFragment*/.onStart();
    }

    public void onStop() {
        ViewExtensionKt.clear(this.upperRecyclerView);
        ViewExtensionKt.clear(this.lowerRecyclerView);
        super/*com.disney.wdpro.opp.dine.common.OPPBaseFragment*/.onStop();
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseTermsAndConditionsDA.Listener
    public void onTermsAndConditionsClicked() {
        this.listener.goToTermsAndConditions();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.recyclerViewContainer = view.findViewById(R.id.opp_review_recycler_view_frame);
        this.oppErrorView = view.findViewById(R.id.opp_dine_error_message_view);
        this.loader = view.findViewById(R.id.opp_loader);
        this.whiteLoader = view.findViewById(R.id.opp_loader_white_background);
        this.promoLoader = view.findViewById(R.id.opp_loader_in_center);
        this.upperRecyclerView = view.findViewById(R.id.opp_review_purchase_upper_recycler_view);
        this.lowerRecyclerView = view.findViewById(R.id.opp_review_purchase_lower_recycler_view);
        this.paymentFragmentContainer = (FrameLayout) view.findViewById(R.id.opp_review_payment_fragment);
        this.lockableNestedScrollView = view.findViewById(R.id.opp_dine_review_purchase_scroll_view);
        this.disableView = view.findViewById(R.id.opp_dine_review_purchase_disable_view);
        this.composeView = view.findViewById(R.id.half_stack_dialog);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void processPayment() {
        ((BuyFlowBaseFragment) this).buyFlowActions.processCards();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void reloadPaymentFragment(PaymentFragmentDataWrapper paymentFragmentDataWrapper) {
        ((BuyFlowBaseFragment) this).buyFlowActions.reloadPaymentFragment(paymentFragmentDataWrapper);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void requestLogin(String str) {
        com.disney.wdpro.aligator.c navigator = ((BuyFlowBaseFragment) this).buyFlowActions.getNavigator();
        if (navigator == null) {
            ((ReviewAndPurchasePresenter) getPresenter()).onLoginFailure();
        } else {
            launchLogin(str, navigator, new OPPBaseFragment.LoginCallback() { // from class: com.disney.wdpro.opp.dine.review.ReviewAndPurchaseFragment.1
                public void onCancel() {
                    ((ReviewAndPurchasePresenter) ReviewAndPurchaseFragment.this.getPresenter()).onLoginCanceled();
                }

                public void onError() {
                    ((ReviewAndPurchasePresenter) ReviewAndPurchaseFragment.this.getPresenter()).onLoginFailure();
                }

                public void onSuccess() {
                    ((ReviewAndPurchasePresenter) ReviewAndPurchaseFragment.this.getPresenter()).onLoginSuccess();
                }
            });
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void setShouldReinitializePaymentSheet(boolean z) {
        ((BuyFlowBaseFragment) this).buyFlowActions.setShouldReinitializePaymentSheet(z);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showAppSessionIdChangedError(OppErrorViewBuilder.Builder builder) {
        hideLoader();
        this.recyclerViewContainer.setVisibility(8);
        builder.icon(OppErrorViewBuilder.AlertIcon.WARNING);
        builder.retryButtonAction(new Function0() { // from class: com.disney.wdpro.opp.dine.review.h
            public final Object invoke() {
                return this.a.lambda$showAppSessionIdChangedError$0();
            }
        });
        this.oppErrorView.setVisibility(0);
        this.oppErrorView.display(builder.build());
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showArrivalWindowTimesUpScreen(String str, String str2) {
        this.showAnimationToOrderDetail = true;
        this.listener.showArrivalWindowTimesUpScreen(str2, str);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showCurrentPromotions() {
        this.listener.showCurrentPromotions();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showDuplicateOrderDetails(String str) {
        this.listener.showDuplicateOrderDetails(str);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showEntitlementRedemptionError() {
        hideLoader();
        this.recyclerViewContainer.setVisibility(8);
        OppErrorViewBuilder.Builder builder = new OppErrorViewBuilder.Builder();
        builder.icon(OppErrorViewBuilder.AlertIcon.DINNING);
        builder.message(getString(R.string.opp_dine_rnp_entitlement_redemption_error_text));
        builder.retryButtonText(getString(R.string.opp_dine_rnp_entitlement_redemption_error_btn_text));
        builder.retryButtonAction(new Function0() { // from class: com.disney.wdpro.opp.dine.review.g
            public final Object invoke() {
                return this.a.lambda$showEntitlementRedemptionError$2();
            }
        });
        this.oppErrorView.setVisibility(0);
        this.oppErrorView.display(builder.build());
        ((OPPBaseFragment) this).activityActions.setHeaderTitle(getString(R.string.opp_dine_rnp_entitlement_redemption_error_header_text));
        ((OPPBaseFragment) this).activityActions.blockBackPress(true);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showErrorBannerFailToProcessCard(String str) {
        ((OPPBaseFragment) this).activityActions.showErrorBanner(str, getString(R.string.opp_dine_err_banner_something_wrong_title_text), BANNER_TAG, com.disney.wdpro.support.dialog.c.c.TRANSACTIONAL, false, (ErrorBannerFragment.d) null);
    }

    public void showErrorView(String str, String str2) {
        hideLoader();
        this.recyclerViewContainer.setVisibility(8);
        OppErrorViewBuilder.Builder builder = new OppErrorViewBuilder.Builder();
        builder.icon(OppErrorViewBuilder.AlertIcon.WARNING);
        builder.header(str);
        builder.message(str2);
        this.oppErrorView.setVisibility(0);
        this.oppErrorView.display(builder.build());
    }

    public void showMissingFieldsError() {
        hideLoader();
        this.recyclerViewContainer.setVisibility(8);
        OppErrorViewBuilder.Builder builderMessage = new OppErrorViewBuilder.Builder().icon(OppErrorViewBuilder.AlertIcon.DINNING).header(getString(R.string.opp_dine_order_detail_mobile_ordering_unavailable)).message(getString(R.string.opp_list_no_results_subtitle));
        this.oppErrorView.setVisibility(0);
        this.oppErrorView.display(builderMessage.build());
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showMyOrdersWithErrorMessage(String str) {
        this.listener.goToMyOrdersFromReviewAndPurchaseWithErrorMessage(str);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showOrderDetails(OppOrder oppOrder, boolean z) {
        ((OPPBaseFragment) this).activityActions.disableConfirmPanel();
        this.showAnimationToOrderDetail = true;
        this.listener.showPlacedOrderDetails(oppOrder, z);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showOrderTotalError() {
        hideLoader();
        this.recyclerViewContainer.setVisibility(8);
        OppErrorViewBuilder.Builder builder = new OppErrorViewBuilder.Builder();
        builder.icon(OppErrorViewBuilder.AlertIcon.WARNING);
        builder.header(getString(R.string.opp_dine_error_view_title_text));
        builder.message(getString(R.string.opp_dine_error_view_subtitle_text));
        builder.retryButtonText(getString(R.string.opp_dine_payment_sheet_error_message_button));
        builder.retryButtonAction(new Function0() { // from class: com.disney.wdpro.opp.dine.review.b
            public final Object invoke() {
                return this.a.lambda$showOrderTotalError$1();
            }
        });
        this.oppErrorView.setVisibility(0);
        this.oppErrorView.display(builder.build());
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showPaymentSheetError(int i, boolean z) {
        this.paymentFragmentContainer.setVisibility(8);
        this.adapterCoordinator.showPaymentSheetInitializationError(new PaymentSheetErrorMessageDA.PaymentSheetErrorRecyclerModel(i, z));
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showPlaceOrderInProgressLoader() {
        disableScreenNavigationActions();
        this.loader.setMessage(this.placeOrderLoaderText);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void showSipAndSavorLearnMore() {
        this.listener.showSipAndSavorLearnMore();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updateCurrentPromotionsLinkLabel(com.disney.wdpro.fnb.commons.adapter.b bVar) {
        this.adapterCoordinator.updateCurrentPromotionsLabel(bVar);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updateDiscountFaqLabel(com.disney.wdpro.fnb.commons.adapter.b bVar) {
        this.adapterCoordinator.updateDiscountFaqLabel(bVar);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updateFooterView(ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel) {
        this.adapterCoordinator.updateFooter(reviewAndPurchaseFooterRecyclerModel);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updatePackagingOptions(PackagingOptionsRecyclerModel packagingOptionsRecyclerModel) {
        this.adapterCoordinator.updatePackagingOptions(packagingOptionsRecyclerModel);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updatePromoCodeSection(PromoCodesRecyclerModel promoCodesRecyclerModel) {
        this.adapterCoordinator.updatePromoCodeSection(promoCodesRecyclerModel);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updatePromoItems() {
        this.adapterCoordinator.updatePromoItemSection();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchaseView
    public void updateReviewAndPurchaseDetails(ReviewAndPurchaseViewModel reviewAndPurchaseViewModel) {
        setReviewAndPurchaseModelAndNotify(reviewAndPurchaseViewModel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ReviewAndPurchasePresenter createPresenter() {
        return this.listener.getReviewAndPurchaseSubComponent().getReviewAndPurchasePresenter();
    }

    public void displayErrorBanner(String str, boolean z, ErrorBannerFragment.d dVar, String str2) {
        ((OPPBaseFragment) this).activityActions.showErrorBanner(str, str2, BANNER_TAG, com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR, z, dVar);
    }
}
