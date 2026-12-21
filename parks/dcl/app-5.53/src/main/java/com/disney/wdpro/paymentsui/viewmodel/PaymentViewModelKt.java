package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "", "canAddMoreGiftCards", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;)Z", "canAddMoreRewardsCards", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PaymentViewModelKt {
    public static final boolean canAddMoreGiftCards(PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        return DisplayCardExtensionsKt.howManyOfWhatType((List) paymentViewModel.getDisplayStoredValue().getValue(), IssuerNameEnum.GC) < paymentViewModel.getCardCountLimit().getGift();
    }

    public static final boolean canAddMoreRewardsCards(PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        return DisplayCardExtensionsKt.howManyOfWhatType((List) paymentViewModel.getDisplayStoredValue().getValue(), IssuerNameEnum.SV) < paymentViewModel.getCardCountLimit().getRewards();
    }
}
