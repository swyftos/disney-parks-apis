package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/dashboard/StatelessCardViewItem;", "T", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardItem", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem;)V", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "component1", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Lcom/disney/wdpro/support/dashboard/StatelessCardViewItem;", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StatelessCardViewItem<T extends CardItem> extends CardViewItem<T> {
    public static final int $stable = 8;

    @NotNull
    private final T cardItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatelessCardViewItem(@NotNull T t) {
        super(null);
        Intrinsics.checkNotNullParameter(t, "cardItem");
        this.cardItem = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatelessCardViewItem copy$default(StatelessCardViewItem statelessCardViewItem, CardItem cardItem, int i, Object obj) {
        if ((i & 1) != 0) {
            cardItem = statelessCardViewItem.cardItem;
        }
        return statelessCardViewItem.copy(cardItem);
    }

    @NotNull
    public final T component1() {
        return this.cardItem;
    }

    @NotNull
    public final StatelessCardViewItem<T> copy(@NotNull T cardItem) {
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        return new StatelessCardViewItem<>(cardItem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StatelessCardViewItem) && Intrinsics.areEqual(this.cardItem, ((StatelessCardViewItem) other).cardItem);
    }

    @Override // com.disney.wdpro.support.dashboard.CardViewItem
    @NotNull
    public T getCardItem() {
        return this.cardItem;
    }

    public int hashCode() {
        return this.cardItem.hashCode();
    }

    @NotNull
    public String toString() {
        return "StatelessCardViewItem(cardItem=" + this.cardItem + ")";
    }
}
