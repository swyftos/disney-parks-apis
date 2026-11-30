package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;", "cardItem", "selected", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;I)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;", "getSelected", "()I", "setSelected", "(I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowcaseLargeNCardViewItem extends CardViewItem<ShowcaseLargeNCardItem> {
    public static final int $stable = 8;

    @NotNull
    private final ShowcaseLargeNCardItem cardItem;
    private int selected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowcaseLargeNCardViewItem(@NotNull ShowcaseLargeNCardItem showcaseLargeNCardItem, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(showcaseLargeNCardItem, "cardItem");
        this.cardItem = showcaseLargeNCardItem;
        this.selected = i;
    }

    public static /* synthetic */ ShowcaseLargeNCardViewItem copy$default(ShowcaseLargeNCardViewItem showcaseLargeNCardViewItem, ShowcaseLargeNCardItem showcaseLargeNCardItem, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            showcaseLargeNCardItem = showcaseLargeNCardViewItem.cardItem;
        }
        if ((i2 & 2) != 0) {
            i = showcaseLargeNCardViewItem.selected;
        }
        return showcaseLargeNCardViewItem.copy(showcaseLargeNCardItem, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShowcaseLargeNCardItem getCardItem() {
        return this.cardItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSelected() {
        return this.selected;
    }

    @NotNull
    public final ShowcaseLargeNCardViewItem copy(@NotNull ShowcaseLargeNCardItem cardItem, int selected) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        return new ShowcaseLargeNCardViewItem(cardItem, selected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseLargeNCardViewItem)) {
            return false;
        }
        ShowcaseLargeNCardViewItem showcaseLargeNCardViewItem = (ShowcaseLargeNCardViewItem) other;
        return Intrinsics.areEqual(this.cardItem, showcaseLargeNCardViewItem.cardItem) && this.selected == showcaseLargeNCardViewItem.selected;
    }

    public final int getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (this.cardItem.hashCode() * 31) + Integer.hashCode(this.selected);
    }

    public final void setSelected(int i) {
        this.selected = i;
    }

    @NotNull
    public String toString() {
        return "ShowcaseLargeNCardViewItem(cardItem=" + this.cardItem + ", selected=" + this.selected + ")";
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    @NotNull
    public ShowcaseLargeNCardItem getCardItem() {
        return this.cardItem;
    }

    public /* synthetic */ ShowcaseLargeNCardViewItem(ShowcaseLargeNCardItem showcaseLargeNCardItem, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(showcaseLargeNCardItem, (i2 & 2) != 0 ? 0 : i);
    }
}
