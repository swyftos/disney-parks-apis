package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.payment.PaymentReference;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "This fragment should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/AddEditPaymentFragment;", "", "<init>", "()V", "SavePaymentListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddEditPaymentFragment {

    @Deprecated(message = "This listener should no longer be used, since AddEditPaymentFragment is no longer being used.")
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/AddEditPaymentFragment$SavePaymentListener;", "", "onSavePayment", "", "reference", "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "card", "Lcom/disney/wdpro/service/model/Card;", "billingPhone", "Lcom/disney/wdpro/service/model/Phone;", "savedToProfile", "", "onAddEditPaymentMethodDismissed", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SavePaymentListener {
        void onAddEditPaymentMethodDismissed();

        void onSavePayment(@Nullable PaymentReference reference, @Nullable Card card, @Nullable Phone billingPhone, boolean savedToProfile);
    }
}
