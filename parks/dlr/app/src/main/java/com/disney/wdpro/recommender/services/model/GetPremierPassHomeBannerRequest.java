package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "", RecommenderServiceConstants.PRODUCTS, "", "Lcom/disney/wdpro/recommender/services/model/PremierPassHomeBannerProduct;", "<init>", "(Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetPremierPassHomeBannerRequest {

    @NotNull
    private final List<PremierPassHomeBannerProduct> products;

    public GetPremierPassHomeBannerRequest(@NotNull List<PremierPassHomeBannerProduct> list) {
        Intrinsics.checkNotNullParameter(list, RecommenderServiceConstants.PRODUCTS);
        this.products = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetPremierPassHomeBannerRequest copy$default(GetPremierPassHomeBannerRequest getPremierPassHomeBannerRequest, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getPremierPassHomeBannerRequest.products;
        }
        return getPremierPassHomeBannerRequest.copy(list);
    }

    @NotNull
    public final List<PremierPassHomeBannerProduct> component1() {
        return this.products;
    }

    @NotNull
    public final GetPremierPassHomeBannerRequest copy(@NotNull List<PremierPassHomeBannerProduct> products) {
        Intrinsics.checkNotNullParameter(products, RecommenderServiceConstants.PRODUCTS);
        return new GetPremierPassHomeBannerRequest(products);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetPremierPassHomeBannerRequest) && Intrinsics.areEqual(this.products, ((GetPremierPassHomeBannerRequest) other).products);
    }

    @NotNull
    public final List<PremierPassHomeBannerProduct> getProducts() {
        return this.products;
    }

    public int hashCode() {
        return this.products.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetPremierPassHomeBannerRequest(products=" + this.products + ")";
    }
}
