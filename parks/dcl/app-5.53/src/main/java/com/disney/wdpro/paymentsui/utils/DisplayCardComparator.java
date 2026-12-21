package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayCardComparator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DisplayCardComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lkotlin/Comparator;", "()V", "compare", "", "d1", "d2", "isDvic", "", "displayCard", "isGiftCard", "isRewardsCard", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DisplayCardComparator implements Comparator<DisplayCard> {
    @Override // java.util.Comparator
    public int compare(DisplayCard d1, DisplayCard d2) {
        if (d1 == null || d2 == null) {
            return 0;
        }
        if (isRewardsCard(d1) ^ isRewardsCard(d2)) {
            return Boolean.compare(isRewardsCard(d2), isRewardsCard(d1));
        }
        if (isGiftCard(d1) ^ isGiftCard(d2)) {
            return Boolean.compare(isGiftCard(d2), isGiftCard(d1));
        }
        if (d1.getDetails().isWalletDefault() ^ d2.getDetails().isWalletDefault()) {
            return Boolean.compare(d2.getDetails().isWalletDefault(), d1.getDetails().isWalletDefault());
        }
        if (isDvic(d1) ^ isDvic(d2)) {
            return Boolean.compare(isDvic(d2), isDvic(d1));
        }
        if (d1.getIsDisneyVisa() ^ d2.getIsDisneyVisa()) {
            return Boolean.compare(d2.getIsDisneyVisa(), d1.getIsDisneyVisa());
        }
        return Intrinsics.compare(d2.getLocalEditCardTimeStamp(), d1.getLocalEditCardTimeStamp());
    }

    private final boolean isRewardsCard(DisplayCard displayCard) {
        return displayCard.getDetails().getType() == CardTypeEnum.REWARDS_CARD;
    }

    private final boolean isGiftCard(DisplayCard displayCard) {
        return displayCard.getDetails().getType() == CardTypeEnum.GIFT_CARD;
    }

    private final boolean isDvic(DisplayCard displayCard) {
        return displayCard.getDetails().getType() == CardTypeEnum.DVIC;
    }
}
