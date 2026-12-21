package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.view.SquaredCardWithCTAs;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SquaredCardWithCTAsDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u000fB\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/SquaredCardWithCTAsDA;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/common/adapter/SquaredCardWithCTAsDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/SquaredCardWithCTAsRM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "squaredCardWithCTAsRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SquaredCardWithCTAsDA implements Delegate<ViewHolder, SquaredCardWithCTAsRM> {
    private final DelegateClickEventListener delegateClickEventListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public SquaredCardWithCTAsDA() {
        DelegateClickEventListener delegateClickEventListener = null;
        this(delegateClickEventListener, 1, delegateClickEventListener);
    }

    public SquaredCardWithCTAsDA(DelegateClickEventListener delegateClickEventListener) {
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public /* synthetic */ SquaredCardWithCTAsDA(DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateClickEventListener);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_square_card_with_cta, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, SquaredCardWithCTAsRM squaredCardWithCTAsRM) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind$dcl_commons_release(squaredCardWithCTAsRM);
    }

    /* JADX INFO: compiled from: SquaredCardWithCTAsDA.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/SquaredCardWithCTAsDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/SquaredCardWithCTAsDA;Landroid/view/View;)V", "bind", "", "squaredCardWithCTAsRM", "Lcom/go/disney/disneycruise/common/adapter/SquaredCardWithCTAsRM;", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ SquaredCardWithCTAsDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SquaredCardWithCTAsDA squaredCardWithCTAsDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = squaredCardWithCTAsDA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, com.go.disney.disneycruise.common.view.SquaredCardWithCTAs] */
        public final void bind$dcl_commons_release(SquaredCardWithCTAsRM squaredCardWithCTAsRM) throws NoWhenBranchMatchedException {
            if (((RecyclerView.ViewHolder) this).itemView instanceof SquaredCardWithCTAs) {
                if ((squaredCardWithCTAsRM != null ? squaredCardWithCTAsRM.getTemplate() : null) != null) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.SquaredCardWithCTAs");
                    ?? r0 = (SquaredCardWithCTAs) obj;
                    SquaredCardWithCTAsDA squaredCardWithCTAsDA = this.this$0;
                    r0.render(squaredCardWithCTAsRM.getTemplate());
                    r0.setTag(squaredCardWithCTAsRM.getTemplate().getState());
                    DelegateClickEventListener delegateClickEventListener = squaredCardWithCTAsDA.delegateClickEventListener;
                    if (delegateClickEventListener != null) {
                        r0.setCtaClickListener(delegateClickEventListener, squaredCardWithCTAsRM.getTemplate());
                    }
                }
            }
        }
    }
}
