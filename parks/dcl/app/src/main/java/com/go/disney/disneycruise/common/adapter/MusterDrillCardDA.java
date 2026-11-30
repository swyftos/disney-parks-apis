package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.view.MusterDrillCardView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: MusterDrillCardDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "musterDrillCardRM", "ViewHolder", "OnMusterCardClickListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterDrillCardDA implements DelegateAdapter<ViewHolder, MusterDrillCardRM> {
    private final OnMusterCardClickListener listener;

    /* JADX INFO: compiled from: MusterDrillCardDA.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$OnMusterCardClickListener;", "", "onMusterCardClicked", "", "action", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onMusterCardButtonClicked", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnMusterCardClickListener {
        void onMusterCardButtonClicked(ActionEvent action);

        void onMusterCardClicked(ActionEvent action);
    }

    public MusterDrillCardDA(OnMusterCardClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final OnMusterCardClickListener getListener() {
        return this.listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.muster_drill_card_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, MusterDrillCardRM musterDrillCardRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(musterDrillCardRM);
    }

    /* JADX INFO: compiled from: MusterDrillCardDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardDA;Landroid/view/View;)V", Bind.ELEMENT, "", "musterDrillCardRM", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MusterDrillCardDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MusterDrillCardDA musterDrillCardDA, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = musterDrillCardDA;
        }

        public final void bind(MusterDrillCardRM musterDrillCardRM) {
            if (musterDrillCardRM != null) {
                final MusterDrillCardDA musterDrillCardDA = this.this$0;
                View view = this.itemView;
                if (view instanceof MusterDrillCardView) {
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.MusterDrillCardView");
                    ((MusterDrillCardView) view).render(musterDrillCardRM.getMusterDrillCardViewState());
                    View view2 = this.itemView;
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.MusterDrillCardView");
                    ((MusterDrillCardView) view2).setMusterDrillListener(new MusterDrillCardView.MusterDrillListener() { // from class: com.go.disney.disneycruise.common.adapter.MusterDrillCardDA$ViewHolder$bind$1$1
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
