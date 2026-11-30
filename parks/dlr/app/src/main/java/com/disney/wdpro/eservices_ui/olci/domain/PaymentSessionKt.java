package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toPaymentSession", "Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PaymentSessionKt {
    @NotNull
    public static final PaymentSession toPaymentSession(@Nullable PaymentSessionResponse paymentSessionResponse) {
        String sessionToken = paymentSessionResponse != null ? paymentSessionResponse.getSessionToken() : null;
        if (sessionToken == null) {
            sessionToken = "";
        }
        String hmac = paymentSessionResponse != null ? paymentSessionResponse.getHmac() : null;
        if (hmac == null) {
            hmac = "";
        }
        String oauth = paymentSessionResponse != null ? paymentSessionResponse.getOauth() : null;
        return new PaymentSession(sessionToken, hmac, oauth != null ? oauth : "");
    }
}
