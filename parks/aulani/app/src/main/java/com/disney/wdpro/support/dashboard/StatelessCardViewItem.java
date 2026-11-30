package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardViewItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/StatelessCardViewItem;", "T", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardItem", "(Lcom/disney/wdpro/support/dashboard/CardItem;)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "component1", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Lcom/disney/wdpro/support/dashboard/StatelessCardViewItem;", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class StatelessCardViewItem<T extends CardItem> extends CardViewItem<T> {
    private final T cardItem;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatelessCardViewItem copy$default(StatelessCardViewItem statelessCardViewItem, CardItem cardItem, int i, Object obj) {
        if ((i & 1) != 0) {
            cardItem = statelessCardViewItem.getCardItem();
        }
        return statelessCardViewItem.copy(cardItem);
    }

    public final T component1() {
        return (T) getCardItem();
    }

    public final StatelessCardViewItem<T> copy(T cardItem) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        return new StatelessCardViewItem<>(cardItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StatelessCardViewItem) && Intrinsics.areEqual(getCardItem(), ((StatelessCardViewItem) other).getCardItem());
    }

    public int hashCode() {
        return getCardItem().hashCode();
    }

    public String toString() {
        return "StatelessCardViewItem(cardItem=" + getCardItem() + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatelessCardViewItem(T t) {
        super(null);
        Intrinsics.checkNotNullParameter(t, "cardItem");
        this.cardItem = t;
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    public T getCardItem() {
        return this.cardItem;
    }
}
