package com.disney.wdpro.secommerce.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commercecheckout.analytics.managers.CommonAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.DlrCommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.WdwCommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.disney.wdpro.queueit.e;
import com.disney.wdpro.queueit.h;
import com.disney.wdpro.queueit.i;
import com.disney.wdpro.queueit.m;
import com.disney.wdpro.queueit.n;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.analytics.TrackActions;
import com.disney.wdpro.secommerce.analytics.TrackStates;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponentProvider;
import com.disney.wdpro.secommerce.mvp.presenters.SpecialEventsTicketPresenter;
import com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView;
import com.disney.wdpro.secommerce.ui.fragments.ImportantDetailsFragment;
import com.disney.wdpro.secommerce.ui.fragments.LearnMoreFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment;
import com.disney.wdpro.secommerce.ui.fragments.providers.ChatInformationProvider;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.util.EntitlementErrorHelper;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.LoaderReportModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderTextModel;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventTicketsActivity extends f implements SpecialEventCommerceBaseFragment.NavigationListener, SpecialEventTicketsListingFragment.NavigationListener, SpecialEventsConfigurationFragment.NavigationListener, SpecialEventDisableFeatureFragment.NavigationListener, SpecialEventsTicketView {
    private static final int CHECKOUT_CODE = 90;
    private static final String TAG = "SpecialEventTicketsActivity";

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    protected CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private AnimatedFloatingButton chatCTA;

    @Inject
    protected CommerceCheckoutEnvironment commerceCheckoutEnvironment;

    @Inject
    protected CommerceHybridConfiguration commerceHybridConfiguration;
    private CommonAnalyticsManager commonAnalyticsManager;
    private ErrorBannerFragment errorBannerFragment;
    private LinearLayout errorLoader;
    private String eventNameAcronym;

    @Inject
    protected GlobalResourceManager globalResourceManager;

    @Inject
    protected com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager hybridGlobalResourceManager;
    private boolean isOnQueueCompleteInvoked;
    private boolean isQueueItOpened;
    private LinearLayout loader;
    private h queueItEngine;

    @Inject
    protected RemoteConfiguration remoteConfiguration;

    @Inject
    protected SpecialEventCommerceConfiguration specialEventCommerceConfiguration;

    @Inject
    protected SpecialEventCommerceDataManager specialEventCommerceDataManager;

    @Inject
    protected SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;

    @Inject
    protected SpecialEventsTicketPresenter specialEventsTicketPresenter;

    @Inject
    protected UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper;
    private VistaRadialLoader vistaRadialLoader;

    /* JADX INFO: renamed from: com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity$3, reason: invalid class name */
    class AnonymousClass3 extends m {
        final /* synthetic */ String val$productType;

        AnonymousClass3(String str) {
            this.val$productType = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onQueueViewWillOpen$0(String str, List list) {
            SpecialEventTicketsActivity.this.trackWaitingRoomState(str, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onQueueViewWillOpen$1(final String str) {
            final List<String> userAffiliationList = SpecialEventTicketsActivity.this.specialEventCommerceDataManager.getUserAffiliationList(false);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.secommerce.ui.activities.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onQueueViewWillOpen$0(str, userAffiliationList);
                }
            });
        }

        protected void onError(com.disney.wdpro.queueit.a aVar, String str) {
            SpecialEventTicketsActivity.this.onQueueComplete();
        }

        protected void onQueueActivityClosed() {
            String str;
            if (!SpecialEventTicketsActivity.this.isOnQueueCompleteInvoked && ((str = this.val$productType) == null || str.equals(SpecialEventCommerceConstants.LISTING))) {
                SpecialEventTicketsActivity.this.finish();
            }
            SpecialEventTicketsActivity.this.isOnQueueCompleteInvoked = false;
            SpecialEventTicketsActivity.this.isQueueItOpened = false;
        }

        protected void onQueueDisabled(e eVar) {
            eVar.a();
            SpecialEventTicketsActivity.this.onQueueComplete();
        }

        public void onQueueItUnavailable() {
            SpecialEventTicketsActivity.this.onQueueComplete();
        }

        public void onQueuePassed(n nVar) {
            nVar.a();
            SpecialEventTicketsActivity.this.onQueueComplete();
        }

        public void onQueueViewWillOpen() {
            SpecialEventTicketsActivity.this.isQueueItOpened = true;
            if (SpecialEventTicketsActivity.this.specialEventCommerceDataManager.getUserAffiliationContextData().isEmpty()) {
                final String str = this.val$productType;
                new Thread(new Runnable() { // from class: com.disney.wdpro.secommerce.ui.activities.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onQueueViewWillOpen$1(str);
                    }
                }).start();
            } else {
                SpecialEventTicketsActivity specialEventTicketsActivity = SpecialEventTicketsActivity.this;
                specialEventTicketsActivity.trackWaitingRoomState(this.val$productType, specialEventTicketsActivity.specialEventCommerceDataManager.getUserAffiliationContextData());
            }
        }

        protected void onSessionRestart(h hVar) {
            try {
                hVar.e(SpecialEventTicketsActivity.this);
            } catch (i unused) {
                Toast.makeText((Context) SpecialEventTicketsActivity.this, (CharSequence) "Please try again.", 1).show();
            }
        }

        public void onUserExited() {
        }

        public void onWebViewClosed() {
        }
    }

    private void bounceChatButton() {
        if (this.chatCTA == null || !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)) {
            return;
        }
        this.chatCTA.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CheckoutConfig buildCheckoutConfig(CheckoutBody checkoutBody) {
        return new CheckoutConfig.Builder().setSellableOnDate(this.specialEventCommerceConfiguration.getTicketSalesSellableDate()).setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration()).setConfirmationConfiguration(getConfirmationConfiguration()).setAnalyticsConfiguration(getAnalyticsConfiguration()).setCheckoutBody(checkoutBody).setCommerceCheckoutResourceProvider((this.specialEventCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(this) : DlrCommerceCheckoutResourceProvider.getCommerceResourceProvider(this)).setReviewAndPurchaseTitle(getString(R.string.se_confirm_and_purchase_header)).setPurchaseButtonText(getString(R.string.se_purchase_cta)).setDirtyWordErrorMessage(getString(R.string.se_dirty_word_found_error_message)).setAssignTicketTitleText(getString(R.string.se_assign_ticket_title_text)).setSummaryModulePricePerAgeGroupQuantifierText(getString(R.string.se_tickets_age_group_quantifier_text)).setCreditCardDescription(getString(R.string.se_commerce_checkout_credit_card_description)).setCvvHint(getString(R.string.se_commerce_checkout_CVV_hint)).setImportantDetailsHeader(getString(R.string.special_event_important_details_title)).setCongratulationsText(getString(R.string.se_confirmation_congratulations_body)).setCongratulationsSubheader(getString(R.string.se_confirmation_congratulations_code)).setTotalDuePriceCurrencySubtext(getString(R.string.se_prices_are_in_usd), getString(R.string.se_accessibility_prices_are_in_usd)).setTotalDuePriceWarningSubtext(getString(R.string.se_tickets_not_refundable_text)).setPriceAndPaymentInfoCreditCard(getString(R.string.se_confirmation_price_payment_credit_card_info)).setPriceAndPaymentInfoOrderDate(getString(R.string.se_confirmation_price_payment_order_date)).setPriceAndPaymentInfoFirstValidTicketDate("").setUsabilityDescription(getString(R.string.se_commerce_confirmation_usability_description)).setUsabilityAdvice("").setConfirmationExitCTADescription(getString(R.string.se_confirmation_exit_cta_description)).setShowTicketBrickAgeGroup(true).setShowDeliveryMethodDescription(true).setConfirmationFinePrintDeltaDefault(false).build()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ExitCtaAction buildExitCtaAction() {
        return new ExitCtaAction.Builder().setIconResource(R.drawable.barcodescan).setText(getString(R.string.se_confirmation_exit_cta_title)).setNavigationEntry(this.specialEventCommerceConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics(TrackActions.SE_EXIT_CTA_ACTION).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent createCheckoutIntent(CheckoutBody checkoutBody) {
        return new CheckoutLauncher(this, buildCheckoutConfig(checkoutBody), buildExitCtaAction()).buildCheckoutIntent();
    }

    public static Intent createIntent(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SpecialEventTicketsActivity.class);
        if (!y.b(str)) {
            intent.putExtra(SpecialEventCommerceConstants.KEY_PRODUCT_TYPE, str);
        }
        intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
        return intent;
    }

    private Bundle generateSalesChatSharedInformation() {
        com.disney.wdpro.commons.f fVar = (SpecialEventCommerceBaseFragment) getSupportFragmentManager().n0(R.id.fragment_container);
        Bundle bundle = new Bundle();
        bundle.putBoolean("permissionsExtension", true);
        bundle.putBoolean("LiveChatTileExtension", true);
        Error salesChatErrorInformation = fVar instanceof ChatInformationProvider ? ((ChatInformationProvider) fVar).getSalesChatErrorInformation() : null;
        if (salesChatErrorInformation != null) {
            bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo(TrackStates.SPECIAL_EVENTS_LIST_STEM, salesChatErrorInformation));
        } else {
            bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo(TrackStates.SPECIAL_EVENTS_LIST_STEM));
        }
        bundle.putLong("campaignId", this.commerceCheckoutEnvironment.getSalesChatCampaignId());
        bundle.putLong("engagementId", this.commerceCheckoutEnvironment.getSalesChatSpecialEventsEngagementId());
        return bundle;
    }

    private AnalyticsConfiguration getAnalyticsConfiguration() {
        String str = this.eventNameAcronym;
        return new AnalyticsConfiguration(AnalyticsContextData.getLinkCategoryCheckoutConfirmation(str != null ? str.toUpperCase() : "").getValue(), String.format(TrackStates.SPECIAL_EVENTS_PURCHASE_CONFIRMATION_STEM, this.eventNameAcronym), this.specialEventCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
    }

    private ConfirmationConfiguration getConfirmationConfiguration() {
        ConfirmationConfiguration.Builder builderAddSection = new ConfirmationConfiguration.Builder().withResetEntryPoint().addSection(ConfirmationPresenterSection.TICKET_BRICK);
        ConfirmationPresenterSection confirmationPresenterSection = ConfirmationPresenterSection.ORDER_PENDING;
        ConfirmationConfiguration.Builder builderAddSection2 = builderAddSection.addSection(confirmationPresenterSection).addSection(ConfirmationPresenterSection.CONGRATULATIONS).addSection(ConfirmationPresenterSection.USABILITY_INFO).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.CONFIRMATION_EXIT_CTA);
        ConfirmationPresenterSection confirmationPresenterSection2 = ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO;
        ConfirmationConfiguration.Builder builderAddSection3 = builderAddSection2.addSection(confirmationPresenterSection2);
        ConfirmationPresenterSection confirmationPresenterSection3 = ConfirmationPresenterSection.FINE_PRINT;
        return builderAddSection3.addSection(confirmationPresenterSection3).addPendingOrderSection(confirmationPresenterSection).addPendingOrderSection(ConfirmationPresenterSection.TICKET_PENDING_SUMMARY_BRICK).addPendingOrderSection(confirmationPresenterSection2).addPendingOrderSection(ConfirmationPresenterSection.CONFIRMATION_IMPORTANT_DETAILS).addPendingOrderSection(confirmationPresenterSection3).build();
    }

    private String getPageDetailName() {
        Fragment fragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (fragmentN0 instanceof SpecialEventTicketsListingFragment) {
            return AnalyticsContextData.SE_DETAIL_PAGE_LISTING;
        }
        return fragmentN0 instanceof SpecialEventsConfigurationFragment ? AnalyticsContextData.SE_DETAIL_PAGE_CONFIGURATION : "";
    }

    private ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration() {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResetFlowEnabled().withErrorBannerRetryButton().withSalesChatButton(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)).addSection(ReviewAndPurchasePresenterSection.SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_GUEST);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.TOTAL);
        return builderAddSection.build();
    }

    private UniversalCheckoutAnalyticsConfiguration getUCAnalyticsConfiguration() {
        return new UniversalCheckoutAnalyticsConfiguration(AnalyticsContextData.getLinkCategoryCheckoutConfirmation(this.eventNameAcronym.toUpperCase()).getValue(), String.format(TrackStates.SPECIAL_EVENTS_PURCHASE_CONFIRMATION_STEM, this.eventNameAcronym));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        trackSalesChatClickAction();
        navigateToSalesChatScreen();
    }

    private void navigateToMarket() {
        String str;
        String str2;
        String str3 = this.specialEventCommerceConfiguration.getThemePark() == DisneyThemePark.DLR ? SpecialEventCommerceConstants.DLR_PARK_APP_PACKAGE_NAME : SpecialEventCommerceConstants.WDW_PARK_APP_PACKAGE_NAME;
        try {
            if (y.b(str3)) {
                str2 = SpecialEventCommerceConstants.MARKET_HOME_URL;
            } else {
                str2 = SpecialEventCommerceConstants.MARKET_ID_URL + str3;
            }
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str2))).m());
        } catch (ActivityNotFoundException unused) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            if (y.b(str3)) {
                str = SpecialEventCommerceConstants.PLAY_STORE_HOME_URL;
            } else {
                str = SpecialEventCommerceConstants.PLAY_STORE_ID_URL + str3;
            }
            cVar.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onQueueComplete() {
        this.isOnQueueCompleteInvoked = true;
        if (this.isQueueItOpened) {
            return;
        }
        this.specialEventsTicketPresenter.loadPage();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void resetFlow() throws NoWhenBranchMatchedException {
        getSupportFragmentManager().n1((String) null, 1);
        if (getSupportFragmentManager().n0(R.id.fragment_container) instanceof SpecialEventsConfigurationFragment) {
            navigateToSpecialEventTicketsListing();
        }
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

    private void trackSalesChatClickAction() {
        this.commonAnalyticsManager.trackSalesChatClickAction(new com.disney.wdpro.analytics.i(false).d(AnalyticsContextData.LINK_CATEGORY_SPECIAL_EVENTS_FLOW).d(AnalyticsContextData.getDetailPageName(getPageDetailName())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackWaitingRoomState(String str, List<String> list) {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.d(AnalyticsContextData.WAITING_ROOM_STATE, TAG, new com.disney.wdpro.analytics.i(false).d(AnalyticsContextData.getWaitingRoomFlowName()).d(AnalyticsContextData.getGuestSwid(((com.disney.wdpro.commons.d) this).authenticationManager.getUserSwid())).d(AnalyticsContextData.getDetailPageName(str)).d(AnalyticsContextData.getAffiliations(TextUtils.join(",", list))).d(AnalyticsContextData.getWaitingRoomStore()).f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.f
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.support.activities.f
    public int getLayoutResourceId() {
        return R.layout.activity_special_event_tickets;
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void hideErrorBanner() {
        this.errorLoader.setVisibility(8);
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        if (errorBannerFragment == null || errorBannerFragment.getContext() == null) {
            return;
        }
        this.errorBannerFragment.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void initializeQueueIt(String str) {
        this.isOnQueueCompleteInvoked = false;
        QueueItEngineOptions queueItEngineOptions = new QueueItEngineOptions();
        queueItEngineOptions.d(false);
        h hVar = new h(this, (String) this.remoteConfiguration.getAsType("waitingRoomCustomerId", String.class), this.specialEventsTicketPresenter.getWaitingRoomByProductTypeId(str), (String) null, (String) null, new AnonymousClass3(str), queueItEngineOptions);
        this.queueItEngine = hVar;
        try {
            hVar.e(this);
        } catch (i e) {
            e.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) "Please try again.", 1).show();
        }
    }

    protected boolean isErrorBannerDismissed() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        return errorBannerFragment == null || !errorBannerFragment.isAdded();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.NavigationListener
    public void navigateToBrowser(String str) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        navigateToBrowser(str, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment.NavigationListener
    public void navigateToConfigureTicketsPage(BrickItem brickItem, int i) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        this.specialEventsTicketPresenter.setProductType(brickItem.getEventID());
        this.specialEventsTicketPresenter.setBrickItem(brickItem);
        this.specialEventsTicketPresenter.setSelectedViewYPosition(i);
        if (this.specialEventsTicketPresenter.needsToQueue()) {
            initializeQueueIt(brickItem.getEventID());
        } else {
            navigateToSpecialEventsConfiguration(brickItem, i);
        }
        bounceChatButton();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment.NavigationListener
    public void navigateToConfirmAndPurchaseScreen(Object obj, String str) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        this.eventNameAcronym = str;
        if (obj instanceof CheckoutBody) {
            ((com.disney.wdpro.commons.d) this).navigator.w(createCheckoutIntent((CheckoutBody) obj)).v(CHECKOUT_CODE).withAnimations(new com.disney.wdpro.support.anim.e()).withLoginCheck().navigate();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.w(UniversalCheckoutActivity.createIntent(this, ((TicketOrder) obj).encodeTicketOrder(), this.specialEventCommerceConfiguration.getTicketSalesSellableDate(), getUCAnalyticsConfiguration(), UniversalCheckoutToggleUtils.isUnifiedCheckoutSpecialEventsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))).v(9687).navigate();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void navigateToDownScreen() throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        ((com.disney.wdpro.commons.d) this).navigator.v(SpecialEventDisableFeatureFragment.newInstance(new SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration() { // from class: com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity.1
            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getButtonText() {
                return SpecialEventTicketsActivity.this.globalResourceManager.getDfmSpecialEventsText(CBSpecialEventsConstants.BUTTON_TEXT);
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getIcon() {
                return SpecialEventTicketsActivity.this.globalResourceManager.getDfmSpecialEventsText(CBSpecialEventsConstants.ICON);
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getMessageText() {
                return SpecialEventTicketsActivity.this.globalResourceManager.getDfmSpecialEventsText(CBSpecialEventsConstants.MESSAGE);
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getTitleText() {
                return SpecialEventTicketsActivity.this.globalResourceManager.getDfmSpecialEventsText(CBSpecialEventsConstants.TITLE);
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public boolean shouldShowDownScreen() {
                return true;
            }
        })).withAnimations(new com.disney.wdpro.support.anim.e()).m().navigate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment.NavigationListener
    public void navigateToFinderDetailPage(String str) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(com.disney.wdpro.secommerce.util.TextUtils.getFinderPathUri(this.specialEventCommerceConfiguration.getThemePark(), str));
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", d.STACK);
        bVar.o(bundle);
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
            navigateToMarket();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment.NavigationListener
    public void navigateToImportantDetailsScreen(String str) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        ((com.disney.wdpro.commons.d) this).navigator.v(ImportantDetailsFragment.newInstance(str)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment.NavigationListener
    public void navigateToLearnMoreScreen() throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        ((com.disney.wdpro.commons.d) this).navigator.v(LearnMoreFragment.newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment.NavigationListener
    public void navigateToSalesChatScreen() {
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b().j(com.disney.wdpro.commons.deeplink.e.ASYNC_MESSAGING.getLink()).o(generateSalesChatSharedInformation()).k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void navigateToSpecialEventTicketsListing() throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        this.specialEventsTicketPresenter.setProductType(SpecialEventCommerceConstants.LISTING);
        ((com.disney.wdpro.commons.d) this).navigator.v(SpecialEventTicketsListingFragment.newInstance()).m().withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void navigateToSpecialEventsConfiguration(String str) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        ((com.disney.wdpro.commons.d) this).navigator.v(SpecialEventsConfigurationFragment.newInstance(str)).m().navigate();
        bounceChatButton();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void navigateToUpdateAppScreen() throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        ((com.disney.wdpro.commons.d) this).navigator.v(SpecialEventDisableFeatureFragment.newInstance(new SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration() { // from class: com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity.2
            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getButtonText() {
                SpecialEventTicketsActivity specialEventTicketsActivity = SpecialEventTicketsActivity.this;
                return specialEventTicketsActivity.specialEventCommerceResourceProvider.provideDisableFeatureScreenBuyTicketsText(specialEventTicketsActivity.specialEventCommerceConfiguration);
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getIcon() {
                return null;
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getMessageText() {
                return SpecialEventTicketsActivity.this.specialEventCommerceResourceProvider.provideUpdateAppScreenMessage();
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public String getTitleText() {
                return SpecialEventTicketsActivity.this.specialEventCommerceResourceProvider.provideDisableFeatureScreenTitle();
            }

            @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment.SpecialEventDisableFeatureConfiguration
            public boolean shouldShowDownScreen() {
                return false;
            }
        })).withAnimations(new com.disney.wdpro.support.anim.e()).m().navigate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected void onActivityResult(int i, int i2, Intent intent) throws NoWhenBranchMatchedException {
        super.onActivityResult(i, i2, intent);
        if (i == CHECKOUT_CODE) {
            if (i2 == 101) {
                finish();
                return;
            } else {
                if (i2 != 100 || intent == null || intent.getStringExtra("FINISH_FLOW_INFORMATION").equals("FINISHED_FROM_BACK_BUTTON")) {
                    return;
                }
                finish();
                return;
            }
        }
        if (i == 9687) {
            if (i2 == 1) {
                this.universalCheckoutErrorBannerHelper.showCreateOrderErrorBanner();
                return;
            }
            if (i2 == 2) {
                this.universalCheckoutErrorBannerHelper.showUnderAgeErrorBanner();
            } else if (i2 == 3) {
                finish();
            } else {
                if (i2 != 4) {
                    return;
                }
                resetFlow();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.wdpro.support.activities.f
    protected void onCreate(Bundle bundle) throws NoWhenBranchMatchedException {
        super.onCreate(bundle);
        ((SpecialEventCommerceComponentProvider) getApplication()).getSpecialEventCommerceComponent().inject(this);
        getSupportFragmentManager().n1((String) null, 1);
        this.loader = (LinearLayout) findViewById(R.id.loader);
        this.vistaRadialLoader = (VistaRadialLoader) findViewById(R.id.vista_radial_loader);
        setupVistaRadialLoader();
        this.errorLoader = (LinearLayout) findViewById(R.id.error_loader);
        setLoaderVisibility(0);
        this.specialEventsTicketPresenter.attachView(this);
        this.specialEventsTicketPresenter.init(this, getIntent().getStringExtra(SpecialEventCommerceConstants.KEY_PRODUCT_TYPE));
        this.commonAnalyticsManager = new CommonAnalyticsManager(((com.disney.wdpro.commons.d) this).analyticsHelper, getAnalyticsConfiguration(), ((com.disney.wdpro.commons.d) this).crashHelper);
        this.universalCheckoutErrorBannerHelper = new UniversalCheckoutErrorBannerHelper(this, this.commerceHybridConfiguration, this.hybridGlobalResourceManager, this.specialEventCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber());
        if (UniversalCheckoutToggleUtils.isUnifiedCheckoutSpecialEventsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig)) {
            this.universalCheckoutDataManager.setJwt((String) null);
            this.universalCheckoutDataManager.fetchJwtToken();
            if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUCContentBundlingAndroid", String.class), false)) {
                this.universalCheckoutDataManager.startContentBundleDownloadProcessForUCBundle(this);
            }
        }
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)) {
            AnimatedFloatingButton animatedFloatingButton = (AnimatedFloatingButton) findViewById(R.id.se_chat_button);
            this.chatCTA = animatedFloatingButton;
            if (animatedFloatingButton != null) {
                animatedFloatingButton.l(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.CHAT_BUTTON_LABEL), new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.activities.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onCreate$0(view);
                    }
                });
                this.chatCTA.n();
                this.chatCTA.setAccessibilityTraversalAfter(com.disney.wdpro.commercecheckout.R.id.snowball_header_screen_name);
            }
        }
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return super/*androidx.fragment.app.r*/.onCreateView(view, str, context, attributeSet);
    }

    @Subscribe
    public void onFetchJwtToken(UniversalCheckoutDataManager.JwtTokenResponseEvent jwtTokenResponseEvent) {
        if (jwtTokenResponseEvent.isSuccess()) {
            this.universalCheckoutDataManager.setJwt(jwtTokenResponseEvent.getJwtToken());
        }
    }

    protected void onPause() {
        super.onPause();
        this.specialEventsTicketPresenter.detachView();
    }

    protected void onResume() {
        super.onResume();
        this.specialEventsTicketPresenter.attachView(this);
        if (this.isOnQueueCompleteInvoked) {
            this.specialEventsTicketPresenter.loadPage();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected void setupVistaRadialLoader() throws NoWhenBranchMatchedException {
        this.vistaRadialLoader.i(new VistaRadialLoaderModel(VistaRadialLoaderModel.DEFAULT_LOTTIE_PATH, new VistaRadialLoaderTextModel(this.cbCommerceSpecialEventsManager.getLoadingString(CBSpecialEventsConstants.LOADING_SPECIAL_EVENTS), "", null), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, null, null), new LoaderReportModel(LoadingView.DEFAULT_TRACKING_TAG, getClass().getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void showErrorBanner(Throwable th) throws NoWhenBranchMatchedException {
        if (isErrorBannerDismissed()) {
            setLoaderVisibility(8);
            this.errorLoader.setVisibility(0);
            showErrorBanner(TAG, th, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity.4
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerDismiss(String str) {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, android.content.Context, com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerRetry(String str) throws NoWhenBranchMatchedException {
                    SpecialEventTicketsActivity.this.setLoaderVisibility(0);
                    SpecialEventTicketsActivity.this.errorLoader.setVisibility(8);
                    ?? r2 = SpecialEventTicketsActivity.this;
                    r2.specialEventsTicketPresenter.init(r2, r2.getIntent().getStringExtra(SpecialEventCommerceConstants.KEY_PRODUCT_TYPE));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void navigateToBrowser(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
            }
        }
        if (z) {
            finish();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView
    public void navigateToSpecialEventsConfiguration(BrickItem brickItem, int i) throws NoWhenBranchMatchedException {
        setLoaderVisibility(8);
        hideErrorBanner();
        ((com.disney.wdpro.commons.d) this).navigator.v(SpecialEventsConfigurationFragment.newInstance(brickItem, i)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    protected void showErrorBanner(String str, Throwable th, ErrorBannerFragment.d dVar) {
        ErrorBannerFragment errorBannerFragmentF = new EntitlementErrorHelper(this.specialEventCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber(), str, this, this.cbCommerceSpecialEventsManager).getBuilderFromException(th).c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getSupportFragmentManager(), str);
    }
}
