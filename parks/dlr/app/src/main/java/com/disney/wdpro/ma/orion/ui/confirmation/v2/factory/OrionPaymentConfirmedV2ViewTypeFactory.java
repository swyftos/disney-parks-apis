package com.disney.wdpro.ma.orion.ui.confirmation.v2.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmationNumberDateModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmedDisplayMessageModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAContactUsSectionModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAOrderConfirmedCTAModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAPaymentTransactionDetailModel;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmationProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.confirm.PaymentConfirmedUiState;
import com.disney.wdpro.ma.orion.compose.ui.confirm.PricePaidDetails;
import com.disney.wdpro.ma.orion.compose.ui.confirm.model.OrionConfirmedItem;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory;", "", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/commons/x;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPaymentConfirmedV2ViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentConfirmedV2ViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n113#2:284\n113#2:285\n113#2:290\n113#2:291\n113#2:292\n113#2:293\n113#2:294\n113#2:295\n1563#3:286\n1634#3,3:287\n*S KotlinDebug\n*F\n+ 1 OrionPaymentConfirmedV2ViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory\n*L\n152#1:284\n153#1:285\n208#1:290\n209#1:291\n223#1:292\n224#1:293\n247#1:294\n248#1:295\n158#1:286\n158#1:287,3\n*E\n"})
public final class OrionPaymentConfirmedV2ViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "OrderConfirmedFetchSuccessful", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionPaymentOrderConfirmedV2ScreenContent screenContent;

        @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u001b\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010HÆ\u0003J\t\u0010<\u001a\u00020\u0012HÆ\u0003J\t\u0010=\u001a\u00020\u0014HÆ\u0003J\t\u0010>\u001a\u00020\u0016HÆ\u0003J\t\u0010?\u001a\u00020\u0018HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010HÆ\u0003J·\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010HÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\rHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R#\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", OrionDeepLinkConstants.TRIPS_DETAILS, "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;", "purchasedProductDetails", "", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "importantDetailsClickHandler", "Lkotlin/Function2;", "", "", "ctaActionHandler", "Lkotlin/Function0;", "contactDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "paymentDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;", "purchaseType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;", "completionDeeplink", "dialActionHandler", "accessibilityDialActionHandler", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "getDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;", "getPurchasedProductDetails", "()Ljava/util/List;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function2;", "getCtaActionHandler", "()Lkotlin/jvm/functions/Function0;", "getContactDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;", "getPriceDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "getPaymentDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;", "getPurchaseType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;", "getCompletionDeeplink", "()Ljava/lang/String;", "getDialActionHandler", "getAccessibilityDialActionHandler", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrderConfirmedFetchSuccessful extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> accessibilityDialActionHandler;

            @Nullable
            private final String completionDeeplink;

            @NotNull
            private final OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails contactDetails;

            @NotNull
            private final Function0<Unit> ctaActionHandler;

            @NotNull
            private final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails details;

            @NotNull
            private final Function0<Unit> dialActionHandler;

            @NotNull
            private final Function2<String, String, Unit> importantDetailsClickHandler;

            @NotNull
            private final OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails orderDetails;

            @NotNull
            private final OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails paymentDetails;

            @NotNull
            private final OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails priceDetails;

            @NotNull
            private final OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType;

            @NotNull
            private final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails;

            @NotNull
            private final OrionPaymentOrderConfirmedV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OrderConfirmedFetchSuccessful(@NotNull OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails orderDetails, @NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> list, @NotNull Function2<? super String, ? super String, Unit> function2, @NotNull Function0<Unit> function0, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails contactDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails priceDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails paymentDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType, @Nullable String str, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function3) {
                super(orionPaymentOrderConfirmedV2ScreenContent, null);
                Intrinsics.checkNotNullParameter(orionPaymentOrderConfirmedV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionGeniePlusOrderDetails, OrionDeepLinkConstants.TRIPS_DETAILS);
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                Intrinsics.checkNotNullParameter(list, "purchasedProductDetails");
                Intrinsics.checkNotNullParameter(function2, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(function0, "ctaActionHandler");
                Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
                Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
                Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
                Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
                Intrinsics.checkNotNullParameter(function1, "dialActionHandler");
                Intrinsics.checkNotNullParameter(function3, "accessibilityDialActionHandler");
                this.screenContent = orionPaymentOrderConfirmedV2ScreenContent;
                this.details = orionGeniePlusOrderDetails;
                this.orderDetails = orderDetails;
                this.purchasedProductDetails = list;
                this.importantDetailsClickHandler = function2;
                this.ctaActionHandler = function0;
                this.contactDetails = contactDetails;
                this.priceDetails = priceDetails;
                this.paymentDetails = paymentDetails;
                this.purchaseType = purchaseType;
                this.completionDeeplink = str;
                this.dialActionHandler = function1;
                this.accessibilityDialActionHandler = function3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrderConfirmedFetchSuccessful copy$default(OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful, OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent, OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails orderDetails, List list, Function2 function2, Function0 function0, OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails contactDetails, OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails priceDetails, OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails paymentDetails, OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType, String str, Function0 function1, Function0 function3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionPaymentOrderConfirmedV2ScreenContent = orderConfirmedFetchSuccessful.screenContent;
                }
                return orderConfirmedFetchSuccessful.copy(orionPaymentOrderConfirmedV2ScreenContent, (i & 2) != 0 ? orderConfirmedFetchSuccessful.details : orionGeniePlusOrderDetails, (i & 4) != 0 ? orderConfirmedFetchSuccessful.orderDetails : orderDetails, (i & 8) != 0 ? orderConfirmedFetchSuccessful.purchasedProductDetails : list, (i & 16) != 0 ? orderConfirmedFetchSuccessful.importantDetailsClickHandler : function2, (i & 32) != 0 ? orderConfirmedFetchSuccessful.ctaActionHandler : function0, (i & 64) != 0 ? orderConfirmedFetchSuccessful.contactDetails : contactDetails, (i & 128) != 0 ? orderConfirmedFetchSuccessful.priceDetails : priceDetails, (i & 256) != 0 ? orderConfirmedFetchSuccessful.paymentDetails : paymentDetails, (i & 512) != 0 ? orderConfirmedFetchSuccessful.purchaseType : purchaseType, (i & 1024) != 0 ? orderConfirmedFetchSuccessful.completionDeeplink : str, (i & 2048) != 0 ? orderConfirmedFetchSuccessful.dialActionHandler : function1, (i & 4096) != 0 ? orderConfirmedFetchSuccessful.accessibilityDialActionHandler : function3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPaymentOrderConfirmedV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType getPurchaseType() {
                return this.purchaseType;
            }

            @Nullable
            /* JADX INFO: renamed from: component11, reason: from getter */
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final Function0<Unit> component12() {
                return this.dialActionHandler;
            }

            @NotNull
            public final Function0<Unit> component13() {
                return this.accessibilityDialActionHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails getDetails() {
                return this.details;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails getOrderDetails() {
                return this.orderDetails;
            }

            @NotNull
            public final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> component4() {
                return this.purchasedProductDetails;
            }

            @NotNull
            public final Function2<String, String, Unit> component5() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.ctaActionHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails getContactDetails() {
                return this.contactDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails getPriceDetails() {
                return this.priceDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails getPaymentDetails() {
                return this.paymentDetails;
            }

            @NotNull
            public final OrderConfirmedFetchSuccessful copy(@NotNull OrionPaymentOrderConfirmedV2ScreenContent screenContent, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails details, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails orderDetails, @NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails, @NotNull Function2<? super String, ? super String, Unit> importantDetailsClickHandler, @NotNull Function0<Unit> ctaActionHandler, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails contactDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails priceDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails paymentDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType, @Nullable String completionDeeplink, @NotNull Function0<Unit> dialActionHandler, @NotNull Function0<Unit> accessibilityDialActionHandler) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(details, OrionDeepLinkConstants.TRIPS_DETAILS);
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
                Intrinsics.checkNotNullParameter(importantDetailsClickHandler, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(ctaActionHandler, "ctaActionHandler");
                Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
                Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
                Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
                Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
                Intrinsics.checkNotNullParameter(dialActionHandler, "dialActionHandler");
                Intrinsics.checkNotNullParameter(accessibilityDialActionHandler, "accessibilityDialActionHandler");
                return new OrderConfirmedFetchSuccessful(screenContent, details, orderDetails, purchasedProductDetails, importantDetailsClickHandler, ctaActionHandler, contactDetails, priceDetails, paymentDetails, purchaseType, completionDeeplink, dialActionHandler, accessibilityDialActionHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrderConfirmedFetchSuccessful)) {
                    return false;
                }
                OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful = (OrderConfirmedFetchSuccessful) other;
                return Intrinsics.areEqual(this.screenContent, orderConfirmedFetchSuccessful.screenContent) && Intrinsics.areEqual(this.details, orderConfirmedFetchSuccessful.details) && Intrinsics.areEqual(this.orderDetails, orderConfirmedFetchSuccessful.orderDetails) && Intrinsics.areEqual(this.purchasedProductDetails, orderConfirmedFetchSuccessful.purchasedProductDetails) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderConfirmedFetchSuccessful.importantDetailsClickHandler) && Intrinsics.areEqual(this.ctaActionHandler, orderConfirmedFetchSuccessful.ctaActionHandler) && Intrinsics.areEqual(this.contactDetails, orderConfirmedFetchSuccessful.contactDetails) && Intrinsics.areEqual(this.priceDetails, orderConfirmedFetchSuccessful.priceDetails) && Intrinsics.areEqual(this.paymentDetails, orderConfirmedFetchSuccessful.paymentDetails) && this.purchaseType == orderConfirmedFetchSuccessful.purchaseType && Intrinsics.areEqual(this.completionDeeplink, orderConfirmedFetchSuccessful.completionDeeplink) && Intrinsics.areEqual(this.dialActionHandler, orderConfirmedFetchSuccessful.dialActionHandler) && Intrinsics.areEqual(this.accessibilityDialActionHandler, orderConfirmedFetchSuccessful.accessibilityDialActionHandler);
            }

            @NotNull
            public final Function0<Unit> getAccessibilityDialActionHandler() {
                return this.accessibilityDialActionHandler;
            }

            @Nullable
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails getContactDetails() {
                return this.contactDetails;
            }

            @NotNull
            public final Function0<Unit> getCtaActionHandler() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails getDetails() {
                return this.details;
            }

            @NotNull
            public final Function0<Unit> getDialActionHandler() {
                return this.dialActionHandler;
            }

            @NotNull
            public final Function2<String, String, Unit> getImportantDetailsClickHandler() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails getOrderDetails() {
                return this.orderDetails;
            }

            @NotNull
            public final OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails getPaymentDetails() {
                return this.paymentDetails;
            }

            @NotNull
            public final OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails getPriceDetails() {
                return this.priceDetails;
            }

            @NotNull
            public final OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType getPurchaseType() {
                return this.purchaseType;
            }

            @NotNull
            public final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> getPurchasedProductDetails() {
                return this.purchasedProductDetails;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory.ScreenState
            @NotNull
            public OrionPaymentOrderConfirmedV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((((((this.screenContent.hashCode() * 31) + this.details.hashCode()) * 31) + this.orderDetails.hashCode()) * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.importantDetailsClickHandler.hashCode()) * 31) + this.ctaActionHandler.hashCode()) * 31) + this.contactDetails.hashCode()) * 31) + this.priceDetails.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.purchaseType.hashCode()) * 31;
                String str = this.completionDeeplink;
                return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.dialActionHandler.hashCode()) * 31) + this.accessibilityDialActionHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrderConfirmedFetchSuccessful(screenContent=" + this.screenContent + ", details=" + this.details + ", orderDetails=" + this.orderDetails + ", purchasedProductDetails=" + this.purchasedProductDetails + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ", ctaActionHandler=" + this.ctaActionHandler + ", contactDetails=" + this.contactDetails + ", priceDetails=" + this.priceDetails + ", paymentDetails=" + this.paymentDetails + ", purchaseType=" + this.purchaseType + ", completionDeeplink=" + this.completionDeeplink + ", dialActionHandler=" + this.dialActionHandler + ", accessibilityDialActionHandler=" + this.accessibilityDialActionHandler + ")";
            }
        }

        public /* synthetic */ ScreenState(OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionPaymentOrderConfirmedV2ScreenContent);
        }

        @NotNull
        public OrionPaymentOrderConfirmedV2ScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent) {
            this.screenContent = orionPaymentOrderConfirmedV2ScreenContent;
        }
    }

    @Inject
    public OrionPaymentConfirmedV2ViewTypeFactory(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0$0$0(ScreenState screenState, OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails) {
        ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getImportantDetailsClickHandler().invoke(orionGeniePlusOrderItemDetails.getProductContentId(), orionGeniePlusOrderItemDetails.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:26:0x01fd  */
    @NotNull
    public final Result<PaymentConfirmedUiState> invoke(@NotNull final ScreenState screenState) throws NoWhenBranchMatchedException {
        PricePaidDetails.PricePaidDetailsTotalOrderOnly pricePaidDetailsWithAdditionalPricing;
        String str;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (!(screenState instanceof ScreenState.OrderConfirmedFetchSuccessful)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails details = ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getDetails();
            OrionPaymentOrderConfirmedV2ScreenContent screenContent = ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getScreenContent();
            OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails orderDetails = ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getOrderDetails();
            OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails contactDetails = ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getContactDetails();
            OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails priceDetails = ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getPriceDetails();
            String email = orderDetails.getEmail();
            String text = screenContent.getGenieConfirmationMessage(email).getText();
            String text2 = screenContent.getConfirmationNumber(orderDetails.getConfirmationNumber()).getText();
            LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
            LocalDate localDatePlusDays = localDate.plusDays(1L);
            String text3 = screenContent.getOrderDate(((!Intrinsics.areEqual(orderDetails.getOrderDate().toLocalDate(), localDate) || screenContent.getOperationalDateToday().length() <= 0) ? "" : screenContent.getOperationalDateToday() + ", ") + orderDetails.getOrderDate().format(DateTimeFormatterPatterns.INSTANCE.getFullMonthLongDayYearPattern())).getText();
            OrionGeniePlusPaymentConfirmedV2NavData.CardDetails cardType = ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getPaymentDetails().getCardType();
            TextWithAccessibility contactDescription = screenContent.getContactDescription();
            if (priceDetails instanceof OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.DLRPriceDetails) {
                pricePaidDetailsWithAdditionalPricing = new PricePaidDetails.PricePaidDetailsTotalOrderOnly(new OrionLabelWithValue(screenContent.getTotalOrderTextWithAccessibility(((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.DLRPriceDetails) priceDetails).getDisplayTotalOrder()), ((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.DLRPriceDetails) priceDetails).getDisplayTotalOrder()));
            } else {
                if (!(priceDetails instanceof OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails)) {
                    throw new NoWhenBranchMatchedException();
                }
                pricePaidDetailsWithAdditionalPricing = new PricePaidDetails.PricePaidDetailsWithAdditionalPricing(new OrionLabelWithValue(screenContent.getTotalOrderTextWithAccessibility(((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails) priceDetails).getDisplayTotalOrder()), ((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails) priceDetails).getDisplayTotalOrder() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + screenContent.getCurrencyCode()), new OrionLabelWithValue(screenContent.getSubTotalTextWithAccessibility(((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails) priceDetails).getDisplaySubTotal()), ((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails) priceDetails).getDisplaySubTotal()), new OrionLabelWithValue(screenContent.getTaxTextWithAccessibility(((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails) priceDetails).getDisplayTax()), ((OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails) priceDetails).getDisplayTax()));
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.add(new OrionConfirmedItem.ImageLottie(new MAConfirmationImageLottieModel(screenContent.getHeroAsset().getAsset(), screenContent.getHeroAsset().getAccessibility())));
            listCreateListBuilder.add(new OrionConfirmedItem.ConfirmationMessage(new MAConfirmedDisplayMessageModel(text, email)));
            listCreateListBuilder.add(new OrionConfirmedItem.ConfirmationNumberDate(new MAConfirmationNumberDateModel(text2, text3)));
            float f = 16;
            listCreateListBuilder.add(new OrionConfirmedItem.Divider(new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null)));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(details.getItems(), 10));
            for (Iterator it = r3.iterator(); it.hasNext(); it = it) {
                final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails = (OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) it.next();
                LocalDate date = orionGeniePlusOrderItemDetails.getDate();
                if (Intrinsics.areEqual(date, localDate)) {
                    if (screenContent.getOperationalDateToday().length() > 0) {
                        str = screenContent.getOperationalDateToday() + ", ";
                    } else {
                        str = "";
                    }
                } else if (!Intrinsics.areEqual(date, localDatePlusDays) || screenContent.getOperationalDateTomorrow().length() <= 0) {
                    str = "";
                } else {
                    str = screenContent.getOperationalDateTomorrow() + ", ";
                }
                arrayList.add(Boolean.valueOf(listCreateListBuilder.add(new OrionConfirmedItem.OrderItem(new MAOrderConfirmationProductDisplayData(orionGeniePlusOrderItemDetails.getId(), orionGeniePlusOrderItemDetails.getProductContentId(), new TextWithAccessibility(orionGeniePlusOrderItemDetails.getProductName(), (String) null, 2, (DefaultConstructorMarker) null), screenContent.getValidOn(str + orionGeniePlusOrderItemDetails.getDate().format(str.length() > 0 ? DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern() : DateTimeFormatterPatterns.INSTANCE.getLongDatePattern())), CollectionsKt.joinToString$default(orionGeniePlusOrderItemDetails.getGuests(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), orionGeniePlusOrderItemDetails.getSubTotalPrice(), screenContent.getImportantDetails().getText()), new Function0() { // from class: z00.a
                    public final Object invoke() {
                        return OrionPaymentConfirmedV2ViewTypeFactory.invoke$lambda$0$0$0(screenState, orionGeniePlusOrderItemDetails);
                    }
                }))));
            }
            listCreateListBuilder.add(new OrionConfirmedItem.ContactInfoSection(new MAContactInfoSectionModel(new OrionLabelWithValue(screenContent.getEmailTextWithAccessibility(contactDetails.getContactEmail()), contactDetails.getContactEmail()))));
            listCreateListBuilder.add(new OrionConfirmedItem.Divider(new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null)));
            listCreateListBuilder.add(new OrionConfirmedItem.PricePaidDetail(pricePaidDetailsWithAdditionalPricing));
            listCreateListBuilder.add(new OrionConfirmedItem.Divider(new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null)));
            listCreateListBuilder.add(new OrionConfirmedItem.PaymentTransactionDetail(new MAPaymentTransactionDetailModel(screenContent.getPaidWith(((ScreenState.OrderConfirmedFetchSuccessful) screenState).getPaymentDetails().getTotalAmountPaid(), cardType.getText()), ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getPaymentDetails().getCardType().getIcon(), screenContent.getCardEndDescription(cardType.getText()), screenContent.getAuthNumber(((ScreenState.OrderConfirmedFetchSuccessful) screenState).getPaymentDetails().getAuthNumber()), screenContent.getRRNNumber(((ScreenState.OrderConfirmedFetchSuccessful) screenState).getPaymentDetails().getRrnNumber()))));
            listCreateListBuilder.add(new OrionConfirmedItem.Divider(new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null)));
            listCreateListBuilder.add(new OrionConfirmedItem.ContactUsSection(new MAContactUsSectionModel(screenContent.getContactUsTitle(), screenContent.getContactUsPhoneNumber(), contactDescription.getText(), contactDescription.getAccessibilityText()), ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getDialActionHandler(), ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getAccessibilityDialActionHandler()));
            return new Result.Success(new PaymentConfirmedUiState.Confirmed(CollectionsKt.build(listCreateListBuilder), new MAOrderConfirmedCTAModel(screenContent.getCta(), ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getCtaActionHandler(), false, 4, (DefaultConstructorMarker) null)));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
