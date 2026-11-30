package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.maps.OrionPamOneClickTimerExpiredAndWarningContextMap;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.maps.OrionPamOneClickTimerRanOutStartOverContextMap;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.maps.OrionPamOneClickTimerRunningOutCloseContextMap;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps.OrionOneClickBookingOrderFailureContextMap;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps.OrionOneClickBookingOrderFailureStartOverContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\u00112\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00112\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ-\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000e2\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014¢\u0006\u0004\b\u001f\u0010 J5\u0010#\u001a\u00020\u00112\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0011¢\u0006\u0004\b-\u0010.J%\u00100\u001a\u00020\u00112\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010/\u001a\u00020\u0002¢\u0006\u0004\b0\u00101JU\u00109\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u00022\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00112\u0006\u00106\u001a\u000205¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00112\u0006\u00106\u001a\u000205¢\u0006\u0004\b=\u0010<J\u001d\u0010A\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>¢\u0006\u0004\bA\u0010BJ\u0011\u0010E\u001a\u00020D*\u00020C¢\u0006\u0004\bE\u0010FJ!\u0010H\u001a\u00020\u00022\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\u0002¢\u0006\u0004\bH\u0010IJ#\u0010L\u001a\u00020\u0002*\u00020\u00022\u0006\u0010J\u001a\u00020\f2\b\b\u0002\u0010K\u001a\u00020\u0002¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010PR\"\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "productString", "eventsString", "", "numberOfCards", "", "hasCreditCard", "isModifying", "", "trackState", "(Ljava/lang/String;Ljava/lang/String;IZZ)V", "", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "analyticsPassThrough", "", "totalPrice", "trackUseDifferentPaymentMethodAction", "(Ljava/util/List;F)V", "trackPurchaseWithCardOnFileAction", "isOntarioLocation", "trackTermsAndConditionsScreenLoadedState", "(ZLjava/util/List;F)V", "trackTermsAcceptedAction", "(FLjava/util/List;)V", "isCardDeclined", "alertMessage", "trackPaymentUnsuccessfulAction", "(Ljava/util/List;ZLjava/lang/String;F)V", "action", ItineraryHybridActivity.TITlE_PARAM, "message", "category", "trackActionReviewBookingOrderFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionReviewBookingOrderFailureStartOver", "(Ljava/lang/String;Ljava/lang/String;)V", "trackCloseAction", "()V", "reservationNumber", "trackSavedBillingAddressState", "(Ljava/util/List;Ljava/lang/String;)V", "oneSourceId", "searchWindow", "searchTime", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "flow", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchData", "trackActionReviewOneClickRunningOutOfTimeCommon", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;)V", "trackActionReviewOneClickRunningOutOfTimeClose", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;)V", "trackActionReviewOneClickTimeRunOutStartOver", "Ljava/time/LocalDateTime;", "start", "end", "getSearchWindow", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Ljava/time/Duration;", "", "toAtLeastOneMinute", "(Ljava/time/Duration;)J", "seconds", "getConflictMessage", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "qty", "template", "replacePlurals", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/x;", "", "defaultAnalyticsMaps", "Ljava/util/Map;", "flowType", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentCheckoutAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentCheckoutAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,269:1\n1#2:270\n*E\n"})
public final class OrionPamPaymentCheckoutAnalyticsHelper {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @NotNull
    private Map<String, String> defaultAnalyticsMaps;

    @Nullable
    private OrionPamPaymentAnalyticsConstants.FlowType flowType;

    @NotNull
    private final x time;

    public OrionPamPaymentCheckoutAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.analyticsHelper = kVar;
        this.time = xVar;
        this.defaultAnalyticsMaps = MapsKt.emptyMap();
    }

    public static /* synthetic */ String getConflictMessage$default(OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return orionPamPaymentCheckoutAnalyticsHelper.getConflictMessage(num, str);
    }

    public static /* synthetic */ String replacePlurals$default(OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "{plural}";
        }
        return orionPamPaymentCheckoutAnalyticsHelper.replacePlurals(str, i, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPaymentUnsuccessfulAction$lambda$0$1(float f, OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String paymentFailureProductString;
        return (orionOneClickAnalyticsPassThrough == null || (paymentFailureProductString = orionOneClickAnalyticsPassThrough.getPaymentFailureProductString(f, orionPamPaymentCheckoutAnalyticsHelper.time)) == null) ? "" : paymentFailureProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPaymentUnsuccessfulAction$lambda$0$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPurchaseWithCardOnFileAction$lambda$0$1(float f, OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductString;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductString = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString(f, orionPamPaymentCheckoutAnalyticsHelper.time)) == null) ? "" : purchaseWithCardOnFileProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPurchaseWithCardOnFileAction$lambda$0$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackSavedBillingAddressState$lambda$0(OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, String str, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String savedBillingAddressProductString;
        return (orionOneClickAnalyticsPassThrough == null || (savedBillingAddressProductString = orionOneClickAnalyticsPassThrough.getSavedBillingAddressProductString(orionPamPaymentCheckoutAnalyticsHelper.time, str)) == null) ? "" : savedBillingAddressProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackSavedBillingAddressState$lambda$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAcceptedAction$lambda$0$1(float f, OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductStringOntario;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductStringOntario = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductStringOntario(f, orionPamPaymentCheckoutAnalyticsHelper.time)) == null) ? "" : purchaseWithCardOnFileProductStringOntario;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAcceptedAction$lambda$0$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        OrionPaymentFacilityInfo facilityInfo;
        String id;
        return (orionOneClickAnalyticsPassThrough == null || (facilityInfo = orionOneClickAnalyticsPassThrough.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) ? "" : id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAndConditionsScreenLoadedState$lambda$0(float f, OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductString;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductString = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString(f, orionPamPaymentCheckoutAnalyticsHelper.time)) == null) ? "" : purchaseWithCardOnFileProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAndConditionsScreenLoadedState$lambda$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackUseDifferentPaymentMethodAction$lambda$0$0$0(float f, OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductString;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductString = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString(f, orionPamPaymentCheckoutAnalyticsHelper.time)) == null) ? "" : purchaseWithCardOnFileProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackUseDifferentPaymentMethodAction$lambda$0$0$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        OrionPaymentFacilityInfo facilityInfo;
        String id;
        return (orionOneClickAnalyticsPassThrough == null || (facilityInfo = orionOneClickAnalyticsPassThrough.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) ? "" : id;
    }

    @NotNull
    public final String getConflictMessage(@Nullable Integer seconds, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int iIntValue = (seconds != null ? seconds.intValue() : 0) / 60;
        return replacePlurals$default(this, StringsKt.replace$default(message, "{minutes}", String.valueOf(iIntValue), false, 4, (Object) null), iIntValue, null, 2, null);
    }

    @NotNull
    public final String getSearchWindow(@NotNull LocalDateTime start, @NotNull LocalDateTime end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        if (start.compareTo((ChronoLocalDateTime<?>) end) >= 0) {
            return "0";
        }
        Duration durationBetween = Duration.between(start.withSecond(0), end);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        return String.valueOf(toAtLeastOneMinute(durationBetween));
    }

    @NotNull
    public final String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "template");
        return StringsKt.replace$default(str, str2, i > 1 ? "s" : "", false, 4, (Object) null);
    }

    public final long toAtLeastOneMinute(@NotNull Duration duration) {
        Intrinsics.checkNotNullParameter(duration, "<this>");
        long seconds = duration.getSeconds();
        if (1 <= seconds && seconds < 60) {
            duration = Duration.ofSeconds(60L);
        }
        return duration.toMinutes();
    }

    public final void trackActionReviewBookingOrderFailure(@NotNull String action, @NotNull String title, @NotNull String message, @NotNull String category) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        this.analyticsHelper.b(action, new OrionOneClickBookingOrderFailureContextMap(title, message, category, OrionPaymentAnalyticsConstants.PAMOrderError.BOOKING_FAILURE.getValue()).build());
    }

    public final void trackActionReviewBookingOrderFailureStartOver(@NotNull String action, @NotNull String category) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(category, "category");
        this.analyticsHelper.b(action, new OrionOneClickBookingOrderFailureStartOverContextMap(category).build());
    }

    public final void trackActionReviewOneClickRunningOutOfTimeClose(@NotNull OrionPamPaymentAnalyticsConstants.FlowType flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.analyticsHelper.b(OrionPamPaymentAnalyticsConstants.ONE_CLICK_RUNNING_OUT_OF_TIME_CLOSE_ACTION, new OrionPamOneClickTimerRunningOutCloseContextMap(flow).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackActionReviewOneClickRunningOutOfTimeCommon(@NotNull String action, @NotNull String productString, @NotNull String eventsString, @NotNull String message, @NotNull String oneSourceId, @NotNull String searchWindow, @NotNull String searchTime, @NotNull OrionPamPaymentAnalyticsConstants.FlowType flow, @NotNull MAAnalyticsSearchData searchData) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        this.analyticsHelper.b(action, new OrionPamOneClickTimerExpiredAndWarningContextMap(flow, productString, eventsString, searchData, oneSourceId, message, searchWindow, searchTime).build());
    }

    public final void trackActionReviewOneClickTimeRunOutStartOver(@NotNull OrionPamPaymentAnalyticsConstants.FlowType flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.analyticsHelper.b(OrionPamPaymentAnalyticsConstants.ONE_CLICK_TIME_RUN_OUT_START_OVER_ACTION, new OrionPamOneClickTimerRanOutStartOverContextMap(flow).build());
    }

    public final void trackCloseAction() {
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        OrionPamPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put("link.category", flowType.getLinkCategory());
        }
        this.analyticsHelper.b(OrionPamPaymentAnalyticsConstants.CLOSE_ONE_CLICK_ACTION, mutableMap);
    }

    public final void trackPaymentUnsuccessfulAction(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, boolean isCardDeclined, @NotNull String alertMessage, final float totalPrice) {
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Pair pair = isCardDeclined ? new Pair(OrionPamPaymentAnalyticsConstants.PAYMENT_UNSUCCESSFUL_ACTION, OrionPamPaymentAnalyticsConstants.PAYMENT_CARD_DECLINED_TITLE) : new Pair(OrionPamPaymentAnalyticsConstants.PAYMENT_ERROR_ACTION, OrionPamPaymentAnalyticsConstants.PAYMENT_SERVICE_ERROR_TITLE);
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPamPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        mutableMap.remove(OrionPamPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY);
        OrionPamPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put("link.category", flowType.getLinkCategory());
        }
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        mutableMap.put(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.i
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackPaymentUnsuccessfulAction$lambda$0$1(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        mutableMap.put(OrionPamPaymentAnalyticsConstants.ALERT_TITLE_KEY, str2);
        mutableMap.put(OrionPamPaymentAnalyticsConstants.ALERT_MESSAGE_KEY, alertMessage);
        mutableMap.put(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.j
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackPaymentUnsuccessfulAction$lambda$0$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        this.analyticsHelper.b(str, mutableMap);
    }

    public final void trackPurchaseWithCardOnFileAction(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, final float totalPrice) {
        String id;
        OrionPaymentFacilityInfo facilityInfo;
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPamPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        OrionPamPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put("link.category", flowType.getLinkCategory());
        }
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        mutableMap.put(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.e
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackPurchaseWithCardOnFileAction$lambda$0$1(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        mutableMap.put(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.f
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackPurchaseWithCardOnFileAction$lambda$0$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(analyticsPassThrough);
        if (orionOneClickAnalyticsPassThrough == null || (facilityInfo = orionOneClickAnalyticsPassThrough.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) {
            id = "";
        }
        mutableMap.put(OrionPamPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, id);
        this.analyticsHelper.b(OrionPamPaymentAnalyticsConstants.PURCHASE_WITH_CARD_ON_FILE_ACTION, mutableMap);
    }

    public final void trackSavedBillingAddressState(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, @NotNull final String reservationNumber) {
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Intrinsics.checkNotNullParameter(reservationNumber, "reservationNumber");
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        this.analyticsHelper.d(OrionPamPaymentAnalyticsConstants.PAYMENT_SAVE_BILLING_ADDRESS_STATE, this.callingClass, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.k
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackSavedBillingAddressState$lambda$0(this.a, reservationNumber, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null)), TuplesKt.to(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.l
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackSavedBillingAddressState$lambda$1((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null)), TuplesKt.to(OrionPamPaymentAnalyticsConstants.STORE_KEY, "Experience")}));
    }

    public final void trackState(@NotNull String productString, @NotNull String eventsString, int numberOfCards, boolean hasCreditCard, boolean isModifying) {
        StringBuilder sb;
        String str;
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Pair pair = TuplesKt.to(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, productString);
        Pair pair2 = TuplesKt.to(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, eventsString);
        if (hasCreditCard) {
            String value = OrionPamPaymentAnalyticsConstants.PageVariant.CARD_ON_FILE.getValue();
            sb = new StringBuilder();
            sb.append(value);
            str = ",CVV_Required";
        } else {
            String value2 = OrionPamPaymentAnalyticsConstants.PageVariant.NO_CARD_ON_FILE.getValue();
            sb = new StringBuilder();
            sb.append(value2);
            str = ",CVV_Not_Required";
        }
        sb.append(str);
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(OrionPamPaymentAnalyticsConstants.PAGE_VARIANT_KEY, sb.toString()), TuplesKt.to(OrionPamPaymentAnalyticsConstants.SEARCH_RESULT_KEY, String.valueOf(numberOfCards)), TuplesKt.to(OrionPamPaymentAnalyticsConstants.STORE_KEY, "Experience")});
        this.defaultAnalyticsMaps = mapMapOf;
        this.analyticsHelper.d(isModifying ? OrionPamPaymentAnalyticsConstants.ONE_CLICK_MODIFIED_LOAD_STATE : OrionPamPaymentAnalyticsConstants.ONE_CLICK_LOAD_STATE, this.callingClass, mapMapOf);
    }

    public final void trackTermsAcceptedAction(final float totalPrice, @NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough) {
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPamPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        OrionPamPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put("link.category", flowType.getLinkCategory());
        }
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        mutableMap.put(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.a
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackTermsAcceptedAction$lambda$0$1(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        mutableMap.put(OrionPamPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.d
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackTermsAcceptedAction$lambda$0$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        this.analyticsHelper.b(OrionPamPaymentAnalyticsConstants.TERMS_ACCEPTED_ACTION, mutableMap);
    }

    public final void trackTermsAndConditionsScreenLoadedState(boolean isOntarioLocation, @NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, final float totalPrice) {
        String flowName;
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        Pair pair = TuplesKt.to(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.b
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackTermsAndConditionsScreenLoadedState$lambda$0(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        Pair pair2 = TuplesKt.to(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.c
            public final Object invoke(Object obj) {
                return OrionPamPaymentCheckoutAnalyticsHelper.trackTermsAndConditionsScreenLoadedState$lambda$1((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        OrionPamPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType == null || (flowName = flowType.getFlowName()) == null) {
            flowName = "";
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to(OrionPamPaymentAnalyticsConstants.FLOW_NAME_KEY, flowName)});
        k kVar = this.analyticsHelper;
        OrionPamPaymentAnalyticsConstants.FlowType flowType2 = this.flowType;
        kVar.d(flowType2 != null ? OrionPamPaymentAnalyticsConstants.INSTANCE.getTermsAndConditionsLoadStateForFlowType(flowType2, isOntarioLocation) : null, this.callingClass, mapMutableMapOf);
    }

    public final void trackUseDifferentPaymentMethodAction(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, final float totalPrice) {
        String string;
        MAAnalyticsEventString eventsInformation;
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPamPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        OrionPamPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put("link.category", flowType.getLinkCategory());
            List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
            mutableMap.put(OrionPamPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.g
                public final Object invoke(Object obj) {
                    return OrionPamPaymentCheckoutAnalyticsHelper.trackUseDifferentPaymentMethodAction$lambda$0$0$0(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
                }
            }, 31, (Object) null));
            mutableMap.put(OrionPamPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: g10.h
                public final Object invoke(Object obj) {
                    return OrionPamPaymentCheckoutAnalyticsHelper.trackUseDifferentPaymentMethodAction$lambda$0$0$1((OrionOneClickAnalyticsPassThrough) obj);
                }
            }, 31, (Object) null));
            OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(analyticsPassThrough);
            if (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) {
                string = "";
            }
            mutableMap.put(OrionPamPaymentAnalyticsConstants.KEY_EVENTS, string);
        }
        this.analyticsHelper.b(OrionPamPaymentAnalyticsConstants.USE_DIFFERENT_PAYMENT_METHOD_ACTION, mutableMap);
    }
}
