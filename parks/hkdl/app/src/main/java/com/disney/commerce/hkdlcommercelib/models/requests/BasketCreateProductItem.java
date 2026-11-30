package com.disney.commerce.hkdlcommercelib.models.requests;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateProductItem;", C4Constants.LogDomain.DEFAULT, "referenceId", C4Constants.LogDomain.DEFAULT, "signature", "detail", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateProductDetail;", "quantity", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getReferenceId", "()Ljava/lang/String;", "getSignature", "getDetail", "()Ljava/util/List;", "getQuantity", "()I", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateProductItem {
    public static final int $stable = 8;
    private final List<BasketCreateProductDetail> detail;
    private final int quantity;
    private final String referenceId;
    private final String signature;

    public BasketCreateProductItem(String str, String str2, List<BasketCreateProductDetail> list, int i) {
        Intrinsics.checkNotNullParameter(str2, "signature");
        this.referenceId = str;
        this.signature = str2;
        this.detail = list;
        this.quantity = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketCreateProductItem copy$default(BasketCreateProductItem basketCreateProductItem, String str, String str2, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = basketCreateProductItem.referenceId;
        }
        if ((i2 & 2) != 0) {
            str2 = basketCreateProductItem.signature;
        }
        if ((i2 & 4) != 0) {
            list = basketCreateProductItem.detail;
        }
        if ((i2 & 8) != 0) {
            i = basketCreateProductItem.quantity;
        }
        return basketCreateProductItem.copy(str, str2, list, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public final List<BasketCreateProductDetail> component3() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public final BasketCreateProductItem copy(String referenceId, String signature, List<BasketCreateProductDetail> detail, int quantity) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new BasketCreateProductItem(referenceId, signature, detail, quantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketCreateProductItem)) {
            return false;
        }
        BasketCreateProductItem basketCreateProductItem = (BasketCreateProductItem) other;
        return Intrinsics.areEqual(this.referenceId, basketCreateProductItem.referenceId) && Intrinsics.areEqual(this.signature, basketCreateProductItem.signature) && Intrinsics.areEqual(this.detail, basketCreateProductItem.detail) && this.quantity == basketCreateProductItem.quantity;
    }

    public final List<BasketCreateProductDetail> getDetail() {
        return this.detail;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        String str = this.referenceId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.signature.hashCode()) * 31;
        List<BasketCreateProductDetail> list = this.detail;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.quantity);
    }

    public String toString() {
        return "BasketCreateProductItem(referenceId=" + this.referenceId + ", signature=" + this.signature + ", detail=" + this.detail + ", quantity=" + this.quantity + ")";
    }

    public /* synthetic */ BasketCreateProductItem(String str, String str2, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, str2, (i2 & 4) != 0 ? null : list, i);
    }
}
