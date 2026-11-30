package com.disney.wdpro.bookingservices.model.maxpass;

import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.JSONProduct;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002'(BI\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\u0014\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0005H\u0016J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u000bH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody;", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "Lcom/disney/wdpro/bookingservices/model/AnalyticsData;", "Ljava/io/Serializable;", PhotoPassConstants.STORE_ID_KEY, "", PhotoPassConstants.DESTINATION_ID_KEY, "contextId", "maxPassTicketBrickInfo", "Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassTicketBrickInfo;", "maxPassOrderItemList", "", "Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassOrderItem;", "analytics", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassTicketBrickInfo;Ljava/util/List;Ljava/util/Map;)V", "getStoreId", "()Ljava/lang/String;", "getDestinationId", "getContextId", "getMaxPassTicketBrickInfo", "()Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassTicketBrickInfo;", "getMaxPassOrderItemList", "()Ljava/util/List;", "getAnalytics", "()Ljava/util/Map;", "getPartySize", "", "getPartyMakeup", "getTicketOrderItemAffiliations", "", "getTicketDays", "getAnalyticsExtras", "getBody", "", "getProductString", "createProductList", "Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody$JSONMaxPassProduct;", "JSONCommerceMaxPassBody", "JSONMaxPassProduct", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaxPassCommerceCheckoutBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaxPassCommerceCheckoutBody.kt\ncom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1869#2,2:102\n1869#2,2:104\n*S KotlinDebug\n*F\n+ 1 MaxPassCommerceCheckoutBody.kt\ncom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody\n*L\n26#1:102,2\n62#1:104,2\n*E\n"})
public final class MaxPassCommerceCheckoutBody implements CheckoutBody, AnalyticsData, Serializable {

    @NotNull
    private final Map<String, String> analytics;

    @NotNull
    private final String contextId;

    @NotNull
    private final String destinationId;

    @NotNull
    private final List<MaxPassOrderItem> maxPassOrderItemList;

    @NotNull
    private final MaxPassTicketBrickInfo maxPassTicketBrickInfo;

    @NotNull
    private final String storeId;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody$JSONCommerceMaxPassBody;", "", PhotoPassConstants.DESTINATION_ID_KEY, "", PhotoPassConstants.STORE_ID_KEY, "paymentPlan", "", "products", "", "Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody$JSONMaxPassProduct;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getDestinationId", "()Ljava/lang/String;", "getStoreId", "getPaymentPlan", "()Z", "getProducts", "()Ljava/util/List;", "equals", "other", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class JSONCommerceMaxPassBody {

        @NotNull
        private final String destinationId;
        private final boolean paymentPlan;

        @NotNull
        private final List<JSONMaxPassProduct> products;

        @NotNull
        private final String storeId;

        public JSONCommerceMaxPassBody(@NotNull String str, @NotNull String str2, boolean z, @NotNull List<JSONMaxPassProduct> list) {
            Intrinsics.checkNotNullParameter(str, PhotoPassConstants.DESTINATION_ID_KEY);
            Intrinsics.checkNotNullParameter(str2, PhotoPassConstants.STORE_ID_KEY);
            Intrinsics.checkNotNullParameter(list, "products");
            this.destinationId = str;
            this.storeId = str2;
            this.paymentPlan = z;
            this.products = list;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other != null && Intrinsics.areEqual(JSONCommerceMaxPassBody.class, other.getClass())) {
                JSONCommerceMaxPassBody jSONCommerceMaxPassBody = (JSONCommerceMaxPassBody) other;
                if (this.paymentPlan == jSONCommerceMaxPassBody.paymentPlan && Intrinsics.areEqual(this.destinationId, jSONCommerceMaxPassBody.destinationId) && Intrinsics.areEqual(this.storeId, jSONCommerceMaxPassBody.storeId) && Intrinsics.areEqual(this.products, jSONCommerceMaxPassBody.products)) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public final String getDestinationId() {
            return this.destinationId;
        }

        public final boolean getPaymentPlan() {
            return this.paymentPlan;
        }

        @NotNull
        public final List<JSONMaxPassProduct> getProducts() {
            return this.products;
        }

        @NotNull
        public final String getStoreId() {
            return this.storeId;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/maxpass/MaxPassCommerceCheckoutBody$JSONMaxPassProduct;", "Lcom/disney/wdpro/bookingservices/model/JSONProduct;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "contextId", "quantity", "", "categoryId", "entitlementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCategoryId", "()Ljava/lang/String;", "getEntitlementId", "equals", "", "other", "", "hashCode", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class JSONMaxPassProduct extends JSONProduct {

        @NotNull
        private final String categoryId;

        @NotNull
        private final String entitlementId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JSONMaxPassProduct(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull String str4) {
            super(str, str2, i);
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, "contextId");
            Intrinsics.checkNotNullParameter(str3, "categoryId");
            Intrinsics.checkNotNullParameter(str4, "entitlementId");
            this.categoryId = str3;
            this.entitlementId = str4;
        }

        @Override // com.disney.wdpro.bookingservices.model.JSONProduct
        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !Intrinsics.areEqual(JSONMaxPassProduct.class, other.getClass()) || !super.equals(other)) {
                return false;
            }
            JSONMaxPassProduct jSONMaxPassProduct = (JSONMaxPassProduct) other;
            return Intrinsics.areEqual(this.categoryId, jSONMaxPassProduct.categoryId) && Intrinsics.areEqual(this.entitlementId, jSONMaxPassProduct.entitlementId);
        }

