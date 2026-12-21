package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayCardExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007\u001a \u0010\b\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007\u001a \u0010\t\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u001a\u0010\n\u001a\u00020\u000b*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"hasNotExceededMaxNumberOfGifCards", "", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "cards", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardCount", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "hasNotExceededMaxNumberOfRewardsCards", "hasNotExceededMaxNumberOfSVCards", "howManyOfWhatType", "", "type", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DisplayCardExtensionsKt {
    public static final int howManyOfWhatType(List<DisplayCard> list, IssuerNameEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getIssuer() == type) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final boolean hasNotExceededMaxNumberOfSVCards(PaymentViewModel paymentViewModel, List<DisplayCard> cards, PaymentViewModel.Companion cardCount) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(cardCount, "cardCount");
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        if (d == null || !(!DoubleExtensionsKt.isNotPositive(d)) || cardCount.getSvTotal() <= cards.size()) {
            return false;
        }
        return cardCount.getGift() > howManyOfWhatType(cards, IssuerNameEnum.GC) || cardCount.getRewards() > howManyOfWhatType(cards, IssuerNameEnum.SV);
    }

    public static final boolean hasNotExceededMaxNumberOfGifCards(PaymentViewModel paymentViewModel, List<DisplayCard> cards, PaymentViewModel.Companion cardCount) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(cardCount, "cardCount");
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        return d != null && (DoubleExtensionsKt.isNotPositive(d) ^ true) && cardCount.getSvTotal() > cards.size() && cardCount.getGift() > howManyOfWhatType(cards, IssuerNameEnum.GC);
    }

    public static final boolean hasNotExceededMaxNumberOfRewardsCards(PaymentViewModel paymentViewModel, List<DisplayCard> cards, PaymentViewModel.Companion cardCount) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(cardCount, "cardCount");
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        return d != null && (DoubleExtensionsKt.isNotPositive(d) ^ true) && cardCount.getSvTotal() > cards.size() && cardCount.getRewards() > howManyOfWhatType(cards, IssuerNameEnum.SV);
    }
}
