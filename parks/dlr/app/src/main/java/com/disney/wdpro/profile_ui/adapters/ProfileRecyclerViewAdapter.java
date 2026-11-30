package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", ARPlusLensActivity.VIEW_TYPE, "Landroidx/recyclerview/widget/RecyclerView$g0;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileRecyclerViewAdapter extends com.disney.wdpro.commons.adapter.e<g> {
    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            RecyclerView.g0 g0VarOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
            Intrinsics.checkNotNull(g0VarOnCreateViewHolder);
            return g0VarOnCreateViewHolder;
        } catch (IllegalStateException e) {
            e.getMessage();
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(viewType, parent);
            Intrinsics.checkNotNull(viewInflate);
            return new EmptyViewHolder(viewInflate);
        }
    }
}
