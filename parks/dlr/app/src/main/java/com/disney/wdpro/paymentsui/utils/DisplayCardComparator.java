package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0002H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DisplayCardComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lkotlin/Comparator;", "rcFirst", "", "<init>", "(Z)V", "getRcFirst", "()Z", "compare", "", "d1", "d2", "isRewardsCard", "displayCard", "isGiftCard", "isDvic", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisplayCardComparator implements Comparator<DisplayCard> {
    private final boolean rcFirst;

    public DisplayCardComparator() {
        this(false, 1, null);
    }

    private final boolean isDvic(DisplayCard displayCard) {
        return DisplayCardExtensionsKt.isDvicCard(displayCard.getDetails());
    }

    private final boolean isGiftCard(DisplayCard displayCard) {
        return displayCard.getDetails().getType() == CardTypeEnum.GIFT_CARD;
    }

    private final boolean isRewardsCard(DisplayCard displayCard) {
        return displayCard.getDetails().getType() == CardTypeEnum.REWARDS_CARD;
    }

    public final boolean getRcFirst() {
        return this.rcFirst;
    }

    public DisplayCardComparator(boolean z) {
        this.rcFirst = z;
    }

    @Override // java.util.Comparator
    public int compare(@Nullable DisplayCard d1, @Nullable DisplayCard d2) {
        if (d1 == null || d2 == null) {
            return 0;
        }
        if (this.rcFirst && (isRewardsCard(d1) ^ isRewardsCard(d2))) {
            return Boolean.compare(isRewardsCard(d2), isRewardsCard(d1));
        }
        if (isGiftCard(d1) ^ isGiftCard(d2)) {
            return Boolean.compare(isGiftCard(d2), isGiftCard(d1));
        }
        if (!this.rcFirst && (isRewardsCard(d1) ^ isRewardsCard(d2))) {
            return Boolean.compare(isRewardsCard(d2), isRewardsCard(d1));
        }
        if (d1.getDetails().isWalletDefault() ^ d2.getDetails().isWalletDefault()) {
            return Boolean.compare(d2.getDetails().isWalletDefault(), d1.getDetails().isWalletDefault());
        }
        if (isDvic(d1) ^ isDvic(d2)) {
            return Boolean.compare(isDvic(d2), isDvic(d1));
        }
        return d1.isDisneyVisa() ^ d2.isDisneyVisa() ? Boolean.compare(d2.isDisneyVisa(), d1.isDisneyVisa()) : Intrinsics.compare(d2.getLocalEditCardTimeStamp(), d1.getLocalEditCardTimeStamp());
    }

    public /* synthetic */ DisplayCardComparator(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
