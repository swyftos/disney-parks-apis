package com.disney.wdpro.dine.mvvm.dpay;

import com.disney.wdpro.payments.models.ProcessedCards;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtilsImpl;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtils;", "<init>", "()V", "wasCardValidated", "", "processed", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentDpayUtilsImpl implements PaymentDpayUtils {
    @Inject
    public PaymentDpayUtilsImpl() {
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtils
    public boolean wasCardValidated(boolean processed, @Nullable ProcessedCards processedCards) {
        if (!processed || processedCards == null) {
            return false;
        }
        Map approved = processedCards.getApproved();
        if (approved != null && (!approved.isEmpty())) {
            return true;
        }
        Map declined = processedCards.getDeclined();
        return declined != null && declined.isEmpty();
    }
}
