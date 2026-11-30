package com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps.OrionPamPaymentModificationConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\"\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003Jw\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0001J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u000fHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentModificationConfirmedScreenLoadContextMap;", "", "totalPrice", "", "confirmationNumber", "paymentMethod", "", "searchWindowDays", "searchDate", "Ljava/time/LocalDate;", "hasCreditCard", "", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "partySize", "", "analyticsData", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;ILjava/util/Map;)V", "getTotalPrice", "()Ljava/lang/String;", "getConfirmationNumber", "getPaymentMethod", "()Ljava/util/List;", "getSearchWindowDays", "getSearchDate", "()Ljava/time/LocalDate;", "getHasCreditCard", "()Z", "getPurchasedProductDetails", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getPartySize", "()I", "getAnalyticsData", "()Ljava/util/Map;", "build", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentModificationConfirmedScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentModificationConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentModificationConfirmedScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1374#2:102\n1460#2,5:103\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentModificationConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentModificationConfirmedScreenLoadContextMap\n*L\n89#1:102\n89#1:103,5\n*E\n"})
public final /* data */ class OrionPamPaymentModificationConfirmedScreenLoadContextMap {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> analyticsData;

    @NotNull
    private final String confirmationNumber;
    private final boolean hasCreditCard;
    private final int partySize;

    @NotNull
    private final List<String> paymentMethod;

    @NotNull
    private final PlanningOrderDomainModel purchasedProductDetails;

    @NotNull
    private final LocalDate searchDate;

    @NotNull
    private final String searchWindowDays;

    @NotNull
    private final String totalPrice;

    public OrionPamPaymentModificationConfirmedScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull LocalDate localDate, boolean z, @NotNull PlanningOrderDomainModel planningOrderDomainModel, int i, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "totalPrice");
        Intrinsics.checkNotNullParameter(str2, "confirmationNumber");
        Intrinsics.checkNotNullParameter(list, "paymentMethod");
        Intrinsics.checkNotNullParameter(str3, "searchWindowDays");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        Intrinsics.checkNotNullParameter(planningOrderDomainModel, "purchasedProductDetails");
        this.totalPrice = str;
        this.confirmationNumber = str2;
        this.paymentMethod = list;
        this.searchWindowDays = str3;
        this.searchDate = localDate;
        this.hasCreditCard = z;
        this.purchasedProductDetails = planningOrderDomainModel;
        this.partySize = i;
        this.analyticsData = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$0(final OrionPamPaymentModificationConfirmedScreenLoadContextMap orionPamPaymentModificationConfirmedScreenLoadContextMap, List list, final PlanningOrderItemDomainModel planningOrderItemDomainModel) {
        Intrinsics.checkNotNullParameter(planningOrderItemDomainModel, "orderItem");
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: p10.g
            public final Object invoke(Object obj) {
                return OrionPamPaymentModificationConfirmedScreenLoadContextMap.build$lambda$0$0(planningOrderItemDomainModel, orionPamPaymentModificationConfirmedScreenLoadContextMap, (MAAnalyticsEventString.Builder) obj);
            }
        });
        list.add(mAAnalyticsEventStringCreate.toString());
        float subtotal = planningOrderItemDomainModel.getSubtotal() + orionPamPaymentModificationConfirmedScreenLoadContextMap.purchasedProductDetails.getTax();
        return MAAnalyticsProductString.Companion.createProductString(OrionPamPaymentAnalyticsConstants.INSTANCE.mapToCategory(planningOrderItemDomainModel.getPlanningProduct().getProductType()), planningOrderItemDomainModel.getPlanningProduct().getProductId(), planningOrderItemDomainModel.getGuestIds().size(), OrionCommonAnalyticsKt.toAnalyticsPriceFormat(String.valueOf(subtotal)), new Function1() { // from class: p10.h
            public final Object invoke(Object obj) {
                return OrionPamPaymentModificationConfirmedScreenLoadContextMap.build$lambda$0$2(mAAnalyticsEventStringCreate, orionPamPaymentModificationConfirmedScreenLoadContextMap, planningOrderItemDomainModel, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0$0(PlanningOrderItemDomainModel planningOrderItemDomainModel, OrionPamPaymentModificationConfirmedScreenLoadContextMap orionPamPaymentModificationConfirmedScreenLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (String.valueOf(planningOrderItemDomainModel.getPlanningProduct().getPricePer()).length() > 0) {
            builder.addEvent("event170", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(String.valueOf(planningOrderItemDomainModel.getPlanningProduct().getPricePer())));
        }
        builder.addEvent("event106", "1");
        builder.addEvent("event318", String.valueOf(orionPamPaymentModificationConfirmedScreenLoadContextMap.partySize));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0$2(MAAnalyticsEventString mAAnalyticsEventString, OrionPamPaymentModificationConfirmedScreenLoadContextMap orionPamPaymentModificationConfirmedScreenLoadContextMap, PlanningOrderItemDomainModel planningOrderItemDomainModel, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar15=" + orionPamPaymentModificationConfirmedScreenLoadContextMap.confirmationNumber);
        builder.addConversionVar("eVar17=" + orionPamPaymentModificationConfirmedScreenLoadContextMap.searchWindowDays);
        builder.addConversionVar("eVar18=" + orionPamPaymentModificationConfirmedScreenLoadContextMap.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        builder.addConversionVar("eVar104=" + planningOrderItemDomainModel.getGuestIds().size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamPaymentModificationConfirmedScreenLoadContextMap copy$default(OrionPamPaymentModificationConfirmedScreenLoadContextMap orionPamPaymentModificationConfirmedScreenLoadContextMap, String str, String str2, List list, String str3, LocalDate localDate, boolean z, PlanningOrderDomainModel planningOrderDomainModel, int i, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionPamPaymentModificationConfirmedScreenLoadContextMap.totalPrice;
        }
        if ((i2 & 2) != 0) {
            str2 = orionPamPaymentModificationConfirmedScreenLoadContextMap.confirmationNumber;
        }
        if ((i2 & 4) != 0) {
            list = orionPamPaymentModificationConfirmedScreenLoadContextMap.paymentMethod;
        }
        if ((i2 & 8) != 0) {
            str3 = orionPamPaymentModificationConfirmedScreenLoadContextMap.searchWindowDays;
        }
        if ((i2 & 16) != 0) {
            localDate = orionPamPaymentModificationConfirmedScreenLoadContextMap.searchDate;
        }
        if ((i2 & 32) != 0) {
            z = orionPamPaymentModificationConfirmedScreenLoadContextMap.hasCreditCard;
        }
        if ((i2 & 64) != 0) {
            planningOrderDomainModel = orionPamPaymentModificationConfirmedScreenLoadContextMap.purchasedProductDetails;
        }
        if ((i2 & 128) != 0) {
            i = orionPamPaymentModificationConfirmedScreenLoadContextMap.partySize;
        }
        if ((i2 & 256) != 0) {
            map = orionPamPaymentModificationConfirmedScreenLoadContextMap.analyticsData;
        }
        int i3 = i;
        Map map2 = map;
        boolean z2 = z;
        PlanningOrderDomainModel planningOrderDomainModel2 = planningOrderDomainModel;
        LocalDate localDate2 = localDate;
        List list2 = list;
        return orionPamPaymentModificationConfirmedScreenLoadContextMap.copy(str, str2, list2, str3, localDate2, z2, planningOrderDomainModel2, i3, map2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    @NotNull
    public final Map<String, String> build() {
        String strJoinToString$default;
        String str;
        String str2;
        String str3;
        int size;
        String str4;
        final ArrayList arrayList = new ArrayList();
        List items = this.purchasedProductDetails.getItems();
        String str5 = "";
        if (items == null || (strJoinToString$default = CollectionsKt.joinToString$default(items, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: p10.f
            public final Object invoke(Object obj) {
                return OrionPamPaymentModificationConfirmedScreenLoadContextMap.build$lambda$0(this.a, arrayList, (PlanningOrderItemDomainModel) obj);
            }
        }, 30, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        Pair pair = TuplesKt.to("&&products", strJoinToString$default);
        Map<String, String> map = this.analyticsData;
        if (map == null || (str = map.get(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_TIME)) == null) {
            str = "";
        }
        Pair pair2 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_TIME, str);
        Map<String, String> map2 = this.analyticsData;
        if (map2 == null || (str2 = map2.get(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_EXP)) == null) {
            str2 = "";
        }
        Pair pair3 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_EXP, str2);
        Map<String, String> map3 = this.analyticsData;
        if (map3 == null || (str3 = map3.get(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_DATE)) == null) {
            str3 = "";
        }
        Pair pair4 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_DATE, str3);
        Map<String, String> map4 = this.analyticsData;
        if (map4 != null && (str4 = map4.get(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_PRODUCT)) != null) {
            str5 = str4;
        }
        Pair pair5 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_MODIFICATION_CHANGE_PRODUCT, str5);
        Pair pair6 = TuplesKt.to("page.variant", (this.hasCreditCard ? OrionPaymentAnalyticsConstants.PageVariant.CARD_ON_FILE : OrionPaymentAnalyticsConstants.PageVariant.NO_CARD_ON_FILE).getValue());
        Pair pair7 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_PAYMENT_METHOD, CollectionsKt.joinToString$default(this.paymentMethod, "::::: OR ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        Pair pair8 = TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern()));
        List items2 = this.purchasedProductDetails.getItems();
        if (items2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = items2.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList2, CollectionsKt.distinct(((PlanningOrderItemDomainModel) it.next()).getGuestIds()));
            }
            List listDistinct = CollectionsKt.distinct(arrayList2);
            if (listDistinct != null) {
                size = listDistinct.size();
            } else {
                size = 0;
            }
        } else {
            size = 0;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to("search.partysize", String.valueOf(size)), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_SERVICE_NAME, GenieOrionV2PaymentConfirmedAnalyticsConstants.VALUE_SERVICE_NAME), TuplesKt.to("store", "Experience")});
        if (arrayList.toString().length() > 0) {
            mapMutableMapOf.put("&&events", ListExtensionsKt.joinWithCommas(CollectionsKt.distinct(arrayList)));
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
    public final List<String> component3() {
        return this.paymentMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlanningOrderDomainModel getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @Nullable
    public final Map<String, String> component9() {
        return this.analyticsData;
    }

    @NotNull
    public final OrionPamPaymentModificationConfirmedScreenLoadContextMap copy(@NotNull String totalPrice, @NotNull String confirmationNumber, @NotNull List<String> paymentMethod, @NotNull String searchWindowDays, @NotNull LocalDate searchDate, boolean hasCreditCard, @NotNull PlanningOrderDomainModel purchasedProductDetails, int partySize, @Nullable Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        return new OrionPamPaymentModificationConfirmedScreenLoadContextMap(totalPrice, confirmationNumber, paymentMethod, searchWindowDays, searchDate, hasCreditCard, purchasedProductDetails, partySize, analyticsData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentModificationConfirmedScreenLoadContextMap)) {
            return false;
        }
        OrionPamPaymentModificationConfirmedScreenLoadContextMap orionPamPaymentModificationConfirmedScreenLoadContextMap = (OrionPamPaymentModificationConfirmedScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.totalPrice, orionPamPaymentModificationConfirmedScreenLoadContextMap.totalPrice) && Intrinsics.areEqual(this.confirmationNumber, orionPamPaymentModificationConfirmedScreenLoadContextMap.confirmationNumber) && Intrinsics.areEqual(this.paymentMethod, orionPamPaymentModificationConfirmedScreenLoadContextMap.paymentMethod) && Intrinsics.areEqual(this.searchWindowDays, orionPamPaymentModificationConfirmedScreenLoadContextMap.searchWindowDays) && Intrinsics.areEqual(this.searchDate, orionPamPaymentModificationConfirmedScreenLoadContextMap.searchDate) && this.hasCreditCard == orionPamPaymentModificationConfirmedScreenLoadContextMap.hasCreditCard && Intrinsics.areEqual(this.purchasedProductDetails, orionPamPaymentModificationConfirmedScreenLoadContextMap.purchasedProductDetails) && this.partySize == orionPamPaymentModificationConfirmedScreenLoadContextMap.partySize && Intrinsics.areEqual(this.analyticsData, orionPamPaymentModificationConfirmedScreenLoadContextMap.analyticsData);
    }

    @Nullable
    public final Map<String, String> getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final List<String> getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    public final PlanningOrderDomainModel getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    @NotNull
    public final LocalDate getSearchDate() {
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
        int iHashCode = ((((((((((((((this.totalPrice.hashCode() * 31) + this.confirmationNumber.hashCode()) * 31) + this.paymentMethod.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + Boolean.hashCode(this.hasCreditCard)) * 31) + this.purchasedProductDetails.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31;
        Map<String, String> map = this.analyticsData;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentModificationConfirmedScreenLoadContextMap(totalPrice=" + this.totalPrice + ", confirmationNumber=" + this.confirmationNumber + ", paymentMethod=" + this.paymentMethod + ", searchWindowDays=" + this.searchWindowDays + ", searchDate=" + this.searchDate + ", hasCreditCard=" + this.hasCreditCard + ", purchasedProductDetails=" + this.purchasedProductDetails + ", partySize=" + this.partySize + ", analyticsData=" + this.analyticsData + ")";
    }
}
