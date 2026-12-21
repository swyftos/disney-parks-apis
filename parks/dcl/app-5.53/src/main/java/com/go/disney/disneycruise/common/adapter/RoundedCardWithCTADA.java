package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template451;
import com.go.disney.disneycruise.common.view.RoundedCardWithCTAView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedCardWithCTADA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTADA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTADA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTARM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "roundedCardWithCTARM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RoundedCardWithCTADA implements DelegateAdapter<ViewHolder, RoundedCardWithCTARM> {
    private final DelegateClickEventListener listener;

    public RoundedCardWithCTADA(DelegateClickEventListener delegateClickEventListener) {
        Intrinsics.checkNotNullParameter(delegateClickEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = delegateClickEventListener;
    }

    public final DelegateClickEventListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.rounded_card_with_cta_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(ViewHolder holder, RoundedCardWithCTARM roundedCardWithCTARM) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(roundedCardWithCTARM);
    }

    /* JADX INFO: compiled from: RoundedCardWithCTADA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTADA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTADA;Landroid/view/View;)V", "bind", "", "roundedCardWithCTARM", "Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTARM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRoundedCardWithCTADA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCardWithCTADA.kt\ncom/go/disney/disneycruise/common/adapter/RoundedCardWithCTADA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ RoundedCardWithCTADA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RoundedCardWithCTADA roundedCardWithCTADA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = roundedCardWithCTADA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(RoundedCardWithCTARM roundedCardWithCTARM) throws NoWhenBranchMatchedException {
            if (roundedCardWithCTARM != null) {
                final RoundedCardWithCTADA roundedCardWithCTADA = this.this$0;
                if (((RecyclerView.ViewHolder) this).itemView instanceof RoundedCardWithCTAView) {
                    Template451 template451 = roundedCardWithCTARM.getTemplate451();
                    if (template451 != null) {
                        Object obj = ((RecyclerView.ViewHolder) this).itemView;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.RoundedCardWithCTAView");
                        ((RoundedCardWithCTAView) obj).render(template451);
                    }
                    Object obj2 = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.RoundedCardWithCTAView");
                    ((RoundedCardWithCTAView) obj2).setRoundedCardWithCTAListener(new RoundedCardWithCTAView.RoundedCardWithCTAListener() { // from class: com.go.disney.disneycruise.common.adapter.RoundedCardWithCTADA$ViewHolder$bind$1$2
                        @Override // com.go.disney.disneycruise.common.view.RoundedCardWithCTAView.RoundedCardWithCTAListener
                        public void onCardClicked(ActionEvent action) {
                            roundedCardWithCTADA.getListener().onClickEvent(1118, action);
                        }

                        @Override // com.go.disney.disneycruise.common.view.RoundedCardWithCTAView.RoundedCardWithCTAListener
                        public void onSecondaryButtonClicked(ActionEvent action) {
                            roundedCardWithCTADA.getListener().onClickEvent(1119, action);
                        }

                        @Override // com.go.disney.disneycruise.common.view.RoundedCardWithCTAView.RoundedCardWithCTAListener
                        public void onPrimaryButtonClicked(ActionEvent action) {
                            roundedCardWithCTADA.getListener().onClickEvent(1120, action);
                        }
                    });
                }
            }
        }
    }
}
