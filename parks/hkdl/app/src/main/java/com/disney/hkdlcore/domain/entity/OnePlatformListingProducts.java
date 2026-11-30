package com.disney.hkdlcore.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlcore/domain/entity/OnePlatformListingProducts;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/List;)V", "getPoiCode", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformListingProducts {
    public static final int $stable = 8;
    private final List<String> poiCode;

    public OnePlatformListingProducts(List<String> list) {
        Intrinsics.checkNotNullParameter(list, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        this.poiCode = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnePlatformListingProducts copy$default(OnePlatformListingProducts onePlatformListingProducts, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = onePlatformListingProducts.poiCode;
        }
        return onePlatformListingProducts.copy(list);
    }

    public final List<String> component1() {
        return this.poiCode;
    }

    public final OnePlatformListingProducts copy(List<String> poiCode) {
        Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        return new OnePlatformListingProducts(poiCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnePlatformListingProducts) && Intrinsics.areEqual(this.poiCode, ((OnePlatformListingProducts) other).poiCode);
    }

    public final List<String> getPoiCode() {
        return this.poiCode;
    }

    public int hashCode() {
        return this.poiCode.hashCode();
    }

    public String toString() {
        return "OnePlatformListingProducts(poiCode=" + this.poiCode + ")";
    }
}
