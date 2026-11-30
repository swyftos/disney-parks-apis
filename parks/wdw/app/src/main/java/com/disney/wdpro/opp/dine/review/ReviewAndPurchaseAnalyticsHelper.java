package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.analytics.ConfirmationScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 :2\u00020\u0001:\u000389:B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\b\u0010\u0018\u001a\u00020\rH\u0002J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J0\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0010\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0014H\u0002J\u0018\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002J$\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00142\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u0010\u0010+\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010.\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010/\u001a\u001e\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00140\u0014002\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u00102\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u00103\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J$\u00106\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J*\u00107\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006;"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/ReviewAndPurchaseAnalyticsHelper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "confirmationScreenAnalyticsManager", "Lcom/disney/wdpro/opp/dine/analytics/ConfirmationScreenAnalyticsManager;", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/analytics/ConfirmationScreenAnalyticsManager;)V", "getOppAnalyticsHelper", "()Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "getConfirmationScreenAnalyticsManager", "()Lcom/disney/wdpro/opp/dine/analytics/ConfirmationScreenAnalyticsManager;", "trackPaymentsEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "paymentsAnalyticsEvent", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "paymentTypes", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "trackScanCardAction", "trackAddCardManuallyAction", "facility", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "trackEditPaymentMethodAction", "trackUseDifferentPaymentMethodAction", "trackAddDisneyCardAction", "trackDisneyRewardsCardAction", "trackDisneyCardAddState", "trackUseDifferentDisneyCardAction", "trackPurchaseAction", "appendContextMapWithLinkCategoryKey", "category", "trackActionCard", "action", "trackActionCardWithFacilityAndPageDetail", "trackActionCardWithCategory", "trackState", "state", "getProductStringForCart", "getNumberOfItemsOnCart", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityName", "getFacilityNameAndId", "Lkotlin/Pair;", "kotlin.jvm.PlatformType", "trackActionDvicSelected", "trackActionCreditCardSelected", "trackActionSaveToProfile", "event", "trackActionDvicLimitAlert", "trackUnsuccessfulPaymentAction", "AnalyticsCardActions", "PaymentUnsuccessfulWrapper", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewAndPurchaseAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewAndPurchaseAnalyticsHelper.kt\ncom/disney/wdpro/opp/dine/review/ReviewAndPurchaseAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1563#2:253\n1634#2,3:254\n*S KotlinDebug\n*F\n+ 1 ReviewAndPurchaseAnalyticsHelper.kt\ncom/disney/wdpro/opp/dine/review/ReviewAndPurchaseAnalyticsHelper\n*L\n190#1:253\n190#1:254,3\n*E\n"})
public final class ReviewAndPurchaseAnalyticsHelper {

    @NotNull
    public static final String ACTION_ADD_DISNEY_CARD = "AddDisneyCard";

    @NotNull
    public static final String ACTION_ADD_PAYMENT_SAVE = "AddPayment_Save";

    @NotNull
    public static final String ACTION_CANCEL_BROWSER_OPEN = "CancelBrowserOpen";

    @NotNull
    public static final String ACTION_DELETE_CARD = "DeleteCard";

    @NotNull
    public static final String ACTION_DISMISS = "Dismiss";

    @NotNull
    public static final String ACTION_DISNEY_GIFT_OR_DINE_CARD = "DisneyGiftorDineCard";

    @NotNull
    public static final String ACTION_DISNEY_REWARDS_CARD = "DisneyRewardsCard";

    @NotNull
    public static final String ACTION_INVALID_INPUT = "InvalidInput";

    @NotNull
    public static final String ACTION_KEEP_CARD = "KeepCard";

    @NotNull
    public static final String ACTION_LEAVE_CANCEL = "Leave_Cancel";

    @NotNull
    public static final String ACTION_LEAVE_CONFIRM = "Leave_Confirm";

    @NotNull
    public static final String ACTION_MULTIPLE_CARD_SITE = "MultipleCardSite";

    @NotNull
    public static final String ACTION_OPEN_BROWSER = "OpenBrowser";

    @NotNull
    public static final String ACTION_PAYMENT_UNSUCCESSFUL = "PaymentUnsuccessful";

    @NotNull
    public static final String ACTION_REVIEW_ADD_CARD_MANUAL = "AddCardManual";

    @NotNull
    public static final String ACTION_REVIEW_EDIT_PAYMENT_METHOD = "EditCard";

    @NotNull
    public static final String ACTION_REVIEW_SCAN_CARD = "AddCardScan";

