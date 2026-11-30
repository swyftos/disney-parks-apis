package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.ModsBody;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.PricingModal;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager;
import com.disney.wdpro.commercecheckout.mvp.models.AgeGroupCount;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterFactory;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.PaymentWidgetListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.BookingErrorMessageHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ReviewAndPurchaseModulePresenterHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager;
import com.disney.wdpro.commercecheckout.ui.managers.FastPassCheckoutManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.CartInformation;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Product;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricing;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricingModalInfo;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KSelectedParty;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PreCheckoutFlow;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PriceModalType;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ProductPricing;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.GuestModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.PaymentModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseView;
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.sticky.StickyEventListener;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class ReviewAndPurchasePresenter extends BasePresenter<ReviewAndPurchaseView> implements ReviewAndPurchaseListener, StickyEventListener {
    private final String TAG;
    private EnumSet<Affiliations.Affiliation.AffiliationType> affiliationTypeEnumSet;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private final AuthenticationManager authenticationManager;
    private List<BasicCardDetails> basicCardDetailsList;
    private BookingErrorMessageHandler bookingErrorMessageHandler;
    private boolean browserActive;
    private CheckoutConfig checkoutConfig;
    private CheckoutResourceManager checkoutResourceManager;
    private boolean clearCheckBoxes;
    private final CommerceCheckoutDataManager commerceCheckoutDataManager;
    private CommerceCheckoutResourceProvider commerceCheckoutResourceProvider;
    private final DirtyWordCheckManager dirtyWordCheckManager;
    private boolean hasCheckedResidencyValidation;
    private boolean hasPendingPricingValidation;
    private boolean initialized;
    private boolean isPeachEnabled;
    private boolean isTrackStateCalled;
    private CheckoutNavigationHandler navigationHandler;
    private final n parkAppConfiguration;
    private boolean paymentWidgetReady;
    private ReviewAndPurchasePresenterFactory presenterFactory;
    private final ReviewAndPurchaseModulePresenterHandler presenterHandler;
    private PricingModal pricingModal;
    private boolean pricingModalShown;
    private Profile profile;
    private final ProfileEnvironment profileEnvironment;
    private final ProfileManager profileManager;
    private boolean purchaseCTAActive;
    private String purchaseCTAText;
    private v reachabilityMonitor;
    private RemoteConfiguration remoteConfiguration;
    private ResidencyVerificationStatus residencyVerificationStatus;
    private ReviewAndPurchaseAnalyticsManager reviewAndPurchaseAnalyticsManagerImpl;
    private ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration;
    private boolean salesChatActive;
    private boolean scanCardActive;
    private boolean shouldReset;
    private boolean shouldShowTimerEndErrorBanner;
    private TicketOrderItemListProvider ticketOrderItemListProvider;
    private BigDecimal totalPrice;
    private boolean userNeedsFlValidation;

    /* JADX INFO: renamed from: com.disney.wdpro.commercecheckout.ui.mvp.presenters.ReviewAndPurchasePresenter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent;

        static {
            int[] iArr = new int[PaymentsAnalyticsEvent.values().length];
            $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent = iArr;
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentPaymentMethod.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[PaymentsAnalyticsEvent.UseDifferentCard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[PaymentsAnalyticsEvent.AddCardManually.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[PaymentsAnalyticsEvent.ScanCreditCard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[PaymentsAnalyticsEvent.EditPaymentMethod.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[PaymentsAnalyticsEvent.AddDisneyCard.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[PaymentsAnalyticsEvent.CheckoutPaymentWalletEdit.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Inject
    protected ReviewAndPurchasePresenter(Bus bus, CommerceCheckoutDataManager commerceCheckoutDataManager, ProfileManager profileManager, AuthenticationManager authenticationManager, BookingErrorMessageHandler bookingErrorMessageHandler, ReviewAndPurchasePresenterFactory reviewAndPurchasePresenterFactory, n nVar, DirtyWordCheckManager dirtyWordCheckManager, FastPassCheckoutManager fastPassCheckoutManager, ReviewAndPurchaseModulePresenterHandler reviewAndPurchaseModulePresenterHandler, ProfileEnvironment profileEnvironment, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CheckoutResourceManager checkoutResourceManager, v vVar) {
        super(bus);
        this.hasPendingPricingValidation = false;
        this.pricingModalShown = false;
        this.clearCheckBoxes = false;
        this.TAG = getClass().getSimpleName();
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.presenterFactory = reviewAndPurchasePresenterFactory;
        this.dirtyWordCheckManager = dirtyWordCheckManager;
        this.parkAppConfiguration = nVar;
        this.presenterHandler = reviewAndPurchaseModulePresenterHandler;
        this.profileEnvironment = profileEnvironment;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.checkoutResourceManager = checkoutResourceManager;
        this.reachabilityMonitor = vVar;
    }

    private void callExpressCheckout() {
        PaymentModuleDelegate paymentModuleDelegate = this.presenterHandler.getPaymentModuleDelegate();
        if (!this.commerceCheckoutDataManager.isAppWidgetEnabled() || paymentModuleDelegate == null || paymentModuleDelegate.isModuleDeactivated()) {
            continueExpressCheckout();
            return;
        }
        List<ExpressCheckoutRequest.Guest> listI = q1.i();
        GuestModuleDelegate guestModuleDelegate = this.presenterHandler.getGuestModuleDelegate();
        if (guestModuleDelegate != null) {
            listI = guestModuleDelegate.getGuestListForPaymentValidation();
        }
        paymentModuleDelegate.processPaymentForExpressCheckout(listI);
    }

    private void checkResidencyValidation() {
        if (!this.hasCheckedResidencyValidation && isFLResidencyEnable()) {
            this.commerceCheckoutDataManager.getUserAffiliations();
        } else if (this.hasCheckedResidencyValidation || !this.isPeachEnabled) {
            reloadReviewAndPurchaseData();
        } else {
            this.commerceCheckoutDataManager.getUserAffiliations();
        }
    }

    private void clearCVV() {
        this.presenterHandler.getPaymentModuleDelegate().clearCVV();
    }

    private ExpressCheckoutRequest createExpressCheckoutRequest() {
        ExpressCheckoutRequest.Payment paymentMethodInformation;
        String paymentSessionToken;
        TotalDueModuleDelegate totalDueModuleDelegate = this.presenterHandler.getTotalDueModuleDelegate();
        String bookingTermsAndConditionsId = totalDueModuleDelegate != null ? totalDueModuleDelegate.getBookingTermsAndConditionsId() : null;
        PaymentModuleDelegate paymentModuleDelegate = this.presenterHandler.getPaymentModuleDelegate();
        if (paymentModuleDelegate == null) {
            paymentMethodInformation = null;
            paymentSessionToken = null;
        } else if (this.commerceCheckoutDataManager.isAppWidgetEnabled()) {
            paymentSessionToken = paymentModuleDelegate.getPaymentSessionToken();
            paymentMethodInformation = null;
        } else {
            paymentMethodInformation = paymentModuleDelegate.getPaymentMethodInformation();
            paymentSessionToken = null;
        }
        GuestModuleDelegate guestModuleDelegate = this.presenterHandler.getGuestModuleDelegate();
        return new ExpressCheckoutRequest(bookingTermsAndConditionsId, this.profile.getEmail(), "USA", guestModuleDelegate != null ? guestModuleDelegate.getGuestListForExpressCheckout() : null, paymentMethodInformation, paymentSessionToken, (List) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    private ArrayList<KPricingModalInfo> createPricingInfo() {
        ?? r9;
        PreCheckoutFlow preCheckoutFlow;
        String str;
        String str2;
        ArrayList<KPricingModalInfo> arrayList = new ArrayList<>();
        Iterator it = this.pricingModal.getItems().iterator();
        while (it.hasNext()) {
            PricingModal.Item item = (PricingModal.Item) it.next();
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            boolean z = false;
            PricingModal.Item.Pricing pricing = item.getUpdatedPricing() != null ? (PricingModal.Item.Pricing) item.getUpdatedPricing().get(0) : null;
            PricingModal.Item.Pricing pricing2 = item.getCurrentPricing() != null ? (PricingModal.Item.Pricing) item.getCurrentPricing().get(0) : null;
            if (pricing == null || pricing2 == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            String str3 = "";
            String downPayment = "";
            String monthlyPayment = downPayment;
            String downPayment2 = monthlyPayment;
            String monthlyPayment2 = downPayment2;
            for (PricingModal.Item.PartyMix partyMix : item.getPartyMix()) {
                Iterator it2 = it;
                PricingModal.Item item2 = item;
                arrayList2.add(new AgeGroupCount(ModalAgeGroup.fromString(partyMix.getAgeGroup()), partyMix.getQuantity(), null, partyMix.getProductId().getValue()));
                KPricing kPricing = new KPricing(((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getUnit(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getCurrency(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getTax(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getTotal(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getMonthlyPayment(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getDownPayment());
                KPricing kPricing2 = new KPricing(((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getUnit(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getCurrency(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getTax(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getTotal(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getMonthlyPayment(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getDownPayment());
                String downPayment3 = y.b(((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getDownPayment()) ? "" : ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getDownPayment();
                monthlyPayment = y.b(((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getMonthlyPayment()) ? "" : ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getMonthlyPayment();
                PricingModal.Item.Pricing pricing3 = pricing;
                downPayment2 = y.b(((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getDownPayment()) ? "" : ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getDownPayment();
                monthlyPayment2 = y.b(((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getMonthlyPayment()) ? "" : ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getMonthlyPayment();
                String str4 = downPayment3;
                map.put(partyMix.getAgeGroup(), new KSelectedParty(kPricing, partyMix.getAgeGroup()));
                map2.put(partyMix.getAgeGroup(), new KSelectedParty(kPricing2, partyMix.getAgeGroup()));
                sb.append(AnalyticsContextData.buildPCMProductString(((PricingModal.Item.PartyMix.AlternateIdentifiers.Analytics) partyMix.getAlternateIdentifiers().getAnalytics().get(0)).getValue(), String.valueOf(partyMix.getQuantity()), ((PricingModal.Item.PartyMix.Pricing) partyMix.getCurrentPricing().get(0)).getTotal(), ((PricingModal.Item.PartyMix.Pricing) partyMix.getUpdatedPricing().get(0)).getTotal(), getPartyMixBreakdown(partyMix)));
                z = false;
                it = it2;
                item = item2;
                pricing = pricing3;
                downPayment = str4;
            }
            Iterator it3 = it;
            PricingModal.Item item3 = item;
            PricingModal.Item.Pricing pricing4 = pricing;
            boolean z2 = z;
            ProductPricing productPricingBuild = new ProductPricing.Builder().setTotal(new BigDecimal(pricing2.getTotal())).setCurrency(pricing2.getCurrency()).setSelectedPartyMap(map).build();
            ProductPricing productPricingBuild2 = new ProductPricing.Builder().setTotal(new BigDecimal(pricing4.getTotal())).setCurrency(pricing4.getCurrency()).setSelectedPartyMap(map2).build();
            String linkCategory = this.checkoutConfig.getAnalyticsConfiguration().getLinkCategory();
            linkCategory.getClass();
            switch (linkCategory.hashCode()) {
                case -1072401335:
                    r9 = linkCategory.equals("APRenewal") ? z2 : -1;
                    break;
                case -71821795:
                    r9 = linkCategory.equals("APSales") ? 1 : -1;
                    break;
                case 1898931949:
                    r9 = linkCategory.equals("APUpgrade") ? 2 : -1;
                    break;
                default:
                    r9 = -1;
                    break;
            }
            switch (r9) {
                case 0:
                    preCheckoutFlow = PreCheckoutFlow.AP_RENEWAL;
                    str = downPayment2;
                    str2 = monthlyPayment2;
                    break;
                case 1:
                    preCheckoutFlow = PreCheckoutFlow.AP_SALES;
                    str = downPayment2;
                    str2 = monthlyPayment2;
                    break;
                case 2:
                    preCheckoutFlow = PreCheckoutFlow.TICKET_TO_AP;
                    downPayment = pricing4.getDownPayment();
                    monthlyPayment = pricing4.getMonthlyPayment();
                    downPayment2 = pricing2.getDownPayment();
                    monthlyPayment2 = pricing2.getMonthlyPayment();
                    str = downPayment2;
                    str2 = monthlyPayment2;
                    break;
                default:
                    str = downPayment2;
                    str2 = monthlyPayment2;
                    preCheckoutFlow = null;
                    break;
            }
            EnumSet<Affiliations.Affiliation.AffiliationType> enumSet = this.affiliationTypeEnumSet;
            if (enumSet != null) {
                str3 = (String) enumSet.stream().map(new Function() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.d
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((Affiliations.Affiliation.AffiliationType) obj).name();
                    }
                }).collect(Collectors.joining(","));
            }
            arrayList.add(new KPricingModalInfo.Builder().setProductName(item3.getDisplayName()).setOldPricing(productPricingBuild).setNewPricing(productPricingBuild2).setPartyMixList(arrayList2).setNewDownPaymentString(downPayment).setNewMonthlyPayment(monthlyPayment).setOldDownPaymentString(str).setOldMonthlyPayment(str2).setPriceModalType(PriceModalType.ANNUAL_PASS).setPreCheckoutFlow(preCheckoutFlow).setUserSwid(this.authenticationManager.getUserSwid()).setUserAffiliations(str3).setProductString(sb.toString()).build());
            it = it3;
        }
        return arrayList;
    }

    private boolean doDirtyWordCheck() {
        return this.parkAppConfiguration.h().equals(CommerceHybridConstants.DLR_DESTINATION_CODE) || this.parkAppConfiguration.h().equals("Disneyland Resort");
    }

    private ErrorMessage getBookingStatusErrorMessage() {
        return this.bookingErrorMessageHandler.getFailedStatusErrorMessage();
    }

    private String getConfirmationScreenHeader(BookingStatus bookingStatus) {
        return BookingStatus.BOOKED.equals(bookingStatus) ? this.commerceCheckoutResourceProvider.getBookedHeader() : this.commerceCheckoutResourceProvider.getPendingHeader();
    }

    private ErrorMessage getErrorMessage(Throwable th) {
        return this.bookingErrorMessageHandler.processError(th);
    }

    private List<AgeGroupCount> getPartyMixBreakdown(PricingModal.Item.PartyMix partyMix) {
        ArrayList arrayList = new ArrayList();
        String ageGroup = partyMix.getAgeGroup();
        ModalAgeGroup modalAgeGroup = ModalAgeGroup.ADULT;
        if (!ageGroup.equals(modalAgeGroup.getName())) {
            String ageGroup2 = partyMix.getAgeGroup();
            modalAgeGroup = ModalAgeGroup.CHILD;
            if (!ageGroup2.equals(modalAgeGroup.getName())) {
                modalAgeGroup = ModalAgeGroup.ALL_AGES;
            }
        }
        arrayList.add(new AgeGroupCount(modalAgeGroup, partyMix.getQuantity(), null, partyMix.getProductId().toString()));
        return arrayList;
    }

    private String getTicketAffiliation() {
        TicketOrderItemListProvider ticketOrderItemListProvider = this.ticketOrderItemListProvider;
        return (ticketOrderItemListProvider == null || com.disney.wdpro.commons.utils.d.a(ticketOrderItemListProvider.getTicketOrderItemList())) ? "" : ((TicketOrderItem) this.ticketOrderItemListProvider.getTicketOrderItemList().get(0)).getAffiliationKey();
    }

    private boolean isBookingStatusValidToNavigateToConfirmationScreen(BookingStatus bookingStatus) {
        return bookingStatus == BookingStatus.BOOKED || bookingStatus == BookingStatus.PENDED;
    }

    private boolean isFLResidencyEnable() {
        return this.reviewAndPurchaseConfiguration.needsResidencyValidation();
    }

    private boolean isFloridaTicket() {
        TicketOrderItemListProvider ticketOrderItemListProvider = this.ticketOrderItemListProvider;
        if (ticketOrderItemListProvider == null || ticketOrderItemListProvider.getTicketOrderItemList() == null) {
            return false;
        }
        Iterator it = this.ticketOrderItemListProvider.getTicketOrderItemList().iterator();
        while (it.hasNext()) {
            if (((TicketOrderItem) it.next()).getAffiliationKey().equals(Affiliations.Affiliation.AffiliationType.FL_RESIDENT.name())) {
                return true;
            }
        }
        return false;
    }

    private boolean isZeroDollarPurchase(BigDecimal bigDecimal) {
        return BigDecimal.ZERO.compareTo(bigDecimal) == 0;
    }

    private boolean needsFLValidation(EnumSet<Affiliations.Affiliation.AffiliationType> enumSet) {
        this.userNeedsFlValidation = userNeedsFLResident(enumSet);
        return isFLResidencyEnable() && isFloridaTicket() && this.userNeedsFlValidation;
    }

    private void reloadReviewAndPurchaseData() {
        this.presenterHandler.reloadDataForPaymentMethodModulePresenter();
        loadProfile();
    }

    private void setPurchaseCTAText(CheckoutConfig checkoutConfig) {
        if (checkoutConfig.getCheckoutBody() instanceof ModsBody) {
            if (isZeroDollarPurchase(checkoutConfig.getCheckoutBody().getTotalCostToMod())) {
                this.purchaseCTAText = this.commerceCheckoutResourceProvider.getSubmitChangesButtonText();
            } else {
                this.purchaseCTAText = this.commerceCheckoutResourceProvider.getPurchaseButtonText();
            }
        }
    }

    private boolean shouldReset() {
        return (!this.shouldReset || !this.reviewAndPurchaseConfiguration.isResetFlowEnabled() || this.scanCardActive || this.salesChatActive || this.browserActive) ? false : true;
    }

    private void showPresentersViews() {
        ((ReviewAndPurchaseView) this.view).hideProcessLoader();
        this.presenterHandler.showPresentersViews();
        updateViewState();
    }

    private void showSuitableErrorBanner(t tVar) {
        ErrorMessage bookingStatusErrorMessage;
        if (this.shouldShowTimerEndErrorBanner) {
            showOutOfTimeErrorBanner();
            return;
        }
        if (tVar == null || tVar.getThrowable() == null) {
            bookingStatusErrorMessage = getBookingStatusErrorMessage();
            clearCVV();
        } else {
            bookingStatusErrorMessage = getErrorMessage(tVar.getThrowable());
        }
        if (bookingStatusErrorMessage.shouldFinishCommerceFlow()) {
            ((ReviewAndPurchaseView) this.view).showExpressCheckoutErrorBannerAndFinishFlow(bookingStatusErrorMessage.getBody());
        } else {
            ((ReviewAndPurchaseView) this.view).showExpressCheckoutErrorBanner(bookingStatusErrorMessage.getBody());
        }
    }

    private boolean userNeedsFLResident(EnumSet<Affiliations.Affiliation.AffiliationType> enumSet) {
        for (Affiliations.Affiliation.AffiliationType affiliationType : enumSet) {
            if (affiliationType.equals(Affiliations.Affiliation.AffiliationType.RESIDENCY) && affiliationType.getSubtypes().contains(Affiliations.Affiliation.AffiliationSubtype.FLORIDA)) {
                return false;
            }
        }
        return true;
    }

    public void clearCheckBoxes() {
        if (this.clearCheckBoxes) {
            this.presenterHandler.getTotalDueModuleDelegate().termsAndConditionsCheckboxClick();
            this.presenterHandler.clearRenewContract();
            this.presenterHandler.setElectronicSignatureChecked(false);
            this.clearCheckBoxes = false;
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void continueExpressCheckout() {
        this.reviewAndPurchaseAnalyticsManagerImpl.trackPurchaseAction(this.userNeedsFlValidation, this.residencyVerificationStatus);
        this.reviewAndPurchaseAnalyticsManagerImpl.trackPurchaseTimeStart();
        this.commerceCheckoutDataManager.expressCheckout(createExpressCheckoutRequest());
    }

    public void createOrder() {
        ((ReviewAndPurchaseView) this.view).showProcessLoader();
        if (this.commerceCheckoutDataManager.getValidationCreateOrderModel() == null) {
            this.commerceCheckoutDataManager.createOrder();
        } else {
            clearCheckBoxes();
            this.commerceCheckoutDataManager.handleAcceptNewPrice();
        }
    }

    public void declineCancelDialog() {
        this.reviewAndPurchaseAnalyticsManagerImpl.trackDeclineCancelAction();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void destroy() {
        this.presenterHandler.onViewDestroy();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void detachView() {
        super.detachView();
        this.presenterHandler.onViewDetached();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void expressCheckout() {
        if (!this.purchaseCTAActive) {
            showDisableModuleError();
            return;
        }
        ((ReviewAndPurchaseView) this.view).showProgressOverlay(this.commerceCheckoutResourceProvider.getLoadingMessages().iterator());
        GuestModuleDelegate guestModuleDelegate = this.presenterHandler.getGuestModuleDelegate();
        if (!doDirtyWordCheck() || guestModuleDelegate == null) {
            callExpressCheckout();
        } else {
            this.dirtyWordCheckManager.checkForDirtyWord(StringUtils.join(", ", guestModuleDelegate.getGuestFirstNames()), false);
        }
    }

    public String getAPSupportPhone() {
        return this.commerceCheckoutResourceProvider.getApHelpDeskPhoneNumber();
    }

    public String getCartInformation() {
        ArrayList<Product> productInformation = SalesChatSharedInformationUtil.getProductInformation(this.checkoutConfig.getCheckoutBody());
        String str = this.checkoutConfig.getAnalyticsConfiguration().getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_LANDING_STEM;
        CartInformation cartInformation = new CartInformation(SalesChatSharedInformationUtil.getTotalProductSize(productInformation), productInformation, this.totalPrice);
        return ((ReviewAndPurchaseView) this.view).getSalesChatErrorInformation() != null ? SalesChatSharedInformationUtil.getReviewAndPurchaseSharedInfo(str, cartInformation, ((ReviewAndPurchaseView) this.view).getSalesChatErrorInformation()) : SalesChatSharedInformationUtil.getReviewAndPurchaseSharedInfo(str, cartInformation);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public CheckoutConfig getCheckoutConfig() {
        return this.checkoutConfig;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public ExpressCheckoutRequest getExpressCheckoutRequest() {
        return createExpressCheckoutRequest();
    }

    public String getHeaderTitle() {
        return this.checkoutResourceManager.getString(this.checkoutConfig.getCheckoutBody(), CheckoutCouchbaseConstants.TITLE);
    }

    public List<ReviewAndPurchaseBaseView> getModuleViewList() {
        return this.presenterHandler.getModuleViewList();
    }

    public String getPurchaseButtonText() {
        String str = this.purchaseCTAText;
        return str == null ? this.commerceCheckoutResourceProvider.getPurchaseButtonText() : str;
    }

    public String getStickyListenerId() {
        BV bv = this.view;
        if (bv != 0) {
            return ((ReviewAndPurchaseView) bv).getStickyListenerId();
        }
        return null;
    }

    public String getTicketSalesSupportPhone() {
        return this.commerceCheckoutResourceProvider.getTicketSalesSupportPhone();
    }

    public void handlePaymentsAnalyticsEvent(PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        try {
            switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$paymentsui$constants$PaymentsAnalyticsEvent[paymentsAnalyticsEvent.ordinal()]) {
                case 1:
                case 2:
                    this.reviewAndPurchaseAnalyticsManagerImpl.trackReplacePaymentAction();
                    return;
                case 3:
                    this.reviewAndPurchaseAnalyticsManagerImpl.trackAddCardManuallyAction();
                    return;
                case 4:
                    this.reviewAndPurchaseAnalyticsManagerImpl.trackScanCardAction();
                    return;
                case 5:
                    this.reviewAndPurchaseAnalyticsManagerImpl.trackEditPaymentMethodAction();
                    return;
                case 6:
                    this.reviewAndPurchaseAnalyticsManagerImpl.trackAddDisneyCardAction();
                    return;
                case 7:
                    this.reviewAndPurchaseAnalyticsManagerImpl.trackCheckoutPaymentWalletEditAction();
                    return;
                default:
                    throw new IllegalArgumentException("PaymentsAnalyticsEvent not specified");
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    @Subscribe
    public void handleUserAffiliationsResponse(CommerceCheckoutDataManager.UserAffiliationsResponseEvent userAffiliationsResponseEvent) {
        this.residencyVerificationStatus = null;
        if (userAffiliationsResponseEvent.isSuccess()) {
            this.hasCheckedResidencyValidation = true;
            if (needsFLValidation(userAffiliationsResponseEvent.getPayload())) {
                this.reviewAndPurchaseAnalyticsManagerImpl.trackStartIdMeFlow();
                ((ReviewAndPurchaseView) this.view).startFLValidationFlow();
                return;
            }
            this.affiliationTypeEnumSet = userAffiliationsResponseEvent.getPayload();
        }
        reloadReviewAndPurchaseData();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void hideProcessOverlay() {
        ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
    }

    public void init(String str, ReviewAndPurchaseAnalyticsManager reviewAndPurchaseAnalyticsManager, CheckoutConfig checkoutConfig, CheckoutNavigationHandler checkoutNavigationHandler, PaymentWidgetListener paymentWidgetListener) {
        if (this.initialized) {
            return;
        }
        this.isPeachEnabled = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForPeachAndroid", String.class), false);
        this.navigationHandler = checkoutNavigationHandler;
        this.checkoutConfig = checkoutConfig;
        this.reviewAndPurchaseAnalyticsManagerImpl = reviewAndPurchaseAnalyticsManager;
        this.commerceCheckoutResourceProvider = checkoutConfig.getCommerceCheckoutResourceProvider();
        this.commerceCheckoutDataManager.setSessionId(str);
        TicketOrderItemListProvider checkoutBody = checkoutConfig.getCheckoutBody();
        this.bookingErrorMessageHandler.init(checkoutBody instanceof AnnualPassesCheckoutBody ? this.commerceCheckoutResourceProvider.getApHelpDeskPhoneNumber() : this.commerceCheckoutResourceProvider.getHelpDeskPhoneNumber());
        ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration = checkoutConfig.getReviewAndPurchaseConfiguration();
        this.reviewAndPurchaseConfiguration = reviewAndPurchaseConfiguration;
        if (checkoutBody instanceof TicketOrderItemListProvider) {
            this.ticketOrderItemListProvider = checkoutBody;
        }
        this.presenterFactory.init(reviewAndPurchaseConfiguration, this, checkoutNavigationHandler, this.commerceCheckoutResourceProvider, reviewAndPurchaseAnalyticsManager, checkoutBody, paymentWidgetListener, this.authenticationManager, this.profileEnvironment);
        this.presenterHandler.init(this.presenterFactory, this.reviewAndPurchaseConfiguration.getSections());
        this.initialized = true;
        this.shouldShowTimerEndErrorBanner = false;
        this.totalPrice = BigDecimal.ZERO;
        this.pricingModal = null;
        setPurchaseCTAText(checkoutConfig);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public boolean isBrowserActive() {
        return this.browserActive;
    }

    public boolean isHasCheckedResidencyValidation() {
        return this.hasCheckedResidencyValidation;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void isInResetState(boolean z) {
        this.shouldReset = z;
    }

    public boolean isPurchaseCTAActive() {
        return this.purchaseCTAActive;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void isSalesChatActive(boolean z) {
        this.salesChatActive = z;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void isScanCardActive(boolean z) {
        this.scanCardActive = z;
    }

    public boolean isServiceReachable() {
        wm.a.b bVarR = this.reachabilityMonitor.r();
        if (bVarR != null) {
            return bVarR.b();
        }
        return true;
    }

    public void loadProfile() {
        ((ReviewAndPurchaseView) this.view).showProcessLoader();
        this.profileManager.fetchUserIdentificationProfileAndPaymentAccounts(this.authenticationManager.getUserSwid(), null);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void navigateToLogin() {
        this.navigationHandler.navigateToLogin();
    }

    public void onCancelCheckout() {
        ((ReviewAndPurchaseView) this.view).showCancelAlertDialog(this.commerceCheckoutResourceProvider.getCancelDialogMessage(), this.commerceCheckoutResourceProvider.getPositiveButtonCancelDialog(), this.commerceCheckoutResourceProvider.getNegativeButtonCancelDialog(), this.commerceCheckoutResourceProvider.getCancelDialogTitle());
        this.reviewAndPurchaseAnalyticsManagerImpl.trackCancelAction();
    }

    @Subscribe
    public void onCheckResidencyLambdaResponse(CommerceCheckoutDataManager.CheckResidencyValidationLambdaEvent checkResidencyValidationLambdaEvent) {
        if (checkResidencyValidationLambdaEvent != null && checkResidencyValidationLambdaEvent.isSuccess()) {
            expressCheckout();
            return;
        }
        if (checkResidencyValidationLambdaEvent == null || checkResidencyValidationLambdaEvent.getThrowable() == null) {
            ((ReviewAndPurchaseView) this.view).showExpressCheckoutErrorBanner(this.commerceCheckoutResourceProvider.getPaymentInformationErrorText());
        } else {
            checkResidencyValidationLambdaEvent.getThrowable().getMessage();
            ((ReviewAndPurchaseView) this.view).showExpressCheckoutErrorBanner(checkResidencyValidationLambdaEvent.getThrowable().getMessage());
        }
        ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
    }

    public void onCreateOrderErrorBannerDismiss() {
        if (isViewAttached() && this.shouldShowTimerEndErrorBanner) {
            ((ReviewAndPurchaseView) this.view).showOutOfTimeErrorBanner();
        } else {
            updateViewState();
        }
    }

    @Subscribe
    public void onCreateOrderResponse(CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent) {
        if (!createOrderResponseEvent.isSuccess()) {
            ((ReviewAndPurchaseView) this.view).hideProcessLoader();
            ((ReviewAndPurchaseView) this.view).showCreateOrderErrorBanner();
            return;
        }
        if (this.isPeachEnabled && !this.pricingModalShown) {
            this.pricingModal = createOrderResponseEvent.getPayload().getPricingModal();
        }
        Pricing pricing = createOrderResponseEvent.getPayload().getPricing();
        this.totalPrice = pricing.getTotal().getValue();
        this.reviewAndPurchaseAnalyticsManagerImpl.setProductInformation(y0.s(createOrderResponseEvent.getPayload().getOrderItems()));
        if (!this.commerceCheckoutDataManager.isAppWidgetEnabled() || this.paymentWidgetReady || isZeroDollarPurchase(pricing.getTotal().getValue())) {
            this.presenterHandler.activatePaymentWidgetModule(true);
            showPresentersViews();
        }
        SalesChatSharedInformationUtil.setOrderItems(y0.s(createOrderResponseEvent.getPayload().getOrderItems()));
    }

    @Subscribe
    public void onDirtyWordResponse(DirtyWordCheckManager.DirtyWordCheckResponseEvent dirtyWordCheckResponseEvent) {
        GuestModuleDelegate guestModuleDelegate = this.presenterHandler.getGuestModuleDelegate();
        String apHelpDeskPhoneNumber = this.checkoutConfig.getCheckoutBody() instanceof AnnualPassesCheckoutBody ? this.commerceCheckoutResourceProvider.getApHelpDeskPhoneNumber() : this.commerceCheckoutResourceProvider.getHelpDeskPhoneNumber();
        if (this.dirtyWordCheckManager.isLastName()) {
            if (!dirtyWordCheckResponseEvent.isSuccess() || !this.dirtyWordCheckManager.isDirtyWordFoundInText(dirtyWordCheckResponseEvent.getPayload())) {
                callExpressCheckout();
                return;
            }
            ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
            String dirtyWordLastNameErrorMessage = String.format(this.commerceCheckoutResourceProvider.getCheckoutCommonErrorMessage(), apHelpDeskPhoneNumber);
            if (!y.b(this.commerceCheckoutResourceProvider.getDirtyWordLastNameErrorMessage())) {
                dirtyWordLastNameErrorMessage = this.commerceCheckoutResourceProvider.getDirtyWordLastNameErrorMessage();
            }
            showError(dirtyWordLastNameErrorMessage);
            return;
        }
        if (!dirtyWordCheckResponseEvent.isSuccess() || !this.dirtyWordCheckManager.isDirtyWordFoundInText(dirtyWordCheckResponseEvent.getPayload())) {
            if (guestModuleDelegate != null) {
                this.dirtyWordCheckManager.checkForDirtyWord(StringUtils.join(", ", guestModuleDelegate.getGuestLastNames()), true);
            }
        } else {
            ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
            String dirtyWordFirstNameErrorMessage = String.format(this.commerceCheckoutResourceProvider.getCheckoutCommonErrorMessage(), apHelpDeskPhoneNumber);
            if (!y.b(this.commerceCheckoutResourceProvider.getDirtyWordFirstNameErrorMessage())) {
                dirtyWordFirstNameErrorMessage = this.commerceCheckoutResourceProvider.getDirtyWordFirstNameErrorMessage();
            }
            showError(dirtyWordFirstNameErrorMessage);
        }
    }

    @Subscribe
    public void onExpressCheckout(CommerceCheckoutDataManager.ExpressCheckoutResponseEvent expressCheckoutResponseEvent) {
        ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
        if (expressCheckoutResponseEvent.isSuccess()) {
            BookingStatus bookingStatus = expressCheckoutResponseEvent.getPayload().getBookingStatus();
            if (isBookingStatusValidToNavigateToConfirmationScreen(bookingStatus)) {
                this.reviewAndPurchaseAnalyticsManagerImpl.trackLifetimeValueIncrease(this.totalPrice.toPlainString());
                this.reviewAndPurchaseAnalyticsManagerImpl.trackLocation();
                this.reviewAndPurchaseAnalyticsManagerImpl.trackPurchaseTimeEnd();
                ((ReviewAndPurchaseView) this.view).navigateToConfirmationScreen(getConfirmationScreenHeader(bookingStatus), this.reviewAndPurchaseAnalyticsManagerImpl.getResidentValidationEntryValue());
            } else {
                showSuitableErrorBanner(expressCheckoutResponseEvent);
                clearCVV();
            }
        } else {
            showSuitableErrorBanner(expressCheckoutResponseEvent);
        }
        this.reviewAndPurchaseAnalyticsManagerImpl.clearTrackTimeToPurchase();
    }

    public void onIdMeResponse(ResidencyVerificationStatus residencyVerificationStatus) {
        this.residencyVerificationStatus = residencyVerificationStatus;
        this.reviewAndPurchaseAnalyticsManagerImpl.trackIdMeFinishResult(residencyVerificationStatus);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void onPaymentMethodChangeToNotReady() {
        this.presenterHandler.notifyOnPaymentMethodChangeToNotReady();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void onPaymentMethodChangeToReady(List<BasicCardDetails> list) {
        this.basicCardDetailsList = list;
        this.presenterHandler.notifyOnPaymentMethodChangeToReady(list);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void onPaymentWidgetReady() {
        this.paymentWidgetReady = true;
        if (!this.isPeachEnabled || this.pricingModal == null || this.pricingModalShown) {
            showPresentersViews();
            return;
        }
        ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
        this.presenterHandler.activatePaymentWidgetModule(false);
        this.navigationHandler.navigateToPricingModal(createPricingInfo(), null);
        this.pricingModal = null;
        this.pricingModalShown = true;
    }

    @Subscribe
    public void onPricingModalValidation(CommerceCheckoutDataManager.PricingModalValidationResponseEvent pricingModalValidationResponseEvent) {
        ((ReviewAndPurchaseView) this.view).hideProgressOverlay();
        if (!pricingModalValidationResponseEvent.isSuccess()) {
            showSuitableErrorBanner(pricingModalValidationResponseEvent);
            return;
        }
        PricingModal pricingModal = pricingModalValidationResponseEvent.getPayload().getPricingModal();
        this.pricingModal = pricingModal;
        if (!this.isPeachEnabled || pricingModal == null || this.pricingModalShown) {
            expressCheckout();
            return;
        }
        ArrayList<KPricingModalInfo> arrayListCreatePricingInfo = createPricingInfo();
        if (arrayListCreatePricingInfo == null) {
            pricingModalValidationResponseEvent.setResult(false);
            showSuitableErrorBanner(pricingModalValidationResponseEvent);
        } else {
            this.navigationHandler.navigateToPricingModal(arrayListCreatePricingInfo, pricingModalValidationResponseEvent.getPayload());
            this.clearCheckBoxes = true;
            this.pricingModalShown = true;
        }
        this.pricingModal = null;
    }

    @Subscribe
    public void onProfileLoaded(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        if (!userIdProfileAndPaymentEvent.isSuccess()) {
            ((ReviewAndPurchaseView) this.view).hideProcessLoader();
            ((ReviewAndPurchaseView) this.view).showCreateOrderErrorBanner();
            return;
        }
        Profile payload = userIdProfileAndPaymentEvent.getPayload();
        this.profile = payload;
        if (!payload.isAdult()) {
            ((ReviewAndPurchaseView) this.view).hideProcessLoader();
            ((ReviewAndPurchaseView) this.view).showUnderAgeErrorBanner();
        }
        createOrder();
    }

    public void onPurchaseClicked() {
        if (!isServiceReachable()) {
            BV bv = this.view;
            if (bv != 0) {
                ((ReviewAndPurchaseView) bv).showConnectivityErrorBanner();
                return;
            }
            return;
        }
        if (this.parkAppConfiguration.h().equals(CommerceHybridConstants.DLR_DESTINATION_CODE) || this.parkAppConfiguration.h().equals("Disneyland Resort")) {
            String ticketAffiliation = getTicketAffiliation();
            if (y.b(ticketAffiliation) || AffiliationType.STD_GST.name().equalsIgnoreCase(ticketAffiliation) || !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForNativeCheckoutResidencyValidation", String.class), false)) {
                expressCheckout();
                return;
            } else {
                validateResidency(ticketAffiliation);
                return;
            }
        }
        if (!this.isPeachEnabled || !(this.checkoutConfig.getCheckoutBody() instanceof AnnualPassesCheckoutBody)) {
            expressCheckout();
        } else if (this.authenticationManager.getTrustLevel().isLow()) {
            this.hasPendingPricingValidation = true;
            navigateToLogin();
        } else {
            this.hasPendingPricingValidation = false;
            validatePricing();
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void reloadData() {
        if (shouldReset()) {
            this.navigationHandler.finishCheckoutFlowFailure();
            isScanCardActive(false);
            return;
        }
        isInResetState(false);
        isScanCardActive(false);
        isSalesChatActive(false);
        setBrowserActive(false);
        if (this.authenticationManager.getTrustLevel().isHigh()) {
            checkResidencyValidation();
        } else {
            this.navigationHandler.navigateToLogin();
        }
        if (!this.isTrackStateCalled) {
            this.reviewAndPurchaseAnalyticsManagerImpl.trackState();
            this.isTrackStateCalled = true;
        }
        if (this.hasPendingPricingValidation) {
            validatePricing();
            this.hasPendingPricingValidation = false;
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void setBrowserActive(boolean z) {
        this.browserActive = z;
    }

    public void setHasCheckedResidencyValidation(boolean z) {
        this.hasCheckedResidencyValidation = z;
    }

    public void setPurchaseCTAActive(boolean z) {
        this.purchaseCTAActive = z;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void showCreateOrderErrorBanner() {
        ((ReviewAndPurchaseView) this.view).showCreateOrderErrorBanner();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void showCreateOrderErrorBannerNoRetry() {
        ((ReviewAndPurchaseView) this.view).showCreateOrderErrorBannerNoRetry();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void showDisableModuleError() {
        String disabledModuleErrorMessage = this.presenterHandler.getDisabledModuleErrorMessage();
        if (disabledModuleErrorMessage != null) {
            ((ReviewAndPurchaseView) this.view).showGenericErrorBanner(disabledModuleErrorMessage);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void showError(String str) {
        ((ReviewAndPurchaseView) this.view).showGenericErrorBanner(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void showExpressCheckoutBanner(Throwable th) {
        String body;
        if (th != null) {
            body = getErrorMessage(th).getBody();
        } else {
            body = String.format(this.commerceCheckoutResourceProvider.getCheckoutCommonErrorMessage(), this.checkoutConfig.getCheckoutBody() instanceof AnnualPassesCheckoutBody ? this.commerceCheckoutResourceProvider.getApHelpDeskPhoneNumber() : this.commerceCheckoutResourceProvider.getHelpDeskPhoneNumber());
        }
        ((ReviewAndPurchaseView) this.view).showExpressCheckoutErrorBanner(body);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void showOutOfTimeErrorBanner() {
        this.shouldShowTimerEndErrorBanner = true;
        BV bv = this.view;
        if (bv != 0) {
            ((ReviewAndPurchaseView) bv).showOutOfTimeErrorBanner();
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void updatePurchaseCTAAccessibility(boolean z) {
        ((ReviewAndPurchaseView) this.view).updatePurchaseCTAAccessibility(z);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void updateViewState() {
        if (this.view != 0) {
            if (this.presenterHandler.updateStatusAndCheckIfAllRequirementsFullfiled()) {
                ((ReviewAndPurchaseView) this.view).enablePurchaseCTA();
            } else {
                ((ReviewAndPurchaseView) this.view).disablePurchaseCTA();
            }
        }
    }

    public void validatePricing() {
        if (!this.purchaseCTAActive) {
            showDisableModuleError();
            return;
        }
        ((ReviewAndPurchaseView) this.view).showProgressOverlay(this.commerceCheckoutResourceProvider.getLoadingMessages().iterator());
        this.pricingModalShown = false;
        this.commerceCheckoutDataManager.validatePricing();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener
    public void validateResidency(String str) {
        if (!this.purchaseCTAActive || com.disney.wdpro.commons.utils.d.a(this.basicCardDetailsList) || this.basicCardDetailsList.get(0) == null || this.basicCardDetailsList.get(0).getBillingAddress() == null || y.b(this.basicCardDetailsList.get(0).getBillingAddress().getPostalCode())) {
            showDisableModuleError();
            return;
        }
        ((ReviewAndPurchaseView) this.view).showProgressOverlay(this.commerceCheckoutResourceProvider.getLoadingMessages().iterator());
        this.commerceCheckoutDataManager.checkResidencyValidationLambda(this.basicCardDetailsList, str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void attachView(ReviewAndPurchaseView reviewAndPurchaseView) {
        super.attachView(reviewAndPurchaseView);
        this.presenterHandler.onViewAttached();
        reloadData();
    }
}
