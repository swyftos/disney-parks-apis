package com.disney.wdpro.dine.mvvm.common.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\"\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "", "marginInPx", "Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration$FilterType;", "filterType", "", "Ljava/lang/Class;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "viewHoldersToFilter", "<init>", "(ILcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration$FilterType;Ljava/util/Set;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration$FilterType;", "Ljava/util/Set;", "FilterType", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHorizontalMarginItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizontalMarginItemDecoration.kt\ncom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n296#2,2:39\n*S KotlinDebug\n*F\n+ 1 HorizontalMarginItemDecoration.kt\ncom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration\n*L\n28#1:39,2\n*E\n"})
public final class HorizontalMarginItemDecoration extends RecyclerView.p {

    @NotNull
    private final FilterType filterType;
    private final int marginInPx;

    @NotNull
    private final Set<Class<? extends RecyclerView.g0>> viewHoldersToFilter;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration$FilterType;", "", "<init>", "(Ljava/lang/String;I)V", "INCLUDE", "EXCLUDE", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FilterType {
        INCLUDE,
        EXCLUDE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FilterType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HorizontalMarginItemDecoration(int i, @NotNull FilterType filterType, @NotNull Set<? extends Class<? extends RecyclerView.g0>> set) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(set, "viewHoldersToFilter");
        this.marginInPx = i;
        this.filterType = filterType;
        this.viewHoldersToFilter = set;
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Object next;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.g0 childViewHolder = parent.getChildViewHolder(view);
        Iterator<T> it = this.viewHoldersToFilter.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Class) next).isInstance(childViewHolder));
        boolean z = next != null;
        if (!(z && this.filterType == FilterType.INCLUDE) && (z || this.filterType != FilterType.EXCLUDE)) {
            return;
        }
        int i = this.marginInPx;
        outRect.left = i;
        outRect.right = i;
    }

    public /* synthetic */ HorizontalMarginItemDecoration(int i, FilterType filterType, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, filterType, (i2 & 4) != 0 ? SetsKt.emptySet() : set);
    }
}