    @NotNull
    public static final String ACTION_REVIEW_USE_DIFFERENT_CARD = "UseDifferentCard";

    @NotNull
    public static final String ACTION_USE_DIFFERENT_DISNEY_CARD = "UseDifferentDisneyCard";

    @NotNull
    public static final String DVIC_CARD_TYPE = "DVIC";

    @NotNull
    public static final String RC_CARD_TYPE = "RC";

    @NotNull
    public static final String STATE_DISNEY_CARD_ADD = "tools/mobileorder/disneycardadd";

    @NotNull
    private final ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/ReviewAndPurchaseAnalyticsHelper$AnalyticsCardActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface AnalyticsCardActions {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/ReviewAndPurchaseAnalyticsHelper$PaymentUnsuccessfulWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "getEvent", "()Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "getContext", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class PaymentUnsuccessfulWrapper {

        @NotNull
        private final Map<String, String> context;

        @NotNull
        private final PaymentsAnalyticsEvent event;

        public PaymentUnsuccessfulWrapper(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
            Intrinsics.checkNotNullParameter(map, "context");
            this.event = paymentsAnalyticsEvent;
            this.context = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentUnsuccessfulWrapper copy$default(PaymentUnsuccessfulWrapper paymentUnsuccessfulWrapper, PaymentsAnalyticsEvent paymentsAnalyticsEvent, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                paymentsAnalyticsEvent = paymentUnsuccessfulWrapper.event;
            }
            if ((i & 2) != 0) {
                map = paymentUnsuccessfulWrapper.context;
            }
            return paymentUnsuccessfulWrapper.copy(paymentsAnalyticsEvent, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentsAnalyticsEvent getEvent() {
            return this.event;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.context;
        }

        @NotNull
        public final PaymentUnsuccessfulWrapper copy(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> context) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(context, "context");
            return new PaymentUnsuccessfulWrapper(event, context);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentUnsuccessfulWrapper)) {
                return false;
            }
            PaymentUnsuccessfulWrapper paymentUnsuccessfulWrapper = (PaymentUnsuccessfulWrapper) other;
            return this.event == paymentUnsuccessfulWrapper.event && Intrinsics.areEqual(this.context, paymentUnsuccessfulWrapper.context);
        }

        @NotNull
        public final Map<String, String> getContext() {
            return this.context;
        }

