package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0016\u0012\f\u0012\n0\u0004R\u0006\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bJ!\u0010\u000e\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0010\u001a\n0\u0004R\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter;", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter$GenericLayoutViewHolder;", "", "layoutId", "<init>", "(I)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(ILandroid/view/View$OnClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter$GenericLayoutViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter$GenericLayoutViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "I", "onClickListener", "Landroid/view/View$OnClickListener;", "GenericLayoutViewHolder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class GenericLayoutAdapter<T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.c<GenericLayoutAdapter<?>.GenericLayoutViewHolder, T> {
    private final int layoutId;

    @Nullable
    private View.OnClickListener onClickListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter$GenericLayoutViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/GenericLayoutAdapter;Landroid/view/ViewGroup;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GenericLayoutViewHolder extends FadeViewHolder {
        final /* synthetic */ GenericLayoutAdapter<T> this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public GenericLayoutViewHolder(@NotNull GenericLayoutAdapter genericLayoutAdapter, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = genericLayoutAdapter;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(genericLayoutAdapter.layoutId, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            super(viewInflate);
            if (genericLayoutAdapter.onClickListener != null) {
                ((RecyclerView.g0) this).itemView.setOnClickListener(genericLayoutAdapter.onClickListener);
            }
        }
    }

    public GenericLayoutAdapter(int i) {
        this.layoutId = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // 
    public void onBindViewHolder(@NotNull GenericLayoutAdapter<?>.GenericLayoutViewHolder holder, @NotNull T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @NotNull
    public GenericLayoutAdapter<T>.GenericLayoutViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new GenericLayoutViewHolder(this, parent);
    }

    public GenericLayoutAdapter(int i, @Nullable View.OnClickListener onClickListener) {
        this.layoutId = i;
        this.onClickListener = onClickListener;
    }
}
