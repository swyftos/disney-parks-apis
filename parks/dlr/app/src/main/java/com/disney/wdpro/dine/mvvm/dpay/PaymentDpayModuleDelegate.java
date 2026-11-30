package com.disney.wdpro.dine.mvvm.dpay;

import com.disney.wdpro.service.model.itinerary.Guest;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\nH&J\b\u0010\u000e\u001a\u00020\nH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayModuleDelegate;", "", "paymentSessionToken", "", "getPaymentSessionToken", "()Ljava/lang/String;", "isModuleDeactivated", "", "()Z", "processPaymentForExpressCheckout", "", "guest", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "clearSelectedPaymentMethod", "clearCVV", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentDpayModuleDelegate {
    void clearCVV();

    void clearSelectedPaymentMethod();

    @Nullable
    String getPaymentSessionToken();

    boolean isModuleDeactivated();

    void processPaymentForExpressCheckout(@Nullable Guest guest);
}
