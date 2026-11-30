package com.disney.wdpro.commercecheckout.ui.fragments;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsManagerFactory;
import com.disney.wdpro.commercecheckout.analytics.PaymentsAnalytics;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.config.FastPassCtaAction;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.PaymentWidgetListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.SessionProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.providers.ChatInformationProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.CommerceListenerHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.PermissionResultHandler;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ReviewAndPurchasePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.GeneralView;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView;
import com.disney.wdpro.commercecheckout.ui.views.ForceScrollableScrollView;
import com.disney.wdpro.commercecheckout.ui.views.LoaderDialogFragment;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.font.URLSpanNoUnderline;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.common.collect.q1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ReviewAndPurchaseFragment extends CommerceFragment implements ReviewAndPurchaseView, CustomBackPressHandler, PaymentWidgetListener, PaymentsAnalytics, ChatInformationProvider {
    private static final int DELAY_MESSAGES = 5000;
    private static final String KEY_HAS_CHECKED_RESIDENCY_VALIDATION = "hasCheckedResidencyValidation";
    private static final String PAYMENT_FRAGMENT_TAG = "Payment";
    private static final int SIGNIN_REQUEST = 99;
    private static final String TAG = "ReviewAndPurchaseFragment";
    private ActivityResultListener activityResultListener;
    private AnalyticsConfiguration analyticsConfiguration;

    @Inject
    AnalyticsManagerFactory analyticsManagerFactory;
    private CheckoutConfig checkoutConfig;
    Map<CheckoutActivity.CommerceListenerId, CommerceListenerHandler> commerceListenerHandlers;
    private ErrorBannerFragment errorBannerFragment;
    private ExitCtaAction exitCtaAction;
    private FastPassCtaAction fastPassCtaAction;

    @Inject
    com.disney.wdpro.commons.monitor.l locationMonitor;
    private ViewGroup moduleViewContainer;
    private CheckoutNavigationHandler navigationHandler;
    private LoaderDialogFragment.ShowProgressOverlay overlayDialogCallback;
    private View overlayView;

    @Inject
    com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    PaymentWidgetHandler paymentWidgetHandler;

    @Inject
    protected ProfileConfiguration profileConfiguration;
    protected ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;
    private TextView purchaseCTA;
    private View purchaseCTATouchLayer;
    private boolean rePopulateDpayWidget;

    @Inject
    protected v reachabilityMonitor;
    private ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration;

    @Inject
    ReviewAndPurchasePresenter reviewAndPurchasePresenter;
    private ForceScrollableScrollView reviewAndPurchaseScrollView;
    private View rootView;
    private Error salesChatErrorInformation;
    private Handler handler = new Handler();
    private int verticalScroll = 0;

    public interface ActivityResultListener {
        void registerCommerceListenerHandlers(Map<CheckoutActivity.CommerceListenerId, CommerceListenerHandler> map);

        void registerPermissionResultHandlers(List<PermissionResultHandler> list);
    }

    private com.disney.wdpro.support.dialog.c.b buildErrorBanner(String str, ErrorBannerFragment.d dVar) {
        String str2 = "Go Back and Select a Different Date";
        int iIndexOf = str.indexOf("Go Back and Select a Different Date");
        SpannableString spannableString = new SpannableString(str);
        if (str.contains("Go Back and Select a Different Date")) {
            spannableString.setSpan(new URLSpanNoUnderline(str2) { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.9
                public void onClick(View view) {
                    ReviewAndPurchaseFragment.this.navigationHandler.finishCheckoutFlowFailure(CheckoutActivity.FINISHED_FROM_NO_AVAIL_CAPACITY);
                }
            }, iIndexOf, iIndexOf + 35, 33);
        }
        com.disney.wdpro.support.dialog.c.b bVarC = new com.disney.wdpro.support.dialog.c.b(spannableString, TAG, getActivity()).z().g().c(dVar);
        if (str.contains("Go Back and Select a Different Date")) {
            bVarC.h();
        }
        return bVarC;
    }

    private void displayErrorBanner(com.disney.wdpro.support.dialog.c.b bVar) {
        if (isErrorBannerDisplayed()) {
            return;
        }
        ErrorBannerFragment errorBannerFragmentF = bVar.f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), TAG);
    }

    private CheckoutNavigationHandler getNavigationHandler(r rVar) {
        if (rVar instanceof CheckoutNavigationHandler) {
            return getActivity();
        }
        throw new ClassCastException("The activity must implement " + CheckoutNavigationHandler.class.getSimpleName());
    }

    private String getSessionId(r rVar) {
        if (rVar instanceof SessionProvider) {
            return ((SessionProvider) rVar).getSessionId();
        }
        throw new ClassCastException("The activity must implement " + SessionProvider.class.getSimpleName());
    }

    private boolean isErrorBannerDisplayed() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        return errorBannerFragment != null && errorBannerFragment.isAdded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPurchaseCTAOpacityLayerAction$2(View view) {
        this.reviewAndPurchasePresenter.showDisableModuleError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPurchaseCtaTextAndAction$1(View view) {
        this.reviewAndPurchasePresenter.onPurchaseClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCancelAlertDialog$3(DialogInterface dialogInterface, int i) {
        this.navigationHandler.finishCheckoutFlowFailure();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCancelAlertDialog$4(DialogInterface dialogInterface, int i) {
        this.reviewAndPurchasePresenter.declineCancelDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateLoadingMessage$0(Iterator it) {
        this.overlayDialogCallback.updateProgressOverlayMessage((String) it.next());
        updateLoadingMessage(it);
    }

    public static ReviewAndPurchaseFragment newInstance(CheckoutConfig checkoutConfig, ExitCtaAction exitCtaAction, FastPassCtaAction fastPassCtaAction) {
        ReviewAndPurchaseFragment reviewAndPurchaseFragment = new ReviewAndPurchaseFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(CheckoutActivity.CHECKOUT_CONFIG, checkoutConfig);
        bundle.putParcelable(CheckoutActivity.EXIT_CTA_ACTION, exitCtaAction);
        bundle.putParcelable(CheckoutActivity.FASTPASS_CTA_ACTION, fastPassCtaAction);
        reviewAndPurchaseFragment.setArguments(bundle);
        return reviewAndPurchaseFragment;
    }

    private void setPurchaseCTAOpacityLayerAction() {
        this.purchaseCTATouchLayer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setPurchaseCTAOpacityLayerAction$2(view);
            }
        });
    }

    private void setPurchaseCtaTextAndAction() {
        this.purchaseCTA.setText(this.reviewAndPurchasePresenter.getPurchaseButtonText());
        AccessibilityUtils.addButtonSuffix(this.purchaseCTA, this.reviewAndPurchasePresenter.getPurchaseButtonText());
        this.purchaseCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setPurchaseCtaTextAndAction$1(view);
            }
        });
    }

    private void updateLoadingMessage(final Iterator<String> it) {
        if (it.hasNext()) {
            this.handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateLoadingMessage$0(it);
                }
            }, 5000L);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler
    public boolean customBackHandling() {
        if (this.checkoutConfig.getReviewAndPurchaseConfiguration().isBackButtonHandlingEnabled()) {
            this.reviewAndPurchasePresenter.onCancelCheckout();
            return true;
        }
        this.navigationHandler.finishCheckoutBackHandling();
        return true;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void disablePurchaseCTA() {
        this.purchaseCTA.setBackgroundColor(getResources().getColor(R.color.green_inactive));
        this.purchaseCTA.setEnabled(false);
        if (!this.checkoutConfig.getReviewAndPurchaseConfiguration().withHiddenPurchaseButton()) {
            this.purchaseCTATouchLayer.setVisibility(0);
        }
        this.reviewAndPurchasePresenter.setPurchaseCTAActive(false);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void enablePurchaseCTA() {
        this.purchaseCTA.setBackgroundColor(getResources().getColor(R.color.green));
        this.purchaseCTA.setEnabled(true);
        this.purchaseCTATouchLayer.setVisibility(8);
        this.reviewAndPurchasePresenter.setPurchaseCTAActive(true);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsLinkCategory() {
        return this.analyticsConfiguration.getLinkCategory();
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsPageDetailName() {
        return com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.PAGE_DETAIL_REVIEW_AND_PURCHASE;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.providers.ChatInformationProvider
    @NotNull
    public String getChatInformation() {
        return this.reviewAndPurchasePresenter.getCartInformation();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return this.reviewAndPurchasePresenter.getHeaderTitle();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void hideProcessLoader() {
        stopVistaRadialLoader();
        setVistaRadialLoaderVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void hideProgressOverlay() {
        this.handler.removeMessages(0);
        this.overlayView.setVisibility(8);
        this.overlayDialogCallback.hideProgressOverlay();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void navigateToConfirmationScreen(String str, String str2) {
        this.navigationHandler.navigateToConfirmationScreen(str, this.checkoutConfig, this.exitCtaAction, this.fastPassCtaAction, str2);
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.commerceListenerHandlers = q1.t();
        CheckoutNavigationHandler activity = getActivity();
        try {
            this.navigationHandler = activity;
            try {
                ActivityResultListener activityResultListener = (ActivityResultListener) activity;
                this.activityResultListener = activityResultListener;
                activityResultListener.registerCommerceListenerHandlers(this.commerceListenerHandlers);
                try {
                    this.overlayDialogCallback = (LoaderDialogFragment.ShowProgressOverlay) activity;
                    this.profileNavEntriesBuilderProvider = this.profileConfiguration.getProfileNavEntriesBuilderProvider();
                    this.reviewAndPurchasePresenter.init(getSessionId(activity), this.analyticsManagerFactory.getManagerAnalyticsManager(this.analyticsHelper, this.analyticsConfiguration, getClass().getSimpleName(), this.checkoutConfig.getCheckoutBody(), this.crashHelper, this.locationMonitor), this.checkoutConfig, getNavigationHandler(getActivity()), this);
                    for (ReviewAndPurchaseBaseView reviewAndPurchaseBaseView : this.reviewAndPurchasePresenter.getModuleViewList()) {
                        if (reviewAndPurchaseBaseView instanceof GeneralView) {
                            reviewAndPurchaseBaseView.inflate((ViewGroup) this.rootView);
                        } else {
                            reviewAndPurchaseBaseView.inflate(this.moduleViewContainer);
                        }
                    }
                    if (this.checkoutConfig.getReviewAndPurchaseConfiguration().withHiddenPurchaseButton()) {
                        this.purchaseCTA.setVisibility(8);
                        this.purchaseCTATouchLayer.setVisibility(8);
                    }
                    setScreenTitle();
                    setPurchaseCtaTextAndAction();
                    setPurchaseCTAOpacityLayerAction();
                } catch (ClassCastException unused) {
                    throw new ClassCastException(activity.toString() + " must implement ShowProgressOverlay");
                }
            } catch (ClassCastException unused2) {
                throw new ClassCastException(activity.toString() + " must implement ActivityResultListener");
            }
        } catch (ClassCastException unused3) {
            throw new ClassCastException(activity.toString() + " must implement " + CheckoutNavigationHandler.class.getSimpleName());
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == SIGNIN_REQUEST || i == 300 || i == 626 || i == 828 || i == 929) {
            this.reviewAndPurchasePresenter.isInResetState(false);
        } else if (i == 1822) {
            this.reviewAndPurchasePresenter.isInResetState(false);
            if (i2 == -1 && intent.hasExtra("ResidencyVerificationResponse")) {
                this.reviewAndPurchasePresenter.onIdMeResponse(intent.getSerializableExtra("ResidencyVerificationResponse").getStatus());
            } else {
                customBackHandling();
            }
        } else if (i == 1971 || i == 2319) {
            this.reviewAndPurchasePresenter.isInResetState(false);
        }
        if (i2 == -1 || i2 == 0 || i2 == 626 || i2 == 828 || i2 == 929 || i2 == 1971 || i2 == 2319) {
            this.reviewAndPurchasePresenter.isInResetState(false);
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(CheckoutActivity.CHECKOUT_CONFIG)) {
            CheckoutConfig checkoutConfig = (CheckoutConfig) arguments.getSerializable(CheckoutActivity.CHECKOUT_CONFIG);
            this.checkoutConfig = checkoutConfig;
            this.analyticsConfiguration = checkoutConfig.getAnalyticsConfiguration();
            this.reviewAndPurchaseConfiguration = this.checkoutConfig.getReviewAndPurchaseConfiguration();
            this.exitCtaAction = (ExitCtaAction) arguments.getParcelable(CheckoutActivity.EXIT_CTA_ACTION);
            this.fastPassCtaAction = (FastPassCtaAction) arguments.getParcelable(CheckoutActivity.FASTPASS_CTA_ACTION);
        }
        if (bundle != null) {
            this.reviewAndPurchasePresenter.setHasCheckedResidencyValidation(bundle.getBoolean(KEY_HAS_CHECKED_RESIDENCY_VALIDATION));
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_review_and_purchase, viewGroup, false);
        this.rootView = viewInflate;
        this.purchaseCTA = (TextView) viewInflate.findViewById(R.id.btn_purchase);
        this.overlayView = this.rootView.findViewById(R.id.loader_overlay);
        this.moduleViewContainer = (ViewGroup) this.rootView.findViewById(R.id.module_view_container);
        this.reviewAndPurchaseScrollView = (ForceScrollableScrollView) this.rootView.findViewById(R.id.scroll_view_review_and_purchase);
        this.purchaseCTATouchLayer = this.rootView.findViewById(R.id.view_btn_purchase_disabled_touch_layer);
        int i = this.verticalScroll;
        if (i != 0) {
            this.reviewAndPurchaseScrollView.setVerticalScroll(i);
        }
        setupRadialLoader((VistaRadialLoader) this.rootView.findViewById(R.id.radial_vista_loader), "LoadingView", getClass().getSimpleName());
        updateVistaRadialLaoderLabel(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.LOADING_MESSAGE));
        return this.rootView;
    }

    public void onDestroy() {
        super.onDestroy();
        this.reviewAndPurchasePresenter.destroy();
    }

    public void onDetach() {
        super.onDetach();
    }

    public void onNavigateToSalesChatScreen() {
        this.reviewAndPurchasePresenter.isSalesChatActive(true);
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        this.reviewAndPurchasePresenter.detachView();
        this.reachabilityMonitor.A();
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.PaymentsAnalytics
    public void onPaymentsAnalyticsEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        this.reviewAndPurchasePresenter.handlePaymentsAnalyticsEvent(paymentsAnalyticsEvent);
        this.rePopulateDpayWidget = false;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.PaymentWidgetListener
    public void onReadyToProcessWidgetFragment(FraudParameter[] fraudParameterArr) {
        PaymentFragment paymentFragmentO0 = getParentFragmentManager().o0(PAYMENT_FRAGMENT_TAG);
        if (paymentFragmentO0 != null) {
            if (fraudParameterArr == null || fraudParameterArr.length <= 0) {
                paymentFragmentO0.processCards(new FraudParameter[0]);
            } else {
                paymentFragmentO0.processCards(fraudParameterArr);
            }
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        if (this.reviewAndPurchasePresenter.isBrowserActive()) {
            this.rePopulateDpayWidget = false;
        }
        this.reviewAndPurchasePresenter.attachView((ReviewAndPurchaseView) this);
        this.paymentWidgetHandler.initWidget(this.rePopulateDpayWidget);
        this.rePopulateDpayWidget = true;
        this.reachabilityMonitor.z();
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(Bundle bundle) {
        if (isAdded()) {
            this.reviewAndPurchasePresenter.isInResetState(true);
        }
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(KEY_HAS_CHECKED_RESIDENCY_VALIDATION, this.reviewAndPurchasePresenter.isHasCheckedResidencyValidation());
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        super.onStop();
        ForceScrollableScrollView forceScrollableScrollView = this.reviewAndPurchaseScrollView;
        if (forceScrollableScrollView != null) {
            this.verticalScroll = forceScrollableScrollView.getScrollY();
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.PaymentWidgetListener
    public void populatePaymentWidgetFragment(String str, String str2, String str3, String str4, int i) {
        try {
            getParentFragmentManager().r().w(i, PaymentFragment.newInstance(str, str2, str3, str4, false, false, PaymentDisplayType.HYPERION, false, com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.NUMBER_ONE, (DpayAnalyticsService) null, true), PAYMENT_FRAGMENT_TAG).k();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void reloadData() {
        if (this.overlayView.getVisibility() == 8) {
            this.reviewAndPurchasePresenter.reloadData();
            this.paymentWidgetHandler.initWidget(this.rePopulateDpayWidget);
            this.rePopulateDpayWidget = true;
        }
    }

    public void setRePopulateDpayWidget(boolean z) {
        this.rePopulateDpayWidget = z;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void setSubmitChangesButtonText(String str) {
        this.purchaseCTA.setText(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showCancelAlertDialog(String str, String str2, String str3, String str4) {
        new com.disney.wdpro.support.dialog.h.a(getContext()).k(str4).f(str).j(str2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.lambda$showCancelAlertDialog$3(dialogInterface, i);
            }
        }).g(str3, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.lambda$showCancelAlertDialog$4(dialogInterface, i);
            }
        }).l();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showConnectivityErrorBanner() {
        if (isErrorBannerDisplayed()) {
            this.errorBannerFragment.dismiss();
        }
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.j(getActivity()).g().f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), TAG);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showCreateOrderErrorBanner() {
        if (isErrorBannerDisplayed()) {
            return;
        }
        if (!this.reviewAndPurchasePresenter.isServiceReachable()) {
            showConnectivityErrorBanner();
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.4
            public void onErrorBannerDismiss(String str) {
                try {
                    ReviewAndPurchaseFragment.this.navigationHandler.finishCheckoutFlowFailure();
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                }
            }

            public void onErrorBannerRetry(String str) {
                ReviewAndPurchaseFragment.this.reviewAndPurchasePresenter.reloadData();
            }
        };
        boolean z = this.checkoutConfig.getCheckoutBody() instanceof AnnualPassesCheckoutBody;
        ReviewAndPurchasePresenter reviewAndPurchasePresenter = this.reviewAndPurchasePresenter;
        String accessibilityErrorPrefix = AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), (z ? this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE) : this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE)).replace("[number]", z ? reviewAndPurchasePresenter.getAPSupportPhone() : reviewAndPurchasePresenter.getTicketSalesSupportPhone()), getContext());
        com.disney.wdpro.support.dialog.c.b bVarC = com.disney.wdpro.support.dialog.c.g(accessibilityErrorPrefix, getActivity()).g().c(dVar);
        if (this.checkoutConfig.getReviewAndPurchaseConfiguration().withErrorBannerRetryButton()) {
            bVarC.B();
        }
        ErrorBannerFragment errorBannerFragmentF = bVarC.f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), TAG);
        this.salesChatErrorInformation = new Error(accessibilityErrorPrefix);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showCreateOrderErrorBannerNoRetry() {
        if (isErrorBannerDisplayed()) {
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.5
            public void onErrorBannerDismiss(String str) {
                try {
                    ReviewAndPurchaseFragment.this.navigationHandler.finishCheckoutFlowFailure();
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                }
            }

            public void onErrorBannerRetry(String str) {
            }
        };
        boolean z = this.checkoutConfig.getCheckoutBody() instanceof AnnualPassesCheckoutBody;
        ReviewAndPurchasePresenter reviewAndPurchasePresenter = this.reviewAndPurchasePresenter;
        String accessibilityErrorPrefix = AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), (z ? this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE) : this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE)).replace("[number]", z ? reviewAndPurchasePresenter.getAPSupportPhone() : reviewAndPurchasePresenter.getTicketSalesSupportPhone()), getContext());
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.g(accessibilityErrorPrefix, getActivity()).g().c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), TAG);
        this.salesChatErrorInformation = new Error(accessibilityErrorPrefix);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showExpressCheckoutErrorBanner(String str) {
        displayErrorBanner(buildErrorBanner(str, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.7
            public void onErrorBannerDismiss(String str2) {
                ReviewAndPurchaseFragment.this.reviewAndPurchasePresenter.onCreateOrderErrorBannerDismiss();
            }

            public void onErrorBannerRetry(String str2) {
            }
        }));
        this.salesChatErrorInformation = new Error(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showExpressCheckoutErrorBannerAndFinishFlow(String str) {
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.8
            public void onErrorBannerDismiss(String str2) {
                ReviewAndPurchaseFragment.this.navigationHandler.finishCheckoutFlowFailure(CheckoutActivity.FINISHED_FROM_RESET_FLOW);
            }

            public void onErrorBannerRetry(String str2) {
            }
        };
        String accessibilityErrorPrefix = AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), str, getContext());
        displayErrorBanner(buildErrorBanner(accessibilityErrorPrefix, dVar).v());
        this.salesChatErrorInformation = new Error(accessibilityErrorPrefix);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showGenericErrorBanner(String str) {
        if (isErrorBannerDisplayed()) {
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.2
            public void onErrorBannerDismiss(String str2) {
                ReviewAndPurchaseFragment.this.reviewAndPurchasePresenter.onCreateOrderErrorBannerDismiss();
            }

            public void onErrorBannerRetry(String str2) {
            }
        };
        String accessibilityErrorPrefix = AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), str, getContext());
        String str2 = "Go Back and Select a Different Date";
        int iIndexOf = accessibilityErrorPrefix.indexOf("Go Back and Select a Different Date");
        SpannableString spannableString = new SpannableString(accessibilityErrorPrefix);
        if (accessibilityErrorPrefix.contains("Go Back and Select a Different Date")) {
            spannableString.setSpan(new URLSpanNoUnderline(str2) { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.3
                public void onClick(View view) {
                    ReviewAndPurchaseFragment.this.navigationHandler.finishCheckoutFlowFailure(CheckoutActivity.FINISHED_FROM_NO_AVAIL_CAPACITY);
                }
            }, iIndexOf, iIndexOf + 35, 33);
        }
        String str3 = TAG;
        com.disney.wdpro.support.dialog.c.b bVarW = new com.disney.wdpro.support.dialog.c.b(spannableString, str3, getActivity()).g().c(dVar).w(com.disney.wdpro.support.dialog.c.a.ERROR);
        if (accessibilityErrorPrefix.contains("Go Back and Select a Different Date")) {
            bVarW.h();
        }
        ErrorBannerFragment errorBannerFragmentF = bVarW.f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), str3);
        this.salesChatErrorInformation = new Error(accessibilityErrorPrefix);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showOutOfTimeErrorBanner() {
        if (this.overlayView.isShown()) {
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.1
            public void onErrorBannerDismiss(String str) {
                ReviewAndPurchaseFragment.this.navigationHandler.finishCheckoutFlowFailure();
            }

            public void onErrorBannerRetry(String str) {
            }
        };
        String checkoutDefault = this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.TIMEOUT_ERROR_MESSAGE);
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.g(checkoutDefault, getActivity()).C(AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.TIMEOUT_ERROR_TITLE), getContext())).g().z().v().c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), TAG);
        this.salesChatErrorInformation = new Error(checkoutDefault);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showProcessLoader() {
        startVistaRadialLoader();
        setVistaRadialLoaderVisibility(0);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showProgressOverlay(Iterator<String> it) {
        if (this.overlayView.getVisibility() == 8) {
            this.overlayView.setVisibility(0);
            this.overlayDialogCallback.showProgressOverlay(it.next());
            updateLoadingMessage(it);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void showUnderAgeErrorBanner() {
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.6
            public void onErrorBannerDismiss(String str) {
                if (ReviewAndPurchaseFragment.this.getActivity() != null) {
                    ReviewAndPurchaseFragment.this.navigationHandler.navigateOneStepBack();
                }
            }

            public void onErrorBannerRetry(String str) {
            }
        };
        String linkCategory = this.checkoutConfig.getAnalyticsConfiguration().getLinkCategory();
        String checkoutDefault = this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.UNDERAGE_ERROR_MESSAGE);
        if ("APSales".equals(linkCategory) || "APRenewal".equals(linkCategory) || "APUpgrade".equals(linkCategory)) {
            checkoutDefault = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.UNDERAGE_ERROR_MESSAGE);
        }
        String accessibilityErrorPrefix = AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), checkoutDefault, getContext());
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.g(accessibilityErrorPrefix, getActivity()).g().c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), TAG);
        this.salesChatErrorInformation = new Error(accessibilityErrorPrefix);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void startFLValidationFlow() {
        this.navigationHandler.navigateToFlResidencyValidation(this.profileNavEntriesBuilderProvider.getResidencyVerificationNavigationEntry(getContext()));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView
    public void updatePurchaseCTAAccessibility(boolean z) {
        this.purchaseCTATouchLayer.setContentDescription(this.checkoutResourceManager.getCheckoutDefault(z ? CheckoutCouchbaseConstants.PURCHASE_BUTTON_DISABLED_ACCESSIBILITY : CheckoutCouchbaseConstants.PURCHASE_BUTTON_DISABLED_NO_SECURITY_CODE_ACCESSIBILITY));
    }
}
