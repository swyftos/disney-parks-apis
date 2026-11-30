package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardViewItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;", "cardItem", "selected", "", "(Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;I)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;", "getSelected", "()I", "setSelected", "(I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ShowcaseLargeNCardViewItem extends CardViewItem<ShowcaseLargeNCardItem> {
    private final ShowcaseLargeNCardItem cardItem;
    private int selected;

    public static /* synthetic */ ShowcaseLargeNCardViewItem copy$default(ShowcaseLargeNCardViewItem showcaseLargeNCardViewItem, ShowcaseLargeNCardItem showcaseLargeNCardItem, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            showcaseLargeNCardItem = showcaseLargeNCardViewItem.getCardItem();
        }
        if ((i2 & 2) != 0) {
            i = showcaseLargeNCardViewItem.selected;
        }
        return showcaseLargeNCardViewItem.copy(showcaseLargeNCardItem, i);
    }

    public final ShowcaseLargeNCardItem component1() {
        return getCardItem();
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSelected() {
        return this.selected;
    }

    public final ShowcaseLargeNCardViewItem copy(ShowcaseLargeNCardItem cardItem, int selected) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        return new ShowcaseLargeNCardViewItem(cardItem, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseLargeNCardViewItem)) {
            return false;
        }
        ShowcaseLargeNCardViewItem showcaseLargeNCardViewItem = (ShowcaseLargeNCardViewItem) other;
        return Intrinsics.areEqual(getCardItem(), showcaseLargeNCardViewItem.getCardItem()) && this.selected == showcaseLargeNCardViewItem.selected;
    }

    public int hashCode() {
        return (getCardItem().hashCode() * 31) + Integer.hashCode(this.selected);
    }

    public String toString() {
        return "ShowcaseLargeNCardViewItem(cardItem=" + getCardItem() + ", selected=" + this.selected + ')';
    }

    public /* synthetic */ ShowcaseLargeNCardViewItem(ShowcaseLargeNCardItem showcaseLargeNCardItem, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(showcaseLargeNCardItem, (i2 & 2) != 0 ? 0 : i);
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public ShowcaseLargeNCardItem getCardItem() {
        return this.cardItem;
    }

    public final int getSelected() {
        return this.selected;
    }

    public final void setSelected(int i) {
        this.selected = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowcaseLargeNCardViewItem(ShowcaseLargeNCardItem showcaseLargeNCardItem, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(showcaseLargeNCardItem, "cardItem");
        this.cardItem = showcaseLargeNCardItem;
        this.selected = i;
    }
}
