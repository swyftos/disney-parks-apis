package com.disney.commerce.hkdlcommercelib.models.requests;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateVoucher;", C4Constants.LogDomain.DEFAULT, "voucherCode", C4Constants.LogDomain.DEFAULT, "eligibilityIds", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getVoucherCode", "()Ljava/lang/String;", "getEligibilityIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateVoucher {
    public static final int $stable = 8;
    private final List<String> eligibilityIds;
    private final String voucherCode;

    public BasketCreateVoucher(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "voucherCode");
        Intrinsics.checkNotNullParameter(list, "eligibilityIds");
        this.voucherCode = str;
        this.eligibilityIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketCreateVoucher copy$default(BasketCreateVoucher basketCreateVoucher, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basketCreateVoucher.voucherCode;
        }
        if ((i & 2) != 0) {
            list = basketCreateVoucher.eligibilityIds;
        }
        return basketCreateVoucher.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoucherCode() {
        return this.voucherCode;
    }

    public final List<String> component2() {
        return this.eligibilityIds;
    }

    public final BasketCreateVoucher copy(String voucherCode, List<String> eligibilityIds) {
        Intrinsics.checkNotNullParameter(voucherCode, "voucherCode");
        Intrinsics.checkNotNullParameter(eligibilityIds, "eligibilityIds");
        return new BasketCreateVoucher(voucherCode, eligibilityIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketCreateVoucher)) {
            return false;
        }
        BasketCreateVoucher basketCreateVoucher = (BasketCreateVoucher) other;
        return Intrinsics.areEqual(this.voucherCode, basketCreateVoucher.voucherCode) && Intrinsics.areEqual(this.eligibilityIds, basketCreateVoucher.eligibilityIds);
    }

    public final List<String> getEligibilityIds() {
        return this.eligibilityIds;
    }

    public final String getVoucherCode() {
        return this.voucherCode;
    }

    public int hashCode() {
        return (this.voucherCode.hashCode() * 31) + this.eligibilityIds.hashCode();
    }

    public String toString() {
        return "BasketCreateVoucher(voucherCode=" + this.voucherCode + ", eligibilityIds=" + this.eligibilityIds + ")";
    }
}
