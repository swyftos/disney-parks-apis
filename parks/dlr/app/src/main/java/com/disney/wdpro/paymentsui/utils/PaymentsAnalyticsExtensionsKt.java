package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment;
import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a1\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a1\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0006\u001a1\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\u0006\u001a1\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000f\u001a)\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0012\u0010\u0003\u001a)\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0013\u0010\u0003\u001aC\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0018\u0010\u0003\u001a-\u0010\u001e\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010\"\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010#\u001a?\u0010\"\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020$2\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010%\u001a?\u0010\"\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020&2\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010'\u001a?\u0010\"\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020(2\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010)\u001a%\u0010,\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-\u001a%\u0010.\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b.\u0010-\u001a%\u0010/\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b/\u0010-\u001a%\u00100\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b0\u0010-\u001a-\u00103\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010+\u001a\u00020*2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104\u001a-\u00106\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u0001¢\u0006\u0004\b6\u00107\u001aG\u0010;\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u00012\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<\u001aG\u0010;\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u00012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b;\u0010=\u001a/\u0010>\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b>\u0010?\u001a-\u0010A\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010@\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020$¢\u0006\u0004\bA\u0010B\u001a5\u0010E\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010@\u001a\u00020\f2\u0006\u0010C\u001a\u0002012\u0006\u0010\u001c\u001a\u00020D¢\u0006\u0004\bE\u0010F\u001a-\u0010G\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010@\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bG\u0010H\u001a%\u0010I\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020&¢\u0006\u0004\bI\u0010J\u001a-\u0010A\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010@\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020&¢\u0006\u0004\bA\u0010K\u001a-\u0010A\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010@\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bA\u0010H\u001a-\u0010A\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010@\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020(¢\u0006\u0004\bA\u0010L\u001a-\u0010N\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010M\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bN\u0010O\u001a-\u0010R\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020$¢\u0006\u0004\bR\u0010S\u001a-\u0010T\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bT\u0010U\u001a7\u0010[\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020X2\b\u0010Z\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b[\u0010\\\u001a;\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010]*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010W\u001a\u00020V2\b\u0010Z\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b^\u0010_\u001a-\u0010b\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010Q\u001a\u00020`2\u0006\u0010a\u001a\u000201¢\u0006\u0004\bb\u0010c\u001a1\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010]*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010a\u001a\u000201¢\u0006\u0004\bd\u0010e\u001a7\u0010g\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Y\u001a\u00020f2\b\u0010Z\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bg\u0010h\u001a7\u0010g\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Y\u001a\u00020i2\b\u0010Z\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bg\u0010j\u001a3\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010Z\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bk\u0010\u0006¨\u0006l"}, d2 = {"", "", "getClearMapWithLinkCatModifyPayment", "(Ljava/util/Map;)Ljava/util/Map;", "alertMessage", "getClearMapWithDvicAlertMessage", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "getClearMapWithLinkCatGiftReward", "paymentType", "getClearMapWithSelectedPaymentMethod", "paymentMethod", "getMapWithPaymentCard", "", "paymentTypeNumber", "getMapWithPaymentType", "(Ljava/util/Map;I)Ljava/util/Map;", "numberOfCards", "getMapWithPaymentWalletCount", "getMapWithOneClickApmType", "getMapWithInvalidGiftAlertTitle", "alertType", "errorCode", "getMapAlertAndErrorCode", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getMapScanResultsNumber", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "paymentsAnalyticsEvent", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "onPaymentReadyListener", "", "trackActionPaymentFragment", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;)V", "errorAlertMessage", "cardAmount", "trackAnalyticsUnsuccessfulPayment", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "aService", "trackAnalyticsBarcodeScanSuccess", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "trackAnalyticsBarcodeScanState", "trackAnalyticsCancelBarcodeScan", "trackAnalyticsTimeoutBarcodeScan", "", "on", "trackAnalyticsBarcodeFlashLightToggle", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;Z)V", "issuerName", "trackAnalyticsStoredValueLimit", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;Ljava/lang/String;)V", "errCode", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "trackAnalyticsInvalidInput", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "trackAnalyticsAddPaymentSave", "(Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "amountOfCards", "trackAnalyticsPurchase", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;)V", "anyExpired", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "trackAnalyticsWalletLanding", "(Ljava/util/Map;IZLcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;)V", "trackAnalyticsWalletLoadSuccess", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;)V", "trackAnalyticsOneClickLoadSuccess", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;)V", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;)V", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;)V", "trackAction", "analyticsTrackActionWithGenericLinkCatGiftCard", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "event", "onPaymentAddEditCreditNavigationListener", "analyticsTrackActionWithLinkCatModify", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;)V", "trackActionPaymentCheckoutFragmentDvicAlert", "(Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "onPaymentDetailsNavigationListener", "message", "analyticsTrackActionWithPaymentDetails", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;Ljava/lang/String;)V", "", "getClearMapWithPaymentDetails", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "saveToProfileSelected", "analyticsTrackActionWithSaveToProfileDetails", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;Z)V", "getClearMapWithSaveToProfileDetails", "(Ljava/util/Map;Z)Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "analyticsTrackActionWithPaymentPromptMessage", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;Ljava/lang/String;)V", "getClearMapWithPaymentPromptMessage", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentsAnalyticsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentsAnalyticsExtensions.kt\ncom/disney/wdpro/paymentsui/utils/PaymentsAnalyticsExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n1#2:514\n*E\n"})
public final class PaymentsAnalyticsExtensionsKt {
    public static final void analyticsTrackActionWithGenericLinkCatGiftCard(@NotNull Map<String, String> map, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "trackAction");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        dpayAnalyticsService.trackAction(paymentsAnalyticsEvent, getClearMapWithLinkCatGiftReward(map));
    }

    public static final void analyticsTrackActionWithLinkCatModify(@NotNull Map<String, String> map, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
        Intrinsics.checkNotNullParameter(onPaymentAddEditCreditNavigationListener, "onPaymentAddEditCreditNavigationListener");
        map.clear();
        onPaymentAddEditCreditNavigationListener.trackAction(paymentsAnalyticsEvent, getClearMapWithLinkCatModifyPayment(map));
    }

    public static final void analyticsTrackActionWithPaymentDetails(@NotNull Map<String, String> map, @NotNull PaymentViewModel paymentViewModel, @NotNull PaymentDetailsFragment.OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onPaymentDetailsNavigationListener, "onPaymentDetailsNavigationListener");
        map.clear();
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentReviewPaymentDetailsLanding, getClearMapWithPaymentDetails(map, paymentViewModel, str));
    }

    public static final void analyticsTrackActionWithPaymentPromptMessage(@NotNull Map<String, String> map, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull AddEditGiftCardCompactFragment.GiftCardEventListener giftCardEventListener, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
        Intrinsics.checkNotNullParameter(giftCardEventListener, "onPaymentDetailsNavigationListener");
        map.clear();
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentReviewPaymentDetailsLanding, getClearMapWithPaymentPromptMessage(map, str));
    }

    public static final void analyticsTrackActionWithSaveToProfileDetails(@NotNull Map<String, String> map, @NotNull AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentAddEditCreditNavigationListener, "onPaymentAddEditCreditNavigationListener");
        map.clear();
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.SaveAddedCard, getClearMapWithSaveToProfileDetails(map, z));
    }

    @NotNull
    public static final Map<String, String> getClearMapWithDvicAlertMessage(@NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "alertMessage");
        map.clear();
        map.put(PaymentsAnalyticsEventKt.ALERT_MESSAGE, str);
        map.put(PaymentsAnalyticsEventKt.ALERT_TYPE, PaymentsAnalyticsEventKt.PAYMENT_ALERT_TYPE);
        return map;
    }

    @NotNull
    public static final Map<String, String> getClearMapWithLinkCatGiftReward(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("link.category", PaymentsAnalyticsEventKt.GIFT_REWARD_CARD);
        return map;
    }

    @NotNull
    public static final Map<String, String> getClearMapWithLinkCatModifyPayment(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("link.category", PaymentsAnalyticsEventKt.MODIFY_CARD_CAT);
        return map;
    }

    @NotNull
    public static final Map<String, String> getClearMapWithPaymentDetails(@NotNull Map<String, String> map, @NotNull PaymentViewModel paymentViewModel, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentViewModel, "viewModel");
        map.clear();
        map.put(PaymentsAnalyticsEventKt.PAYMENT_DETAILS_CARD_NUMS, String.valueOf(paymentViewModel.getPayWithCards().size()));
        map.put(PaymentsAnalyticsEventKt.PAYMENT_DETAILS_CARD_TYPES_CC, DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel.getPayWithCards(), CardTypeEnum.CREDIT_CARD));
        map.put(PaymentsAnalyticsEventKt.PAYMENT_DETAILS_CARD_TYPES_GC, DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel.getPayWithCards(), CardTypeEnum.GIFT_CARD));
        map.put(PaymentsAnalyticsEventKt.PAYMENT_DETAILS_CARD_TYPES_RC, DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel.getPayWithCards(), CardTypeEnum.REWARDS_CARD));
        if (str == null) {
            str = "";
        }
        map.put(PaymentsAnalyticsEventKt.PAYMENT_DETAILS_CARD_MSG, str);
        return map;
    }

    @NotNull
    public static final Map<String, String> getClearMapWithPaymentPromptMessage(@NotNull Map<String, String> map, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        if (str == null) {
            str = "";
        }
        map.put(PaymentsAnalyticsEventKt.PAYMENT_DETAILS_CARD_MSG, str);
        return map;
    }

    @NotNull
    public static final Map<String, String> getClearMapWithSaveToProfileDetails(@NotNull Map<String, String> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("saveToProfileSelected", String.valueOf(z));
        return map;
    }

    @NotNull
    public static final Map<String, String> getClearMapWithSelectedPaymentMethod(@NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentType");
        map.clear();
        map.put(PaymentsAnalyticsEventKt.PAYMENT_METHOD_COMPACT, str);
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapAlertAndErrorCode(@NotNull Map<String, String> map, @Nullable String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str2, "alertType");
        Intrinsics.checkNotNullParameter(str3, "errorCode");
        if (str != null) {
            map.put(PaymentsAnalyticsEventKt.ALERT_MESSAGE, str);
        }
        map.put(PaymentsAnalyticsEventKt.ALERT_TYPE, str2);
        map.put(PaymentsAnalyticsEventKt.ERROR_CODE, str3);
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapScanResultsNumber(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("search.results", "true");
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapWithInvalidGiftAlertTitle(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(PaymentsAnalyticsEventKt.ALERT_TITLE, "InvalidGiftRewardCardInput");
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapWithOneClickApmType(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(PaymentsAnalyticsEventKt.ONE_CLICK_PAYMENT_LOADED, PaymentsConstants.ONE_CLICK);
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapWithPaymentCard(@NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentMethod");
        map.put("paymentmethod", str);
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapWithPaymentType(@NotNull Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(PaymentsAnalyticsEventKt.PAYMENT_TYPE, i > 1 ? PaymentsAnalyticsEventKt.MULTIPLE_CARD : PaymentsAnalyticsEventKt.REGULAR_CARD);
        return map;
    }

    @NotNull
    public static final Map<String, String> getMapWithPaymentWalletCount(@NotNull Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(PaymentsAnalyticsEventKt.WALLET_LOADED_CARD_COUNT, String.valueOf(i));
        return map;
    }

    public static final void trackActionPaymentCheckoutFragmentDvicAlert(@NotNull Map<String, String> map, @NotNull String str, @NotNull PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "alertMessage");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.DvicLimitAlert, getClearMapWithDvicAlertMessage(map, str));
    }

    public static final void trackActionPaymentFragment(@NotNull Map<String, String> map, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "paymentsAnalyticsEvent");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(paymentsAnalyticsEvent, map);
    }

    public static final void trackAnalyticsAddPaymentSave(@NotNull Map<String, String> map, @Nullable String str, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Map<String, String> mapWithPaymentCard;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        if (str == null || (mapWithPaymentCard = getMapWithPaymentCard(getClearMapWithLinkCatGiftReward(map), str)) == null) {
            return;
        }
        dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.AddPayment_Save, mapWithPaymentCard);
    }

    public static final void trackAnalyticsBarcodeFlashLightToggle(@NotNull Map<String, String> map, @NotNull DpayAnalyticsService dpayAnalyticsService, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        if (z) {
            dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.Flashlight_On, MapsKt.emptyMap());
        } else {
            dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.Flashlight_Off, MapsKt.emptyMap());
        }
    }

    public static final void trackAnalyticsBarcodeScanState(@NotNull Map<String, String> map, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        dpayAnalyticsService.trackState(PaymentsAnalyticsEvent.SCAN_CARD);
    }

    public static final void trackAnalyticsBarcodeScanSuccess(@NotNull Map<String, String> map, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.Scan, getMapScanResultsNumber(map));
    }

    public static final void trackAnalyticsCancelBarcodeScan(@NotNull Map<String, String> map, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.Exit_Scanner, MapsKt.emptyMap());
    }

    public static final void trackAnalyticsInvalidInput(@NotNull Map<String, String> map, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentMethod");
        Intrinsics.checkNotNullParameter(str3, "alertType");
        Intrinsics.checkNotNullParameter(str4, "errCode");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        kVar.b("InvalidInput", getMapAlertAndErrorCode(getMapWithPaymentCard(getMapWithInvalidGiftAlertTitle(getClearMapWithLinkCatGiftReward(map)), str), str2, str3, str4));
    }

    public static final void trackAnalyticsOneClickLoadSuccess(@NotNull Map<String, String> map, @NotNull PaymentOneClickFragment.OnPaymentOneClickListener onPaymentOneClickListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentOneClickListener, "onPaymentReadyListener");
        map.clear();
        onPaymentOneClickListener.trackAction(PaymentsAnalyticsEvent.apmViewReady, getMapWithOneClickApmType(map));
    }

    public static final void trackAnalyticsPurchase(@NotNull Map<String, String> map, int i, @NotNull AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentAddEditCreditNavigationListener, "onPaymentReadyListener");
        map.clear();
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsStoredValueLimit(@NotNull Map<String, String> map, @NotNull PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str, "issuerName");
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.CardLimitReached, getMapWithPaymentCard(getClearMapWithLinkCatGiftReward(map), str));
    }

    public static final void trackAnalyticsTimeoutBarcodeScan(@NotNull Map<String, String> map, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.Failed_Scan, MapsKt.emptyMap());
    }

    public static final void trackAnalyticsUnsuccessfulPayment(@NotNull Map<String, String> map, @NotNull PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @Nullable String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, PaymentsAnalyticsEventKt.PAYMENT_ALERT_TYPE, str2));
    }

    public static final void trackAnalyticsWalletLanding(@NotNull Map<String, String> map, int i, boolean z, @NotNull WalletFragment.WalletListener walletListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(walletListener, "onPaymentReadyListener");
        map.clear();
        walletListener.trackAction(z ? PaymentsAnalyticsEvent.CheckoutPaymentWalletLandingExpired : PaymentsAnalyticsEvent.CheckoutPaymentWalletLanding, getMapWithPaymentWalletCount(map, i));
    }

    public static final void trackAnalyticsWalletLoadSuccess(@NotNull Map<String, String> map, int i, @NotNull PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.initialCardsLoaded, getMapWithPaymentWalletCount(map, i));
    }

    public static final void analyticsTrackActionWithPaymentPromptMessage(@NotNull Map<String, String> map, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull AddEditRewardsCardCompactFragment.RewardsCardEventListener rewardsCardEventListener, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
        Intrinsics.checkNotNullParameter(rewardsCardEventListener, "onPaymentDetailsNavigationListener");
        map.clear();
        rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentReviewPaymentDetailsLanding, getClearMapWithPaymentPromptMessage(map, str));
    }

    public static final void trackAnalyticsPurchase(@NotNull Map<String, String> map, int i, @NotNull PaymentOneClickFragment.OnPaymentOneClickListener onPaymentOneClickListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentOneClickListener, "onPaymentReadyListener");
        map.clear();
        onPaymentOneClickListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsInvalidInput(@NotNull Map<String, String> map, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull DpayAnalyticsService dpayAnalyticsService) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentMethod");
        Intrinsics.checkNotNullParameter(str3, "alertType");
        Intrinsics.checkNotNullParameter(str4, "errCode");
        Intrinsics.checkNotNullParameter(dpayAnalyticsService, "aService");
        dpayAnalyticsService.trackAction(PaymentsAnalyticsEvent.InvalidInput, getMapAlertAndErrorCode(getMapWithPaymentCard(getMapWithInvalidGiftAlertTitle(getClearMapWithLinkCatGiftReward(map)), str), str2, str3, str4));
    }

    public static final void trackAnalyticsUnsuccessfulPayment(@NotNull Map<String, String> map, @NotNull AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, @Nullable String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentAddEditCreditNavigationListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, PaymentsAnalyticsEventKt.PAYMENT_ALERT_TYPE, str2));
    }

    public static final void trackAnalyticsPurchase(@NotNull Map<String, String> map, int i, @NotNull PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsUnsuccessfulPayment(@NotNull Map<String, String> map, @NotNull PaymentOneClickFragment.OnPaymentOneClickListener onPaymentOneClickListener, @Nullable String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentOneClickListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        onPaymentOneClickListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, PaymentsAnalyticsEventKt.PAYMENT_ALERT_TYPE, str2));
    }

    public static final void trackAnalyticsPurchase(@NotNull Map<String, String> map, int i, @NotNull PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.Purchase, getMapWithPaymentType(map, i));
    }

    public static final void trackAnalyticsUnsuccessfulPayment(@NotNull Map<String, String> map, @NotNull PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @Nullable String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(onPaymentCheckoutNavigationListener, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.PaymentUnsuccessful, getMapAlertAndErrorCode(getMapWithPaymentType(map, i), str, PaymentsAnalyticsEventKt.PAYMENT_ALERT_TYPE, str2));
    }
}
