package com.disney.commerce.hkdlcommercelib.domain.entity.error;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/error/ProductListError;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ProductListJSONNotFound", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/error/ProductListError$ProductListJSONNotFound;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ProductListError extends Throwable {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/error/ProductListError$ProductListJSONNotFound;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/error/ProductListError;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ProductListJSONNotFound extends ProductListError {
        public static final int $stable = 8;

        public ProductListJSONNotFound() {
            super(null);
        }
    }

    public /* synthetic */ ProductListError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProductListError() {
    }
}
