package com.disney.wdpro.dine.mvvm.dpay;

import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.payments.models.FraudParameter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u001d\u0010\u000b\u001a\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetListener;", "", "populatePaymentWidgetFragment", "", "sessionId", "", DineCrashHelper.DINE_APP_CLIENT_ID, "accessToken", "hmac", "paymentFragmentContainerId", "", "onReadyToProcessWidgetFragment", "guestFraudParameters", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentDpayWidgetListener {
    void onReadyToProcessWidgetFragment(@Nullable FraudParameter[] guestFraudParameters);

    void populatePaymentWidgetFragment(@NotNull String sessionId, @NotNull String clientId, @NotNull String accessToken, @NotNull String hmac, int paymentFragmentContainerId);
}
