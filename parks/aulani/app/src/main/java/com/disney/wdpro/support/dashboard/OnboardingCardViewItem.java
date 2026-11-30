package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardViewItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0014\u0010\u001b\u001a\u00020\u00072\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;", "cardItem", "selectedItemId", "", "isActionDone", "", "(Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;Ljava/lang/String;Z)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;", "()Z", "setActionDone", "(Z)V", "getSelectedItemId", "()Ljava/lang/String;", "setSelectedItemId", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "isContentTheSame", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OnboardingCardViewItem extends CardViewItem<OnboardingCardItem> {
    private final OnboardingCardItem cardItem;
    private boolean isActionDone;
    private String selectedItemId;

    public static /* synthetic */ OnboardingCardViewItem copy$default(OnboardingCardViewItem onboardingCardViewItem, OnboardingCardItem onboardingCardItem, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            onboardingCardItem = onboardingCardViewItem.getCardItem();
        }
        if ((i & 2) != 0) {
            str = onboardingCardViewItem.selectedItemId;
        }
        if ((i & 4) != 0) {
            z = onboardingCardViewItem.isActionDone;
        }
        return onboardingCardViewItem.copy(onboardingCardItem, str, z);
    }

    public final OnboardingCardItem component1() {
        return getCardItem();
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedItemId() {
        return this.selectedItemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsActionDone() {
        return this.isActionDone;
    }

    public final OnboardingCardViewItem copy(OnboardingCardItem cardItem, String selectedItemId, boolean isActionDone) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        Intrinsics.checkNotNullParameter(selectedItemId, "selectedItemId");
        return new OnboardingCardViewItem(cardItem, selectedItemId, isActionDone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingCardViewItem)) {
            return false;
        }
        OnboardingCardViewItem onboardingCardViewItem = (OnboardingCardViewItem) other;
        return Intrinsics.areEqual(getCardItem(), onboardingCardViewItem.getCardItem()) && Intrinsics.areEqual(this.selectedItemId, onboardingCardViewItem.selectedItemId) && this.isActionDone == onboardingCardViewItem.isActionDone;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((getCardItem().hashCode() * 31) + this.selectedItemId.hashCode()) * 31;
        boolean z = this.isActionDone;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public boolean isContentTheSame(CardViewItem<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return false;
    }

    public String toString() {
        return "OnboardingCardViewItem(cardItem=" + getCardItem() + ", selectedItemId=" + this.selectedItemId + ", isActionDone=" + this.isActionDone + ')';
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public OnboardingCardItem getCardItem() {
        return this.cardItem;
    }

    public /* synthetic */ OnboardingCardViewItem(OnboardingCardItem onboardingCardItem, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(onboardingCardItem, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z);
    }

    public final String getSelectedItemId() {
        return this.selectedItemId;
    }

    public final void setSelectedItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedItemId = str;
    }

    public final boolean isActionDone() {
        return this.isActionDone;
    }

    public final void setActionDone(boolean z) {
        this.isActionDone = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingCardViewItem(OnboardingCardItem onboardingCardItem, String str, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(onboardingCardItem, "cardItem");
        Intrinsics.checkNotNullParameter(str, "selectedItemId");
        this.cardItem = onboardingCardItem;
        this.selectedItemId = str;
        this.isActionDone = z;
    }
}
