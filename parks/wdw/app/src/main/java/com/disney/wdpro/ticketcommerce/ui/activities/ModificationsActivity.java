package com.disney.wdpro.ticketcommerce.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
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
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.WdwCommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.util.ActivityResultUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.InformationFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.KPricingModalFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.ModificationsBaseFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketModsDownFragment;
import com.disney.wdpro.ticketcommerce.ui.fragments.TicketModsUpdateFragment;
import com.disney.wdpro.ticketcommerce.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ModificationsActivity extends f implements PartySelectFragment.NavigationListener, HubFragment.NavigationListener, ChangeNumberOfDaysFragment.NavigationListener, ChangeTicketTypeFragment.NavigationListener, ChangeDatesFragment.NavigationListener, TicketCommerceDownFragment.SalesDownActions, TicketCommerceUpdateFragment.SalesUpdateActions, ChangeParkFragment.NavigationListener, KPricingModalFragment.NavigationListener {
    public static final int APUPGRADES_REQUEST_CODE = 2;
    private static final int CHECKOUT_CODE = 90;
    private static final String EXPAND_MODS_SERVICE_URL = "ticket-mod";
    public static final String MODS_CMS_CONTENT = "MODS_CMS_CONTENT";

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    protected CommerceHybridConfiguration commerceHybridConfiguration;
    protected CommonAnalyticsManager commonAnalyticsManager;

    @Inject
    protected CouchbaseResourceManager couchbaseResourceManager;
    protected TextView daysRemainingAfterPurchaseText;
    protected LinearLayout daysRemainingStickyBar;
    protected TextView daysRemainingText;
    protected FragmentManager fragmentManager;

    @Inject
    protected GlobalResourceManager globalResourceManager;
    protected GroupingResponse.ModsCMSContent modsCMSContent;

    @Inject
    protected PaymentsEnvironment paymentsEnvironment;

    @Inject
    protected RemoteConfiguration remoteConfiguration;

    @Inject
    protected TicketCommerceConfiguration ticketCommerceConfiguration;

    @Inject
    protected TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @Inject
    protected TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    protected TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper;

    @Inject
    protected UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper;

    /* JADX WARN: Multi-variable type inference failed */
    private CheckoutConfig buildCheckoutConfig(CheckoutBody checkoutBody) {
        boolean zIsUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        String confirmPurchaseString = this.couchbaseResourceManager.getConfirmPurchaseString("title", zIsUpgradable);
        String confirmPurchaseString2 = this.couchbaseResourceManager.getConfirmPurchaseString(CouchbaseResourceConstants.BUTTON, zIsUpgradable);
        String confirmPurchaseString3 = this.couchbaseResourceManager.getConfirmPurchaseString(CouchbaseResourceConstants.BUTTON_SUBMIT_CHANGES, zIsUpgradable);
        String confirmationString = this.couchbaseResourceManager.getConfirmationString("title", zIsUpgradable);
        CommerceCheckoutResourceProvider.Builder commerceResourceProvider = WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(this);
        commerceResourceProvider.setReviewAndPurchaseTitle(confirmPurchaseString).setPurchaseButtonText(confirmPurchaseString2).setSubmitChangesButtonText(confirmPurchaseString3).setBookedHeader(confirmationString).setTotalOrderPrice(getString(R.string.modifications_hub_module_total_subtotal)).setTotalDueText(getString(R.string.modifications_hub_module_total_title)).setShowRefundableDisclaimer(false);
        if (zIsUpgradable) {
            String strBuildTicketValidDateFormatterForCheckout = this.ticketModsUpgradesStringFormatterHelper.buildTicketValidDateFormatterForCheckout(this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct());
            commerceResourceProvider.setSummaryModuleFlexibleTicketValidDate(strBuildTicketValidDateFormatterForCheckout).setSummaryModuleTicketValidDate(strBuildTicketValidDateFormatterForCheckout).setShowValidTicketDate(false).setShowZeroDaysRemaining(true);
        }
        return new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration()).setConfirmationConfiguration(getConfirmationConfiguration()).setAnalyticsConfiguration(getAnalyticsConfiguration()).setCheckoutBody(checkoutBody).setSellableOnDate(this.ticketCommerceConfiguration.getTicketSalesSellableDate()).setCreateOrderPathExtension(EXPAND_MODS_SERVICE_URL).setCommerceCheckoutResourceProvider(commerceResourceProvider.build()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ExitCtaAction buildExitCtaAction() {
        return new ExitCtaAction.Builder().setText(getString(R.string.checkout_exit_cta_title)).setNavigationEntry(this.ticketCommerceConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(R.drawable.barcodescan).setTextResource(R.string.confirmation_exit_cta_text).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent createCheckoutIntent(CheckoutBody checkoutBody) {
        return new CheckoutLauncher(this, buildCheckoutConfig(checkoutBody), buildExitCtaAction()).buildCheckoutIntent();
    }

    public static Intent createIntent(Context context, ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        Intent intent = new Intent(context, (Class<?>) ModificationsActivity.class);
        intent.putExtra(ModificationsBaseFragment.LIST_OF_ENTITLEMENT_RESPONSE, (Serializable) listOfEntitlementsResponse);
        intent.putExtra(ModificationsBaseFragment.SELECTED_ENTITLEMENT, str);
        return intent;
    }

    private void initDaysRemainingStickyBar() {
        this.daysRemainingStickyBar = (LinearLayout) findViewById(R.id.days_remaining_header_layout);
        this.daysRemainingText = (TextView) findViewById(R.id.days_remaining_header_text);
        this.daysRemainingAfterPurchaseText = (TextView) findViewById(R.id.days_remaining_after_purchase_text);
    }

    private void resetFlow() {
        removeDaysRemainingStickyBar();
        this.fragmentManager.o1((String) null, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.NavigationListener
    public void finishActivity() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnalyticsConfiguration getAnalyticsConfiguration() {
        return this.ticketModsUpgradesDataManager.isUpgradable() ? new AnalyticsConfiguration(getString(R.string.ticket_mods_upgrade_link_category), getString(R.string.ticket_mods_upgrade_analytics_stem), this.ticketCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled()) : new AnalyticsConfiguration(getString(R.string.ticket_mods_link_category), getString(R.string.ticket_mods_analytics_stem), this.ticketCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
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
        return R.layout.activity_ticket_commerce_modifications_base;
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration() {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(false).withResetEntryPoint().withResetFlowEnabled().withErrorBannerRetryButton().addSection(ReviewAndPurchasePresenterSection.SUMMARY);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.TOTAL);
        return builderAddSection.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment.SalesDownActions, com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment.SalesUpdateActions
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

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.KPricingModalFragment.NavigationListener
    public void navigateBack() {
        ((d) this).navigator.j();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.NavigationListener
    public void navigateBackToHubFragment() {
        ((d) this).navigator.j();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.KPricingModalFragment.NavigationListener
    public void navigateBackToHubFromParkFlow() {
        ((d) this).navigator.j();
        ((d) this).navigator.j();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener
    public void navigateToAnnualPasses(IntentNavigationEntry intentNavigationEntry) {
        ((d) this).navigator.o(intentNavigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.NavigationListener
    public void navigateToAvailCalendar(String str) {
        ((d) this).navigator.w(CommerceCalendarHybridActivity.createIntent(this, "reservationAvailCalendar", str)).withAnimations(new g()).w(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.NavigationListener
    public void navigateToBrowser(String str, boolean z) {
        goToBrowser(Uri.parse(str));
        if (z) {
            finish();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener
    public void navigateToChangeDates(ModsDataContainer modsDataContainer, boolean z) {
        ((d) this).navigator.v(ChangeDatesFragment.newInstance(modsDataContainer, z)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener
    public void navigateToChangeNumberOfDays(ModsDataContainer modsDataContainer) {
        ((d) this).navigator.v(ChangeNumberOfDaysFragment.newInstance(modsDataContainer)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.NavigationListener
    public void navigateToChangePark(ModsDataContainer modsDataContainer, String str) {
        ((d) this).navigator.v(ChangeParkFragment.newInstance(modsDataContainer, str)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener
    public void navigateToEditTicketType(ModsDataContainer modsDataContainer) {
        ((d) this).navigator.v(ChangeTicketTypeFragment.newInstance(modsDataContainer)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.NavigationListener
    public void navigateToHubFromPartySelect(List<PartyMemberItem> list, ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        ((d) this).navigator.v(HubFragment.newInstance(list, modsDataContainer, listOfEntitlementsResponse, str)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.NavigationListener
    public void navigateToImportantDetailsFragment(String str, List<ImportantDetails> list) {
        removeDaysRemainingStickyBar();
        ((d) this).navigator.v(ImportantDetailsFragment.newInstance(str, list, getAnalyticsConfiguration(), false, false)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.NavigationListener
    public void navigateToInformationFragment(GeneralDynamicDescription generalDynamicDescription) {
        removeDaysRemainingStickyBar();
        ((d) this).navigator.v(InformationFragment.newInstance(generalDynamicDescription, this.ticketModsUpgradesDataManager.isUpgradable() ? AnalyticsContextData.CATEGORY_TKT_UPGRADE : AnalyticsContextData.CATEGORY_TKT_MOD)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.NavigationListener
    public void navigateToModsDownFragment(boolean z) {
        removeDaysRemainingStickyBar();
        ((d) this).navigator.v(TicketModsDownFragment.newInstance(z)).withAnimations(new g()).m().navigate();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment.NavigationListener
    public void navigateToPricingModal(KPricingModalInfo kPricingModalInfo) {
        removeDaysRemainingStickyBar();
        ((d) this).navigator.v(KPricingModalFragment.newInstance(kPricingModalInfo)).withAnimations(new g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment.NavigationListener, com.disney.wdpro.ticketcommerce.ui.fragments.KPricingModalFragment.NavigationListener
    public void navigateToReviewAndPurchaseFragment(Object obj) {
        if (obj instanceof CheckoutBody) {
            ((d) this).navigator.w(createCheckoutIntent((CheckoutBody) obj)).w(com.disney.wdpro.aligator.d.STACK).v(CHECKOUT_CODE).withAnimations(new g()).withLoginCheck().navigate();
        } else {
            ((d) this).navigator.w(UniversalCheckoutActivity.createIntent(this, ((TicketOrder) obj).encodeTicketOrder(), this.ticketCommerceConfiguration.getTicketSalesSellableDate(), new UniversalCheckoutAnalyticsConfiguration(getString(R.string.ticket_sales_link_category), getString(R.string.ticket_sales_analytics_stem)), this.ticketModsUpgradesDataManager.isUpgradable() ? UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketUpgradesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig) : UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketModsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))).v(9687).navigate();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.NavigationListener
    public void navigateToUpdateAppScreen(boolean z) {
        removeDaysRemainingStickyBar();
        ((d) this).navigator.v(TicketModsUpdateFragment.newInstance(z)).withAnimations(new g()).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        Fragment fragmentO0 = this.fragmentManager.o0(R.id.fragment_container);
        if ((fragmentO0 instanceof HubFragment) || (fragmentO0 instanceof ChangeDatesFragment) || (fragmentO0 instanceof ChangeNumberOfDaysFragment) || (fragmentO0 instanceof ChangeParkFragment) || (fragmentO0 instanceof ChangeTicketTypeFragment)) {
            fragmentO0.onActivityResult(ActivityResultUtils.internalAndroidRequestCodeToFragment(i), i2, intent);
        }
        if (i == CHECKOUT_CODE) {
            if (i2 == 101) {
                setResult(-1);
                finish();
                return;
            } else {
                if (intent != null) {
                    if (intent.getBooleanExtra("FINISH_FROM_DISMISS", false)) {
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
                if (i2 != 5) {
                    return;
                }
                resetFlow();
            }
        }
    }

    public void onBackPressed() {
        CommerceAnalytics commerceAnalyticsO0 = this.fragmentManager.o0(R.id.fragment_container);
        this.commonAnalyticsManager.trackBackPressAction(commerceAnalyticsO0.getAnalyticsLinkCategory());
        if (commerceAnalyticsO0 instanceof PartySelectFragment) {
            removeDaysRemainingStickyBar();
            ((PartySelectFragment) commerceAnalyticsO0).clearPersistedPartySelectGuestList();
        }
        if (commerceAnalyticsO0 instanceof CustomBackPressHandler ? ((CustomBackPressHandler) commerceAnalyticsO0).customBackHandling() : false) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getSerializableExtra(ModificationsBaseFragment.LIST_OF_ENTITLEMENT_RESPONSE);
        ((TicketCommerceComponentProvider) getApplication()).getTicketCommerceComponent().inject(this);
        this.ticketCommerceResourceProvider = ((TicketCommerceComponentProvider) getApplication()).getTicketCommerceComponent().getTicketCommerceResourceProvider();
        initDaysRemainingStickyBar();
        this.fragmentManager = getSupportFragmentManager();
        this.commonAnalyticsManager = new CommonAnalyticsManager(((d) this).analyticsHelper, getAnalyticsConfiguration(), ((d) this).crashHelper);
        this.universalCheckoutErrorBannerHelper = new UniversalCheckoutErrorBannerHelper(this, this.commerceHybridConfiguration, this.globalResourceManager, this.ticketCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber());
        if (bundle == null) {
            removeDaysRemainingStickyBar();
            ((d) this).navigator.v(PartySelectFragment.newInstance()).m().navigate();
        } else {
            this.modsCMSContent = bundle.getSerializable(MODS_CMS_CONTENT);
        }
        if (this.ticketModsUpgradesDataManager.isUpgradable() ? UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketUpgradesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig) : UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketModsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig)) {
            this.universalCheckoutDataManager.setJwt((String) null);
            this.universalCheckoutDataManager.fetchJwtToken();
            if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUCContentBundlingAndroid", String.class), false)) {
                this.universalCheckoutDataManager.startContentBundleDownloadProcessForUCBundle(this);
            }
        }
    }

    @Subscribe
    public void onFetchJwtToken(UniversalCheckoutDataManager.JwtTokenResponseEvent jwtTokenResponseEvent) {
        if (jwtTokenResponseEvent.isSuccess()) {
            this.universalCheckoutDataManager.setJwt(jwtTokenResponseEvent.getJwtToken());
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable(MODS_CMS_CONTENT, this.modsCMSContent);
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment.NavigationListener
    public void persistModsCMSContent(GroupingResponse.ModsCMSContent modsCMSContent) {
        this.modsCMSContent = modsCMSContent;
    }

    public void removeDaysRemainingStickyBar() {
        this.daysRemainingStickyBar.setVisibility(8);
    }

    public void updateDaysRemainingStickyBar(int i, boolean z) {
        if (!this.ticketModsUpgradesDataManager.isUpgradable()) {
            removeDaysRemainingStickyBar();
            return;
        }
        String daysRemainingString = i == 1 ? this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.SINGLE_DAY) : String.format(this.ticketModsUpgradesStringFormatterHelper.buildStickyBarDaysRemainingMultiDayFormatter(), Integer.valueOf(i));
        String daysRemainingString2 = z ? this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.REMAINING_AFTER_PURCHASE) : this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.REMAINING_BEFORE_PURCHASE);
        this.daysRemainingStickyBar.setVisibility(0);
        this.daysRemainingText.setText(daysRemainingString);
        this.daysRemainingAfterPurchaseText.setText(daysRemainingString2);
        this.ticketModsUpgradesDataManager.setDaysRemainingStickyBarText(this.ticketModsUpgradesStringFormatterHelper.buildDaysRemainingStickyBarText(daysRemainingString, daysRemainingString2));
    }

    public void updateDaysRemainingStickyBar(boolean z) {
        updateDaysRemainingStickyBar(this.ticketModsUpgradesDataManager.getCurrentDaysRemaining(), z);
    }
}
