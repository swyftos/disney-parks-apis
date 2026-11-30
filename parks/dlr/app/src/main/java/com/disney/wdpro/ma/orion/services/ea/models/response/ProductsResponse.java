package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001'BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0017\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fHÆ\u0003J\\\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0007\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse;", "", "dateTime", "Ljava/time/LocalDateTime;", "products", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Product;", "isMultiProducts", "", "unavailableReason", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse$UnavailableReason;", "dynamicData", "", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/DynamicValue;", "<init>", "(Ljava/time/LocalDateTime;Ljava/util/List;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse$UnavailableReason;Ljava/util/Map;)V", "getDateTime", "()Ljava/time/LocalDateTime;", "getProducts", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse$UnavailableReason;", "getDynamicData", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/time/LocalDateTime;Ljava/util/List;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse$UnavailableReason;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse;", "equals", "other", "hashCode", "", "toString", "UnavailableReason", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductsResponse {

    @Nullable
    private final LocalDateTime dateTime;

    @Nullable
    private final Map<String, DynamicValue> dynamicData;

    @Nullable
    private final Boolean isMultiProducts;

    @Nullable
    private final List<Product> products;

    @Nullable
    private final UnavailableReason unavailableReason;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse$UnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "STOP_SALES", "TOO_EARLY", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum UnavailableReason {
        STOP_SALES,
        TOO_EARLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<UnavailableReason> getEntries() {
            return $ENTRIES;
        }
    }

    public ProductsResponse(@Nullable LocalDateTime localDateTime, @Nullable List<Product> list, @Nullable Boolean bool, @Nullable UnavailableReason unavailableReason, @Nullable Map<String, DynamicValue> map) {
        this.dateTime = localDateTime;
        this.products = list;
        this.isMultiProducts = bool;
        this.unavailableReason = unavailableReason;
        this.dynamicData = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsResponse copy$default(ProductsResponse productsResponse, LocalDateTime localDateTime, List list, Boolean bool, UnavailableReason unavailableReason, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = productsResponse.dateTime;
        }
        if ((i & 2) != 0) {
            list = productsResponse.products;
        }
        if ((i & 4) != 0) {
            bool = productsResponse.isMultiProducts;
        }
        if ((i & 8) != 0) {
            unavailableReason = productsResponse.unavailableReason;
        }
        if ((i & 16) != 0) {
            map = productsResponse.dynamicData;
        }
        Map map2 = map;
        Boolean bool2 = bool;
        return productsResponse.copy(localDateTime, list, bool2, unavailableReason, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    public final List<Product> component2() {
        return this.products;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsMultiProducts() {
        return this.isMultiProducts;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    public final Map<String, DynamicValue> component5() {
        return this.dynamicData;
    }

    @NotNull
    public final ProductsResponse copy(@Nullable LocalDateTime dateTime, @Nullable List<Product> products, @Nullable Boolean isMultiProducts, @Nullable UnavailableReason unavailableReason, @Nullable Map<String, DynamicValue> dynamicData) {
        return new ProductsResponse(dateTime, products, isMultiProducts, unavailableReason, dynamicData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsResponse)) {
            return false;
        }
        ProductsResponse productsResponse = (ProductsResponse) other;
        return Intrinsics.areEqual(this.dateTime, productsResponse.dateTime) && Intrinsics.areEqual(this.products, productsResponse.products) && Intrinsics.areEqual(this.isMultiProducts, productsResponse.isMultiProducts) && this.unavailableReason == productsResponse.unavailableReason && Intrinsics.areEqual(this.dynamicData, productsResponse.dynamicData);
    }

    @Nullable
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    public final Map<String, DynamicValue> getDynamicData() {
        return this.dynamicData;
    }

    @Nullable
    public final List<Product> getProducts() {
        return this.products;
    }

    @Nullable
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this.dateTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        List<Product> list = this.products;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.isMultiProducts;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        UnavailableReason unavailableReason = this.unavailableReason;
        int iHashCode4 = (iHashCode3 + (unavailableReason == null ? 0 : unavailableReason.hashCode())) * 31;
        Map<String, DynamicValue> map = this.dynamicData;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    public final Boolean isMultiProducts() {
        return this.isMultiProducts;
    }

    @NotNull
    public String toString() {
        return "ProductsResponse(dateTime=" + this.dateTime + ", products=" + this.products + ", isMultiProducts=" + this.isMultiProducts + ", unavailableReason=" + this.unavailableReason + ", dynamicData=" + this.dynamicData + ")";
    }
}
