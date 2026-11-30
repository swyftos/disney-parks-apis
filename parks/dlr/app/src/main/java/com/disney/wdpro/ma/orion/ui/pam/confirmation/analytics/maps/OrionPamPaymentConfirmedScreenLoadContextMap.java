package com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps.OrionPamPaymentConfirmedScreenLoadContextMap;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentConfirmedScreenLoadContextMap;", "", "totalPrice", "", "confirmationNumber", "paymentMethod", "", "searchWindowDays", "searchDate", "Ljava/time/LocalDate;", "hasCreditCard", "", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;)V", "getTotalPrice", "()Ljava/lang/String;", "getConfirmationNumber", "getPaymentMethod", "()Ljava/util/List;", "getSearchWindowDays", "getSearchDate", "()Ljava/time/LocalDate;", "getHasCreditCard", "()Z", "getPurchasedProductDetails", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentConfirmedScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1374#2:91\n1460#2,5:92\n1374#2:97\n1460#2,5:98\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentConfirmedScreenLoadContextMap\n*L\n70#1:91\n70#1:92,5\n78#1:97\n78#1:98,5\n*E\n"})
public final /* data */ class OrionPamPaymentConfirmedScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationNumber;
    private final boolean hasCreditCard;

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

    public OrionPamPaymentConfirmedScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull LocalDate localDate, boolean z, @NotNull PlanningOrderDomainModel planningOrderDomainModel) {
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$0(List list, final OrionPamPaymentConfirmedScreenLoadContextMap orionPamPaymentConfirmedScreenLoadContextMap, final PlanningOrderItemDomainModel planningOrderItemDomainModel) {
        Intrinsics.checkNotNullParameter(planningOrderItemDomainModel, "orderItem");
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: p10.a
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenLoadContextMap.build$lambda$0$0(planningOrderItemDomainModel, (MAAnalyticsEventString.Builder) obj);
            }
        });
        list.add(mAAnalyticsEventStringCreate.toString());
        return MAAnalyticsProductString.Companion.createProductString(OrionPamPaymentAnalyticsConstants.INSTANCE.mapToCategory(planningOrderItemDomainModel.getPlanningProduct().getProductType()), planningOrderItemDomainModel.getPlanningProduct().getProductId(), planningOrderItemDomainModel.getGuestIds().size(), OrionCommonAnalyticsKt.toAnalyticsPriceFormat(String.valueOf(planningOrderItemDomainModel.getTotal())), new Function1() { // from class: p10.b
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenLoadContextMap.build$lambda$0$2(mAAnalyticsEventStringCreate, orionPamPaymentConfirmedScreenLoadContextMap, planningOrderItemDomainModel, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0$0(PlanningOrderItemDomainModel planningOrderItemDomainModel, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (String.valueOf(planningOrderItemDomainModel.getPlanningProduct().getPricePer()).length() > 0) {
            builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(String.valueOf(planningOrderItemDomainModel.getPlanningProduct().getPricePer())));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0$2(MAAnalyticsEventString mAAnalyticsEventString, OrionPamPaymentConfirmedScreenLoadContextMap orionPamPaymentConfirmedScreenLoadContextMap, PlanningOrderItemDomainModel planningOrderItemDomainModel, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar15=" + orionPamPaymentConfirmedScreenLoadContextMap.confirmationNumber);
        builder.addConversionVar("eVar17=" + orionPamPaymentConfirmedScreenLoadContextMap.searchWindowDays);
        builder.addConversionVar("eVar18=" + orionPamPaymentConfirmedScreenLoadContextMap.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        builder.addConversionVar("eVar104=" + planningOrderItemDomainModel.getGuestIds().size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamPaymentConfirmedScreenLoadContextMap copy$default(OrionPamPaymentConfirmedScreenLoadContextMap orionPamPaymentConfirmedScreenLoadContextMap, String str, String str2, List list, String str3, LocalDate localDate, boolean z, PlanningOrderDomainModel planningOrderDomainModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPamPaymentConfirmedScreenLoadContextMap.totalPrice;
        }
        if ((i & 2) != 0) {
            str2 = orionPamPaymentConfirmedScreenLoadContextMap.confirmationNumber;
        }
        if ((i & 4) != 0) {
            list = orionPamPaymentConfirmedScreenLoadContextMap.paymentMethod;
        }
        if ((i & 8) != 0) {
            str3 = orionPamPaymentConfirmedScreenLoadContextMap.searchWindowDays;
        }
        if ((i & 16) != 0) {
            localDate = orionPamPaymentConfirmedScreenLoadContextMap.searchDate;
        }
        if ((i & 32) != 0) {
            z = orionPamPaymentConfirmedScreenLoadContextMap.hasCreditCard;
        }
        if ((i & 64) != 0) {
            planningOrderDomainModel = orionPamPaymentConfirmedScreenLoadContextMap.purchasedProductDetails;
        }
        boolean z2 = z;
        PlanningOrderDomainModel planningOrderDomainModel2 = planningOrderDomainModel;
        LocalDate localDate2 = localDate;
        List list2 = list;
        return orionPamPaymentConfirmedScreenLoadContextMap.copy(str, str2, list2, str3, localDate2, z2, planningOrderDomainModel2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    @NotNull
    public final Map<String, String> build() {
        String strJoinToString$default;
        int size;
        final ArrayList arrayList = new ArrayList();
        List items = this.purchasedProductDetails.getItems();
        if (items == null || (strJoinToString$default = CollectionsKt.joinToString$default(items, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: p10.c
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenLoadContextMap.build$lambda$0(arrayList, this, (PlanningOrderItemDomainModel) obj);
            }
        }, 30, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        Pair pair = TuplesKt.to("&&products", strJoinToString$default);
        List items2 = this.purchasedProductDetails.getItems();
        int size2 = 0;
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
        Pair pair2 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_BOOKING_PARTY_SIZE, String.valueOf(size));
        Pair pair3 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_M_PURCHASE, "1");
        Pair pair4 = TuplesKt.to("page.variant", (this.hasCreditCard ? OrionPaymentAnalyticsConstants.PageVariant.CARD_ON_FILE : OrionPaymentAnalyticsConstants.PageVariant.NO_CARD_ON_FILE).getValue());
        Pair pair5 = TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_PAYMENT_METHOD, CollectionsKt.joinToString$default(this.paymentMethod, "::::: OR ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        Pair pair6 = TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern()));
        List items3 = this.purchasedProductDetails.getItems();
        if (items3 != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = items3.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList3, CollectionsKt.distinct(((PlanningOrderItemDomainModel) it2.next()).getGuestIds()));
            }
            List listDistinct2 = CollectionsKt.distinct(arrayList3);
            if (listDistinct2 != null) {
                size2 = listDistinct2.size();
            }
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("search.partysize", String.valueOf(size2)), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_SERVICE_NAME, GenieOrionV2PaymentConfirmedAnalyticsConstants.VALUE_SERVICE_NAME), TuplesKt.to("store", "Experience")});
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

    @NotNull
    public final OrionPamPaymentConfirmedScreenLoadContextMap copy(@NotNull String totalPrice, @NotNull String confirmationNumber, @NotNull List<String> paymentMethod, @NotNull String searchWindowDays, @NotNull LocalDate searchDate, boolean hasCreditCard, @NotNull PlanningOrderDomainModel purchasedProductDetails) {
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        return new OrionPamPaymentConfirmedScreenLoadContextMap(totalPrice, confirmationNumber, paymentMethod, searchWindowDays, searchDate, hasCreditCard, purchasedProductDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentConfirmedScreenLoadContextMap)) {
            return false;
        }
        OrionPamPaymentConfirmedScreenLoadContextMap orionPamPaymentConfirmedScreenLoadContextMap = (OrionPamPaymentConfirmedScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.totalPrice, orionPamPaymentConfirmedScreenLoadContextMap.totalPrice) && Intrinsics.areEqual(this.confirmationNumber, orionPamPaymentConfirmedScreenLoadContextMap.confirmationNumber) && Intrinsics.areEqual(this.paymentMethod, orionPamPaymentConfirmedScreenLoadContextMap.paymentMethod) && Intrinsics.areEqual(this.searchWindowDays, orionPamPaymentConfirmedScreenLoadContextMap.searchWindowDays) && Intrinsics.areEqual(this.searchDate, orionPamPaymentConfirmedScreenLoadContextMap.searchDate) && this.hasCreditCard == orionPamPaymentConfirmedScreenLoadContextMap.hasCreditCard && Intrinsics.areEqual(this.purchasedProductDetails, orionPamPaymentConfirmedScreenLoadContextMap.purchasedProductDetails);
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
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
        return (((((((((((this.totalPrice.hashCode() * 31) + this.confirmationNumber.hashCode()) * 31) + this.paymentMethod.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + Boolean.hashCode(this.hasCreditCard)) * 31) + this.purchasedProductDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentConfirmedScreenLoadContextMap(totalPrice=" + this.totalPrice + ", confirmationNumber=" + this.confirmationNumber + ", paymentMethod=" + this.paymentMethod + ", searchWindowDays=" + this.searchWindowDays + ", searchDate=" + this.searchDate + ", hasCreditCard=" + this.hasCreditCard + ", purchasedProductDetails=" + this.purchasedProductDetails + ")";
    }
}
