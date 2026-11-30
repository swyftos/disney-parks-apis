package com.disney.commerce.hkdlcommercelib.features.productdetail;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.route.IRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "containerDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryContainerDisplayModel;", "displayModelList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryContainerDisplayModel;Ljava/util/List;)V", "getContainerDisplayModel", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryContainerDisplayModel;", "getDisplayModelList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductInformationSummaryRoute implements IRoute {
    public static final int $stable = 8;
    private final ProductInformationSummaryContainerDisplayModel containerDisplayModel;
    private final List<ProductInformationSummaryItemDisplayModel> displayModelList;

    public ProductInformationSummaryRoute(ProductInformationSummaryContainerDisplayModel productInformationSummaryContainerDisplayModel, List<ProductInformationSummaryItemDisplayModel> list) {
        Intrinsics.checkNotNullParameter(productInformationSummaryContainerDisplayModel, "containerDisplayModel");
        Intrinsics.checkNotNullParameter(list, "displayModelList");
        this.containerDisplayModel = productInformationSummaryContainerDisplayModel;
        this.displayModelList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInformationSummaryRoute copy$default(ProductInformationSummaryRoute productInformationSummaryRoute, ProductInformationSummaryContainerDisplayModel productInformationSummaryContainerDisplayModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            productInformationSummaryContainerDisplayModel = productInformationSummaryRoute.containerDisplayModel;
        }
        if ((i & 2) != 0) {
            list = productInformationSummaryRoute.displayModelList;
        }
        return productInformationSummaryRoute.copy(productInformationSummaryContainerDisplayModel, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductInformationSummaryContainerDisplayModel getContainerDisplayModel() {
        return this.containerDisplayModel;
    }

    public final List<ProductInformationSummaryItemDisplayModel> component2() {
        return this.displayModelList;
    }

    public final ProductInformationSummaryRoute copy(ProductInformationSummaryContainerDisplayModel containerDisplayModel, List<ProductInformationSummaryItemDisplayModel> displayModelList) {
        Intrinsics.checkNotNullParameter(containerDisplayModel, "containerDisplayModel");
        Intrinsics.checkNotNullParameter(displayModelList, "displayModelList");
        return new ProductInformationSummaryRoute(containerDisplayModel, displayModelList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInformationSummaryRoute)) {
            return false;
        }
        ProductInformationSummaryRoute productInformationSummaryRoute = (ProductInformationSummaryRoute) other;
        return Intrinsics.areEqual(this.containerDisplayModel, productInformationSummaryRoute.containerDisplayModel) && Intrinsics.areEqual(this.displayModelList, productInformationSummaryRoute.displayModelList);
    }

    public final ProductInformationSummaryContainerDisplayModel getContainerDisplayModel() {
        return this.containerDisplayModel;
    }

    public final List<ProductInformationSummaryItemDisplayModel> getDisplayModelList() {
        return this.displayModelList;
    }

    public int hashCode() {
        return (this.containerDisplayModel.hashCode() * 31) + this.displayModelList.hashCode();
    }

    public String toString() {
        return "ProductInformationSummaryRoute(containerDisplayModel=" + this.containerDisplayModel + ", displayModelList=" + this.displayModelList + ")";
    }
}
