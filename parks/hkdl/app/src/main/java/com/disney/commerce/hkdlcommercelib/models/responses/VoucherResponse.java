package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/VoucherResponse;", C4Constants.LogDomain.DEFAULT, "voucherCode", C4Constants.LogDomain.DEFAULT, "plu", "eligibilities", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/EligibilityResponse;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getVoucherCode", "()Ljava/lang/String;", "getPlu", "getEligibilities", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VoucherResponse {
    public static final int $stable = 8;
    private final List<EligibilityResponse> eligibilities;
    private final String plu;
    private final String voucherCode;

    public VoucherResponse(String str, String str2, List<EligibilityResponse> list) {
        this.voucherCode = str;
        this.plu = str2;
        this.eligibilities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoucherResponse copy$default(VoucherResponse voucherResponse, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voucherResponse.voucherCode;
        }
        if ((i & 2) != 0) {
            str2 = voucherResponse.plu;
        }
        if ((i & 4) != 0) {
            list = voucherResponse.eligibilities;
        }
        return voucherResponse.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoucherCode() {
        return this.voucherCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlu() {
        return this.plu;
    }

    public final List<EligibilityResponse> component3() {
        return this.eligibilities;
    }

    public final VoucherResponse copy(String voucherCode, String plu, List<EligibilityResponse> eligibilities) {
        return new VoucherResponse(voucherCode, plu, eligibilities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherResponse)) {
            return false;
        }
        VoucherResponse voucherResponse = (VoucherResponse) other;
        return Intrinsics.areEqual(this.voucherCode, voucherResponse.voucherCode) && Intrinsics.areEqual(this.plu, voucherResponse.plu) && Intrinsics.areEqual(this.eligibilities, voucherResponse.eligibilities);
    }

    public final List<EligibilityResponse> getEligibilities() {
        return this.eligibilities;
    }

    public final String getPlu() {
        return this.plu;
    }

    public final String getVoucherCode() {
        return this.voucherCode;
    }

    public int hashCode() {
        String str = this.voucherCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.plu;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<EligibilityResponse> list = this.eligibilities;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "VoucherResponse(voucherCode=" + this.voucherCode + ", plu=" + this.plu + ", eligibilities=" + this.eligibilities + ")";
    }
}
