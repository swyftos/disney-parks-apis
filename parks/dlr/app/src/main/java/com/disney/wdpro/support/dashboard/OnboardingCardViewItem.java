package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0013\u001a\u00020\u00072\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016J\t\u0010\u0015\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;", "cardItem", "selectedItemId", "", "isActionDone", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;Ljava/lang/String;Z)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;", "getSelectedItemId", "()Ljava/lang/String;", "setSelectedItemId", "(Ljava/lang/String;)V", "()Z", "setActionDone", "(Z)V", "isContentTheSame", "other", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnboardingCardViewItem extends CardViewItem<OnboardingCardItem> {
    public static final int $stable = 8;

    @NotNull
    private final OnboardingCardItem cardItem;
    private boolean isActionDone;

    @NotNull
    private String selectedItemId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingCardViewItem(@NotNull OnboardingCardItem onboardingCardItem, @NotNull String str, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(onboardingCardItem, "cardItem");
        Intrinsics.checkNotNullParameter(str, "selectedItemId");
        this.cardItem = onboardingCardItem;
        this.selectedItemId = str;
        this.isActionDone = z;
    }

    public static /* synthetic */ OnboardingCardViewItem copy$default(OnboardingCardViewItem onboardingCardViewItem, OnboardingCardItem onboardingCardItem, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            onboardingCardItem = onboardingCardViewItem.cardItem;
        }
        if ((i & 2) != 0) {
            str = onboardingCardViewItem.selectedItemId;
        }
        if ((i & 4) != 0) {
            z = onboardingCardViewItem.isActionDone;
        }
        return onboardingCardViewItem.copy(onboardingCardItem, str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OnboardingCardItem getCardItem() {
        return this.cardItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedItemId() {
        return this.selectedItemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsActionDone() {
        return this.isActionDone;
    }

    @NotNull
    public final OnboardingCardViewItem copy(@NotNull OnboardingCardItem cardItem, @NotNull String selectedItemId, boolean isActionDone) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        Intrinsics.checkNotNullParameter(selectedItemId, "selectedItemId");
        return new OnboardingCardViewItem(cardItem, selectedItemId, isActionDone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingCardViewItem)) {
            return false;
        }
        OnboardingCardViewItem onboardingCardViewItem = (OnboardingCardViewItem) other;
        return Intrinsics.areEqual(this.cardItem, onboardingCardViewItem.cardItem) && Intrinsics.areEqual(this.selectedItemId, onboardingCardViewItem.selectedItemId) && this.isActionDone == onboardingCardViewItem.isActionDone;
    }

    @NotNull
    public final String getSelectedItemId() {
        return this.selectedItemId;
    }

    public int hashCode() {
        return (((this.cardItem.hashCode() * 31) + this.selectedItemId.hashCode()) * 31) + Boolean.hashCode(this.isActionDone);
    }

    public final boolean isActionDone() {
        return this.isActionDone;
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public boolean isContentTheSame(@NotNull CardViewItem<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return false;
    }

    public final void setActionDone(boolean z) {
        this.isActionDone = z;
    }

    public final void setSelectedItemId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedItemId = str;
    }

    @NotNull
    public String toString() {
        return "OnboardingCardViewItem(cardItem=" + this.cardItem + ", selectedItemId=" + this.selectedItemId + ", isActionDone=" + this.isActionDone + ")";
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    @NotNull
    public OnboardingCardItem getCardItem() {
        return this.cardItem;
    }

    public /* synthetic */ OnboardingCardViewItem(OnboardingCardItem onboardingCardItem, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(onboardingCardItem, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z);
    }
}
