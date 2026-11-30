package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardViewItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImpressionTrackCardViewItem;", "T", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardItem", "viewed", "", "(Lcom/disney/wdpro/support/dashboard/CardItem;Z)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "getViewed", "()Z", "setViewed", "(Z)V", "component1", "component2", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem;Z)Lcom/disney/wdpro/support/dashboard/ImpressionTrackCardViewItem;", "equals", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ImpressionTrackCardViewItem<T extends CardItem> extends CardViewItem<T> {
    private final T cardItem;
    private boolean viewed;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImpressionTrackCardViewItem copy$default(ImpressionTrackCardViewItem impressionTrackCardViewItem, CardItem cardItem, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            cardItem = impressionTrackCardViewItem.getCardItem();
        }
        if ((i & 2) != 0) {
            z = impressionTrackCardViewItem.viewed;
        }
        return impressionTrackCardViewItem.copy(cardItem, z);
    }

    public final T component1() {
        return (T) getCardItem();
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getViewed() {
        return this.viewed;
    }

    public final ImpressionTrackCardViewItem<T> copy(T cardItem, boolean viewed) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        return new ImpressionTrackCardViewItem<>(cardItem, viewed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImpressionTrackCardViewItem)) {
            return false;
        }
        ImpressionTrackCardViewItem impressionTrackCardViewItem = (ImpressionTrackCardViewItem) other;
        return Intrinsics.areEqual(getCardItem(), impressionTrackCardViewItem.getCardItem()) && this.viewed == impressionTrackCardViewItem.viewed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iHashCode = getCardItem().hashCode() * 31;
        boolean z = this.viewed;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "ImpressionTrackCardViewItem(cardItem=" + getCardItem() + ", viewed=" + this.viewed + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImpressionTrackCardViewItem(T t, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(t, "cardItem");
        this.cardItem = t;
        this.viewed = z;
    }

    public /* synthetic */ ImpressionTrackCardViewItem(CardItem cardItem, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cardItem, (i & 2) != 0 ? false : z);
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public T getCardItem() {
        return this.cardItem;
    }

    public final boolean getViewed() {
        return this.viewed;
    }

    public final void setViewed(boolean z) {
        this.viewed = z;
    }
}
