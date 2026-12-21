package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.view.MusterDrillCardView;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillCardDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "musterDrillCardRM", "ViewHolder", "OnMusterCardClickListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MusterDrillCardDA implements DelegateAdapter<ViewHolder, MusterDrillCardRM> {
    private final OnMusterCardClickListener listener;

    /* JADX INFO: compiled from: MusterDrillCardDA.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;", "", "onMusterCardClicked", "", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onMusterCardButtonClicked", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnMusterCardClickListener {
        void onMusterCardButtonClicked(ActionEvent action);

        void onMusterCardClicked(ActionEvent action);
    }

    public MusterDrillCardDA(OnMusterCardClickListener onMusterCardClickListener) {
        Intrinsics.checkNotNullParameter(onMusterCardClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = onMusterCardClickListener;
    }

    public final OnMusterCardClickListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.muster_drill_card_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(ViewHolder holder, MusterDrillCardRM musterDrillCardRM) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(musterDrillCardRM);
    }

    /* JADX INFO: compiled from: MusterDrillCardDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA;Landroid/view/View;)V", "bind", "", "musterDrillCardRM", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MusterDrillCardDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MusterDrillCardDA musterDrillCardDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = musterDrillCardDA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(MusterDrillCardRM musterDrillCardRM) throws NoWhenBranchMatchedException {
            if (musterDrillCardRM != null) {
                final MusterDrillCardDA musterDrillCardDA = this.this$0;
                Object obj = ((RecyclerView.ViewHolder) this).itemView;
                if (obj instanceof MusterDrillCardView) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.MusterDrillCardView");
                    ((MusterDrillCardView) obj).render(musterDrillCardRM.getMusterDrillCardViewState());
                    Object obj2 = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.MusterDrillCardView");
                    ((MusterDrillCardView) obj2).setMusterDrillListener(new MusterDrillCardView.MusterDrillListener() { // from class: com.go.disney.disneycruise.common.adapter.MusterDrillCardDA$ViewHolder$bind$1$1
                        @Override // com.go.disney.disneycruise.common.view.MusterDrillCardView.MusterDrillListener
                        public void onCardClicked(ActionEvent action) {
                            musterDrillCardDA.getListener().onMusterCardClicked(action);
                        }

                        @Override // com.go.disney.disneycruise.common.view.MusterDrillCardView.MusterDrillListener
                        public void onRoundedButtonClicked(ActionEvent action) {
                            musterDrillCardDA.getListener().onMusterCardButtonClicked(action);
                        }
                    });
                }
            }
        }
    }
}
