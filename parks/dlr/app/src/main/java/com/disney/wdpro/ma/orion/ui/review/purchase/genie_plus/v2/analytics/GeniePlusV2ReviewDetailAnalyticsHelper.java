package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailCloseDialogContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailRemoveProductDialogContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailsConflictWarningStateContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailsOfferExpiredContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailsOfferExpiredStartOverContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0012\b\u0001\u0018\u0000 =2\u00020\u0001:\u0001=B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010 \u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b \u0010!J=\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b$\u0010%JA\u0010.\u001a\u00020\u00132\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\u00132\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020'¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00132\u0006\u00104\u001a\u00020'¢\u0006\u0004\b7\u00106J\r\u00108\u001a\u00020\u0013¢\u0006\u0004\b8\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailMultiProductStringHelper;", "multiProductStringHelper", "Lcom/disney/wdpro/commons/x;", "time", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailMultiProductStringHelper;Lcom/disney/wdpro/commons/x;Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "products", "events", "userAlert", "alertMessage", "alertTitle", "", "trackActionOfferExpired", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionOfferExpiredStartOver", "()V", "pricePerUnit", "", "numberOfUnits", "Ljava/time/LocalDate;", "availDate", "buttonType", "productId", "productPerPrice", "trackActionGeniePlusV2ReviewDetailCloseDialogFlow", "(Ljava/lang/String;ILjava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "subtotalPrice", "productPricePer", "trackActionGeniePlusReviewDetailRemoveProductDialogFlow", "(Ljava/lang/String;Ljava/lang/String;ILjava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "orderDetails", "emptyKartMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "loadingError", "", "onboardedIds", "trackScreenLoadState", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Ljava/util/Set;)V", "trackConflictWarningState", "(Ljava/lang/String;)V", "trackContinueAction", "(Ljava/util/List;)V", "item", "trackRemoveProductAction", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;)V", "trackSeeImportantDetailsAction", "trackAddAnotherAction", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailMultiProductStringHelper;", "Lcom/disney/wdpro/commons/x;", "Ljava/lang/String;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailAnalyticsHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n37#2,2:228\n37#2,2:230\n1374#3:232\n1460#3,5:233\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailAnalyticsHelper\n*L\n148#1:228,2\n166#1:230,2\n169#1:232\n169#1:233,5\n*E\n"})
public final class GeniePlusV2ReviewDetailAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_GP_V2_ADD_ANOTHER = "Review_AddAnother";

    @NotNull
    private static final String ACTION_GP_V2_CONTINUE = "Review_Continue";

    @NotNull
    private static final String ACTION_GP_V2_REMOVE_PRODUCT = "Review_RemoveProduct";

    @NotNull
    private static final String ACTION_GP_V2_SEE_IMPORTANT_DETAILS = "Review_SeeImportantDetails";

    @NotNull
    public static final String MULTI_PRODUCT_SEPARATOR = ",";

    @NotNull
    private static final String VALUE_GP_V2_REVIEW_PAGE_NAME = "commerce/experience/geniepluspurchase/reviewdetails";

    @NotNull
    public static final String VALUE_LEAVE_FLOW_CLOSE_DIALOG_LEFT_BUTTON_TYPE = "Stay";

    @NotNull
    public static final String VALUE_LEAVE_FLOW_CLOSE_DIALOG_RIGHT_BUTTON_TYPE = "Leave";

    @NotNull
    public static final String VALUE_REVIEW_REMOVE_PRODUCT_DIALOG_LEFT_BUTTON_TYPE = "Keep";

    @NotNull
    public static final String VALUE_REVIEW_REMOVE_PRODUCT_DIALOG_RIGHT_BUTTON_TYPE = "Remove";

    @NotNull
    private final String callingClass;

    @NotNull
    private final GeniePlusV2ReviewDetailMultiProductStringHelper multiProductStringHelper;

    @NotNull
    private final GeniePlusV2ReviewDetailProductStringHelper productStringHelper;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GeniePlusV2ReviewDetailAnalyticsHelper(@NotNull GeniePlusV2ReviewDetailProductStringHelper geniePlusV2ReviewDetailProductStringHelper, @NotNull GeniePlusV2ReviewDetailMultiProductStringHelper geniePlusV2ReviewDetailMultiProductStringHelper, @NotNull x xVar, @MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(geniePlusV2ReviewDetailProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(geniePlusV2ReviewDetailMultiProductStringHelper, "multiProductStringHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.productStringHelper = geniePlusV2ReviewDetailProductStringHelper;
        this.multiProductStringHelper = geniePlusV2ReviewDetailMultiProductStringHelper;
        this.time = xVar;
        this.callingClass = str;
    }

    public static /* synthetic */ void trackScreenLoadState$default(GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper, List list, String str, OrionErrorBannerScreenContent orionErrorBannerScreenContent, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            orionErrorBannerScreenContent = null;
        }
        geniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState(list, str, orionErrorBannerScreenContent, set);
    }

    public final void trackActionGeniePlusReviewDetailRemoveProductDialogFlow(@NotNull String subtotalPrice, @NotNull String productPricePer, int numberOfUnits, @NotNull LocalDate availDate, @NotNull String buttonType, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(subtotalPrice, "subtotalPrice");
        Intrinsics.checkNotNullParameter(productPricePer, "productPricePer");
        Intrinsics.checkNotNullParameter(availDate, "availDate");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        String strValueOf = String.valueOf(Period.between(availDate, TimeExtensionsKt.toLocalDate(this.time)).getDays());
        MAAnalyticsEventString removeDialogFlowEventString = this.productStringHelper.getRemoveDialogFlowEventString(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(productPricePer));
        getAnalyticsHelper().b(Intrinsics.areEqual(buttonType, VALUE_REVIEW_REMOVE_PRODUCT_DIALOG_LEFT_BUTTON_TYPE) ? GeniePlusV2ReviewAnalyticsConstants.ACTION_REVIEW_REMOVE_PRODUCT_KEEP : GeniePlusV2ReviewAnalyticsConstants.ACTION_REVIEW_REMOVE_PRODUCT_REMOVE, new GeniePlusV2ReviewDetailRemoveProductDialogContextMap(this.productStringHelper.getRemoveDialogFlowProductString(numberOfUnits, removeDialogFlowEventString, availDate, strValueOf, productId, OrionCommonAnalyticsKt.toAnalyticsPriceFormat(subtotalPrice)), removeDialogFlowEventString.toString()).build());
    }

    public final void trackActionGeniePlusV2ReviewDetailCloseDialogFlow(@NotNull String pricePerUnit, int numberOfUnits, @NotNull LocalDate availDate, @NotNull String buttonType, @NotNull String productId, @NotNull String productPerPrice) {
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(availDate, "availDate");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productPerPrice, "productPerPrice");
        String analyticsPriceFormat = OrionCommonAnalyticsKt.toAnalyticsPriceFormat(String.valueOf(Float.parseFloat(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(pricePerUnit)) * numberOfUnits));
        String strValueOf = String.valueOf(Period.between(availDate, TimeExtensionsKt.toLocalDate(this.time)).getDays());
        MAAnalyticsEventString closeDialogFlowEventString = this.productStringHelper.getCloseDialogFlowEventString(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(productPerPrice));
        getAnalyticsHelper().b(Intrinsics.areEqual(buttonType, VALUE_LEAVE_FLOW_CLOSE_DIALOG_LEFT_BUTTON_TYPE) ? GeniePlusV2ReviewAnalyticsConstants.ACTION_REVIEW_FLOW_LEAVE_FLOW_STAY : GeniePlusV2ReviewAnalyticsConstants.ACTION_REVIEW_FLOW_LEAVE_FLOW_LEAVE, new GeniePlusV2ReviewDetailCloseDialogContextMap(this.productStringHelper.getCloseDialogFlowProductString(numberOfUnits, closeDialogFlowEventString, availDate, strValueOf, productId, analyticsPriceFormat), closeDialogFlowEventString.toString()).build());
    }

    public final void trackActionOfferExpired(@NotNull String products, @NotNull String events, @NotNull String userAlert, @NotNull String alertMessage, @NotNull String alertTitle) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(userAlert, "userAlert");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        getAnalyticsHelper().b(GeniePlusV2ReviewAnalyticsConstants.ACTION_REVIEW_OFFER_EXPIRED, new GeniePlusV2ReviewDetailsOfferExpiredContextMap(products, events, userAlert, alertMessage, alertTitle).build());
    }

    public final void trackActionOfferExpiredStartOver() {
        getAnalyticsHelper().b(GeniePlusV2ReviewAnalyticsConstants.ACTION_REVIEW_OFFER_EXPIRED_START_OVER, new GeniePlusV2ReviewDetailsOfferExpiredStartOverContextMap().build());
    }

    public final void trackAddAnotherAction() {
        getAnalyticsHelper().b(ACTION_GP_V2_ADD_ANOTHER, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("flow.name", "Genie_Plus_Purchase")}));
    }

    public final void trackConflictWarningState(@NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        getAnalyticsHelper().d("commerce/experience/geniepluspurchase/reviewdetails", this.callingClass, new GeniePlusV2ReviewDetailsConflictWarningStateContextMap(alertMessage).build());
    }

    public final void trackContinueAction(@NotNull List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> orderDetails) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        GeniePlusV2ReviewDetailMultiProductStringHelper geniePlusV2ReviewDetailMultiProductStringHelper = this.multiProductStringHelper;
        OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[] orionGeniePlusOrderItemDetailsArr = (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[]) orderDetails.toArray(new OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[0]);
        GeniePlusV2ReviewDetailScreenLoadContextMap.ProductsAndEvents productsAndEvents = geniePlusV2ReviewDetailMultiProductStringHelper.getProductsAndEvents((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[]) Arrays.copyOf(orionGeniePlusOrderItemDetailsArr, orionGeniePlusOrderItemDetailsArr.length));
        Pair pair = TuplesKt.to("link.category", "GeniePlusPurchase");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = orderDetails.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) it.next()).getGuests());
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to("search.partysize", String.valueOf(CollectionsKt.distinct(arrayList).size())), TuplesKt.to("&&products", productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (!StringsKt.isBlank(productsAndEvents.getEvents())) {
            mapMutableMapOf.put("&&events", productsAndEvents.getEvents());
        }
        getAnalyticsHelper().b("Review_Continue", mapMutableMapOf);
    }

    public final void trackRemoveProductAction(@NotNull OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails item) {
        Intrinsics.checkNotNullParameter(item, "item");
        GeniePlusV2ReviewDetailScreenLoadContextMap.ProductsAndEvents productsAndEvents = this.multiProductStringHelper.getProductsAndEvents(item);
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("&&products", productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (!StringsKt.isBlank(productsAndEvents.getEvents())) {
            mapMutableMapOf.put("&&events", productsAndEvents.getEvents());
        }
        getAnalyticsHelper().b(ACTION_GP_V2_REMOVE_PRODUCT, mapMutableMapOf);
    }

    public final void trackScreenLoadState(@NotNull List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> orderDetails, @Nullable String emptyKartMessage, @Nullable OrionErrorBannerScreenContent loadingError, @NotNull Set<String> onboardedIds) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(!onboardedIds.isEmpty());
        GeniePlusV2ReviewDetailScreenLoadContextMap geniePlusV2ReviewDetailScreenLoadContextMap = new GeniePlusV2ReviewDetailScreenLoadContextMap(orderDetails, emptyKartMessage, loadingError);
        GeniePlusV2ReviewDetailMultiProductStringHelper geniePlusV2ReviewDetailMultiProductStringHelper = this.multiProductStringHelper;
        OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[] orionGeniePlusOrderItemDetailsArr = (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[]) orderDetails.toArray(new OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[0]);
        getAnalyticsHelper().d("commerce/experience/geniepluspurchase/reviewdetails", this.callingClass, geniePlusV2ReviewDetailScreenLoadContextMap.build(geniePlusV2ReviewDetailMultiProductStringHelper.getProductsAndEvents((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails[]) Arrays.copyOf(orionGeniePlusOrderItemDetailsArr, orionGeniePlusOrderItemDetailsArr.length)), analyticsOnboardingStatus).getContextMap());
    }

    public final void trackSeeImportantDetailsAction(@NotNull OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails item) {
        Intrinsics.checkNotNullParameter(item, "item");
        GeniePlusV2ReviewDetailScreenLoadContextMap.ProductsAndEvents productsAndEvents = this.multiProductStringHelper.getProductsAndEvents(item);
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("&&products", productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (!StringsKt.isBlank(productsAndEvents.getEvents())) {
            mapMutableMapOf.put("&&events", productsAndEvents.getEvents());
        }
        getAnalyticsHelper().b("Review_SeeImportantDetails", mapMutableMapOf);
    }
}
