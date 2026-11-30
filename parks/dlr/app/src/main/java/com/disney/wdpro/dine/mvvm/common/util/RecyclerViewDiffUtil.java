package com.disney.wdpro.dine.mvvm.common.util;

import androidx.recyclerview.widget.h;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/util/RecyclerViewDiffUtil;", "Landroidx/recyclerview/widget/h$b;", "", "Lcom/disney/wdpro/commons/adapter/g;", "oldItems", "newItems", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "getOldListSize", "()I", "getNewListSize", "Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecyclerViewDiffUtil extends h.b {

    @NotNull
    private final List<g> newItems;

    @NotNull
    private final List<g> oldItems;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerViewDiffUtil(@NotNull List<? extends g> list, @NotNull List<? extends g> list2) {
        Intrinsics.checkNotNullParameter(list, "oldItems");
        Intrinsics.checkNotNullParameter(list2, "newItems");
        this.oldItems = list;
        this.newItems = list2;
    }

    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        return Intrinsics.areEqual(this.oldItems.get(oldItemPosition), this.newItems.get(newItemPosition));
    }

    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        return this.oldItems.get(oldItemPosition).getViewType() == this.newItems.get(newItemPosition).getViewType();
    }

    public int getNewListSize() {
        return this.newItems.size();
    }

    public int getOldListSize() {
        return this.oldItems.size();
    }
}
