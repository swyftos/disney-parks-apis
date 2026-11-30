package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/PoiLocation;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "status", C4Constants.LogDomain.DEFAULT, "products", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/PoiProduct;", "<init>", "(Ljava/lang/String;ZLjava/util/List;)V", "getPoiCode", "()Ljava/lang/String;", "getStatus", "()Z", "getProducts", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PoiLocation {
    public static final int $stable = 8;
    private final String poiCode;
    private final List<PoiProduct> products;
    private final boolean status;

    public PoiLocation(String str, boolean z, List<PoiProduct> list) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(list, "products");
        this.poiCode = str;
        this.status = z;
        this.products = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PoiLocation copy$default(PoiLocation poiLocation, String str, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = poiLocation.poiCode;
        }
        if ((i & 2) != 0) {
            z = poiLocation.status;
        }
        if ((i & 4) != 0) {
            list = poiLocation.products;
        }
        return poiLocation.copy(str, z, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getStatus() {
        return this.status;
    }

    public final List<PoiProduct> component3() {
        return this.products;
    }

    public final PoiLocation copy(String poiCode, boolean status, List<PoiProduct> products) {
        Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(products, "products");
        return new PoiLocation(poiCode, status, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiLocation)) {
            return false;
        }
        PoiLocation poiLocation = (PoiLocation) other;
        return Intrinsics.areEqual(this.poiCode, poiLocation.poiCode) && this.status == poiLocation.status && Intrinsics.areEqual(this.products, poiLocation.products);
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<PoiProduct> getProducts() {
        return this.products;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((this.poiCode.hashCode() * 31) + Boolean.hashCode(this.status)) * 31) + this.products.hashCode();
    }

    public String toString() {
        return "PoiLocation(poiCode=" + this.poiCode + ", status=" + this.status + ", products=" + this.products + ")";
    }
}
