package com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.domain.PaymentSession;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;", "<init>", "()V", "paymentSession", "Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "paymentSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "savePaymentSession", "", "sessionDetails", "fetchPaymentSession", "saveSessionDetails", "fetchSessionDetailsCard", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "cleanPaymentSession", "clearDataSource", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentSessionLocalDataSourceImpl implements PaymentSessionLocalDataSource {
    public static final int $stable = 8;

    @Nullable
    private PaymentSession paymentSession;

    @Nullable
    private PaymentSessionDetailsResponse paymentSessionDetails;

    @Inject
    public PaymentSessionLocalDataSourceImpl() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource
    public void cleanPaymentSession() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource
    public void clearDataSource() {
        this.paymentSession = null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchPaymentSession, reason: from getter */
    public PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource
    @Nullable
    public Card fetchSessionDetailsCard() {
        PaymentSessionDetailsResponse paymentSessionDetailsResponse = this.paymentSessionDetails;
        if (paymentSessionDetailsResponse != null) {
            return paymentSessionDetailsResponse.getCard();
        }
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource
    public void savePaymentSession(@NotNull PaymentSession sessionDetails) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        this.paymentSession = sessionDetails;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource
    public void saveSessionDetails(@NotNull PaymentSessionDetailsResponse paymentSessionDetails) {
        Intrinsics.checkNotNullParameter(paymentSessionDetails, "paymentSessionDetails");
        this.paymentSessionDetails = paymentSessionDetails;
    }
}
