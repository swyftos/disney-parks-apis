package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlcore/data/model/PaymentProfileResponse;", C4Constants.LogDomain.DEFAULT, "paymentProfileResponseList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/PaymentMethod;", "<init>", "(Ljava/util/List;)V", "getPaymentProfileResponseList", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PaymentProfileResponse {
    public static final int $stable = 8;
    private final List<PaymentMethod> paymentProfileResponseList;

    public PaymentProfileResponse(List<PaymentMethod> list) {
        Intrinsics.checkNotNullParameter(list, "paymentProfileResponseList");
        this.paymentProfileResponseList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentProfileResponse copy$default(PaymentProfileResponse paymentProfileResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paymentProfileResponse.paymentProfileResponseList;
        }
        return paymentProfileResponse.copy(list);
    }

    public final List<PaymentMethod> component1() {
        return this.paymentProfileResponseList;
    }

    public final PaymentProfileResponse copy(List<PaymentMethod> paymentProfileResponseList) {
        Intrinsics.checkNotNullParameter(paymentProfileResponseList, "paymentProfileResponseList");
        return new PaymentProfileResponse(paymentProfileResponseList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaymentProfileResponse) && Intrinsics.areEqual(this.paymentProfileResponseList, ((PaymentProfileResponse) other).paymentProfileResponseList);
    }

    public final List<PaymentMethod> getPaymentProfileResponseList() {
        return this.paymentProfileResponseList;
    }

    public int hashCode() {
        return this.paymentProfileResponseList.hashCode();
    }

    public String toString() {
        return "PaymentProfileResponse(paymentProfileResponseList=" + this.paymentProfileResponseList + ")";
    }
}
