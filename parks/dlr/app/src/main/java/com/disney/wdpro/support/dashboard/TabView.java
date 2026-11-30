package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bHÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TabView;", "", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", "analytics", "", "", "cards", "", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Ljava/util/Map;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAnalytics", "()Ljava/util/Map;", "getCards", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabView {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> analytics;

    @NotNull
    private final List<CardViewItem<?>> cards;

    @NotNull
    private final Text title;

    /* JADX WARN: Multi-variable type inference failed */
    public TabView(@NotNull Text text, @Nullable Map<String, String> map, @NotNull List<? extends CardViewItem<?>> list) {
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(list, "cards");
        this.title = text;
        this.analytics = map;
        this.cards = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TabView copy$default(TabView tabView, Text text, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            text = tabView.title;
        }
        if ((i & 2) != 0) {
            map = tabView.analytics;
        }
        if ((i & 4) != 0) {
            list = tabView.cards;
        }
        return tabView.copy(text, map, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.analytics;
    }

    @NotNull
    public final List<CardViewItem<?>> component3() {
        return this.cards;
    }

    @NotNull
    public final TabView copy(@NotNull Text title, @Nullable Map<String, String> analytics, @NotNull List<? extends CardViewItem<?>> cards) {
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new TabView(title, analytics, cards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabView)) {
            return false;
        }
        TabView tabView = (TabView) other;
        return Intrinsics.areEqual(this.title, tabView.title) && Intrinsics.areEqual(this.analytics, tabView.analytics) && Intrinsics.areEqual(this.cards, tabView.cards);
    }

    @Nullable
    public final Map<String, String> getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<CardViewItem<?>> getCards() {
        return this.cards;
    }

    @NotNull
    public final Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Map<String, String> map = this.analytics;
        return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.cards.hashCode();
    }

    @NotNull
    public String toString() {
        return "TabView(title=" + this.title + ", analytics=" + this.analytics + ", cards=" + this.cards + ")";
    }

    public /* synthetic */ TabView(Text text, Map map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(text, (i & 2) != 0 ? null : map, list);
    }
}
