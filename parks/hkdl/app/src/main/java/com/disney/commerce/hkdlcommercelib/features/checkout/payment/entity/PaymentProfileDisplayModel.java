package com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J+\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentProfileDisplayModel;", C4Constants.LogDomain.DEFAULT, "officialPartnerPaymentMethodList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentMethodItemDisplayModel;", "paymentMethodList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOfficialPartnerPaymentMethodList", "()Ljava/util/List;", "getPaymentMethodList", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PaymentProfileDisplayModel {
    public static final int $stable = 8;
    private final List<PaymentMethodItemDisplayModel> officialPartnerPaymentMethodList;
    private final List<PaymentMethodItemDisplayModel> paymentMethodList;

    public PaymentProfileDisplayModel(List<PaymentMethodItemDisplayModel> list, List<PaymentMethodItemDisplayModel> list2) {
        Intrinsics.checkNotNullParameter(list2, "paymentMethodList");
        this.officialPartnerPaymentMethodList = list;
        this.paymentMethodList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentProfileDisplayModel copy$default(PaymentProfileDisplayModel paymentProfileDisplayModel, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paymentProfileDisplayModel.officialPartnerPaymentMethodList;
        }
        if ((i & 2) != 0) {
            list2 = paymentProfileDisplayModel.paymentMethodList;
        }
        return paymentProfileDisplayModel.copy(list, list2);
    }

    public final List<PaymentMethodItemDisplayModel> component1() {
        return this.officialPartnerPaymentMethodList;
    }

    public final List<PaymentMethodItemDisplayModel> component2() {
        return this.paymentMethodList;
    }

    public final PaymentProfileDisplayModel copy(List<PaymentMethodItemDisplayModel> officialPartnerPaymentMethodList, List<PaymentMethodItemDisplayModel> paymentMethodList) {
        Intrinsics.checkNotNullParameter(paymentMethodList, "paymentMethodList");
        return new PaymentProfileDisplayModel(officialPartnerPaymentMethodList, paymentMethodList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentProfileDisplayModel)) {
            return false;
        }
        PaymentProfileDisplayModel paymentProfileDisplayModel = (PaymentProfileDisplayModel) other;
        return Intrinsics.areEqual(this.officialPartnerPaymentMethodList, paymentProfileDisplayModel.officialPartnerPaymentMethodList) && Intrinsics.areEqual(this.paymentMethodList, paymentProfileDisplayModel.paymentMethodList);
    }

    public final List<PaymentMethodItemDisplayModel> getOfficialPartnerPaymentMethodList() {
        return this.officialPartnerPaymentMethodList;
    }

    public final List<PaymentMethodItemDisplayModel> getPaymentMethodList() {
        return this.paymentMethodList;
    }

    public int hashCode() {
        List<PaymentMethodItemDisplayModel> list = this.officialPartnerPaymentMethodList;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.paymentMethodList.hashCode();
    }

    public String toString() {
        return "PaymentProfileDisplayModel(officialPartnerPaymentMethodList=" + this.officialPartnerPaymentMethodList + ", paymentMethodList=" + this.paymentMethodList + ")";
    }

    public /* synthetic */ PaymentProfileDisplayModel(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, list2);
    }
}
