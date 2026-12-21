package com.go.disney.disneycruise.halfstack.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.halfstack.adapter.items.DefaultHalfStackItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultHalfStackDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/delegates/DefaultHalfStackDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/DefaultHalfStackDelegateAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/halfstack/adapter/items/DefaultHalfStackItem;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/halfstack/adapter/delegates/DefaultHalfStackDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/DefaultHalfStackDelegateAdapter$ViewHolder;Lcom/go/disney/disneycruise/halfstack/adapter/items/DefaultHalfStackItem;)V", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "getListener", "()Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DefaultHalfStackDelegateAdapter implements DelegateAdapter<ViewHolder, DefaultHalfStackItem> {
    private final HalfStackListener listener;

    public DefaultHalfStackDelegateAdapter(HalfStackListener halfStackListener) {
        Intrinsics.checkNotNullParameter(halfStackListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = halfStackListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent, this.listener);
    }

    public void onBindViewHolder(ViewHolder holder, DefaultHalfStackItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ((TextView) ((RecyclerView.ViewHolder) holder).itemView.findViewById(R$id.titleText)).setText(item.getText());
    }

    /* JADX INFO: compiled from: DefaultHalfStackDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/delegates/DefaultHalfStackDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/ViewGroup;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "<init>", "(Landroid/view/ViewGroup;Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewGroup viewGroup, final HalfStackListener halfStackListener) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.general_half_stack_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            Intrinsics.checkNotNullParameter(halfStackListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.halfstack.adapter.delegates.DefaultHalfStackDelegateAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DefaultHalfStackDelegateAdapter.ViewHolder._init_$lambda$0(this.f$0, halfStackListener, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ViewHolder viewHolder, HalfStackListener halfStackListener, View view) {
            if (viewHolder.getAdapterPosition() != -1) {
                HalfStackListener.onItemClicked$default(halfStackListener, null, 1, null);
            }
        }
    }
}
