package com.disney.wdpro.ma.orion.ui.confirmation;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.models.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionContactUsSectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionOrderSummarySectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionPaymentInfoSectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.confirmation.mapper.OrionGuestModelToConfirmationPartyMapper;
import com.disney.wdpro.ma.orion.ui.confirmation.views.OrionOrderSummaryDetailsView;
import com.disney.wdpro.ma.orion.ui.confirmation.views.OrionPaymentInfoDetailsView;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001$B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010\u001f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u001dj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b`\u001e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory;", "", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionGuestModelToConfirmationPartyMapper;", "partyMapper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionGuestModelToConfirmationPartyMapper;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState$OrderConfirmedScreenState;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "transformToItems", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState$OrderConfirmedScreenState;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "purchasedProductDetails", "", "guestCount", "Lkotlin/Function0;", "", "onSeeImportantDetailsClicked", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/confirmation/adapter/delegates/OrionOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;", "getOrderSummaryViewType", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;ILkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;)Lcom/disney/wdpro/ma/orion/ui/confirmation/adapter/delegates/OrionOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionGuestModelToConfirmationPartyMapper;", "Lcom/disney/wdpro/commons/x;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPaymentConfirmedViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentConfirmedViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
public final class OrionPaymentConfirmedViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionGuestModelToConfirmationPartyMapper partyMapper;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "OrderConfirmedScreenState", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState$OrderConfirmedScreenState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionPaymentOrderConfirmedScreenContent screenContent;

        @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0015\u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0012HÆ\u0003J\t\u00106\u001a\u00020\u0014HÆ\u0003J\t\u00107\u001a\u00020\u0016HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0087\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001J\u0013\u0010:\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0018HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006@"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState$OrderConfirmedScreenState;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onPartyContainerState", "Lkotlin/Function1;", "", "", "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "paymentDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;", "purchaseType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;", "completionDeeplink", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;", "getPurchasedProductDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "getParty", "()Ljava/util/Set;", "getOnPartyContainerState", "()Lkotlin/jvm/functions/Function1;", "getOnSeeImportantDetailsClicked", "()Lkotlin/jvm/functions/Function0;", "getPriceDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "getPaymentDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;", "getPurchaseType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrderConfirmedScreenState extends ScreenState {
            public static final int $stable = 8;

            @Nullable
            private final String completionDeeplink;

            @NotNull
            private final Function1<Boolean, Unit> onPartyContainerState;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @NotNull
            private final OrionPaymentConfirmedNavData.OrderDetails orderDetails;

            @NotNull
            private final Set<OrionGuestModel> party;

            @NotNull
            private final OrionPaymentConfirmedNavData.PaymentDetails paymentDetails;

            @NotNull
            private final OrionPaymentConfirmedNavData.PriceDetails priceDetails;

            @NotNull
            private final OrionPaymentConfirmedNavData.PurchaseType purchaseType;

            @NotNull
            private final OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails;

            @NotNull
            private final OrionPaymentOrderConfirmedScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OrderConfirmedScreenState(@NotNull OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent, @NotNull OrionPaymentConfirmedNavData.OrderDetails orderDetails, @NotNull OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails, @NotNull Set<OrionGuestModel> set, @NotNull Function1<? super Boolean, Unit> function1, @NotNull Function0<Unit> function0, @NotNull OrionPaymentConfirmedNavData.PriceDetails priceDetails, @NotNull OrionPaymentConfirmedNavData.PaymentDetails paymentDetails, @NotNull OrionPaymentConfirmedNavData.PurchaseType purchaseType, @Nullable String str) {
                super(orionPaymentOrderConfirmedScreenContent, null);
                Intrinsics.checkNotNullParameter(orionPaymentOrderConfirmedScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
                Intrinsics.checkNotNullParameter(set, "party");
                Intrinsics.checkNotNullParameter(function1, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
                Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
                Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
                this.screenContent = orionPaymentOrderConfirmedScreenContent;
                this.orderDetails = orderDetails;
                this.purchasedProductDetails = purchasedProductDetails;
                this.party = set;
                this.onPartyContainerState = function1;
                this.onSeeImportantDetailsClicked = function0;
                this.priceDetails = priceDetails;
                this.paymentDetails = paymentDetails;
                this.purchaseType = purchaseType;
                this.completionDeeplink = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrderConfirmedScreenState copy$default(OrderConfirmedScreenState orderConfirmedScreenState, OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent, OrionPaymentConfirmedNavData.OrderDetails orderDetails, OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails, Set set, Function1 function1, Function0 function0, OrionPaymentConfirmedNavData.PriceDetails priceDetails, OrionPaymentConfirmedNavData.PaymentDetails paymentDetails, OrionPaymentConfirmedNavData.PurchaseType purchaseType, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionPaymentOrderConfirmedScreenContent = orderConfirmedScreenState.screenContent;
                }
                if ((i & 2) != 0) {
                    orderDetails = orderConfirmedScreenState.orderDetails;
                }
                if ((i & 4) != 0) {
                    purchasedProductDetails = orderConfirmedScreenState.purchasedProductDetails;
                }
                if ((i & 8) != 0) {
                    set = orderConfirmedScreenState.party;
                }
                if ((i & 16) != 0) {
                    function1 = orderConfirmedScreenState.onPartyContainerState;
                }
                if ((i & 32) != 0) {
                    function0 = orderConfirmedScreenState.onSeeImportantDetailsClicked;
                }
                if ((i & 64) != 0) {
                    priceDetails = orderConfirmedScreenState.priceDetails;
                }
                if ((i & 128) != 0) {
                    paymentDetails = orderConfirmedScreenState.paymentDetails;
                }
                if ((i & 256) != 0) {
                    purchaseType = orderConfirmedScreenState.purchaseType;
                }
                if ((i & 512) != 0) {
                    str = orderConfirmedScreenState.completionDeeplink;
                }
                OrionPaymentConfirmedNavData.PurchaseType purchaseType2 = purchaseType;
                String str2 = str;
                OrionPaymentConfirmedNavData.PriceDetails priceDetails2 = priceDetails;
                OrionPaymentConfirmedNavData.PaymentDetails paymentDetails2 = paymentDetails;
                Function1 function2 = function1;
                Function0 function3 = function0;
                return orderConfirmedScreenState.copy(orionPaymentOrderConfirmedScreenContent, orderDetails, purchasedProductDetails, set, function2, function3, priceDetails2, paymentDetails2, purchaseType2, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPaymentOrderConfirmedScreenContent getScreenContent() {
                return this.screenContent;
            }

            @Nullable
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionPaymentConfirmedNavData.OrderDetails getOrderDetails() {
                return this.orderDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionPaymentConfirmedNavData.PurchasedProductDetails getPurchasedProductDetails() {
                return this.purchasedProductDetails;
            }

            @NotNull
            public final Set<OrionGuestModel> component4() {
                return this.party;
            }

            @NotNull
            public final Function1<Boolean, Unit> component5() {
                return this.onPartyContainerState;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final OrionPaymentConfirmedNavData.PriceDetails getPriceDetails() {
                return this.priceDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final OrionPaymentConfirmedNavData.PaymentDetails getPaymentDetails() {
                return this.paymentDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final OrionPaymentConfirmedNavData.PurchaseType getPurchaseType() {
                return this.purchaseType;
            }

            @NotNull
            public final OrderConfirmedScreenState copy(@NotNull OrionPaymentOrderConfirmedScreenContent screenContent, @NotNull OrionPaymentConfirmedNavData.OrderDetails orderDetails, @NotNull OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails, @NotNull Set<OrionGuestModel> party, @NotNull Function1<? super Boolean, Unit> onPartyContainerState, @NotNull Function0<Unit> onSeeImportantDetailsClicked, @NotNull OrionPaymentConfirmedNavData.PriceDetails priceDetails, @NotNull OrionPaymentConfirmedNavData.PaymentDetails paymentDetails, @NotNull OrionPaymentConfirmedNavData.PurchaseType purchaseType, @Nullable String completionDeeplink) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
                Intrinsics.checkNotNullParameter(party, "party");
                Intrinsics.checkNotNullParameter(onPartyContainerState, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
                Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
                Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
                return new OrderConfirmedScreenState(screenContent, orderDetails, purchasedProductDetails, party, onPartyContainerState, onSeeImportantDetailsClicked, priceDetails, paymentDetails, purchaseType, completionDeeplink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrderConfirmedScreenState)) {
                    return false;
                }
                OrderConfirmedScreenState orderConfirmedScreenState = (OrderConfirmedScreenState) other;
                return Intrinsics.areEqual(this.screenContent, orderConfirmedScreenState.screenContent) && Intrinsics.areEqual(this.orderDetails, orderConfirmedScreenState.orderDetails) && Intrinsics.areEqual(this.purchasedProductDetails, orderConfirmedScreenState.purchasedProductDetails) && Intrinsics.areEqual(this.party, orderConfirmedScreenState.party) && Intrinsics.areEqual(this.onPartyContainerState, orderConfirmedScreenState.onPartyContainerState) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, orderConfirmedScreenState.onSeeImportantDetailsClicked) && Intrinsics.areEqual(this.priceDetails, orderConfirmedScreenState.priceDetails) && Intrinsics.areEqual(this.paymentDetails, orderConfirmedScreenState.paymentDetails) && this.purchaseType == orderConfirmedScreenState.purchaseType && Intrinsics.areEqual(this.completionDeeplink, orderConfirmedScreenState.completionDeeplink);
            }

            @Nullable
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final Function1<Boolean, Unit> getOnPartyContainerState() {
                return this.onPartyContainerState;
            }

            @NotNull
            public final Function0<Unit> getOnSeeImportantDetailsClicked() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            public final OrionPaymentConfirmedNavData.OrderDetails getOrderDetails() {
                return this.orderDetails;
            }

            @NotNull
            public final Set<OrionGuestModel> getParty() {
                return this.party;
            }

            @NotNull
            public final OrionPaymentConfirmedNavData.PaymentDetails getPaymentDetails() {
                return this.paymentDetails;
            }

            @NotNull
            public final OrionPaymentConfirmedNavData.PriceDetails getPriceDetails() {
                return this.priceDetails;
            }

            @NotNull
            public final OrionPaymentConfirmedNavData.PurchaseType getPurchaseType() {
                return this.purchaseType;
            }

            @NotNull
            public final OrionPaymentConfirmedNavData.PurchasedProductDetails getPurchasedProductDetails() {
                return this.purchasedProductDetails;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.OrionPaymentConfirmedViewTypeFactory.ScreenState
            @NotNull
            public OrionPaymentOrderConfirmedScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((((this.screenContent.hashCode() * 31) + this.orderDetails.hashCode()) * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.party.hashCode()) * 31) + this.onPartyContainerState.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode()) * 31) + this.priceDetails.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.purchaseType.hashCode()) * 31;
                String str = this.completionDeeplink;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "OrderConfirmedScreenState(screenContent=" + this.screenContent + ", orderDetails=" + this.orderDetails + ", purchasedProductDetails=" + this.purchasedProductDetails + ", party=" + this.party + ", onPartyContainerState=" + this.onPartyContainerState + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ", priceDetails=" + this.priceDetails + ", paymentDetails=" + this.paymentDetails + ", purchaseType=" + this.purchaseType + ", completionDeeplink=" + this.completionDeeplink + ")";
            }
        }

        public /* synthetic */ ScreenState(OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionPaymentOrderConfirmedScreenContent);
        }

        @NotNull
        public OrionPaymentOrderConfirmedScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent) {
            this.screenContent = orionPaymentOrderConfirmedScreenContent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionPaymentConfirmedNavData.PurchaseType.values().length];
            try {
                iArr[OrionPaymentConfirmedNavData.PurchaseType.GENIE_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPaymentConfirmedNavData.PurchaseType.LIGHTNING_LANE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionPaymentConfirmedViewTypeFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionGuestModelToConfirmationPartyMapper orionGuestModelToConfirmationPartyMapper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(orionGuestModelToConfirmationPartyMapper, "partyMapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.partyMapper = orionGuestModelToConfirmationPartyMapper;
        this.time = xVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionOrderSummarySectionDelegateAdapter.OrderSummarySectionViewType getOrderSummaryViewType(OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails, int guestCount, Function0<Unit> onSeeImportantDetailsClicked, OrionPaymentOrderConfirmedScreenContent screenContent) throws NoWhenBranchMatchedException {
        OrionOrderSummaryDetailsView.OrderSummaryDetails expeditedAccessOrder;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        LocalDate localDatePlusDays = localDate.plusDays(1L);
        LocalDate validOnDate = purchasedProductDetails.getValidOnDate();
        String str = "";
        if (Intrinsics.areEqual(validOnDate, localDate)) {
            if (screenContent.getOperationalDateToday().length() > 0) {
                str = screenContent.getOperationalDateToday() + ", ";
            }
        } else if (Intrinsics.areEqual(validOnDate, localDatePlusDays) && screenContent.getOperationalDateTomorrow().length() > 0) {
            str = screenContent.getOperationalDateTomorrow() + ", ";
        }
        TextWithAccessibility validOn = screenContent.getValidOn(str + purchasedProductDetails.getValidOnDate().format(str.length() > 0 ? DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern() : DateTimeFormatterPatterns.INSTANCE.getLongDatePattern()));
        TextWithAccessibility perGuestPriceText = screenContent.getPerGuestPriceText(guestCount, purchasedProductDetails.getPerGuestPrice());
        OrionImportantDetailsLink importantDetails = screenContent.getImportantDetails();
        if (purchasedProductDetails instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.GeniePlusProduct) {
            expeditedAccessOrder = new OrionOrderSummaryDetailsView.OrderSummaryDetails.GeniePlusOrder(screenContent.getGenieServiceTitle(), validOn, perGuestPriceText, importantDetails.getText(), onSeeImportantDetailsClicked);
        } else {
            if (!(purchasedProductDetails instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct = (OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct) purchasedProductDetails;
            TextWithAccessibility experienceDescription = screenContent.getExperienceDescription(lightningLaneProduct.getExperienceName());
            DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
            LocalTime redeemStartTime = lightningLaneProduct.getRedeemStartTime();
            String str2 = redeemStartTime != null ? redeemStartTime.format(hourMinsAMPMPattern) : null;
            LocalTime redeemEndTime = lightningLaneProduct.getRedeemEndTime();
            expeditedAccessOrder = new OrionOrderSummaryDetailsView.OrderSummaryDetails.ExpeditedAccessOrder(experienceDescription, validOn, perGuestPriceText, importantDetails.getText(), onSeeImportantDetailsClicked, lightningLaneProduct.getParkName(), screenContent.getRedeemBetween(str2, redeemEndTime != null ? redeemEndTime.format(hourMinsAMPMPattern) : null));
        }
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.margin_large;
        return new OrionOrderSummarySectionDelegateAdapter.OrderSummarySectionViewType(expeditedAccessOrder, new ViewMargins(i, i2, i, i2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.OrderConfirmedScreenState orderConfirmedScreenState) throws NoWhenBranchMatchedException {
        TextWithAccessibility genieConfirmationMessage;
        String str;
        OrionPaymentInfoDetailsView.PricePaidDetails pricePaidDetailsWithAdditionalPricing;
        Float fValueOf = Float.valueOf(16.0f);
        OrionIntroLandingImageDelegateAdapter.Model model = new OrionIntroLandingImageDelegateAdapter.Model(orderConfirmedScreenState.getScreenContent().getHeroAsset().getAsset());
        String email = orderConfirmedScreenState.getOrderDetails().getEmail();
        int i = WhenMappings.$EnumSwitchMapping$0[orderConfirmedScreenState.getPurchaseType().ordinal()];
        if (i == 1) {
            genieConfirmationMessage = orderConfirmedScreenState.getScreenContent().getGenieConfirmationMessage(email);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            genieConfirmationMessage = orderConfirmedScreenState.getScreenContent().getExpeditedAccessConfirmationMessage(email);
        }
        String text = genieConfirmationMessage.getText();
        SpannableString spannableString = new SpannableString(text);
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default(text, email, 0, false, 6, (Object) null));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            spannableString.setSpan(new StyleSpan(1), iIntValue, email.length() + iIntValue, 33);
        }
        MADisplayMessageDelegateAdapter.MessageType messageType = MADisplayMessageDelegateAdapter.MessageType.SPANNABLE_STRING;
        int i2 = R.style.OrionPaymentRomanFontNormalStyle;
        int i3 = R.dimen.margin_normal;
        MADiffUtilAdapterItem displayMessageViewType = new MADisplayMessageDelegateAdapter.DisplayMessageViewType((String) null, (Float) null, i2, 5, new ViewMargins(i3, R.dimen.margin_large, i3, R.dimen.no_margin), messageType, (String) null, spannableString, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1347, (DefaultConstructorMarker) null);
        String text2 = orderConfirmedScreenState.getScreenContent().getConfirmationNumber(orderConfirmedScreenState.getOrderDetails().getConfirmationNumber()).getText();
        int i4 = R.style.OrionTWDCFontHeavyFontNormalStyle;
        int i5 = R.dimen.margin_normal;
        MADiffUtilAdapterItem displayMessageViewType2 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, fValueOf, i4, 5, new ViewMargins(i5, R.dimen.margin_large, i5, R.dimen.no_margin), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        localDate.plusDays(1L);
        if (!Intrinsics.areEqual(orderConfirmedScreenState.getOrderDetails().getOrderDate().toLocalDate(), localDate) || orderConfirmedScreenState.getScreenContent().getOperationalDateToday().length() <= 0) {
            str = "";
        } else {
            str = orderConfirmedScreenState.getScreenContent().getOperationalDateToday() + ", ";
        }
        String text3 = orderConfirmedScreenState.getScreenContent().getOrderDate(str + orderConfirmedScreenState.getOrderDetails().getOrderDate().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"))).getText();
        int i6 = R.style.OrionPaymentRomanFontNormalStyle;
        int i7 = R.dimen.margin_normal;
        MADiffUtilAdapterItem displayMessageViewType3 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text3, fValueOf, i6, 5, new ViewMargins(i7, R.dimen.no_margin, i7, R.dimen.margin_large), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_4dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i8 = R.dimen.margin_normal;
        int i9 = R.dimen.zero_dimen;
        MADiffUtilAdapterItem mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i8, i9, i8, i9), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        OrionOrderSummarySectionDelegateAdapter.OrderSummarySectionViewType orderSummaryViewType = getOrderSummaryViewType(orderConfirmedScreenState.getPurchasedProductDetails(), orderConfirmedScreenState.getParty().size(), orderConfirmedScreenState.getOnSeeImportantDetailsClicked(), orderConfirmedScreenState.getScreenContent());
        int i11 = R.dimen.margin_normal;
        MADiffUtilAdapterItem mADiffUtilAdapterItemCopy$default = MAHorzLineDelegateAdapter.MAHorzLineViewType.copy$default(mAHorzLineViewType, (MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i11, R.dimen.zero_dimen, i11, R.dimen.ma_4dp), (Integer) null, (MADimensionSpec) null, 13, (Object) null);
        MADiffUtilAdapterItem mAReviewSelectionPartyListViewType = new MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType(orderConfirmedScreenState.getScreenContent().getPartyTitle(orderConfirmedScreenState.getParty().size()), this.partyMapper.invoke(orderConfirmedScreenState.getParty()), false, orderConfirmedScreenState.getOnPartyContainerState());
        String text4 = orderConfirmedScreenState.getScreenContent().getEmailTitle().getText();
        int i12 = R.style.OrionTWDCFontHeavyFontNormalStyle;
        int i13 = R.dimen.margin_normal;
        MADiffUtilAdapterItem displayMessageViewType4 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text4, fValueOf, i12, 5, new ViewMargins(i13, R.dimen.margin_large, i13, R.dimen.no_margin), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        int i14 = R.style.OrionPaymentRomanFontNormalStyle;
        int i15 = R.dimen.margin_normal;
        int i16 = R.dimen.margin_small;
        MADiffUtilAdapterItem displayMessageViewType5 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(email, fValueOf, i14, 5, new ViewMargins(i15, i16, i16, R.dimen.margin_large), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        OrionPaymentConfirmedNavData.CardDetails cardType = orderConfirmedScreenState.getPaymentDetails().getCardType();
        OrionPaymentConfirmedNavData.PriceDetails priceDetails = orderConfirmedScreenState.getPriceDetails();
        if (priceDetails instanceof OrionPaymentConfirmedNavData.PriceDetails.DLRPriceDetails) {
            pricePaidDetailsWithAdditionalPricing = new OrionPaymentInfoDetailsView.PricePaidDetails.PricePaidDetailsTotalOrderOnly(new OrionLabelWithValue(orderConfirmedScreenState.getScreenContent().getTotalOrderTextWithAccessibility(((OrionPaymentConfirmedNavData.PriceDetails.DLRPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplayTotalOrder()), ((OrionPaymentConfirmedNavData.PriceDetails.DLRPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplayTotalOrder() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + orderConfirmedScreenState.getScreenContent().getCurrencyCode()));
        } else {
            if (!(priceDetails instanceof OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails)) {
                throw new NoWhenBranchMatchedException();
            }
            pricePaidDetailsWithAdditionalPricing = new OrionPaymentInfoDetailsView.PricePaidDetails.PricePaidDetailsWithAdditionalPricing(new OrionLabelWithValue(orderConfirmedScreenState.getScreenContent().getTotalOrderTextWithAccessibility(((OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplayTotalOrder()), ((OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplayTotalOrder() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + orderConfirmedScreenState.getScreenContent().getCurrencyCode()), new OrionLabelWithValue(orderConfirmedScreenState.getScreenContent().getSubTotalTextWithAccessibility(((OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplaySubTotal()), ((OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplaySubTotal()), new OrionLabelWithValue(orderConfirmedScreenState.getScreenContent().getTaxTextWithAccessibility(((OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplayTax()), ((OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails) orderConfirmedScreenState.getPriceDetails()).getDisplayTax()));
        }
        OrionPaymentInfoDetailsView.PaymentTransactionDetails paymentTransactionDetails = new OrionPaymentInfoDetailsView.PaymentTransactionDetails(new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null), orderConfirmedScreenState.getScreenContent().getPaidWith(orderConfirmedScreenState.getPaymentDetails().getTotalAmountPaid(), cardType.getText()), orderConfirmedScreenState.getPaymentDetails().getCardType().getIcon(), cardType.getText(), orderConfirmedScreenState.getScreenContent().getAuthNumber(orderConfirmedScreenState.getPaymentDetails().getAuthNumber()), orderConfirmedScreenState.getScreenContent().getRRNNumber(orderConfirmedScreenState.getPaymentDetails().getRrnNumber()));
        int i17 = R.dimen.margin_normal;
        OrionPaymentInfoSectionDelegateAdapter.PaymentInfoSectionViewType paymentInfoSectionViewType = new OrionPaymentInfoSectionDelegateAdapter.PaymentInfoSectionViewType(pricePaidDetailsWithAdditionalPricing, paymentTransactionDetails, new ViewMargins(i17, pricePaidDetailsWithAdditionalPricing instanceof OrionPaymentInfoDetailsView.PricePaidDetails.PricePaidDetailsWithAdditionalPricing ? R.dimen.margin_large : R.dimen.margin_10, i17, R.dimen.margin_large));
        TextWithAccessibility contactDescription = orderConfirmedScreenState.getScreenContent().getContactDescription();
        TextWithAccessibility contactUsTitle = orderConfirmedScreenState.getScreenContent().getContactUsTitle();
        String contactUsPhoneNumber = orderConfirmedScreenState.getScreenContent().getContactUsPhoneNumber();
        String text5 = contactDescription.getText();
        String accessibilityText = contactDescription.getAccessibilityText();
        int i18 = R.dimen.margin_normal;
        return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{model, displayMessageViewType, displayMessageViewType2, displayMessageViewType3, mAHorzLineViewType, orderSummaryViewType, mADiffUtilAdapterItemCopy$default, mAReviewSelectionPartyListViewType, mAHorzLineViewType, displayMessageViewType4, displayMessageViewType5, mAHorzLineViewType, paymentInfoSectionViewType, mAHorzLineViewType, new OrionContactUsSectionDelegateAdapter.ContactUsSectionViewType(contactUsTitle, contactUsPhoneNumber, text5, accessibilityText, new ViewMargins(i18, R.dimen.margin_large, i18, R.dimen.no_margin))});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<MADiffUtilAdapterItem>> invoke(@NotNull ScreenState screenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof ScreenState.OrderConfirmedScreenState) {
                return new Result.Success(transformToItems((ScreenState.OrderConfirmedScreenState) screenState));
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
