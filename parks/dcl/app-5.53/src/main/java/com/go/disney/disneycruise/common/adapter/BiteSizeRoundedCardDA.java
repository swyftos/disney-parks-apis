package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.view.BiteSizeRoundedCardView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiteSizeRoundedCardDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004:\u0001\u0016B\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardRM;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardDA$ViewHolder;", "holder", "biteSizeRoundedCardRM", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardDA$ViewHolder;Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardRM;)V", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "setListener", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class BiteSizeRoundedCardDA implements DelegateAdapter<ViewHolder, BiteSizeRoundedCardRM>, Delegate<ViewHolder, BiteSizeRoundedCardRM> {
    private DelegateClickEventListener listener;

    /* JADX WARN: Illegal instructions before constructor call */
    public BiteSizeRoundedCardDA() {
        DelegateClickEventListener delegateClickEventListener = null;
        this(delegateClickEventListener, 1, delegateClickEventListener);
    }

    public BiteSizeRoundedCardDA(DelegateClickEventListener delegateClickEventListener) {
        this.listener = delegateClickEventListener;
    }

    public /* synthetic */ BiteSizeRoundedCardDA(DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateClickEventListener);
    }

    public final DelegateClickEventListener getListener() {
        return this.listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.bite_size_rounded_card_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, BiteSizeRoundedCardRM biteSizeRoundedCardRM) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(biteSizeRoundedCardRM);
    }

    /* JADX INFO: compiled from: BiteSizeRoundedCardDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardDA;Landroid/view/View;)V", "bind", "", "biteSizeRoundedCardRM", "Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ BiteSizeRoundedCardDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(BiteSizeRoundedCardDA biteSizeRoundedCardDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = biteSizeRoundedCardDA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(BiteSizeRoundedCardRM biteSizeRoundedCardRM) throws NoWhenBranchMatchedException {
            if (((RecyclerView.ViewHolder) this).itemView instanceof BiteSizeRoundedCardView) {
                if ((biteSizeRoundedCardRM != null ? biteSizeRoundedCardRM.getTemplate452() : null) != null) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    BiteSizeRoundedCardDA biteSizeRoundedCardDA = this.this$0;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.BiteSizeRoundedCardView");
                    BiteSizeRoundedCardView biteSizeRoundedCardView = (BiteSizeRoundedCardView) obj;
                    biteSizeRoundedCardView.render(biteSizeRoundedCardRM.getTemplate452());
                    DelegateClickEventListener listener = biteSizeRoundedCardDA.getListener();
                    if (listener != null) {
                        biteSizeRoundedCardView.setCtaClickListener(listener, biteSizeRoundedCardRM.getTemplate452());
                    }
                }
            }
        }
    }
}
