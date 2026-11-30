package com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.maps;

import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.maps.OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030!J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\rHÆ\u0003Jo\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rHÆ\u0001J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/maps/OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap;", "", "totalPrice", "", "confirmationNumber", "paymentMethod", "flowType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "searchWindowDays", "searchDate", "hasCreditCard", "", "purchasedProductDetails", "", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "purchasedItemsDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getTotalPrice", "()Ljava/lang/String;", "getConfirmationNumber", "getPaymentMethod", "getFlowType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "getSearchWindowDays", "getSearchDate", "getHasCreditCard", "()Z", "getPurchasedProductDetails", "()Ljava/util/List;", "getPurchasedItemsDetails", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2PaymentConfirmedScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/maps/OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1374#2:84\n1460#2,5:85\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/maps/OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap\n*L\n67#1:84\n67#1:85,5\n*E\n"})
public final /* data */ class OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType;
    private final boolean hasCreditCard;

    @NotNull
    private final String paymentMethod;

    @NotNull
    private final List<OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> purchasedItemsDetails;

    @NotNull
    private final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchWindowDays;

    @NotNull
    private final String totalPrice;

    /* JADX WARN: Multi-variable type inference failed */
    public OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, @NotNull String str4, @NotNull String str5, boolean z, @NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> list, @NotNull List<OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> list2) {
        Intrinsics.checkNotNullParameter(str, "totalPrice");
        Intrinsics.checkNotNullParameter(str2, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str3, "paymentMethod");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(str4, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str5, "searchDate");
        Intrinsics.checkNotNullParameter(list, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(list2, "purchasedItemsDetails");
        this.totalPrice = str;
        this.confirmationNumber = str2;
        this.paymentMethod = str3;
        this.flowType = flowType;
        this.searchWindowDays = str4;
        this.searchDate = str5;
        this.hasCreditCard = z;
        this.purchasedProductDetails = list;
        this.purchasedItemsDetails = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$0(String str, List list, final OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap orionGeniePlusV2PaymentConfirmedScreenLoadContextMap, final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails) {
        Intrinsics.checkNotNullParameter(orionGeniePlusOrderItemDetails, "orderItem");
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: y00.a
            public final Object invoke(Object obj) {
                return OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap.build$lambda$0$0(orionGeniePlusOrderItemDetails, (MAAnalyticsEventString.Builder) obj);
            }
        });
        list.add(mAAnalyticsEventStringCreate.toString());
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String productId = orionGeniePlusOrderItemDetails.getProductId();
        if (productId == null) {
            productId = "";
        }
        return companion.createProductString(str, productId, orionGeniePlusOrderItemDetails.getGuests().size(), OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orionGeniePlusOrderItemDetails.getTotalPrice()), new Function1() { // from class: y00.b
            public final Object invoke(Object obj) {
                return OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap.build$lambda$0$2(mAAnalyticsEventStringCreate, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap, orionGeniePlusOrderItemDetails, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0$0(OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionGeniePlusOrderItemDetails.getProductPricePer().length() > 0) {
            builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orionGeniePlusOrderItemDetails.getProductPricePer()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0$2(MAAnalyticsEventString mAAnalyticsEventString, OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap orionGeniePlusV2PaymentConfirmedScreenLoadContextMap, OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar17=" + orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.searchWindowDays);
        builder.addConversionVar("eVar18=" + orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.searchDate);
        builder.addConversionVar("eVar15=" + orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.confirmationNumber);
        builder.addConversionVar("eVar104=" + orionGeniePlusOrderItemDetails.getGuests().size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap copy$default(OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap orionGeniePlusV2PaymentConfirmedScreenLoadContextMap, String str, String str2, String str3, GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, String str4, String str5, boolean z, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.totalPrice;
        }
        if ((i & 2) != 0) {
            str2 = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.confirmationNumber;
        }
        if ((i & 4) != 0) {
            str3 = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.paymentMethod;
        }
        if ((i & 8) != 0) {
            flowType = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.flowType;
        }
        if ((i & 16) != 0) {
            str4 = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.searchWindowDays;
        }
        if ((i & 32) != 0) {
            str5 = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.searchDate;
        }
        if ((i & 64) != 0) {
            z = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.hasCreditCard;
        }
        if ((i & 128) != 0) {
            list = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.purchasedProductDetails;
        }
        if ((i & 256) != 0) {
            list2 = orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.purchasedItemsDetails;
        }
        List list3 = list;
        List list4 = list2;
        String str6 = str5;
        boolean z2 = z;
        String str7 = str4;
        String str8 = str3;
        return orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.copy(str, str2, str8, flowType, str7, str6, z2, list3, list4);
    }

    @NotNull
    public final Map<String, String> build() {
        final String str = this.flowType == GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.GENIE ? "gplus" : "EA";
        final ArrayList arrayList = new ArrayList();
        Pair pair = TuplesKt.to("&&products", CollectionsKt.joinToString$default(this.purchasedItemsDetails, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: y00.c
            public final Object invoke(Object obj) {
                return OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap.build$lambda$0(str, arrayList, this, (OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) obj);
            }
        }, 30, (Object) null));
        Pair pair2 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_SERVICE_NAME, GenieOrionV2PaymentConfirmedAnalyticsConstants.VALUE_SERVICE_NAME);
        Pair pair3 = TuplesKt.to("page.variant", (this.hasCreditCard ? OrionPaymentAnalyticsConstants.PageVariant.CARD_ON_FILE : OrionPaymentAnalyticsConstants.PageVariant.NO_CARD_ON_FILE).getValue());
        List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> list = this.purchasedProductDetails;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, CollectionsKt.distinct(((OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails) it.next()).getGuests()));
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_BOOKING_PARTY_SIZE, String.valueOf(CollectionsKt.distinct(arrayList2).size())), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("booking.date", this.searchDate), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_M_PURCHASE, "1"), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_M_PURCHASE_ID, this.confirmationNumber), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_PAYMENT_METHOD, this.paymentMethod), TuplesKt.to("flow.name", this.flowType.getFlowName())});
        if (arrayList.toString().length() > 0) {
            mapMutableMapOf.put("&&events", ListExtensionsKt.joinWithCommas(arrayList));
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType getFlowType() {
        return this.flowType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
    }

    @NotNull
    public final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> component8() {
        return this.purchasedProductDetails;
    }

    @NotNull
    public final List<OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> component9() {
        return this.purchasedItemsDetails;
    }

    @NotNull
    public final OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap copy(@NotNull String totalPrice, @NotNull String confirmationNumber, @NotNull String paymentMethod, @NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, @NotNull String searchWindowDays, @NotNull String searchDate, boolean hasCreditCard, @NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails, @NotNull List<OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> purchasedItemsDetails) {
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(purchasedItemsDetails, "purchasedItemsDetails");
        return new OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap(totalPrice, confirmationNumber, paymentMethod, flowType, searchWindowDays, searchDate, hasCreditCard, purchasedProductDetails, purchasedItemsDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap)) {
            return false;
        }
        OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap orionGeniePlusV2PaymentConfirmedScreenLoadContextMap = (OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.totalPrice, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.totalPrice) && Intrinsics.areEqual(this.confirmationNumber, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.confirmationNumber) && Intrinsics.areEqual(this.paymentMethod, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.paymentMethod) && this.flowType == orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.flowType && Intrinsics.areEqual(this.searchWindowDays, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.searchWindowDays) && Intrinsics.areEqual(this.searchDate, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.searchDate) && this.hasCreditCard == orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.hasCreditCard && Intrinsics.areEqual(this.purchasedProductDetails, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.purchasedProductDetails) && Intrinsics.areEqual(this.purchasedItemsDetails, orionGeniePlusV2PaymentConfirmedScreenLoadContextMap.purchasedItemsDetails);
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType getFlowType() {
        return this.flowType;
    }

    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
    }

    @NotNull
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    public final List<OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> getPurchasedItemsDetails() {
        return this.purchasedItemsDetails;
    }

    @NotNull
    public final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((((((((((((this.totalPrice.hashCode() * 31) + this.confirmationNumber.hashCode()) * 31) + this.paymentMethod.hashCode()) * 31) + this.flowType.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + Boolean.hashCode(this.hasCreditCard)) * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.purchasedItemsDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap(totalPrice=" + this.totalPrice + ", confirmationNumber=" + this.confirmationNumber + ", paymentMethod=" + this.paymentMethod + ", flowType=" + this.flowType + ", searchWindowDays=" + this.searchWindowDays + ", searchDate=" + this.searchDate + ", hasCreditCard=" + this.hasCreditCard + ", purchasedProductDetails=" + this.purchasedProductDetails + ", purchasedItemsDetails=" + this.purchasedItemsDetails + ")";
    }
}
