package com.disney.wdpro.service.model.payment;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PaymentAccountsResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003R\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "", "paymentAccounts", "", "Lcom/disney/wdpro/service/model/payment/PaymentAccount;", "(Ljava/util/List;)V", "getPaymentAccounts", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PaymentAccountsResult {

    @SerializedName("payment-accounts")
    private List<PaymentAccount> paymentAccounts;

    /* JADX WARN: Illegal instructions before constructor call */
    public PaymentAccountsResult() {
        List list = null;
        this(list, 1, list);
    }

    public PaymentAccountsResult(List<PaymentAccount> list) {
        this.paymentAccounts = list;
    }

    public /* synthetic */ PaymentAccountsResult(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public final List<PaymentAccount> getPaymentAccounts() {
        List<PaymentAccount> list = this.paymentAccounts;
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
