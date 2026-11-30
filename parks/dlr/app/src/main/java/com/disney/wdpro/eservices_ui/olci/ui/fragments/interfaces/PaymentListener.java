package com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/PaymentListener;", "", "getPaymentFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentSessionResponse", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentListener {
    @Nullable
    PaymentFragment getPaymentFragment(@Nullable PaymentSessionResponse paymentSessionResponse);
}
