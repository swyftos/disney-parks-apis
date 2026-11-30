package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateSelectedItemData;", C4Constants.LogDomain.DEFAULT, "itemId", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateSelectedItemData {
    public static final int $stable = 0;
    private final String itemId;

    public BasketCreateSelectedItemData(String str) {
        Intrinsics.checkNotNullParameter(str, "itemId");
        this.itemId = str;
    }

    public static /* synthetic */ BasketCreateSelectedItemData copy$default(BasketCreateSelectedItemData basketCreateSelectedItemData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basketCreateSelectedItemData.itemId;
        }
        return basketCreateSelectedItemData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    public final BasketCreateSelectedItemData copy(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new BasketCreateSelectedItemData(itemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BasketCreateSelectedItemData) && Intrinsics.areEqual(this.itemId, ((BasketCreateSelectedItemData) other).itemId);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public int hashCode() {
        return this.itemId.hashCode();
    }

    public String toString() {
        return "BasketCreateSelectedItemData(itemId=" + this.itemId + ")";
    }
}
