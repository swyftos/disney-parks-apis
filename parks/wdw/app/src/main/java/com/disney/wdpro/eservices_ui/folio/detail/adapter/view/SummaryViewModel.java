package com.disney.wdpro.eservices_ui.folio.detail.adapter.view;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.folio.utils.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/SummaryViewModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "totalChargeAmount", "totalPaymentAmount", "", "totalChargesContainerContentDescription", "totalPaymentsContainerContentDescription", "<init>", "(DDLjava/lang/String;Ljava/lang/String;)V", "getTotalChargeAmount", "()Ljava/lang/String;", "getTotalPaymentAmount", "", "hasTransactions", "()Z", "", "getViewType", "()I", "D", "Ljava/lang/String;", "getTotalChargesContainerContentDescription", "getTotalPaymentsContainerContentDescription", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SummaryViewModel implements g {
    private final double totalChargeAmount;

    @NotNull
    private final String totalChargesContainerContentDescription;
    private final double totalPaymentAmount;

    @NotNull
    private final String totalPaymentsContainerContentDescription;

    public SummaryViewModel(double d, double d2, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "totalChargesContainerContentDescription");
        Intrinsics.checkNotNullParameter(str2, "totalPaymentsContainerContentDescription");
        this.totalChargeAmount = d;
        this.totalPaymentAmount = d2;
        this.totalChargesContainerContentDescription = str;
        this.totalPaymentsContainerContentDescription = str2;
    }

    @NotNull
    public final String getTotalChargeAmount() {
        return StringUtils.currencyFormat(this.totalChargeAmount);
    }

    @NotNull
    public final String getTotalChargesContainerContentDescription() {
        return this.totalChargesContainerContentDescription;
    }

    @NotNull
    public final String getTotalPaymentAmount() {
        return StringUtils.currencyFormat(this.totalPaymentAmount);
    }

    @NotNull
    public final String getTotalPaymentsContainerContentDescription() {
        return this.totalPaymentsContainerContentDescription;
    }

    public int getViewType() {
        return 4000;
    }

    public final boolean hasTransactions() {
        return (this.totalPaymentAmount == 0.0d || this.totalChargeAmount == 0.0d) ? false : true;
    }
}