        @NotNull
        public final PaymentsAnalyticsEvent getEvent() {
            return this.event;
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.context.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentUnsuccessfulWrapper(event=" + this.event + ", context=" + this.context + ")";
        }
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PaymentsAnalyticsEvent.values().length];
            try {
                iArr[PaymentsAnalyticsEvent.ScanCreditCard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.AddCardManually.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.EditPaymentMethod.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentPaymentMethod.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentCard.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.AddDisneyCard.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DisneyRewardsCard.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.PaymentUnsuccessful.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Purchase.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.disneycardadd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentDisneyCard.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.SCAN_CARD.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.OpenScanner.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Exit_Scanner.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Flashlight_On.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Flashlight_Off.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Failed_Scan.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Scan.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.InvalidGiftRewardCardInput.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DisneyGiftorDineCard.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Dismiss.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.InvalidInput.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.AddPayment_Save.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.MultipleCardSite.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.CancelBrowserOpen.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.OpenBrowser.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DeleteCard.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.KeepCard.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Leave_Confirm.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Leave_Cancel.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DvicSelected.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.CreditCardSelected.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.SaveDvicToProfileCheck.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.SaveDvicToProfileUncheck.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DvicLimitAlert.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CardTypeEnum.values().length];
            try {
                iArr2[CardTypeEnum.CREDIT_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr2[CardTypeEnum.DEBIT_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr2[CardTypeEnum.GIFT_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr2[CardTypeEnum.REWARDS_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr2[CardTypeEnum.DVIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused40) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ReviewAndPurchaseAnalyticsHelper(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager) {
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(confirmationScreenAnalyticsManager, "confirmationScreenAnalyticsManager");
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.confirmationScreenAnalyticsManager = confirmationScreenAnalyticsManager;
    }

    private final Map<String, String> appendContextMapWithLinkCategoryKey(Map<String, String> context, String category) {
        HashMap map = new HashMap();
        map.putAll(context);
        map.put("link.category", category);
        return map;
    }

    private final String getFacilityName(OppSession oppSession) {
        String name;
        Facility facility = oppSession.getFacility();
        return (facility == null || (name = facility.getName()) == null) ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : name;
    }

    private final Pair<String, String> getFacilityNameAndId(Facility facility) {
        return new Pair<>(facility.getName(), facility.getId());
    }

    private final int getNumberOfItemsOnCart(OppSession oppSession) {
        Collection cartEntryList;
        Cart cart = oppSession.getCart();
        if (cart == null || (cartEntryList = cart.getCartEntryList()) == null) {
            return 0;
        }
        return cartEntryList.size();
    }

    private final String getProductStringForCart(OppSession oppSession) {
        String productStringForCart = this.oppAnalyticsHelper.getProductStringForCart(oppSession.getCart());
        Intrinsics.checkNotNullExpressionValue(productStringForCart, "getProductStringForCart(...)");
        return productStringForCart;
    }

    private final void trackActionCard(String action) {
        this.oppAnalyticsHelper.trackActionCard(action);
    }

    private final void trackActionCardWithCategory(String action, String category) {
        this.oppAnalyticsHelper.trackActionCard(action, category);
    }

    private final void trackActionCardWithFacilityAndPageDetail(String action, Facility facility) {
        this.oppAnalyticsHelper.trackActionCard(action, facility);
    }

    private final void trackActionCreditCardSelected(Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        String str = (String) facilityNameAndId.component1();
        String str2 = (String) facilityNameAndId.component2();
        ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager = this.confirmationScreenAnalyticsManager;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        confirmationScreenAnalyticsManager.trackActionCreditCardSelected(str, str2);
    }

    private final void trackActionDvicLimitAlert(Map<String, String> context, Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        String str = (String) facilityNameAndId.component1();
        String str2 = (String) facilityNameAndId.component2();
        ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager = this.confirmationScreenAnalyticsManager;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        confirmationScreenAnalyticsManager.trackActionDvicLimitAlert(context, str, str2);
    }

    private final void trackActionDvicSelected(Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        String str = (String) facilityNameAndId.component1();
        String str2 = (String) facilityNameAndId.component2();
        ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager = this.confirmationScreenAnalyticsManager;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        confirmationScreenAnalyticsManager.trackActionDvicSelected(str, str2);
    }

    private final void trackActionSaveToProfile(PaymentsAnalyticsEvent event, Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        String str = (String) facilityNameAndId.component1();
        String str2 = (String) facilityNameAndId.component2();
        ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager = this.confirmationScreenAnalyticsManager;
        boolean z = event == PaymentsAnalyticsEvent.SaveDvicToProfileCheck;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        confirmationScreenAnalyticsManager.trackActionSaveToProfile(z, str, str2);
    }

    private final void trackAddCardManuallyAction(Facility facility) {
        trackActionCardWithFacilityAndPageDetail(ACTION_REVIEW_ADD_CARD_MANUAL, facility);
    }

    private final void trackAddDisneyCardAction(Facility facility) {
        trackActionCardWithFacilityAndPageDetail(ACTION_ADD_DISNEY_CARD, facility);
    }

    private final void trackDisneyCardAddState(OppSession oppSession) {
        trackState(STATE_DISNEY_CARD_ADD, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GiftRewardCard"), TuplesKt.to("&&products", getProductStringForCart(oppSession)), TuplesKt.to("cartitems", String.valueOf(getNumberOfItemsOnCart(oppSession))), TuplesKt.to("store", "Dining"), TuplesKt.to(WasabiAnalyticsHelper.PAGE_DETAIL_NAME_KEY, getFacilityName(oppSession))}));
    }

    private final void trackDisneyRewardsCardAction() {
        trackActionCardWithCategory(ACTION_DISNEY_REWARDS_CARD, "GiftRewardCard");
    }

    private final void trackEditPaymentMethodAction(Facility facility) {
        trackActionCardWithFacilityAndPageDetail(ACTION_REVIEW_EDIT_PAYMENT_METHOD, facility);
    }

    private final void trackPurchaseAction(OppSession oppSession) {
        this.confirmationScreenAnalyticsManager.trackPurchaseAction(oppSession);
    }

    private final void trackScanCardAction() {
        trackActionCard(ACTION_REVIEW_SCAN_CARD);
    }

    private final void trackState(String state, Map<String, String> context) {
        this.oppAnalyticsHelper.trackStatePayments(state, context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void trackUnsuccessfulPaymentAction(Map<String, String> context, List<BasicCardDetails> paymentTypes) throws NoWhenBranchMatchedException {
        String strName;
        List<BasicCardDetails> list = paymentTypes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BasicCardDetails basicCardDetails : list) {
            int i = WhenMappings.$EnumSwitchMapping$1[basicCardDetails.getCardType().ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                IssuerNameEnum issuer = basicCardDetails.getIssuer();
                strName = issuer != null ? issuer.name() : null;
            } else if (i == 4) {
                strName = RC_CARD_TYPE;
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                strName = DVIC_CARD_TYPE;
            }
            arrayList.add(strName);
        }
        this.confirmationScreenAnalyticsManager.trackActionPaymentUnsuccessful(CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), context);
    }

    private final void trackUseDifferentDisneyCardAction(Facility facility) {
        trackActionCardWithFacilityAndPageDetail(ACTION_USE_DIFFERENT_DISNEY_CARD, facility);
    }

    private final void trackUseDifferentPaymentMethodAction(Facility facility) {
        trackActionCardWithFacilityAndPageDetail(ACTION_REVIEW_USE_DIFFERENT_CARD, facility);
    }

    @NotNull
    public final ConfirmationScreenAnalyticsManager getConfirmationScreenAnalyticsManager() {
        return this.confirmationScreenAnalyticsManager;
    }

    @NotNull
    public final OppAnalyticsHelper getOppAnalyticsHelper() {
        return this.oppAnalyticsHelper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackPaymentsEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull OppSession oppSession, @NotNull Map<String, String> context, @NotNull List<BasicCardDetails> paymentTypes) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "paymentsAnalyticsEvent");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentTypes, "paymentTypes");
        int i = WhenMappings.$EnumSwitchMapping$0[paymentsAnalyticsEvent.ordinal()];
        switch (i) {
            case 1:
                trackScanCardAction();
                break;
            case 2:
                Facility facility = oppSession.getFacility();
                Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
                trackAddCardManuallyAction(facility);
                break;
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                Facility facility2 = oppSession.getFacility();
                Intrinsics.checkNotNullExpressionValue(facility2, "getFacility(...)");
                trackEditPaymentMethodAction(facility2);
                break;
            case 4:
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
                Facility facility3 = oppSession.getFacility();
                Intrinsics.checkNotNullExpressionValue(facility3, "getFacility(...)");
                trackUseDifferentPaymentMethodAction(facility3);
                break;
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                Facility facility4 = oppSession.getFacility();
                Intrinsics.checkNotNullExpressionValue(facility4, "getFacility(...)");
                trackAddDisneyCardAction(facility4);
                break;
            case 7:
                trackDisneyRewardsCardAction();
                break;
            case 8:
                trackUnsuccessfulPaymentAction(context, paymentTypes);
                break;
            case 9:
                trackPurchaseAction(oppSession);
                break;
            case RemoteAutoVendedSettings.DEFAULT_MAX_RETRIES /* 10 */:
                trackDisneyCardAddState(oppSession);
                break;
            case 11:
                Facility facility5 = oppSession.getFacility();
                Intrinsics.checkNotNullExpressionValue(facility5, "getFacility(...)");
                trackUseDifferentDisneyCardAction(facility5);
                break;
            case 12:
                this.oppAnalyticsHelper.trackStateScanCard(oppSession);
                break;
            case 13:
            case 14:
            case FetchFoodPodPickupQrUseCaseImpl.MIN_TTL_SECONDS /* 15 */:
            case 16:
                this.oppAnalyticsHelper.trackPaymentAnalyticsAction(oppSession, paymentsAnalyticsEvent);
                break;
            case 17:
            case 18:
                this.oppAnalyticsHelper.trackPaymentScanResultAnalyticsAction(oppSession, paymentsAnalyticsEvent);
                break;
            default:
                switch (i) {
                    case 31:
                        Facility facility6 = oppSession.getFacility();
                        Intrinsics.checkNotNullExpressionValue(facility6, "getFacility(...)");
                        trackActionDvicSelected(facility6);
                        break;
                    case 32:
                        Facility facility7 = oppSession.getFacility();
                        Intrinsics.checkNotNullExpressionValue(facility7, "getFacility(...)");
                        trackActionCreditCardSelected(facility7);
                        break;
                    case 33:
                    case 34:
                        Facility facility8 = oppSession.getFacility();
                        Intrinsics.checkNotNullExpressionValue(facility8, "getFacility(...)");
                        trackActionSaveToProfile(paymentsAnalyticsEvent, facility8);
                        break;
                    case 35:
                        Facility facility9 = oppSession.getFacility();
                        Intrinsics.checkNotNullExpressionValue(facility9, "getFacility(...)");
                        trackActionDvicLimitAlert(context, facility9);
                        break;
                }
                break;
        }
    }
}
