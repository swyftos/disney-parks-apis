package com.disney.wdpro.commercecheckout.ui.handlers;

import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/handlers/PaymentMethodChangeListener;", "", "onPaymentMethodChangeToNotReady", "", "onPaymentMethodChangeToReady", "basicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "clearPaymentChange", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentMethodChangeListener {
    void clearPaymentChange();

    void onPaymentMethodChangeToNotReady();

    void onPaymentMethodChangeToReady(@NotNull List<BasicCardDetails> basicCardDetailsList);
}
