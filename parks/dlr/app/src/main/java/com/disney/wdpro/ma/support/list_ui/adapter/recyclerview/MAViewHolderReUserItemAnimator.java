package com.disney.wdpro.ma.support.list_ui.adapter.recyclerview;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/recyclerview/MAViewHolderReUserItemAnimator;", "Landroidx/recyclerview/widget/g;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView$g0;", "viewHolder", "", "canReuseUpdatedViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;)Z", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAViewHolderReUserItemAnimator extends g {
    public boolean canReuseUpdatedViewHolder(@NotNull RecyclerView.g0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return true;
    }
}
