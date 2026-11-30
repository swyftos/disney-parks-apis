package com.disney.wdpro.photopass_plus.activities;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.Formatters;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.photopass_plus.PhotoPassPlusConstants;
import com.disney.wdpro.photopass_plus.PhotoPassPlusLauncher;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceActions;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceHelper;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceType;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.photopass_plus.di.PhotoPassPlusUIComponent;
import com.disney.wdpro.photopass_plus.di.PhotoPassPlusUIComponentProvider;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassDownFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderConfirmationFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderSummaryFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassTermsAndConditionsFragment;
import com.disney.wdpro.photopass_plus.host_app.PhotoPassPlusHostContext;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.models.PhotoPassProduct;
import com.disney.wdpro.photopass_plus.models.PurchasedProduct;
import com.disney.wdpro.photopass_plus.utils.StringsProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesParams;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DiscountGroupType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class PhotoPassPlusActivityWDW extends SalesActivity implements PhotoPassOrderConfirmationFragment.OrderConfirmationActions, BaseSelectionFragment.SalesActions, PhotoPassPaywallFragment.PayWallActions, ExperienceActions, StringsProvider {
    private static final DiscountGroupType DISCOUNT_GROUP_TYPE = DiscountGroupType.STD_GST;
    public static final String KEY_AB_EXPERIENCE_TYPE = "key_ab_experience_type";
    public static final String KEY_GUEST_MEDIA_INFO = "key_guest_media_info";
    public static final String KEY_LINK_PHOTOS_NAVIGATION_ENTRY = "key_link_photos_navigation_entry";
    public static final String KEY_LINK_TICKET_NAVIGATION_ENTRY = "key_link_ticket_navigation_entry";
    public static final String KEY_MULTI_DAY_ALREADY_PURCHASED = "key_multi_day_already_purchased";
    private static final String KEY_NEXT_STEP_KEY = "key_next_step";
    public static final String KEY_PULL_DOWN_BUTTON_NAVIGATION_ENTRY = "key_pull_down_button_navigation_entry";

    @Deprecated
    public static final int MEMORYMAKER_BOOKED_ORDER = 200;

    @Deprecated
    public static final int MEMORYMAKER_PENDED_ORDER = 150;
    private static final int NUM_ALL_AGES_TICKETS = 1;
    protected static final int REQUEST_CODE_LINK_PASSES = 32435;
    protected static final int REQUEST_CODE_LINK_PHOTOS = 32436;
    protected static final String SHOW_LINK_SUCCESSFUL = "SHOW_LINK_SUCCESSFUL";
    private static final int UNDEFINED_VERSION_CODE = -1;
    private ExperienceHelper abExperienceHelper;
    private ExperienceType abExperienceType;
    protected CommerceCheckoutDelegate commerceCheckoutDelegate;
    private NavigationEntry<?> linkItToYourTicketAndPasses;
    private NavigationEntry<?> linkYourPhotos;
    protected CapturedMediaInfo mediaInfo;
    private boolean multiDayAlreadyPurchased;
    private NextStep nextStep = NextStep.NOT_DEFINED;
    private PhotoPassPlusEnvironment photoPassPlusEnvironment;
    private PhotoPassPlusHostContext photoPassPlusHostContext;
    private PhotoPassPlusUIComponent photoPassPlusUIComponent;
    private NavigationEntry<?> pullDownButtonNavigation;

    /* JADX INFO: renamed from: com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$photopass_plus$activities$PhotoPassPlusActivityWDW$NextStep;

        static {
            int[] iArr = new int[NextStep.values().length];
            $SwitchMap$com$disney$wdpro$photopass_plus$activities$PhotoPassPlusActivityWDW$NextStep = iArr;
            try {
                iArr[NextStep.LINK_PASSES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopass_plus$activities$PhotoPassPlusActivityWDW$NextStep[NextStep.LINK_PHOTOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopass_plus$activities$PhotoPassPlusActivityWDW$NextStep[NextStep.PULL_DOWN_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopass_plus$activities$PhotoPassPlusActivityWDW$NextStep[NextStep.NOT_DEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private enum NextStep {
        NOT_DEFINED,
        LINK_PASSES,
        LINK_PHOTOS,
        PULL_DOWN_BUTTON
    }

    private NavigationEntry<?> generateNavigationPhotoPassLinkPhotos(NavigationEntry<?> navigationEntry) {
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b((Intent) navigationEntry.getTarget());
        bVar.withAnimations(navigationEntry.getAnimations()).v(REQUEST_CODE_LINK_PHOTOS);
        if (navigationEntry.isSticky()) {
            bVar.sticky();
        }
        return bVar.m();
    }

    private NavigationEntry<?> generateNavigationPullDownButton(NavigationEntry<?> navigationEntry) {
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b((Intent) navigationEntry.getTarget());
        bVar.withAnimations(navigationEntry.getAnimations()).w(d.STACK);
        if (navigationEntry.isSticky()) {
            bVar.sticky();
        }
        return bVar.m();
    }

    private NavigationEntry<?> generateNavigationTicketAndPasses(NavigationEntry<?> navigationEntry) {
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b((Intent) navigationEntry.getTarget());
        bVar.withAnimations(navigationEntry.getAnimations()).w(d.STACK).v(REQUEST_CODE_LINK_PASSES);
        if (navigationEntry.isSticky()) {
            bVar.sticky();
        }
        return bVar.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getVersionCode() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$0(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str, String str2) {
        if (str2 != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str2, Map.class);
                    if (!map.containsKey("enableUnifiedCheckout") || !((Boolean) map.get("enableUnifiedCheckout")).booleanValue()) {
                        goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
                        return;
                    } else {
                        goToUnifiedCheckout(selectedTicketProducts);
                        Objects.toString(map.get("enableUnifiedCheckout"));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
                return;
            }
        }
        goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setActivityResult(PurchasedProduct purchasedProduct) {
        Intent intent = new Intent();
        intent.putExtra(PhotoPassPlusLauncher.PURCHASED_PRODUCT_KEY, purchasedProduct);
        setResult(-1, intent);
    }

    private void setConfirmationExitNavigationData(PurchasedProduct purchasedProduct) {
        if (getExitNavigation() != null) {
            ((Intent) getExitNavigation().getTarget()).putExtra(PhotoPassPlusLauncher.PURCHASED_PRODUCT_KEY, purchasedProduct);
        }
    }

    private void setPullDownExitNavigationData(PurchasedProduct purchasedProduct) {
        NavigationEntry<?> navigationEntry = this.pullDownButtonNavigation;
        if (navigationEntry != null) {
            ((Intent) navigationEntry.getTarget()).putExtra(PhotoPassPlusLauncher.PURCHASED_PRODUCT_KEY, purchasedProduct);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupExperience() {
        String userSwid;
        try {
            userSwid = ((com.disney.wdpro.commons.d) this).authenticationManager.getUserSwid();
        } catch (NullPointerException e) {
            e.toString();
            userSwid = "";
        }
        this.abExperienceType = (ExperienceType) getIntent().getSerializableExtra(KEY_AB_EXPERIENCE_TYPE);
        this.abExperienceHelper = new ExperienceHelper(userSwid, getApplication(), getVersionCode(), this.abExperienceType);
    }

    private boolean shouldShowAlaCarte() {
        CapturedMediaInfo capturedMediaInfo = this.mediaInfo;
        boolean z = capturedMediaInfo != null && capturedMediaInfo.isPicture();
        ExperienceType experienceType = this.abExperienceType;
        return z && (experienceType != null ? ExperienceType.A_LA_CARTE.equals(experienceType) : true);
    }

    @Override // com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment.PayWallActions
    public CapturedMediaInfo getCaptureMediaInfo() {
        return this.mediaInfo;
    }

    public int getCustomResId(int i) {
        return i;
    }

    protected GuestGroup getGuestGroup() {
        return GuestGroup.WDW;
    }

    public Formatters getMessageFormatter() {
        return new Formatters(this.photoPassPlusHostContext.getHelpDeskPhoneNumber());
    }

    public String getMobileWebTicketsUrl() {
        return this.photoPassPlusEnvironment.getMobileWebPhotoPassPlusUrl();
    }

    protected FragmentNavigationEntry.b getNavigationBuilderForFirstFragment(boolean z, String str, TicketSalesParams ticketSalesParams) {
        return ((com.disney.wdpro.commons.d) this).navigator.v(PhotoPassPaywallFragment.newInstance(ticketSalesParams.getProductCategoryDetails(), ticketSalesParams.getWebStoreId(), ticketSalesParams.getDestinationId(), ticketSalesParams.getAffiliationType(), str, (Calendar) ticketSalesParams.getSellableOnDate().h())).m();
    }

    public BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l) {
        return PhotoPassOrderConfirmationFragment.newInstance(selectedTicketProducts, l);
    }

    public BaseOrderSummaryFragment getOrderSummaryFragment(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar) {
        return PhotoPassOrderSummaryFragment.newInstance(selectedTicketProducts, i, map);
    }

    protected final Set<TicketProductType.ProductId> getProductIds(ProductCategoryType productCategoryType) {
        HashSet hashSetG = t2.g();
        if (productCategoryType == ProductCategoryType.PHOTO_PASS) {
            hashSetG.add(TicketProductType.ProductId.PHOTO_PASS_PLUS);
            return hashSetG;
        }
        if (productCategoryType == ProductCategoryType.MEMORY_MAKER) {
            hashSetG.add(TicketProductType.ProductId.MEMORY_MAKER);
        }
        return hashSetG;
    }

    protected TicketProductParameters getTicketForAllAges(int i, TicketProductType ticketProductType) {
        return TicketProductParameters.builder().setTicketProductType(ticketProductType).setNumberOfDays(i).setNumAllAgesTickets(1).setDiscountGroupType(DISCOUNT_GROUP_TYPE.getDiscountGroupId()).build();
    }

    public v0<TicketProductParameters> getTicketProducts() {
        TicketProductType ticketProductType = new TicketProductType(TicketProductType.ProductId.MEMORY_MAKER.getId());
        v0.a aVarM = v0.m();
        ArrayList arrayList = new ArrayList();
        TicketProductParameters ticketForAllAges = getTicketForAllAges(1, ticketProductType);
        this.multiDayAlreadyPurchased = false;
        arrayList.add(getTicketForAllAges(14, ticketProductType));
        arrayList.add(ticketForAllAges);
        if (shouldShowAlaCarte()) {
            arrayList.add(getTicketForAllAges(0, ticketProductType));
        }
        Boolean bool = (Boolean) ((SalesActivity) this).remoteConfiguration.getAsType(PhotoPassPlusConstants.PRIORITY_PHOTOPASS_1DMM_ANDROID, Boolean.class);
        if (bool != null ? bool.booleanValue() : false) {
            arrayList.remove(ticketForAllAges);
            arrayList.add(0, ticketForAllAges);
        }
        return aVarM.k(arrayList).m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void goToNativeCheckout(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str) {
        ((com.disney.wdpro.commons.d) this).navigator.w(this.commerceCheckoutDelegate.buildPhotoPassCheckoutAppIntent(this, this, selectedTicketProducts, calendar, this.mediaInfo, ((SalesActivity) this).ticketSalesParams.isNewRelicAnalyticsTrackerEnabled())).w(d.STACK).v(CommerceCheckoutDelegate.COMMERCE_CHECKOUT_REQUEST_CODE_FINISH_FLOW).navigate();
    }

    protected boolean isInOrderSummaryScreen() {
        return getSupportFragmentManager().o0(PhotoPassOrderSummaryFragment.class.getSimpleName()) != null;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == REQUEST_CODE_LINK_PASSES && i2 == -1) {
            setConfirmationExitNavigationDataForLinkingFlow();
            showNextCallToActionScreen();
        } else if (i == REQUEST_CODE_LINK_PHOTOS && i2 == -1) {
            finish();
        } else if (i != 355 || i2 != 101) {
            super.onActivityResult(i, i2, intent);
        } else {
            setPurchaseResult(BookingStatus.BOOKED, this.commerceCheckoutDelegate.getPhotoPassProduct());
            showNextCallToActionScreen();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setupExperience();
        setResult(0);
        PhotoPassPlusUIComponent photoPassUIComponent = ((PhotoPassPlusUIComponentProvider) getApplication()).getPhotoPassUIComponent();
        this.photoPassPlusUIComponent = photoPassUIComponent;
        this.photoPassPlusEnvironment = photoPassUIComponent.getPhotoPassPlusEnvironment();
        this.photoPassPlusHostContext = this.photoPassPlusUIComponent.getPhotoPassPlusHostContext();
        this.commerceCheckoutDelegate = new CommerceCheckoutDelegate();
        this.mediaInfo = (CapturedMediaInfo) getIntent().getSerializableExtra(KEY_GUEST_MEDIA_INFO);
        this.multiDayAlreadyPurchased = getIntent().getBooleanExtra(KEY_MULTI_DAY_ALREADY_PURCHASED, false);
        this.linkItToYourTicketAndPasses = getIntent().getParcelableExtra(KEY_LINK_TICKET_NAVIGATION_ENTRY);
        this.linkYourPhotos = getIntent().getParcelableExtra(KEY_LINK_PHOTOS_NAVIGATION_ENTRY);
        this.pullDownButtonNavigation = getIntent().getParcelableExtra(KEY_PULL_DOWN_BUTTON_NAVIGATION_ENTRY);
        if (bundle != null) {
            this.nextStep = (NextStep) bundle.getSerializable(KEY_NEXT_STEP_KEY);
        }
    }

    @Subscribe
    public void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        if (loginDataEvent.isSuccess()) {
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$photopass_plus$activities$PhotoPassPlusActivityWDW$NextStep[this.nextStep.ordinal()];
            if (i == 1) {
                showTicketAndPasses();
            } else if (i == 2) {
                showLinkPhotos();
            } else {
                if (i != 3) {
                    return;
                }
                showPullDownButtonNavigation();
            }
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(KEY_GUEST_MEDIA_INFO, this.mediaInfo);
        bundle.putSerializable(KEY_NEXT_STEP_KEY, this.nextStep);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void resetFlow() {
        cleanupData();
        if (!shouldBackPressResultInResetFlow()) {
            SalesLauncher salesLauncherWithNewRelicAnalyticsTracker = new PhotoPassPlusLauncher(this).withLinkTicketNavigation(this.linkItToYourTicketAndPasses).withLinkPhotosNavigation(this.linkYourPhotos).withPullDownButtonNavigation(this.pullDownButtonNavigation).forSpecificMedia(this.mediaInfo).withGuestGroup(getGuestGroup()).withProductCategoryType(((SalesActivity) this).ticketSalesParams.getProductCategoryDetails().getProductCategoryType()).withHomeNavigation(getHomeNavigation()).withConfirmationExitNavigation(getExitNavigation()).withSellableOnDate((Calendar) ((SalesActivity) this).ticketSalesParams.getSellableOnDate().h()).withNewRelicAnalyticsTracker(((SalesActivity) this).ticketSalesParams.isNewRelicAnalyticsTrackerEnabled());
            for (Map.Entry entry : ((SalesActivity) this).ticketSalesParams.getSupportedPaymentTypes().entrySet()) {
                salesLauncherWithNewRelicAnalyticsTracker.withSupportedPaymentType((SupportedPaymentType) entry.getKey(), (Class) entry.getValue());
            }
            ((com.disney.wdpro.commons.d) this).navigator.w(salesLauncherWithNewRelicAnalyticsTracker.getIntent()).w(d.STACK).navigate();
        }
        finish();
    }

    protected void sendUnifiedCheckoutABTestingRequest(final SelectedTicketProducts selectedTicketProducts, final int i, final Calendar calendar, final x xVar, final String str) {
        ((SalesActivity) this).abTestingHelper.a(((SalesActivity) this).parkAppConfiguration.h().equals("WDW") || ((SalesActivity) this).parkAppConfiguration.h().equals("Walt Disney World") ? "MDX_Mobile_Unified_Checkout_Mbox" : "DLR_Mobile_Unified_Checkout_Mbox", "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.photopass_plus.activities.b
            public final void processResponse(String str2) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$0(selectedTicketProducts, i, calendar, xVar, str, str2);
            }
        });
    }

    protected void setConfirmationExitNavigationDataForLinkingFlow() {
        if (getExitNavigation() != null) {
            ((Intent) getExitNavigation().getTarget()).putExtra(SHOW_LINK_SUCCESSFUL, true);
        }
    }

    public void setLinkItToYourPhotosButtonVisibility(View view) {
        view.setVisibility(8);
    }

    @Override // com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderConfirmationFragment.OrderConfirmationActions
    public void setPurchaseResult(BookingStatus bookingStatus, PhotoPassProduct photoPassProduct) {
        PurchasedProduct purchasedProduct = new PurchasedProduct(photoPassProduct, bookingStatus, getCaptureMediaInfo() != null ? getCaptureMediaInfo().getGuestMediaId() : null);
        setActivityResult(purchasedProduct);
        setConfirmationExitNavigationData(purchasedProduct);
        setPullDownExitNavigationData(purchasedProduct);
    }

    protected boolean shouldBackPressResultInResetFlow() {
        return getSupportFragmentManager().o0(PhotoPassOrderConfirmationFragment.class.getSimpleName()) != null;
    }

    @Override // com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment.PayWallActions
    public void showLinkPhotos() {
        if (!((com.disney.wdpro.commons.d) this).authenticationManager.isUserAuthenticated()) {
            this.nextStep = NextStep.LINK_PHOTOS;
            showSignInActivity();
            return;
        }
        this.nextStep = NextStep.NOT_DEFINED;
        NavigationEntry<?> navigationEntry = this.linkYourPhotos;
        if (navigationEntry != null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(generateNavigationPhotoPassLinkPhotos(navigationEntry));
        }
    }

    public void showOrderSummaryScreen(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str) {
        if (!ProductCategoryType.MEMORY_MAKER.equals(selectedTicketProducts.getProductCategoryType()) || !UniversalCheckoutToggleUtils.isUnifiedCheckoutMemoryMakerEnabled(((SalesActivity) this).appVersionUtils, ((SalesActivity) this).remoteConfiguration, ((SalesActivity) this).unifiedCheckoutSecretConfig)) {
            goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
        } else if (((SalesActivity) this).appVersionUtils.b((String) ((SalesActivity) this).remoteConfiguration.getAsType("minAppVersionForPhotopassAPPCheckoutAndroid", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest(selectedTicketProducts, i, calendar, xVar, str);
        } else {
            goToUnifiedCheckout(selectedTicketProducts);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment.PayWallActions
    public void showPullDownButtonNavigation() {
        if (!((com.disney.wdpro.commons.d) this).authenticationManager.isUserAuthenticated()) {
            this.nextStep = NextStep.PULL_DOWN_BUTTON;
            showSignInActivity();
            return;
        }
        this.nextStep = NextStep.NOT_DEFINED;
        NavigationEntry<?> navigationEntry = this.pullDownButtonNavigation;
        if (navigationEntry == null) {
            finish();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(generateNavigationPullDownButton(navigationEntry));
            overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        }
    }

    public void showSalesDownScreen(SalesBaseFragment.DownScreenReasons downScreenReasons, PurchaseFlowType purchaseFlowType) {
        ((com.disney.wdpro.commons.d) this).navigator.v(PhotoPassDownFragment.newInstance(downScreenReasons, ((SalesActivity) this).ticketSalesParams.getWebStoreId(), ((SalesActivity) this).ticketSalesParams.getProductCategoryDetails())).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showSignInActivity() {
        ((com.disney.wdpro.commons.d) this).navigator.o(((SalesActivity) this).profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).build());
    }

    public void showTermsAndConditionsScreen(Fragment fragment, boolean z, boolean z2, v0<Policy> v0Var, WebStoreId webStoreId) {
        PhotoPassTermsAndConditionsFragment photoPassTermsAndConditionsFragmentNewInstance = PhotoPassTermsAndConditionsFragment.newInstance(v0Var, z, z2, webStoreId);
        photoPassTermsAndConditionsFragmentNewInstance.setTargetFragment(fragment, 1);
        FragmentNavigationEntry.b bVarV = ((com.disney.wdpro.commons.d) this).navigator.v(photoPassTermsAndConditionsFragmentNewInstance);
        int i = R.anim.ts_slide_in_right;
        int i2 = R.anim.ts_slide_out_left;
        bVarV.withAnimations(new NavigationEntry.b(i, i2, i, i2)).navigate();
    }

    @Override // com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment.PayWallActions
    public void showTicketAndPasses() {
        if (!((com.disney.wdpro.commons.d) this).authenticationManager.isUserAuthenticated()) {
            this.nextStep = NextStep.LINK_PASSES;
            showSignInActivity();
            return;
        }
        this.nextStep = NextStep.NOT_DEFINED;
        NavigationEntry<?> navigationEntry = this.linkItToYourTicketAndPasses;
        if (navigationEntry != null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(generateNavigationTicketAndPasses(navigationEntry));
        }
    }

    protected void trackCreditCardAddedByScan() {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.e(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_ADDED_CARD_VIA_SCAN, new Map.Entry[0]);
    }

    public void trackOrderConfirmationAction(String str, String str2, String str3) {
        if (this.abExperienceType != null) {
            this.abExperienceHelper.trackOrderConfirmationAction(ExperienceConstants.MDX_ENTRY_CONFIRMATION, str, str2, str3);
        }
    }

    public void trackOrderSummaryAction() {
        if (this.abExperienceType != null) {
            this.abExperienceHelper.trackOrderSummaryAction(ExperienceConstants.MDX_ENTRY_CONFIRM_AND_PURCHARSE);
        }
    }

    public void trackPaywallAction() {
        ExperienceType experienceType = this.abExperienceType;
        if (experienceType == null || experienceType == ExperienceType.UNDEFINED) {
            return;
        }
        this.abExperienceHelper.trackPaywallAction(ExperienceConstants.MDX_ENTRY_PAYWALL);
    }
}
