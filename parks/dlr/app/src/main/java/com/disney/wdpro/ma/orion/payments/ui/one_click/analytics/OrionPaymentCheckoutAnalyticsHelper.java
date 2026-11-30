package com.disney.wdpro.ma.orion.payments.ui.one_click.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps.OrionOneClickTimerExpiredAndWarningContextMap;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps.OrionOneClickTimerRanOutStartOverContextMap;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps.OrionOneClickTimerRunningOutCloseContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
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

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u001a\u001a\u00020\u00122\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u00020\u00122\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ-\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00102\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0004\b \u0010!J5\u0010$\u001a\u00020\u00122\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'JU\u00101\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00122\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00122\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b5\u00104J\u001d\u00109\u001a\u00020\u00022\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206¢\u0006\u0004\b9\u0010:J\u0011\u0010=\u001a\u00020<*\u00020;¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u00020\u00022\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010)\u001a\u00020\u0002¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u0002*\u00020\u00022\u0006\u0010C\u001a\u00020?2\b\b\u0002\u0010D\u001a\u00020\u0002¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010IR\"\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentCheckoutAnalyticsHelper;", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "orderType", "productString", "eventsString", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "facilityInfo", MAAnalyticsSList.EMPTY, "hasCreditCard", MAAnalyticsSList.EMPTY, "trackState", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;Z)V", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "analyticsPassThrough", MAAnalyticsSList.EMPTY, "totalPrice", "trackUseDifferentPaymentMethodAction", "(Ljava/util/List;F)V", "trackPurchaseWithCardOnFileAction", "isOntarioLocation", "trackTermsAndConditionsScreenLoadedState", "(ZLjava/util/List;F)V", "trackTermsAcceptedAction", "(FLjava/util/List;)V", "isCardDeclined", "alertMessage", "trackPaymentUnsuccessfulAction", "(Ljava/util/List;ZLjava/lang/String;F)V", "trackCloseAction", "()V", "action", "message", "oneSourceId", "searchWindow", "searchTime", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "flow", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchData", "trackActionReviewOneClickRunningOutOfTimeCommon", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;)V", "trackActionReviewOneClickRunningOutOfTimeClose", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;)V", "trackActionReviewOneClickTimeRunOutStartOver", "Ljava/time/LocalDateTime;", "start", "end", "getSearchWindow", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Ljava/time/Duration;", MAAnalyticsSList.EMPTY, "toAtLeastOneMinute", "(Ljava/time/Duration;)J", MAAnalyticsSList.EMPTY, "seconds", "getConflictMessage", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "qty", "template", "replacePlurals", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/x;", MAAnalyticsSList.EMPTY, "defaultAnalyticsMaps", "Ljava/util/Map;", "flowType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPaymentCheckoutAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentCheckoutAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentCheckoutAnalyticsHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n1400#2,2:224\n1#3:226\n*S KotlinDebug\n*F\n+ 1 OrionPaymentCheckoutAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentCheckoutAnalyticsHelper\n*L\n54#1:224,2\n*E\n"})
public final class OrionPaymentCheckoutAnalyticsHelper {

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @NotNull
    private Map<String, String> defaultAnalyticsMaps;

    @Nullable
    private OrionPaymentAnalyticsConstants.FlowType flowType;

    @NotNull
    private final x time;

    public OrionPaymentCheckoutAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.analyticsHelper = kVar;
        this.time = xVar;
        this.defaultAnalyticsMaps = MapsKt.emptyMap();
    }

    public static /* synthetic */ String getConflictMessage$default(OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return orionPaymentCheckoutAnalyticsHelper.getConflictMessage(num, str);
    }

    public static /* synthetic */ String replacePlurals$default(OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "{plural}";
        }
        return orionPaymentCheckoutAnalyticsHelper.replacePlurals(str, i, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPaymentUnsuccessfulAction$lambda$0$1(float f, OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String paymentFailureProductString;
        return (orionOneClickAnalyticsPassThrough == null || (paymentFailureProductString = orionOneClickAnalyticsPassThrough.getPaymentFailureProductString(f, orionPaymentCheckoutAnalyticsHelper.time)) == null) ? MAAnalyticsSList.EMPTY : paymentFailureProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPaymentUnsuccessfulAction$lambda$0$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? MAAnalyticsSList.EMPTY : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPurchaseWithCardOnFileAction$lambda$0$1(float f, OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductString;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductString = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString(f, orionPaymentCheckoutAnalyticsHelper.time)) == null) ? MAAnalyticsSList.EMPTY : purchaseWithCardOnFileProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackPurchaseWithCardOnFileAction$lambda$0$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? MAAnalyticsSList.EMPTY : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAcceptedAction$lambda$0$1(float f, OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductStringOntario;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductStringOntario = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductStringOntario(f, orionPaymentCheckoutAnalyticsHelper.time)) == null) ? MAAnalyticsSList.EMPTY : purchaseWithCardOnFileProductStringOntario;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAcceptedAction$lambda$0$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        OrionPaymentFacilityInfo facilityInfo;
        String id;
        return (orionOneClickAnalyticsPassThrough == null || (facilityInfo = orionOneClickAnalyticsPassThrough.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) ? MAAnalyticsSList.EMPTY : id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAndConditionsScreenLoadedState$lambda$0(float f, OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductString;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductString = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString(f, orionPaymentCheckoutAnalyticsHelper.time)) == null) ? MAAnalyticsSList.EMPTY : purchaseWithCardOnFileProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackTermsAndConditionsScreenLoadedState$lambda$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        MAAnalyticsEventString eventsInformation;
        String string;
        return (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) ? MAAnalyticsSList.EMPTY : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackUseDifferentPaymentMethodAction$lambda$0$0$0(float f, OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String purchaseWithCardOnFileProductString;
        return (orionOneClickAnalyticsPassThrough == null || (purchaseWithCardOnFileProductString = orionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString(f, orionPaymentCheckoutAnalyticsHelper.time)) == null) ? MAAnalyticsSList.EMPTY : purchaseWithCardOnFileProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackUseDifferentPaymentMethodAction$lambda$0$0$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        OrionPaymentFacilityInfo facilityInfo;
        String id;
        return (orionOneClickAnalyticsPassThrough == null || (facilityInfo = orionOneClickAnalyticsPassThrough.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) ? MAAnalyticsSList.EMPTY : id;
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
        return StringsKt.replace$default(str, str2, i > 1 ? "s" : MAAnalyticsSList.EMPTY, false, 4, (Object) null);
    }

    public final long toAtLeastOneMinute(@NotNull Duration duration) {
        Intrinsics.checkNotNullParameter(duration, "<this>");
        long seconds = duration.getSeconds();
        if (1 <= seconds && seconds < 60) {
            duration = Duration.ofSeconds(60L);
        }
        return duration.toMinutes();
    }

    public final void trackActionReviewOneClickRunningOutOfTimeClose(@NotNull OrionPaymentAnalyticsConstants.FlowType flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.analyticsHelper.b(OrionPaymentAnalyticsConstants.ONE_CLICK_RUNNING_OUT_OF_TIME_CLOSE_ACTION, new OrionOneClickTimerRunningOutCloseContextMap(flow).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackActionReviewOneClickRunningOutOfTimeCommon(@NotNull String action, @NotNull String productString, @NotNull String eventsString, @NotNull String message, @NotNull String oneSourceId, @NotNull String searchWindow, @NotNull String searchTime, @NotNull OrionPaymentAnalyticsConstants.FlowType flow, @NotNull MAAnalyticsSearchData searchData) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        this.analyticsHelper.b(action, new OrionOneClickTimerExpiredAndWarningContextMap(flow, productString, eventsString, searchData, oneSourceId, message, searchWindow, searchTime).build());
    }

    public final void trackActionReviewOneClickTimeRunOutStartOver(@NotNull OrionPaymentAnalyticsConstants.FlowType flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.analyticsHelper.b(OrionPaymentAnalyticsConstants.ONE_CLICK_TIME_RUN_OUT_START_OVER_ACTION, new OrionOneClickTimerRanOutStartOverContextMap(flow).build());
    }

    public final void trackCloseAction() {
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        OrionPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, flowType.getLinkCategory());
        }
        this.analyticsHelper.b(OrionPaymentAnalyticsConstants.CLOSE_ONE_CLICK_ACTION, mutableMap);
    }

    public final void trackPaymentUnsuccessfulAction(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, boolean isCardDeclined, @NotNull String alertMessage, final float totalPrice) {
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Pair pair = isCardDeclined ? new Pair(OrionPaymentAnalyticsConstants.PAYMENT_UNSUCCESSFUL_ACTION, OrionPaymentAnalyticsConstants.PAYMENT_CARD_DECLINED_TITLE) : new Pair(OrionPaymentAnalyticsConstants.PAYMENT_ERROR_ACTION, OrionPaymentAnalyticsConstants.PAYMENT_SERVICE_ERROR_TITLE);
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        mutableMap.remove(OrionPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY);
        OrionPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, flowType.getLinkCategory());
        }
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        mutableMap.put(OrionPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.n
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackPaymentUnsuccessfulAction$lambda$0$1(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        mutableMap.put(OrionPaymentAnalyticsConstants.ALERT_TITLE_KEY, str2);
        mutableMap.put(OrionPaymentAnalyticsConstants.ALERT_MESSAGE_KEY, alertMessage);
        mutableMap.put(OrionPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.o
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackPaymentUnsuccessfulAction$lambda$0$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        this.analyticsHelper.b(str, mutableMap);
    }

    public final void trackPurchaseWithCardOnFileAction(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, final float totalPrice) {
        String id;
        OrionPaymentFacilityInfo facilityInfo;
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        OrionPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, flowType.getLinkCategory());
        }
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        mutableMap.put(OrionPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.j
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackPurchaseWithCardOnFileAction$lambda$0$1(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        mutableMap.put(OrionPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.k
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackPurchaseWithCardOnFileAction$lambda$0$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(analyticsPassThrough);
        if (orionOneClickAnalyticsPassThrough == null || (facilityInfo = orionOneClickAnalyticsPassThrough.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) {
            id = MAAnalyticsSList.EMPTY;
        }
        mutableMap.put(OrionPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, id);
        this.analyticsHelper.b(OrionPaymentAnalyticsConstants.PURCHASE_WITH_CARD_ON_FILE_ACTION, mutableMap);
    }

    public final void trackState(@NotNull OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType orderType, @NotNull String productString, @NotNull String eventsString, @Nullable OrionPaymentFacilityInfo facilityInfo, boolean hasCreditCard) {
        OrionPaymentAnalyticsConstants.FlowType flowType;
        String id;
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        OrionPaymentAnalyticsConstants.FlowType[] flowTypeArrValues = OrionPaymentAnalyticsConstants.FlowType.values();
        int length = flowTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                flowType = null;
                break;
            }
            flowType = flowTypeArrValues[i];
            if (orderType == flowType.getExternalId()) {
                break;
            } else {
                i++;
            }
        }
        if (flowType != null) {
            this.flowType = flowType;
            if (facilityInfo == null || (id = facilityInfo.getId()) == null) {
                id = MAAnalyticsSList.EMPTY;
            }
            this.defaultAnalyticsMaps = MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionPaymentAnalyticsConstants.PRODUCT_STRING_KEY, productString), TuplesKt.to(OrionPaymentAnalyticsConstants.KEY_EVENTS, eventsString), TuplesKt.to(OrionPaymentAnalyticsConstants.SERVICE_NAME_KEY, OrionPaymentAnalyticsConstants.SERVICE_NAME_VALUE), TuplesKt.to(OrionPaymentAnalyticsConstants.PAGE_VARIANT_KEY, (hasCreditCard ? OrionPaymentAnalyticsConstants.PageVariant.CARD_ON_FILE : OrionPaymentAnalyticsConstants.PageVariant.NO_CARD_ON_FILE).getValue()), TuplesKt.to(OrionPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, id), TuplesKt.to(OrionPaymentAnalyticsConstants.FLOW_NAME_KEY, flowType.getFlowName())});
            this.analyticsHelper.d(OrionPaymentAnalyticsConstants.INSTANCE.getLoadStateForFlowType(flowType), this.callingClass, this.defaultAnalyticsMaps);
        }
    }

    public final void trackTermsAcceptedAction(final float totalPrice, @NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough) {
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        OrionPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, flowType.getLinkCategory());
        }
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        mutableMap.put(OrionPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.l
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackTermsAcceptedAction$lambda$0$1(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        mutableMap.put(OrionPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.m
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackTermsAcceptedAction$lambda$0$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        this.analyticsHelper.b(OrionPaymentAnalyticsConstants.TERMS_ACCEPTED_ACTION, mutableMap);
    }

    public final void trackTermsAndConditionsScreenLoadedState(boolean isOntarioLocation, @NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, final float totalPrice) {
        String flowName;
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        Pair pair = TuplesKt.to(OrionPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.p
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackTermsAndConditionsScreenLoadedState$lambda$0(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        Pair pair2 = TuplesKt.to(OrionPaymentAnalyticsConstants.KEY_EVENTS, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.q
            public final Object invoke(Object obj) {
                return OrionPaymentCheckoutAnalyticsHelper.trackTermsAndConditionsScreenLoadedState$lambda$1((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null));
        OrionPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType == null || (flowName = flowType.getFlowName()) == null) {
            flowName = MAAnalyticsSList.EMPTY;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to(OrionPaymentAnalyticsConstants.FLOW_NAME_KEY, flowName)});
        k kVar = this.analyticsHelper;
        OrionPaymentAnalyticsConstants.FlowType flowType2 = this.flowType;
        kVar.d(flowType2 != null ? OrionPaymentAnalyticsConstants.INSTANCE.getTermsAndConditionsLoadStateForFlowType(flowType2, isOntarioLocation) : null, this.callingClass, mapMutableMapOf);
    }

    public final void trackUseDifferentPaymentMethodAction(@NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, final float totalPrice) {
        String string;
        MAAnalyticsEventString eventsInformation;
        Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
        Map mutableMap = MapsKt.toMutableMap(this.defaultAnalyticsMaps);
        mutableMap.remove(OrionPaymentAnalyticsConstants.SERVICE_NAME_KEY);
        OrionPaymentAnalyticsConstants.FlowType flowType = this.flowType;
        if (flowType != null) {
            mutableMap.put(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, flowType.getLinkCategory());
            List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
            mutableMap.put(OrionPaymentAnalyticsConstants.PRODUCT_STRING_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.r
                public final Object invoke(Object obj) {
                    return OrionPaymentCheckoutAnalyticsHelper.trackUseDifferentPaymentMethodAction$lambda$0$0$0(totalPrice, this, (OrionOneClickAnalyticsPassThrough) obj);
                }
            }, 31, (Object) null));
            mutableMap.put(OrionPaymentAnalyticsConstants.ONE_SOURCE_ID_KEY, CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: u00.s
                public final Object invoke(Object obj) {
                    return OrionPaymentCheckoutAnalyticsHelper.trackUseDifferentPaymentMethodAction$lambda$0$0$1((OrionOneClickAnalyticsPassThrough) obj);
                }
            }, 31, (Object) null));
            OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(analyticsPassThrough);
            if (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) {
                string = MAAnalyticsSList.EMPTY;
            }
            mutableMap.put(OrionPaymentAnalyticsConstants.KEY_EVENTS, string);
        }
        this.analyticsHelper.b(OrionPaymentAnalyticsConstants.USE_DIFFERENT_PAYMENT_METHOD_ACTION, mutableMap);
    }
}
