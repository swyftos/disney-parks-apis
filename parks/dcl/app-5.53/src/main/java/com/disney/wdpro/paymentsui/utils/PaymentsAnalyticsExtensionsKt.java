package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentsAnalyticsExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a)\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a1\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0007\u001a1\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001aC\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0014\u0010\u0003\u001a-\u0010\u001a\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001a?\u0010\u001e\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010\u001e\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020 2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010!\u001a?\u0010\u001e\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010#\u001a?\u0010\u001e\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010%\u001a%\u0010(\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)\u001a%\u0010*\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010)\u001a%\u0010+\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b+\u0010)\u001a%\u0010,\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b,\u0010)\u001a-\u0010/\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100\u001a-\u00102\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0001¢\u0006\u0004\b2\u00103\u001aG\u00107\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00012\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108\u001aG\u00107\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b7\u00109\u001a/\u0010:\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b:\u0010;\u001a-\u0010=\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010<\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020 ¢\u0006\u0004\b=\u0010>\u001a-\u0010=\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010<\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\"¢\u0006\u0004\b=\u0010?\u001a-\u0010=\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010<\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b=\u0010@\u001a-\u0010=\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010<\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020$¢\u0006\u0004\b=\u0010A\u001a-\u0010C\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010B\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&¢\u0006\u0004\bC\u0010D\u001a-\u0010G\u001a\u00020\u0019*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010E\u001a\u00020\u00152\u0006\u0010F\u001a\u00020 ¢\u0006\u0004\bG\u0010H¨\u0006I"}, d2 = {"", "", "getClearMapWithLinkCatModifyPayment", "(Ljava/util/Map;)Ljava/util/Map;", "getClearMapWithLinkCatGiftReward", "paymentType", "getClearMapWithSelectedPaymentMethod", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "paymentMethod", "getMapWithPaymentCard", "", "paymentTypeNumber", "getMapWithPaymentType", "(Ljava/util/Map;I)Ljava/util/Map;", "getMapWithInvalidGiftAlertTitle", "alertMessage", "alertType", "errorCode", "getMapAlertAndErrorCode", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getMapScanResultsNumber", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "paymentsAnalyticsEvent", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "onPaymentReadyListener", "", "trackActionPaymentFragment", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;)V", "errorAlertMessage", "cardAmount", "trackAnalyticsUnsuccessfulPayment", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "aService", "trackAnalyticsBarcodeScanSuccess", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "trackAnalyticsBarcodeScanState", "trackAnalyticsCancelBarcodeScan", "trackAnalyticsTimeoutBarcodeScan", "", "on", "trackAnalyticsBarcodeFlashLightToggle", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;Z)V", "issuerName", "trackAnalyticsStoredValueLimit", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;Ljava/lang/String;)V", "errCode", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "trackAnalyticsInvalidInput", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "trackAnalyticsAddPaymentSave", "(Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "amountOfCards", "trackAnalyticsPurchase", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;)V", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;)V", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;)V", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;)V", "trackAction", "analyticsTrackActionWithGenericLinkCatGiftCard", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "event", "onPaymentAddEditCreditNavigationListener", "analyticsTrackActionWithLinkCatModify", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;)V", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PaymentsAnalyticsExtensionsKt {
    public static final Map<String, String> getClearMapWithLinkCatModifyPayment(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("link.category", "ModifyCardPayment");
        return map;
    }

    public static final Map<String, String> getClearMapWithLinkCatGiftReward(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("link.category", "GiftRewardCard");
        return map;
    }

    public static final Map<String, String> getClearMapWithSelectedPaymentMethod(Map<String, String> map, String paymentType) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        map.clear();
        map.put("c.payment.method", paymentType);
        return map;
    }

    public static final Map<String, String> getMapWithPaymentCard(Map<String, String> map, String paymentMethod) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        map.put("paymentmethod", paymentMethod);
        return map;
    }

    public static final Map<String, String> getMapWithPaymentType(Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("payment.type", i > 1 ? "Multiple" : "Regular");
        return map;
    }

    public static final Map<String, String> getMapWithInvalidGiftAlertTitle(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("alert.title", "InvalidGiftRewardCardInput");
        return map;
    }

    public static final Map<String, String> getMapAlertAndErrorCode(Map<String, String> map, String str, String alertType, String errorCode) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (str != null) {
            map.put("alert.message", str);
        }
        map.put("alert.type", alertType);
        map.put("error.code", errorCode);
        return map;
    }

    public static final Map<String, String> getMapScanResultsNumber(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("search.results", "true");
        return map;
    }

    public static final void trackActionPaymentFragment(Map<String, String> map, PaymentsAnalyticsEvent paymentsAnalyticsEvent, PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentReadyListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "paymentsAnalyticsEvent");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        map.clear();
        onPaymentReadyListener.trackAction(paymentsAnalyticsEvent, map);
    }

    public static final void trackAnalyticsUnsuccessfulPayment(Map<String, String> map, PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentReadyListener, String str, int i, String errorCode) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, "Payment", errorCode));
    }

    public static final void trackAnalyticsUnsuccessfulPayment(Map<String, String> map, AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentReadyListener, String str, int i, String errorCode) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, "Payment", errorCode));
    }

    public static final void trackAnalyticsUnsuccessfulPayment(Map<String, String> map, PaymentOneClickFragment.OnPaymentOneClickListener onPaymentReadyListener, String str, int i, String errorCode) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, "Payment", errorCode));
    }

    public static final void trackAnalyticsUnsuccessfulPayment(Map<String, String> map, PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentReadyListener, String str, int i, String errorCode) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, "Payment", errorCode));
    }

    public static final void trackAnalyticsBarcodeScanSuccess(Map<String, String> map, DpayAnalyticsService aService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aService, "aService");
        aService.trackAction(PaymentsAnalyticsEvent.Scan, getMapScanResultsNumber(map));
    }

    public static final void trackAnalyticsBarcodeScanState(Map<String, String> map, DpayAnalyticsService aService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aService, "aService");
        aService.trackState(PaymentsAnalyticsEvent.SCAN_CARD);
    }

    public static final void trackAnalyticsCancelBarcodeScan(Map<String, String> map, DpayAnalyticsService aService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aService, "aService");
        aService.trackAction(PaymentsAnalyticsEvent.Exit_Scanner, MapsKt.emptyMap());
    }

    public static final void trackAnalyticsTimeoutBarcodeScan(Map<String, String> map, DpayAnalyticsService aService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aService, "aService");
        aService.trackAction(PaymentsAnalyticsEvent.Failed_Scan, MapsKt.emptyMap());
    }

    public static final void trackAnalyticsBarcodeFlashLightToggle(Map<String, String> map, DpayAnalyticsService aService, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aService, "aService");
        if (z) {
            aService.trackAction(PaymentsAnalyticsEvent.Flashlight_On, MapsKt.emptyMap());
        } else {
            aService.trackAction(PaymentsAnalyticsEvent.Flashlight_Off, MapsKt.emptyMap());
        }
    }

    public static final void trackAnalyticsStoredValueLimit(Map<String, String> map, PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentReadyListener, String issuerName) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(issuerName, "issuerName");
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.CardLimitReached, getMapWithPaymentCard(getClearMapWithLinkCatGiftReward(map), issuerName));
    }

    public static final void trackAnalyticsInvalidInput(Map<String, String> map, String paymentMethod, String str, String alertType, String errCode, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        analyticsHelper.trackAction("InvalidInput", getMapAlertAndErrorCode(getMapWithPaymentCard(getMapWithInvalidGiftAlertTitle(getClearMapWithLinkCatGiftReward(map)), paymentMethod), str, alertType, errCode));
    }

    public static final void trackAnalyticsInvalidInput(Map<String, String> map, String paymentMethod, String str, String alertType, String errCode, DpayAnalyticsService aService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(aService, "aService");
        aService.trackAction(PaymentsAnalyticsEvent.InvalidInput, getMapAlertAndErrorCode(getMapWithPaymentCard(getMapWithInvalidGiftAlertTitle(getClearMapWithLinkCatGiftReward(map)), paymentMethod), str, alertType, errCode));
    }

    public static final void trackAnalyticsAddPaymentSave(Map<String, String> map, String str, DpayAnalyticsService aService) {
        Map<String, String> mapWithPaymentCard;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aService, "aService");
        if (str == null || (mapWithPaymentCard = getMapWithPaymentCard(getClearMapWithLinkCatGiftReward(map), str)) == null) {
            return;
        }
        aService.trackAction(PaymentsAnalyticsEvent.AddPayment_Save, mapWithPaymentCard);
    }

    public static final void trackAnalyticsPurchase(Map<String, String> map, int i, AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentReadyListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsPurchase(Map<String, String> map, int i, PaymentOneClickFragment.OnPaymentOneClickListener onPaymentReadyListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsPurchase(Map<String, String> map, int i, PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentReadyListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsPurchase(Map<String, String> map, int i, PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentReadyListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentReadyListener, "onPaymentReadyListener");
        map.clear();
        onPaymentReadyListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void analyticsTrackActionWithGenericLinkCatGiftCard(Map<String, String> map, PaymentsAnalyticsEvent trackAction, DpayAnalyticsService aService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        Intrinsics.checkNotNullParameter(aService, "aService");
        aService.trackAction(trackAction, getClearMapWithLinkCatGiftReward(map));
    }

    public static final void analyticsTrackActionWithLinkCatModify(Map<String, String> map, PaymentsAnalyticsEvent event, AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onPaymentAddEditCreditNavigationListener, "onPaymentAddEditCreditNavigationListener");
        map.clear();
        onPaymentAddEditCreditNavigationListener.trackAction(event, getClearMapWithLinkCatModifyPayment(map));
    }
}
