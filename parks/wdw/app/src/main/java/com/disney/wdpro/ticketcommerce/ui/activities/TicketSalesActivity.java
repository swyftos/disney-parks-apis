package com.disney.wdpro.ticketcommerce.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.model.TicketBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics;
import com.disney.wdpro.commercecheckout.analytics.managers.CommonAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ImportantDetailsFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.WdwCommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.deeplink.e;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.CMSContent;
import com.disney.wdpro.ticketcommerce.ui.fragments.BlockoutCalendarFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.InformationFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketSalesDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketSalesUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesActivity extends f implements TicketCommerceBaseFragment.NavigationListener, TicketCommerceUpdateFragment.SalesUpdateActions, TicketCommerceDownFragment.SalesDownActions, KTicketConfigurationFragment.NavigationListener {
    private static final int CHECKOUT_CODE = 90;
    private static final String CMS_CONTENT = "CMS_CONTENT";
    private static final String KEY_AFFILIATION = "KEY_AFFILIATION";
    private static final String KEY_PRODUCT_ID = "KEY_PRODUCT_ID";
    private static final String SCREENSHOT_ENABLE = "SCREENSHOT_ENABLE";

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    private AnimatedFloatingButton chatButton;
    private CheckoutConfig checkoutConfig;
    private CMSContent cmsContent;

    @Inject
    CommerceCheckoutEnvironment commerceCheckoutEnvironment;

    @Inject
    protected CommerceHybridConfiguration commerceHybridConfiguration;
    protected CommonAnalyticsManager commonAnalyticsManager;
    protected FragmentManager fragmentManager;

    @Inject
    protected GlobalResourceManager globalResourceManager;

    @Inject
    protected PaymentsEnvironment paymentsEnvironment;

    @Inject
    protected RemoteConfiguration remoteConfiguration;

    @Inject
    protected TicketCommerceConfiguration ticketCommerceConfiguration;

    @Inject
    protected TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @Inject
    protected UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper;

    private void bounceChatButton() {
        if (this.chatButton == null || !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)) {
            return;
        }
        this.chatButton.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void buildCheckoutConfig(CheckoutBody checkoutBody) {
        String title;
        String button;
        String title2;
        CMSContent cMSContent = this.cmsContent;
        if (cMSContent == null || cMSContent.getTicketConfirmPurchase() == null) {
            title = "";
            button = "";
            title2 = button;
        } else {
            title = this.cmsContent.getTicketConfirmPurchase().getTitle();
            button = this.cmsContent.getTicketConfirmPurchase().getButton();
            title2 = this.cmsContent.getTicketConfirmation().getTitle();
        }
        this.checkoutConfig = new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration(checkoutBody)).setConfirmationConfiguration(getConfirmationConfiguration()).setAnalyticsConfiguration(getAnalyticsConfiguration()).setCheckoutBody(checkoutBody).setSellableOnDate(this.ticketCommerceConfiguration.getTicketSalesSellableDate()).setCommerceCheckoutResourceProvider(WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(this).setReviewAndPurchaseTitle(title).setPurchaseButtonText(button).setBookedHeader(title2).setShowTicketBrickAgeGroup(isFloridaTicket(checkoutBody) && ((TicketBody) checkoutBody).isSpecialOffer()).setShowDeliveryMethodDescription(true).build()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ExitCtaAction buildExitCtaAction() {
        return new ExitCtaAction.Builder().setText(getString(R.string.checkout_exit_cta_title)).setNavigationEntry(this.ticketCommerceConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(R.drawable.barcodescan).setTextResource(R.string.confirmation_exit_cta_text).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkScreenShotEnable() {
        if (!getIntent().hasExtra(SCREENSHOT_ENABLE) || getIntent().getBooleanExtra(SCREENSHOT_ENABLE, false)) {
            return;
        }
        getWindow().setFlags(8192, 8192);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent createCheckoutIntent(CheckoutBody checkoutBody) {
        buildCheckoutConfig(checkoutBody);
        return new CheckoutLauncher(this, this.checkoutConfig, buildExitCtaAction()).buildCheckoutIntent();
    }

    public static Intent createIntent(Context context, String str, String str2, boolean z) {
        Intent intent = new Intent(context, (Class<?>) TicketSalesActivity.class);
        intent.putExtra(SCREENSHOT_ENABLE, z);
        intent.putExtra(KEY_PRODUCT_ID, str);
        intent.putExtra(KEY_AFFILIATION, str2);
        return intent;
    }

    private Bundle generateSalesChatSharedInformation() {
        Bundle bundle = new Bundle();
        TicketCommerceBaseFragment ticketCommerceBaseFragmentO0 = this.fragmentManager.o0(R.id.fragment_container);
        if (ticketCommerceBaseFragmentO0 != null && (ticketCommerceBaseFragmentO0 instanceof TicketCommerceBaseFragment)) {
            TicketCommerceBaseFragment ticketCommerceBaseFragment = ticketCommerceBaseFragmentO0;
            if (ticketCommerceBaseFragment.getSalesChatErrorInformation() != null) {
                bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo(getConfirmAndPurchaseAnalyticsConfiguration().getTrackStateStem() + ticketCommerceBaseFragment.getAnalyticsPageDetailName(), ticketCommerceBaseFragment.getSalesChatErrorInformation()));
            } else {
                bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo(getConfirmAndPurchaseAnalyticsConfiguration().getTrackStateStem() + ticketCommerceBaseFragment.getAnalyticsPageDetailName()));
            }
        }
        bundle.putBoolean("permissionsExtension", true);
        bundle.putBoolean("LiveChatTileExtension", true);
        bundle.putLong("campaignId", this.commerceCheckoutEnvironment.getSalesChatCampaignId());
        bundle.putLong("engagementId", this.commerceCheckoutEnvironment.getSalesChatTicketSalesEngagementId());
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AnalyticsConfiguration getConfirmAndPurchaseAnalyticsConfiguration() {
        return new AnalyticsConfiguration(getString(R.string.ticket_confirm_and_purchase_link_category), getString(R.string.ticket_sales_analytics_stem), this.ticketCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
    }

    private void gotoPlayStore() {
        String str;
        String str2;
        String str3 = this.ticketCommerceConfiguration.getThemePark() == DisneyThemePark.DLR ? TicketCommerceConstants.DLR_PARK_APP_PACKAGE_NAME : TicketCommerceConstants.WDW_PARK_APP_PACKAGE_NAME;
        if (y.b(str3)) {
            str = TicketCommerceConstants.MARKET_HOME_URL;
        } else {
            str = TicketCommerceConstants.MARKET_ID_URL + str3;
        }
        try {
            ((d) this).navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
        } catch (ActivityNotFoundException unused) {
            c cVar = ((d) this).navigator;
            if (y.b(str3)) {
                str2 = TicketCommerceConstants.PLAY_STORE_HOME_URL;
            } else {
                str2 = TicketCommerceConstants.PLAY_STORE_ID_URL + str3;
            }
            cVar.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str2))).m());
        }
    }

    private boolean isFloridaTicket(CheckoutBody checkoutBody) {
        if (checkoutBody == null) {
            return false;
        }
        TicketBody ticketBody = (TicketBody) checkoutBody;
        if (ticketBody.getTicketOrderItemList() == null) {
            return false;
        }
        Iterator it = ticketBody.getTicketOrderItemList().iterator();
        while (it.hasNext()) {
            if (((TicketOrderItem) it.next()).getAffiliationKey().equals(Affiliations.Affiliation.AffiliationType.FL_RESIDENT.name())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        trackSalesChatClickAction();
        navigateToSalesChatScreen();
    }

    private void resetFlow() {
        this.fragmentManager.o1((String) null, 1);
    }

    private void resetFlowToConfig() {
        KTicketConfigurationFragment kTicketConfigurationFragmentO0 = this.fragmentManager.o0(R.id.fragment_container);
        if (kTicketConfigurationFragmentO0 instanceof KTicketConfigurationFragment) {
            kTicketConfigurationFragmentO0.resetFlow();
        }
    }

    private void trackSalesChatClickAction() {
        TicketCommerceBaseFragment ticketCommerceBaseFragmentO0 = this.fragmentManager.o0(R.id.fragment_container);
        if (ticketCommerceBaseFragmentO0 instanceof TicketCommerceBaseFragment) {
            i iVar = new i(false);
            iVar.d(AnalyticsContextData.getPageDetailName(ticketCommerceBaseFragmentO0.getAnalyticsPageDetailName()));
            iVar.d(AnalyticsContextData.LINK_CATEGORY_COMMERCE_SALES_CHAT);
            this.commonAnalyticsManager.trackSalesChatClickAction(iVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnalyticsConfiguration getAnalyticsConfiguration() {
        return new AnalyticsConfiguration(getString(R.string.ticket_sales_link_category), getString(R.string.ticket_sales_analytics_stem), this.ticketCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
    }

    public ConfirmationConfiguration getConfirmationConfiguration() {
        ConfirmationConfiguration.Builder builderAddSection = new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.TICKET_BRICK);
        ConfirmationPresenterSection confirmationPresenterSection = ConfirmationPresenterSection.ORDER_PENDING;
        ConfirmationConfiguration.Builder builderAddSection2 = builderAddSection.addSection(confirmationPresenterSection).addSection(ConfirmationPresenterSection.CONGRATULATIONS).addSection(ConfirmationPresenterSection.USABILITY_INFO_MULTI_POLICIES).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.CONFIRMATION_EXIT_CTA);
        ConfirmationPresenterSection confirmationPresenterSection2 = ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO;
        ConfirmationConfiguration.Builder builderAddSection3 = builderAddSection2.addSection(confirmationPresenterSection2);
        ConfirmationPresenterSection confirmationPresenterSection3 = ConfirmationPresenterSection.FINE_PRINT;
        return builderAddSection3.addSection(confirmationPresenterSection3).addPendingOrderSection(confirmationPresenterSection).addPendingOrderSection(ConfirmationPresenterSection.TICKET_PENDING_SUMMARY_BRICK).addPendingOrderSection(confirmationPresenterSection2).addPendingOrderSection(ConfirmationPresenterSection.CONFIRMATION_IMPORTANT_DETAILS).addPendingOrderSection(confirmationPresenterSection3).withResetEntryPoint().build();
    }

    public int getLayoutResourceId() {
        return R.layout.activity_ticket_commerce_base;
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration(CheckoutBody checkoutBody) {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResetFlowEnabled().withErrorBannerRetryButton().withSalesChatButton(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)).withResidencyValidation(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForResidencyValidationAndroid", String.class), false)).addSection(ReviewAndPurchasePresenterSection.SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_GUEST);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.TOTAL);
        return builderAddSection.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment.SalesUpdateActions
    public void goToBrowser(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addCategory("android.intent.category.BROWSABLE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navToImportantDetailsFragment(String str, List<? extends ImportantDetails> list) {
        ((d) this).navigator.v(ImportantDetailsFragment.newInstance(str, list, getAnalyticsConfiguration(), false, false)).withAnimations(new g()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToAvailCalendar(String str) {
        ((d) this).navigator.w(CommerceCalendarHybridActivity.createIntent(this, "reservationAvailCalendar", str)).withAnimations(new g()).w(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToBlockoutDatesScreen(String str) {
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        generalDynamicDescription.setLinkTitle(getString(R.string.ticket_sales_blockout_dates_title));
        generalDynamicDescription.setLinkDescription(str);
        ((d) this).navigator.v(BlockoutCalendarFragment.newInstance(generalDynamicDescription, AnalyticsContextData.TKT_SALES)).withAnimations(new g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToBrowser(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToDeeplink(String str) {
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(Uri.parse(str));
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
        bVar.o(bundle);
        try {
            ((d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
            gotoPlayStore();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToInformationFragment(GeneralDynamicDescription generalDynamicDescription) {
        ((d) this).navigator.v(InformationFragment.newInstance(generalDynamicDescription, AnalyticsContextData.TKT_SALES)).withAnimations(new g()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToReviewAndPurchaseFragment(Object obj) {
        if (obj instanceof CheckoutBody) {
            ((d) this).navigator.w(createCheckoutIntent((CheckoutBody) obj)).w(com.disney.wdpro.aligator.d.STACK).v(CHECKOUT_CODE).withAnimations(new g()).withLoginCheck().navigate();
        } else {
            ((d) this).navigator.w(UniversalCheckoutActivity.createIntent(this, ((TicketOrder) obj).encodeTicketOrder(), this.ticketCommerceConfiguration.getTicketSalesSellableDate(), new UniversalCheckoutAnalyticsConfiguration(getString(R.string.ticket_sales_link_category), getString(R.string.ticket_sales_analytics_stem)), UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketSalesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))).v(9687).navigate();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment.NavigationListener
    public void navigateToSalesChatScreen() {
        try {
            ((d) this).navigator.o(new DeepLinkNavigationEntry.b().j(e.ASYNC_MESSAGING.getLink()).o(generateSalesChatSharedInformation()).k());
        } catch (ActivityNotFoundException unused) {
            gotoPlayStore();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToSalesDownFragment() {
        ((d) this).navigator.v(TicketSalesDownFragment.newInstance()).withAnimations(new g()).m().navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void navigateToUpdateAppScreen() {
        ((d) this).navigator.v(TicketSalesUpdateFragment.newInstance(AnalyticsContextData.TKT_SALES)).withAnimations(new g()).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        if (i == CHECKOUT_CODE) {
            if (i2 == 101) {
                setResult(-1);
                finish();
                return;
            }
            if (intent != null) {
                if ("FINISHED_FROM_NO_AVAIL_CAPACITY".equals(intent.getStringExtra("FINISH_FLOW_INFORMATION"))) {
                    resetFlowToConfig();
                    return;
                } else if (intent.getBooleanExtra("FINISH_FROM_DISMISS", false)) {
                    finish();
                    return;
                } else {
                    if (intent.getBooleanExtra("RESET_FLOW", false)) {
                        resetFlow();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (i == 9687) {
            if (i2 == 1) {
                this.universalCheckoutErrorBannerHelper.showCreateOrderErrorBanner();
                return;
            }
            if (i2 == 2) {
                this.universalCheckoutErrorBannerHelper.showUnderAgeErrorBanner();
                return;
            }
            if (i2 == 3) {
                setResult(-1);
                finish();
            } else {
                if (i2 != 4) {
                    return;
                }
                resetFlowToConfig();
            }
        }
    }

    public final void onBackPressed() {
        CommerceAnalytics commerceAnalyticsO0 = this.fragmentManager.o0(R.id.fragment_container);
        if (commerceAnalyticsO0 instanceof KTicketConfigurationFragment) {
            this.commonAnalyticsManager.trackBackPressAction(commerceAnalyticsO0.getAnalyticsLinkCategory());
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((TicketCommerceComponentProvider) getApplication()).getTicketCommerceComponent().inject(this);
        this.ticketCommerceResourceProvider = ((TicketCommerceComponentProvider) getApplication()).getTicketCommerceComponent().getTicketCommerceResourceProvider();
        checkScreenShotEnable();
        this.fragmentManager = getSupportFragmentManager();
        this.commonAnalyticsManager = new CommonAnalyticsManager(((d) this).analyticsHelper, getAnalyticsConfiguration(), ((d) this).crashHelper);
        this.universalCheckoutErrorBannerHelper = new UniversalCheckoutErrorBannerHelper(this, this.commerceHybridConfiguration, this.globalResourceManager, this.ticketCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber());
        if (UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketSalesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig)) {
            this.universalCheckoutDataManager.setJwt((String) null);
            this.universalCheckoutDataManager.fetchJwtToken();
            if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUCContentBundlingAndroid", String.class), false)) {
                this.universalCheckoutDataManager.startContentBundleDownloadProcessForUCBundle(this);
            }
        }
        this.fragmentManager.o1((String) null, 1);
        if (bundle == null) {
            String stringExtra = getIntent().getStringExtra(KEY_PRODUCT_ID);
            String stringExtra2 = getIntent().getStringExtra(KEY_AFFILIATION);
            if (y.b(stringExtra2)) {
                stringExtra2 = TicketCommerceConstants.DEFAULT_AFFILIATION;
            }
            ((d) this).navigator.v(KTicketConfigurationFragment.newInstance(stringExtra2, stringExtra)).m().navigate();
        } else if (bundle.containsKey(CMS_CONTENT)) {
            this.cmsContent = (CMSContent) bundle.getSerializable(CMS_CONTENT);
        }
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)) {
            AnimatedFloatingButton animatedFloatingButtonFindViewById = findViewById(R.id.ticket_sales_chat_button);
            this.chatButton = animatedFloatingButtonFindViewById;
            if (animatedFloatingButtonFindViewById != null) {
                animatedFloatingButtonFindViewById.l(getString(R.string.animated_chat_button_chat_text), new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.activities.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onCreate$0(view);
                    }
                });
                this.chatButton.n();
                this.chatButton.setAccessibilityTraversalAfter(com.disney.wdpro.commercecheckout.R.id.snowball_header_screen_name);
            }
        }
    }

    @Subscribe
    public void onFetchJwtToken(UniversalCheckoutDataManager.JwtTokenResponseEvent jwtTokenResponseEvent) {
        if (jwtTokenResponseEvent.isSuccess()) {
            this.universalCheckoutDataManager.setJwt(jwtTokenResponseEvent.getJwtToken());
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.NavigationListener
    public void persistCMSContentInActivity(CMSContent cMSContent) {
        this.cmsContent = cMSContent;
    }
}