        @NotNull
        public final String getCategoryId() {
            return this.categoryId;
        }

        @NotNull
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        @Override // com.disney.wdpro.bookingservices.model.JSONProduct
        public int hashCode() {
            return Objects.hash(Integer.valueOf(super.hashCode()), this.categoryId, this.entitlementId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MaxPassCommerceCheckoutBody(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull MaxPassTicketBrickInfo maxPassTicketBrickInfo, @NotNull List<? extends MaxPassOrderItem> list, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(str2, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(str3, "contextId");
        Intrinsics.checkNotNullParameter(maxPassTicketBrickInfo, "maxPassTicketBrickInfo");
        Intrinsics.checkNotNullParameter(list, "maxPassOrderItemList");
        Intrinsics.checkNotNullParameter(map, "analytics");
        this.storeId = str;
        this.destinationId = str2;
        this.contextId = str3;
        this.maxPassTicketBrickInfo = maxPassTicketBrickInfo;
        this.maxPassOrderItemList = list;
        this.analytics = map;
    }

    private final List<JSONMaxPassProduct> createProductList() {
        ArrayList arrayList = new ArrayList();
        for (MaxPassOrderItem maxPassOrderItem : this.maxPassOrderItemList) {
            if (!MaxPassOrderItem.SaleType.DISPLAY.equals(maxPassOrderItem.getSaleType())) {
                String productInstanceId = maxPassOrderItem.getProductInstanceId();
                Intrinsics.checkNotNullExpressionValue(productInstanceId, "getProductInstanceId(...)");
                String str = this.contextId;
                int quantity = maxPassOrderItem.getQuantity();
                String categoryId = maxPassOrderItem.getCategoryId();
                Intrinsics.checkNotNullExpressionValue(categoryId, "getCategoryId(...)");
                String entitlementId = maxPassOrderItem.getEntitlementId();
                Intrinsics.checkNotNullExpressionValue(entitlementId, "getEntitlementId(...)");
                arrayList.add(new JSONMaxPassProduct(productInstanceId, str, quantity, categoryId, entitlementId));
            }
        }
        return arrayList;
    }

    @NotNull
    public final Map<String, String> getAnalytics() {
        return this.analytics;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public Map<String, String> getAnalyticsExtras() {
        return this.analytics;
    }

    @Override // com.disney.wdpro.bookingservices.model.CheckoutBody
    @NotNull
    public Object getBody() {
        return new JSONCommerceMaxPassBody(this.destinationId, this.storeId, false, createProductList());
    }

    @NotNull
    public final String getContextId() {
        return this.contextId;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final List<MaxPassOrderItem> getMaxPassOrderItemList() {
        return this.maxPassOrderItemList;
    }

    @NotNull
    public final MaxPassTicketBrickInfo getMaxPassTicketBrickInfo() {
        return this.maxPassTicketBrickInfo;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @Nullable
    public String getPartyMakeup() {
        return null;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getPartySize() {
        int quantity = 0;
        for (MaxPassOrderItem maxPassOrderItem : this.maxPassOrderItemList) {
            if (MaxPassOrderItem.SaleType.PRIMARY.equals(maxPassOrderItem.getSaleType())) {
                quantity += maxPassOrderItem.getQuantity();
            }
        }
        return quantity;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public String getProductString() {
        return "";
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getTicketDays() {
        return 0;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public List<String> getTicketOrderItemAffiliations() {
        return CollectionsKt.toMutableList(CollectionsKt.listOf(""));
    }
}
