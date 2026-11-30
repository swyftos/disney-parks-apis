package com.disney.wdpro.support.dashboard;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardViewItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardItem;", "cardItem", "selectedInternal", "", "(Lcom/disney/wdpro/support/dashboard/TodaysInfoCardItem;I)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/TodaysInfoCardItem;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "selected", "getSelected", "()I", "setSelected", "(I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TodaysInfoCardViewItem extends CardViewItem<TodaysInfoCardItem> {
    private final TodaysInfoCardItem cardItem;
    private int selectedInternal;

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final int getSelectedInternal() {
        return this.selectedInternal;
    }

    public static /* synthetic */ TodaysInfoCardViewItem copy$default(TodaysInfoCardViewItem todaysInfoCardViewItem, TodaysInfoCardItem todaysInfoCardItem, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            todaysInfoCardItem = todaysInfoCardViewItem.getCardItem();
        }
        if ((i2 & 2) != 0) {
            i = todaysInfoCardViewItem.selectedInternal;
        }
        return todaysInfoCardViewItem.copy(todaysInfoCardItem, i);
    }

    public final TodaysInfoCardItem component1() {
        return getCardItem();
    }

    public final TodaysInfoCardViewItem copy(TodaysInfoCardItem cardItem, int selectedInternal) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        return new TodaysInfoCardViewItem(cardItem, selectedInternal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodaysInfoCardViewItem)) {
            return false;
        }
        TodaysInfoCardViewItem todaysInfoCardViewItem = (TodaysInfoCardViewItem) other;
        return Intrinsics.areEqual(getCardItem(), todaysInfoCardViewItem.getCardItem()) && this.selectedInternal == todaysInfoCardViewItem.selectedInternal;
    }

    public int hashCode() {
        return (getCardItem().hashCode() * 31) + Integer.hashCode(this.selectedInternal);
    }

    public String toString() {
        return "TodaysInfoCardViewItem(cardItem=" + getCardItem() + ", selectedInternal=" + this.selectedInternal + ')';
    }

    public /* synthetic */ TodaysInfoCardViewItem(TodaysInfoCardItem todaysInfoCardItem, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(todaysInfoCardItem, (i2 & 2) != 0 ? -1 : i);
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public TodaysInfoCardItem getCardItem() {
        return this.cardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TodaysInfoCardViewItem(TodaysInfoCardItem todaysInfoCardItem, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(todaysInfoCardItem, "cardItem");
        this.cardItem = todaysInfoCardItem;
        this.selectedInternal = i;
    }

    public final int getSelected() {
        int i = this.selectedInternal;
        return i == -1 ? getCardItem().getSelectedTabIdx() : i;
    }

    public final void setSelected(int i) {
        this.selectedInternal = i;
    }
}
