package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tJ \u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n0\rR\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericFadeLayoutAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "layoutId", "", "<init>", "(I)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "(ILandroid/view/View$OnClickListener;)V", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter$GenericLayoutViewHolder;", "item", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenericFadeLayoutAdapter extends GenericLayoutAdapter<FadeRecyclerViewType> {
    public GenericFadeLayoutAdapter(int i) {
        super(i);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.GenericLayoutAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public GenericFadeLayoutAdapter(int i, @Nullable View.OnClickListener onClickListener) {
        super(i, onClickListener);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.GenericLayoutAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(GenericLayoutAdapter.GenericLayoutViewHolder genericLayoutViewHolder, com.disney.wdpro.commons.adapter.g gVar) {
        onBindViewHolder((GenericLayoutAdapter<?>.GenericLayoutViewHolder) genericLayoutViewHolder, (FadeRecyclerViewType) gVar);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.GenericLayoutAdapter
    public void onBindViewHolder(@NotNull GenericLayoutAdapter<?>.GenericLayoutViewHolder holder, @NotNull FadeRecyclerViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBindViewHolder(holder, item);
        holder.changeFade(item.getFade());
    }
}
