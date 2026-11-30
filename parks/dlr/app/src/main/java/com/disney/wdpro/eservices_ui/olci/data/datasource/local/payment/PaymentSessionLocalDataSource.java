package com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.domain.PaymentSession;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;", "", "savePaymentSession", "", "sessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "fetchPaymentSession", "saveSessionDetails", "paymentSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "fetchSessionDetailsCard", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "cleanPaymentSession", "clearDataSource", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentSessionLocalDataSource {
    void cleanPaymentSession();

    void clearDataSource();

    @Nullable
    /* JADX INFO: renamed from: fetchPaymentSession */
    PaymentSession getPaymentSession();

    @Nullable
    Card fetchSessionDetailsCard();

    void savePaymentSession(@NotNull PaymentSession sessionDetails);

    void saveSessionDetails(@NotNull PaymentSessionDetailsResponse paymentSessionDetails);
}
