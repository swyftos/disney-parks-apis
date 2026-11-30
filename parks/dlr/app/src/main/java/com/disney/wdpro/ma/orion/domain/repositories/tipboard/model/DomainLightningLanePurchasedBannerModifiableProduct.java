package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePurchasedBannerModifiableProduct;", "", "productId", "", "productContentId", "orders", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainOrder;", "parkIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getOrders", "()Ljava/util/List;", "getParkIds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DomainLightningLanePurchasedBannerModifiableProduct {

    @Nullable
    private final List<DomainOrder> orders;

    @Nullable
    private final List<String> parkIds;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    public DomainLightningLanePurchasedBannerModifiableProduct(@Nullable String str, @Nullable String str2, @Nullable List<DomainOrder> list, @Nullable List<String> list2) {
        this.productId = str;
        this.productContentId = str2;
        this.orders = list;
        this.parkIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DomainLightningLanePurchasedBannerModifiableProduct copy$default(DomainLightningLanePurchasedBannerModifiableProduct domainLightningLanePurchasedBannerModifiableProduct, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domainLightningLanePurchasedBannerModifiableProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = domainLightningLanePurchasedBannerModifiableProduct.productContentId;
        }
        if ((i & 4) != 0) {
            list = domainLightningLanePurchasedBannerModifiableProduct.orders;
        }
        if ((i & 8) != 0) {
            list2 = domainLightningLanePurchasedBannerModifiableProduct.parkIds;
        }
        return domainLightningLanePurchasedBannerModifiableProduct.copy(str, str2, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final List<DomainOrder> component3() {
        return this.orders;
    }

    @Nullable
    public final List<String> component4() {
        return this.parkIds;
    }

    @NotNull
    public final DomainLightningLanePurchasedBannerModifiableProduct copy(@Nullable String productId, @Nullable String productContentId, @Nullable List<DomainOrder> orders, @Nullable List<String> parkIds) {
        return new DomainLightningLanePurchasedBannerModifiableProduct(productId, productContentId, orders, parkIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainLightningLanePurchasedBannerModifiableProduct)) {
            return false;
        }
        DomainLightningLanePurchasedBannerModifiableProduct domainLightningLanePurchasedBannerModifiableProduct = (DomainLightningLanePurchasedBannerModifiableProduct) other;
        return Intrinsics.areEqual(this.productId, domainLightningLanePurchasedBannerModifiableProduct.productId) && Intrinsics.areEqual(this.productContentId, domainLightningLanePurchasedBannerModifiableProduct.productContentId) && Intrinsics.areEqual(this.orders, domainLightningLanePurchasedBannerModifiableProduct.orders) && Intrinsics.areEqual(this.parkIds, domainLightningLanePurchasedBannerModifiableProduct.parkIds);
    }

    @Nullable
    public final List<DomainOrder> getOrders() {
        return this.orders;
    }

    @Nullable
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productContentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<DomainOrder> list = this.orders;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.parkIds;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DomainLightningLanePurchasedBannerModifiableProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", orders=" + this.orders + ", parkIds=" + this.parkIds + ")";
    }
}
