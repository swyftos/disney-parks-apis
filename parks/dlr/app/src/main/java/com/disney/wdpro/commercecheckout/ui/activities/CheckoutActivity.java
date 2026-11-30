package com.disney.wdpro.commercecheckout.ui.activities;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.TextSwitcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.checkout.models.contract.Contract;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics;
import com.disney.wdpro.commercecheckout.analytics.PaymentsAnalytics;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.CommonAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.CheckoutPaymentMethodsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutTotalDueManager;
import com.disney.wdpro.commercecheckout.ui.FinishFlowExtraDataHandler;
import com.disney.wdpro.commercecheckout.ui.FriendsAndFamilyManager;
import com.disney.wdpro.commercecheckout.ui.PaymentWidgetConfigHelper;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.config.FastPassCtaAction;
import com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.FriendsAndFamilyFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ImportantDetailsFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.KPricingModalFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.KeySectionFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.StringLegalCopyFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.StrictTermsAndConditionsFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.dto.SignContractDTO;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.SessionProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.providers.ChatInformationProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.CommerceListenerHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.PermissionResultHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.FastPassCheckoutManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.AssignTicketItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricingModalInfo;
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commercecheckout.ui.utils.contract.StringLegalCopyConfig;
import com.disney.wdpro.commercecheckout.ui.views.LoaderDialogFragment;
import com.disney.wdpro.commercecheckout.util.ActivityResultUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendNavigatorImpl;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.model.CardInformation;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.fragments.AddEditPaymentFragment;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.payment.PaymentReference;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.anim.d;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.permissions.p;
import com.disney.wdpro.support.permissions.r;
import com.disney.wdpro.support.permissions.s;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.support.util.u;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
import com.google.common.base.y;
import dagger.android.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CheckoutActivity extends f implements ReviewAndPurchaseFragment.ActivityResultListener, ConfirmationFragment.ConfirmationNavigationListener, AddEditPaymentFragment.SavePaymentListener, SessionProvider, AssignTicketFragment.AssignTicketFragmentAddGuestListener, StrictTermsAndConditionsFragment.StrictTermsAndConditionsListener, LoaderDialogFragment.ShowProgressOverlay, ScreenBaymaxDesign, s, CheckoutNavigationHandler, AssignTicketFragment.AssignTicketFragmentConfirmListener, PaymentFragment.OnPaymentReadyListener, CommerceAPDemographicInfoFragment.DemographicDataFragmentActions, ViewAndSignAgreementFragment.ContractActionListener, FinishFlowExtraDataHandler, com.disney.wdpro.support.accessibility.a {
    public static final float ALPHA_VISIBLE = 1.0f;
    public static final String ANALYTICS_CONFIGURATION = "ANALYTICS_CONFIGURATION";
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 1000;
    private static final float CERO_POINT_THREE = 0.3f;
    public static final String CHECKOUT_CONFIG = "CHECKOUT_CONFIG";
    public static final String CHECKOUT_ID = "CHECKOUT_ID";
    private static final String EMPTY_STRING = "";
    public static final String EXIT_CTA_ACTION = "EXIT_CTA_ACTION";
    public static final String FASTPASS_CTA_ACTION = "FASTPASS_CTA_ACTION";
    public static final String FINISHED_FROM_BACK_BUTTON = "FINISHED_FROM_BACK_BUTTON";
    public static final String FINISHED_FROM_EXIT_CTA = "FINISHED_FROM_EXIT_CTA";
    public static final String FINISHED_FROM_IMPORTANT_DETAILS = "FINISHED_FROM_IMPORTANT_DETAILS";
    public static final String FINISHED_FROM_NO_AVAIL_CAPACITY = "FINISHED_FROM_NO_AVAIL_CAPACITY";
    public static final String FINISHED_FROM_RESET_FLOW = "FINISHED_FROM_RESET_FLOW";
    public static final String FINISHED_FROM_TERMS_AND_CONDITIONS = "FINISHED_FROM_TERMS_AND_CONDITIONS";
    public static final String FINISH_FLOW_EXTRA_DATA = "FINISH_FLOW_EXTRA_DATA";
    public static final String FINISH_FLOW_INFORMATION = "FINISH_FLOW_INFORMATION";
    public static final String FINISH_FROM_DISMISS = "FINISH_FROM_DISMISS";
    public static final String RESET_FLOW = "RESET_FLOW";
    public static final int RESULT_FINISH_FAILURE = 100;
    public static final int RESULT_FINISH_SUCCESS = 101;
    public static final String TICKETS_AND_PASSES_CTA_ACTION = "TktsAndPass";
    private boolean backFromDismiss;
    private AnimatedFloatingButton chatCTA;
    private CheckoutConfig checkoutConfig;

    @Inject
    CheckoutPaymentMethodsManager checkoutPaymentMethodsManager;

    @Inject
    CheckoutResourceManager checkoutResourceManager;

    @Inject
    CheckoutTotalDueManager checkoutTotalDueManager;

    @Inject
    CommerceCheckoutDataManager commerceCheckoutDataManager;

    @Inject
    CommerceCheckoutEnvironment commerceCheckoutEnvironment;
    private Map<CommerceListenerId, CommerceListenerHandler> commerceListenerHandlers;
    private CommonAnalyticsManager commonAnalyticsManager;
    private ExitCtaAction exitCtaAction;

    @Inject
    FastPassCheckoutManager fastPassCheckoutManager;
    private FastPassCtaAction fastPassCtaAction;
    private Serializable finishFlowExtraData;
    private FragmentManager fragmentManager;
    private FriendNavigatorImpl friendNavigation;

    @Inject
    FriendsAndFamilyManager friendsAndFamilyManager;
    private LightBoxNavigationEntry.Builder lightBoxNavigationEntryBuilder;

    @Inject
    n parkAppConfiguration;

    @Inject
    PaymentWidgetHandler paymentWidgetHandler;
    private List<PermissionResultHandler> permissionResultHandlers;

    @Inject
    ProfileConfiguration profileConfiguration;

    @Inject
    ProfileManager profileManager;

    @Inject
    RemoteConfiguration remoteConfiguration;
    private boolean resetFlow;
    private SharedTransitionHelper transitionHelper;
    private String finishFlowInformation = "";
    private final String sessionId = createSessionId();
    private int activityResultCode = 100;

    public enum CommerceListenerId {
        SAVE_PAYMENT,
        STRICT_TERMS
    }

    private void bounceChatButton() {
        if (this.chatCTA == null || !this.checkoutConfig.getReviewAndPurchaseConfiguration().withSalesChatButton()) {
            return;
        }
        this.chatCTA.h();
    }

    public static Intent createIntent(Context context, CheckoutConfig checkoutConfig, ExitCtaAction exitCtaAction, FastPassCtaAction fastPassCtaAction) {
        Intent intent = new Intent(context, (Class<?>) CheckoutActivity.class);
        intent.putExtra(CHECKOUT_CONFIG, checkoutConfig);
        intent.putExtra(EXIT_CTA_ACTION, exitCtaAction);
        intent.putExtra(FASTPASS_CTA_ACTION, fastPassCtaAction);
        return intent;
    }

    private String createSessionId() {
        return UUID.randomUUID().toString();
    }

    private Bundle generateSalesChatBundle() {
        Bundle bundle = new Bundle();
        h hVar = (CommerceFragment) getSupportFragmentManager().n0(R.id.fragment_container);
        if (hVar instanceof ChatInformationProvider) {
            bundle.putString(SalesChatSharedInformationUtil.SALES_CHAT_JSON_INFORMATION_KEY, ((ChatInformationProvider) hVar).getChatInformation());
        } else {
            bundle.putString(SalesChatSharedInformationUtil.SALES_CHAT_JSON_INFORMATION_KEY, SalesChatSharedInformationUtil.getPageIdInfo(this.checkoutConfig.getAnalyticsConfiguration().getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_LANDING_STEM));
        }
        bundle.putBoolean(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_TILE_EXTENSION_KEY, true);
        bundle.putBoolean(SalesChatSharedInformationUtil.SALES_CHAT_PERMISSIONS_EXTENSION_KEY, true);
        String linkCategory = this.checkoutConfig.getAnalyticsConfiguration().getLinkCategory();
        if ("TktSales".equals(linkCategory)) {
            bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY, this.commerceCheckoutEnvironment.getSalesChatCampaignId());
            bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY, this.commerceCheckoutEnvironment.getSalesChatTicketSalesEngagementId());
            return bundle;
        }
        if ("APSales".equals(linkCategory) || "APRenewal".equals(linkCategory) || "APUpgrade".equals(linkCategory)) {
            bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY, this.commerceCheckoutEnvironment.getSalesChatCampaignId());
            bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY, this.commerceCheckoutEnvironment.getSalesChatAnnualPassEngagementId());
            return bundle;
        }
        if (linkCategory.contains("SpecialEvent")) {
            bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY, this.commerceCheckoutEnvironment.getSalesChatCampaignId());
            bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY, this.commerceCheckoutEnvironment.getSalesChatSpecialEventsEngagementId());
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initSharedTransitionHelper() {
        SharedTransitionHelper sharedTransitionHelper = new SharedTransitionHelper(this);
        this.transitionHelper = sharedTransitionHelper;
        sharedTransitionHelper.initSecondLevelActivityTransition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        trackChatButtonClickAction();
        navigateToSalesChatScreen();
    }

    private void trackChatButtonClickAction() {
        CommerceAnalytics commerceAnalyticsN0 = this.fragmentManager.n0(R.id.fragment_container);
        if (!(commerceAnalyticsN0 instanceof CommerceAnalytics)) {
            throw new ClassCastException("Fragment should implement " + CommerceAnalytics.class.getSimpleName());
        }
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getPageDetailName(commerceAnalyticsN0.getAnalyticsPageDetailName()));
        if ("TktSales".equals(this.checkoutConfig.getAnalyticsConfiguration().getLinkCategory())) {
            iVar.c(AnalyticsContextData.LINK_CATEGORY, "TicketSales");
        } else {
            iVar.c(AnalyticsContextData.LINK_CATEGORY, this.checkoutConfig.getAnalyticsConfiguration().getLinkCategory());
        }
        this.commonAnalyticsManager.trackSalesChatClickAction(iVar);
    }

    public void announceScreenName(String str) {
        getStackComponent().getToolbar().announceTitleContentDescription();
    }

    public void canUseNavLink(boolean z, CardTypeEnum cardTypeEnum) {
    }

    public void denied(jm.f fVar) {
    }

    public void deniedPermanently(jm.f fVar) {
    }

    public void displayErrorMessage(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        this.backFromDismiss = false;
        Intent intent = new Intent();
        intent.putExtra(FINISH_FROM_DISMISS, this.backFromDismiss);
        intent.putExtra(RESET_FLOW, this.resetFlow);
        intent.putExtra(FINISH_FLOW_INFORMATION, this.finishFlowInformation);
        intent.putExtra(FINISH_FLOW_EXTRA_DATA, this.finishFlowExtraData);
        intent.putExtra(CHECKOUT_ID, this.fastPassCheckoutManager.getCheckoutId());
        setResult(this.activityResultCode, intent);
        super.finish();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void finishCheckoutBackHandling() {
        this.finishFlowInformation = FINISHED_FROM_BACK_BUTTON;
        finishCheckoutFlowBackButton();
    }

    public void finishCheckoutFlowBackButton() {
        this.resetFlow = false;
        this.activityResultCode = 100;
        finish();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void finishCheckoutFlowFailure() {
        this.resetFlow = true;
        this.activityResultCode = 100;
        finish();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void finishCheckoutFlowSuccess() {
        this.resetFlow = true;
        this.activityResultCode = 101;
        finish();
    }

    @Nullable
    public View getBottomBarView() {
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.activity_commerce_checkout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c getNavigator() {
        return this.navigator;
    }

    @NotNull
    public ScreenBaymaxDesign.Type getScreenDesign() {
        return ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.SessionProvider
    public String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public NavigationUtils getSnowballNavigationUtils() {
        return null;
    }

    public void granted(jm.f fVar) {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.views.LoaderDialogFragment.ShowProgressOverlay
    public void hideProgressOverlay() {
        LoaderDialogFragment loaderDialogFragmentO0 = this.fragmentManager.o0(LoaderDialogFragment.OVERLAY_DIALOG_TAG);
        if (loaderDialogFragmentO0 != null) {
            loaderDialogFragmentO0.dismiss();
        }
        if (this.chatCTA == null || !this.checkoutConfig.getReviewAndPurchaseConfiguration().withSalesChatButton()) {
            return;
        }
        this.chatCTA.setAlpha(1.0f);
        this.chatCTA.setEnabled(true);
    }

    public void isViewCompact(boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler, com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentActions
    public void navigateOneStepBack() {
        this.navigator.j();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToAddNewCreditCard(String str, String str2, Phone phone, Card card, boolean z, String str3) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToAssignTicketFragment(AssignTicketFragment assignTicketFragment) {
        this.navigator.v(assignTicketFragment).withAnimations(new e()).m().navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationFragment.ConfirmationNavigationListener, com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToConfirmationExit(NavigationEntry navigationEntry) {
        this.finishFlowInformation = FINISHED_FROM_EXIT_CTA;
        this.navigator.o(navigationEntry);
        finishCheckoutFlowSuccess();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToConfirmationFastPass(NavigationEntry navigationEntry) {
        this.navigator.o(navigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToConfirmationScreen(String str, CheckoutConfig checkoutConfig, ExitCtaAction exitCtaAction, FastPassCtaAction fastPassCtaAction, String str2) {
        this.navigator.v(ConfirmationFragment.newInstance(str, checkoutConfig, exitCtaAction, fastPassCtaAction, str2)).withAnimations(new e()).m().navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToDemographicInfoScreen(String str, String[] strArr, String str2, UserDataContainer userDataContainer) {
        this.navigator.v(CommerceAPDemographicInfoFragment.newInstance(str, strArr, str2, userDataContainer)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToEditCreditCard(CardInformation cardInformation, Profile profile, Phone phone, String str) {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToEditOneTimeUse(String str, String str2, Phone phone, Card card, boolean z, String str3) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToElectronicDisclosure(StringLegalCopyConfig stringLegalCopyConfig) {
        this.navigator.v(StringLegalCopyFragment.newInstance(stringLegalCopyConfig)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToFlResidencyValidation(NavigationEntry navigationEntry) {
        this.navigator.o(navigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToFriendsAndFamily(AssignTicketItem assignTicketItem) {
        this.navigator.v(FriendsAndFamilyFragment.newInstance(assignTicketItem.getTicketName(), assignTicketItem.getAgeGroup(), this.checkoutConfig)).p(FriendsAndFamilyFragment.TAG).withAnimations(new e()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToImportantDetails(String str, List<ImportantDetails> list, String str2) {
        this.navigator.v(ImportantDetailsFragment.newInstance(str, list, this.checkoutConfig.getAnalyticsConfiguration(), false, false)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToImportantDetailsFromAnnualPasses(String str, List<ImportantDetails> list, String str2) {
        this.navigator.v(ImportantDetailsFragment.newInstance(str, list, this.checkoutConfig.getAnalyticsConfiguration(), true, false)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToLinkClicked(String str) {
        if (URLUtil.isValidUrl(str) || StringUtils.isDeepLinkValid(str)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToLogin() {
        if (this.lightBoxNavigationEntryBuilder == null) {
            LightBoxNavigationEntry.Builder builderWithCallbacks = this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity.1
                public boolean onCancel() {
                    CheckoutActivity.this.finishCheckoutBackHandling();
                    CheckoutActivity.this.lightBoxNavigationEntryBuilder = null;
                    return false;
                }

                public boolean onError() {
                    return false;
                }

                public boolean onSuccess() {
                    Fragment fragmentN0 = CheckoutActivity.this.fragmentManager.n0(R.id.fragment_container);
                    if (fragmentN0 instanceof ReviewAndPurchaseFragment) {
                        ReviewAndPurchaseFragment reviewAndPurchaseFragment = (ReviewAndPurchaseFragment) fragmentN0;
                        reviewAndPurchaseFragment.setRePopulateDpayWidget(false);
                        reviewAndPurchaseFragment.reloadData();
                    }
                    CheckoutActivity.this.lightBoxNavigationEntryBuilder = null;
                    return false;
                }
            });
            this.lightBoxNavigationEntryBuilder = builderWithCallbacks;
            navigate(null, builderWithCallbacks.build());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToPricingModal(ArrayList<KPricingModalInfo> arrayList, CreateOrderModel createOrderModel) {
        this.navigator.v(KPricingModalFragment.newInstance(arrayList, createOrderModel)).withAnimations(new d()).navigate();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToRestartFlow() {
        this.finishFlowInformation = FINISHED_FROM_RESET_FLOW;
        finishCheckoutFlowSuccess();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToSalesChatScreen() {
        try {
            CommerceFragment commerceFragment = (CommerceFragment) getSupportFragmentManager().n0(R.id.fragment_container);
            if (commerceFragment instanceof ReviewAndPurchaseFragment) {
                u.b(this);
                ((ReviewAndPurchaseFragment) commerceFragment).onNavigateToSalesChatScreen();
            } else if (commerceFragment instanceof ViewAndSignAgreementFragment) {
                u.b(this);
                ((ViewAndSignAgreementFragment) commerceFragment).onNavigateToSalesChatScreen();
            }
            this.navigator.o(new DeepLinkNavigationEntry.b().j(com.disney.wdpro.commons.deeplink.e.ASYNC_MESSAGING.getLink()).o(generateSalesChatBundle()).k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToStrictTermsAndConditions(String str, List<ImportantDetails> list, boolean z) {
        this.navigator.v(StrictTermsAndConditionsFragment.newInstance(str, list, z, this.checkoutConfig)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToTermsAndConditions(String str, List<ImportantDetails> list, String str2) {
        this.navigator.v(ImportantDetailsFragment.newInstance(str, list, this.checkoutConfig.getAnalyticsConfiguration(), true, true)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void navigateToViewAndSignAgreement(SignContractDTO signContractDTO, String str, ExpressCheckoutRequest expressCheckoutRequest, CheckoutConfig checkoutConfig) {
        this.navigator.v(ViewAndSignAgreementFragment.newInstance(signContractDTO, str, expressCheckoutRequest, checkoutConfig)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        Fragment fragmentN0 = this.fragmentManager.n0(R.id.fragment_container);
        if ((fragmentN0 instanceof ReviewAndPurchaseFragment) || (fragmentN0 instanceof StringLegalCopyFragment) || (fragmentN0 instanceof ViewAndSignAgreementFragment)) {
            fragmentN0.onActivityResult(ActivityResultUtils.internalAndroidRequestCodeToFragment(i), i2, intent);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
    }

    public void onAddEditPaymentMethodDismissed() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAddGuestItemClick(AssignTicketFragment assignTicketFragment, List<? extends UIPerson> list) {
        FragmentNavigationEntry fragmentNavigationEntryK = this.navigator.v(AddGuestFragment.newInstance(list)).m().k();
        openFriendPanelActivity(this, new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withRequestCode(10000).withListenerFragment(assignTicketFragment).withIntent(AddGuestActivity.createIntent(this, fragmentNavigationEntryK)));
    }

    public void onAppliedAmountChange(@NotNull DisplayCard displayCard) {
    }

    public void onBackPressed() {
        CustomBackPressHandler customBackPressHandlerN0 = this.fragmentManager.n0(R.id.fragment_container);
        this.backFromDismiss = false;
        if (customBackPressHandlerN0 instanceof CommerceAnalytics) {
            this.commonAnalyticsManager.trackBackPressAction(((CommerceAnalytics) customBackPressHandlerN0).getAnalyticsLinkCategory());
        }
        if (customBackPressHandlerN0 instanceof CustomBackPressHandler ? customBackPressHandlerN0.customBackHandling() : false) {
            return;
        }
        super.onBackPressed();
    }

    public void onCameraRequest() {
    }

    public void onCanModifyAmount(boolean z) {
    }

    public void onCardsProcessed(boolean z, @Nullable ProcessedCards processedCards, @Nullable Throwable th, boolean z2) {
        this.paymentWidgetHandler.onCardsProcessed(z, processedCards, th);
    }

    public void onConfirmClick(UIFriend uIFriend) {
        FriendsAndFamilyFragment friendsAndFamilyFragment = (FriendsAndFamilyFragment) this.fragmentManager.o0(FriendsAndFamilyFragment.TAG);
        if (friendsAndFamilyFragment != null) {
            friendsAndFamilyFragment.onConfirmClick(uIFriend);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        initSharedTransitionHelper();
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            this.checkoutConfig = (CheckoutConfig) intent.getSerializableExtra(CHECKOUT_CONFIG);
            this.exitCtaAction = (ExitCtaAction) intent.getParcelableExtra(EXIT_CTA_ACTION);
            this.fastPassCtaAction = (FastPassCtaAction) intent.getParcelableExtra(FASTPASS_CTA_ACTION);
        }
        this.commerceCheckoutDataManager.setCheckoutBody(this.checkoutConfig.getCheckoutBody());
        this.commerceCheckoutDataManager.setSellableOnDate(this.checkoutConfig.getSellableOnDate());
        this.commerceCheckoutDataManager.setCreateOrderPathExtension(this.checkoutConfig.getCreateOrderPathExtension());
        this.commerceCheckoutDataManager.setPaymentWidgetConfigHelper(new PaymentWidgetConfigHelper(this.checkoutConfig.getReviewAndPurchaseConfiguration()));
        this.profileManager.setPaymentWidgetConfigHelper(new PaymentWidgetConfigHelper(this.checkoutConfig.getReviewAndPurchaseConfiguration()));
        this.fragmentManager = getSupportFragmentManager();
        this.commonAnalyticsManager = new CommonAnalyticsManager(this.analyticsHelper, this.checkoutConfig.getAnalyticsConfiguration(), this.crashHelper);
        if (this.parkAppConfiguration.h().equals("WDW") || this.parkAppConfiguration.h().equals("Walt Disney World")) {
            c cVar = this.navigator;
            this.friendNavigation = new FriendNavigatorImpl(cVar, new NavigationUtils(this, this.transitionHelper, cVar));
        }
        if (bundle == null) {
            this.navigator.v(ReviewAndPurchaseFragment.newInstance(this.checkoutConfig, this.exitCtaAction, this.fastPassCtaAction)).m().navigate();
        }
        if (this.checkoutConfig.getReviewAndPurchaseConfiguration().withSalesChatButton()) {
            AnimatedFloatingButton animatedFloatingButtonFindViewById = findViewById(R.id.checkout_chat_button);
            this.chatCTA = animatedFloatingButtonFindViewById;
            if (animatedFloatingButtonFindViewById == null || !this.checkoutConfig.getReviewAndPurchaseConfiguration().withSalesChatButton()) {
                return;
            }
            this.chatCTA.l(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.CHAT_BUTTON_LABEL), new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.activities.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onCreate$0(view);
                }
            });
            this.chatCTA.m();
            this.chatCTA.setAccessibilityTraversalAfter(R.id.snowball_header_screen_name);
        }
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.fastPassCheckoutManager.release();
    }

    public void onError(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
    }

    public void onFriendsLoaded(int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.ContractActionListener
    public void onKeySectionClicked(String str, Contract contract) {
        this.navigator.v(KeySectionFragment.newInstance(str, contract)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    public void onLoading(boolean z) {
    }

    public void onOneClickPaymentEvent(DisplayCard displayCard) {
    }

    public void onPointerCaptureChanged(boolean z) {
    }

    public void onReadyToProcess(boolean z, @Nullable List<BasicCardDetails> list) {
        this.paymentWidgetHandler.onReadyToProcess(z, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.r*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1000) {
            r rVar = new r();
            rVar.a(jm.f.CAMERA, new p("", this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.CAMERA_PERMISSION_MESSAGE)));
            z.l(this, strArr, iArr, rVar, this.analyticsHelper, this);
        }
    }

    public void onSavePayment(PaymentReference paymentReference, Card card, Phone phone, boolean z) {
        this.checkoutPaymentMethodsManager.onSavePayment(paymentReference, card, phone);
        onBackPressed();
    }

    public void onSessionLoaded(boolean z, @Nullable Throwable th) {
        this.paymentWidgetHandler.onSessionLoaded(z, th);
    }

    public void onTimerStarted(double d) {
    }

    public void onUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        PaymentsAnalytics paymentsAnalyticsN0 = this.fragmentManager.n0(R.id.fragment_container);
        if (paymentsAnalyticsN0 instanceof PaymentsAnalytics) {
            paymentsAnalyticsN0.onPaymentsAnalyticsEvent(paymentsAnalyticsEvent);
        }
    }

    public void openFriendPanelActivity(Activity activity, FriendNavigatorImpl.NavigationInformation navigationInformation) {
        this.friendNavigation.openFriendPanelActivity(activity, navigationInformation);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.ActivityResultListener
    public void registerCommerceListenerHandlers(Map<CommerceListenerId, CommerceListenerHandler> map) {
        this.commerceListenerHandlers = map;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment.ActivityResultListener
    public void registerPermissionResultHandlers(List<PermissionResultHandler> list) {
        this.permissionResultHandlers = list;
    }

    public void sessionNeedsExtending() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationFragment.ConfirmationNavigationListener
    public void setResultOk() {
        setResult(-1);
    }

    public void setScreenTitleContentDescription(String str) {
        if (y.b(str)) {
            return;
        }
        getStackComponent().setTitleAndContentDescription(str, str);
        TextSwitcher headerViewTitle = getStackComponent().getToolbar().getHeaderViewTitle();
        headerViewTitle.setImportantForAccessibility(1);
        headerViewTitle.setFocusable(true);
        headerViewTitle.setFocusableInTouchMode(true);
    }

    @Deprecated
    public void setScreenTitleContentDescriptionWithoutHeading(String str) {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.views.LoaderDialogFragment.ShowProgressOverlay
    public void showProgressOverlay(String str) {
        LoaderDialogFragment.newInstance(str).show(this.fragmentManager, LoaderDialogFragment.OVERLAY_DIALOG_TAG);
        if (this.chatCTA == null || !this.checkoutConfig.getReviewAndPurchaseConfiguration().withSalesChatButton()) {
            return;
        }
        this.chatCTA.setAlpha(CERO_POINT_THREE);
        this.chatCTA.setEnabled(false);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.StrictTermsAndConditionsFragment.StrictTermsAndConditionsListener
    public void termsAndConditionsAccepted(boolean z) {
        this.checkoutTotalDueManager.setTermsAndConditionsAccepted(z);
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.FinishFlowExtraDataHandler
    public void updateFlowDataSuccess(Serializable serializable) {
        this.finishFlowExtraData = serializable;
    }

    public void updatePaymentHeader(@NotNull String str) {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.views.LoaderDialogFragment.ShowProgressOverlay
    public void updateProgressOverlayMessage(String str) {
        LoaderDialogFragment loaderDialogFragmentO0 = this.fragmentManager.o0(LoaderDialogFragment.OVERLAY_DIALOG_TAG);
        if (loaderDialogFragmentO0 != null) {
            loaderDialogFragmentO0.updateMessage(str);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void finishCheckoutFlowFailure(String str) {
        this.finishFlowInformation = str;
        finishCheckoutFlowFailure();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void finishCheckoutFlowSuccess(String str) {
        this.finishFlowInformation = str;
        finishCheckoutFlowSuccess();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler
    public void finishCheckoutFlowSuccess(Serializable serializable) {
        this.finishFlowExtraData = serializable;
        finishCheckoutFlowSuccess();
    }
}
