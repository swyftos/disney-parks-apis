package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002 !B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap;", "", "orderDetails", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "emptyKartMessage", "", "loadingError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;)V", "getOrderDetails", "()Ljava/util/List;", "getEmptyKartMessage", "()Ljava/lang/String;", "getLoadingError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "build", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap$AnalyticsContext;", "productsAndEvents", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap$ProductsAndEvents;", "onBoardingStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AnalyticsContext", "ProductsAndEvents", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1374#2:49\n1460#2,5:50\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap\n*L\n26#1:49\n26#1:50,5\n*E\n"})
public final /* data */ class GeniePlusV2ReviewDetailScreenLoadContextMap {
    public static final int $stable = 8;

    @Nullable
    private final String emptyKartMessage;

    @Nullable
    private final OrionErrorBannerScreenContent loadingError;

    @NotNull
    private final List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> orderDetails;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap$AnalyticsContext;", "", "contextMap", "", "", "<init>", "(Ljava/util/Map;)V", "getContextMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsContext {
        public static final int $stable = 8;

        @NotNull
        private final Map<String, String> contextMap;

        public AnalyticsContext(@NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "contextMap");
            this.contextMap = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnalyticsContext copy$default(AnalyticsContext analyticsContext, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = analyticsContext.contextMap;
            }
            return analyticsContext.copy(map);
        }

        @NotNull
        public final Map<String, String> component1() {
            return this.contextMap;
        }

        @NotNull
        public final AnalyticsContext copy(@NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
            return new AnalyticsContext(contextMap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnalyticsContext) && Intrinsics.areEqual(this.contextMap, ((AnalyticsContext) other).contextMap);
        }

        @NotNull
        public final Map<String, String> getContextMap() {
            return this.contextMap;
        }

        public int hashCode() {
            return this.contextMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsContext(contextMap=" + this.contextMap + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap$ProductsAndEvents;", "", "products", "", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProducts", "()Ljava/lang/String;", "getEvents", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductsAndEvents {
        public static final int $stable = 0;

        @NotNull
        private final String events;

        @NotNull
        private final String products;

        public ProductsAndEvents(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "products");
            Intrinsics.checkNotNullParameter(str2, "events");
            this.products = str;
            this.events = str2;
        }

        public static /* synthetic */ ProductsAndEvents copy$default(ProductsAndEvents productsAndEvents, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = productsAndEvents.products;
            }
            if ((i & 2) != 0) {
                str2 = productsAndEvents.events;
            }
            return productsAndEvents.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProducts() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEvents() {
            return this.events;
        }

        @NotNull
        public final ProductsAndEvents copy(@NotNull String products, @NotNull String events) {
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(events, "events");
            return new ProductsAndEvents(products, events);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductsAndEvents)) {
                return false;
            }
            ProductsAndEvents productsAndEvents = (ProductsAndEvents) other;
            return Intrinsics.areEqual(this.products, productsAndEvents.products) && Intrinsics.areEqual(this.events, productsAndEvents.events);
        }

        @NotNull
        public final String getEvents() {
            return this.events;
        }

        @NotNull
        public final String getProducts() {
            return this.products;
        }

        public int hashCode() {
            return (this.products.hashCode() * 31) + this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductsAndEvents(products=" + this.products + ", events=" + this.events + ")";
        }
    }

    public GeniePlusV2ReviewDetailScreenLoadContextMap(@NotNull List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> list, @Nullable String str, @Nullable OrionErrorBannerScreenContent orionErrorBannerScreenContent) {
        Intrinsics.checkNotNullParameter(list, "orderDetails");
        this.orderDetails = list;
        this.emptyKartMessage = str;
        this.loadingError = orionErrorBannerScreenContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeniePlusV2ReviewDetailScreenLoadContextMap copy$default(GeniePlusV2ReviewDetailScreenLoadContextMap geniePlusV2ReviewDetailScreenLoadContextMap, List list, String str, OrionErrorBannerScreenContent orionErrorBannerScreenContent, int i, Object obj) {
        if ((i & 1) != 0) {
            list = geniePlusV2ReviewDetailScreenLoadContextMap.orderDetails;
        }
        if ((i & 2) != 0) {
            str = geniePlusV2ReviewDetailScreenLoadContextMap.emptyKartMessage;
        }
        if ((i & 4) != 0) {
            orionErrorBannerScreenContent = geniePlusV2ReviewDetailScreenLoadContextMap.loadingError;
        }
        return geniePlusV2ReviewDetailScreenLoadContextMap.copy(list, str, orionErrorBannerScreenContent);
    }

    @NotNull
    public final AnalyticsContext build(@NotNull ProductsAndEvents productsAndEvents, @NotNull String onBoardingStatus) {
        Intrinsics.checkNotNullParameter(productsAndEvents, "productsAndEvents");
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Pair pair = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, onBoardingStatus);
        Pair pair2 = TuplesKt.to("store", "Experience");
        List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> list = this.orderDetails;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) it.next()).getGuests());
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("search.partysize", String.valueOf(CollectionsKt.distinct(arrayList).size())), TuplesKt.to("&&products", productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        String str = this.emptyKartMessage;
        if (str != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_MESSAGE, str);
            mapMutableMapOf.put("alert.message", str);
            mapMutableMapOf.put("alert.title", str);
            mapMutableMapOf.put("user.alert", str);
        }
        OrionErrorBannerScreenContent orionErrorBannerScreenContent = this.loadingError;
        if (orionErrorBannerScreenContent != null) {
            mapMutableMapOf.put("user.alert", OrionExperienceAnalyticsConstants.VALUE_AVAILABILITY_ERROR_USER_ALERT);
            mapMutableMapOf.put("alert.title", orionErrorBannerScreenContent.getTitle().getText());
            mapMutableMapOf.put("alert.message", orionErrorBannerScreenContent.getMessage().getText());
        }
        if (!StringsKt.isBlank(productsAndEvents.getEvents())) {
            mapMutableMapOf.put("&&events", productsAndEvents.getEvents());
        }
        return new AnalyticsContext(mapMutableMapOf);
    }

    @NotNull
    public final List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> component1() {
        return this.orderDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmptyKartMessage() {
        return this.emptyKartMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionErrorBannerScreenContent getLoadingError() {
        return this.loadingError;
    }

    @NotNull
    public final GeniePlusV2ReviewDetailScreenLoadContextMap copy(@NotNull List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> orderDetails, @Nullable String emptyKartMessage, @Nullable OrionErrorBannerScreenContent loadingError) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        return new GeniePlusV2ReviewDetailScreenLoadContextMap(orderDetails, emptyKartMessage, loadingError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusV2ReviewDetailScreenLoadContextMap)) {
            return false;
        }
        GeniePlusV2ReviewDetailScreenLoadContextMap geniePlusV2ReviewDetailScreenLoadContextMap = (GeniePlusV2ReviewDetailScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.orderDetails, geniePlusV2ReviewDetailScreenLoadContextMap.orderDetails) && Intrinsics.areEqual(this.emptyKartMessage, geniePlusV2ReviewDetailScreenLoadContextMap.emptyKartMessage) && Intrinsics.areEqual(this.loadingError, geniePlusV2ReviewDetailScreenLoadContextMap.loadingError);
    }

    @Nullable
    public final String getEmptyKartMessage() {
        return this.emptyKartMessage;
    }

    @Nullable
    public final OrionErrorBannerScreenContent getLoadingError() {
        return this.loadingError;
    }

    @NotNull
    public final List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> getOrderDetails() {
        return this.orderDetails;
    }

    public int hashCode() {
        int iHashCode = this.orderDetails.hashCode() * 31;
        String str = this.emptyKartMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OrionErrorBannerScreenContent orionErrorBannerScreenContent = this.loadingError;
        return iHashCode2 + (orionErrorBannerScreenContent != null ? orionErrorBannerScreenContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeniePlusV2ReviewDetailScreenLoadContextMap(orderDetails=" + this.orderDetails + ", emptyKartMessage=" + this.emptyKartMessage + ", loadingError=" + this.loadingError + ")";
    }
}
