package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.FixedTipViewState;
import com.go.disney.disneycruise.common.view.FixedTipAreaView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FixedTipAreaViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "fixedTipAreaClickListener", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$FixedTipAreaClickListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$FixedTipAreaClickListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "FixedTipAreaClickListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FixedTipAreaViewDA implements DelegateAdapter<ViewHolder, FixedTipAreaViewRM> {
    private final FixedTipAreaClickListener fixedTipAreaClickListener;

    /* JADX INFO: compiled from: FixedTipAreaViewDA.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$FixedTipAreaClickListener;", "", "onFixedTipItemClick", "", "position", "", "fixedTipAreaViewRM", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface FixedTipAreaClickListener {
        void onFixedTipItemClick(int position, FixedTipAreaViewRM fixedTipAreaViewRM);
    }

    public FixedTipAreaViewDA(FixedTipAreaClickListener fixedTipAreaClickListener) {
        Intrinsics.checkNotNullParameter(fixedTipAreaClickListener, "fixedTipAreaClickListener");
        this.fixedTipAreaClickListener = fixedTipAreaClickListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(R$layout.fixed_tip_area_view_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, FixedTipAreaViewRM item) {
        if (holder != null) {
            holder.bind(item, this.fixedTipAreaClickListener);
        }
    }

    /* JADX INFO: compiled from: FixedTipAreaViewDA.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "fixedTipAreaViewRM", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "fixedTipAreaClickListener", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$FixedTipAreaClickListener;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nFixedTipAreaViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixedTipAreaViewDA.kt\ncom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
        }

        public final void bind(final FixedTipAreaViewRM fixedTipAreaViewRM, final FixedTipAreaClickListener fixedTipAreaClickListener) {
            FixedTipViewState fixedTipViewState;
            if (((RecyclerView.ViewHolder) this).itemView instanceof FixedTipAreaView) {
                if (fixedTipAreaViewRM != null && (fixedTipViewState = fixedTipAreaViewRM.getFixedTipViewState()) != null) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.FixedTipAreaView");
                    ((FixedTipAreaView) obj).render(fixedTipViewState);
                }
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.FixedTipAreaViewDA$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FixedTipAreaViewDA.ViewHolder.bind$lambda$1(fixedTipAreaClickListener, this, fixedTipAreaViewRM, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(FixedTipAreaClickListener fixedTipAreaClickListener, ViewHolder viewHolder, FixedTipAreaViewRM fixedTipAreaViewRM, View view) {
            if (fixedTipAreaClickListener != null) {
                fixedTipAreaClickListener.onFixedTipItemClick(viewHolder.getAdapterPosition(), fixedTipAreaViewRM);
            }
        }
    }
}
