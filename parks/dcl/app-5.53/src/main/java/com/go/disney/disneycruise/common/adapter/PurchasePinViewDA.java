package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.view.PurchasePinView;
import com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchasePinViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewRM;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewDA$ViewHolder;", "holder", "purchasePinViewRM", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewDA$ViewHolder;Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewRM;)V", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "getListener", "()Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "setListener", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PurchasePinViewDA implements DelegateAdapter<ViewHolder, PurchasePinViewRM> {
    private HalfStackListener listener;

    /* JADX WARN: Illegal instructions before constructor call */
    public PurchasePinViewDA() {
        HalfStackListener halfStackListener = null;
        this(halfStackListener, 1, halfStackListener);
    }

    public PurchasePinViewDA(HalfStackListener halfStackListener) {
        this.listener = halfStackListener;
    }

    public /* synthetic */ PurchasePinViewDA(HalfStackListener halfStackListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : halfStackListener);
    }

    public final HalfStackListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_common_purchase_pin_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(ViewHolder holder, PurchasePinViewRM purchasePinViewRM) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(purchasePinViewRM);
    }

    /* JADX INFO: compiled from: PurchasePinViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewDA;Landroid/view/View;)V", "bind", "", "purchasePinViewRM", "Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ PurchasePinViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PurchasePinViewDA purchasePinViewDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = purchasePinViewDA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(final PurchasePinViewRM purchasePinViewRM) throws NoWhenBranchMatchedException {
            if (((RecyclerView.ViewHolder) this).itemView instanceof PurchasePinView) {
                if ((purchasePinViewRM != null ? purchasePinViewRM.getPurchasePinViewState() : null) != null) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.PurchasePinView");
                    PurchasePinView purchasePinView = (PurchasePinView) obj;
                    PurchasePinViewDA purchasePinViewDA = this.this$0;
                    purchasePinView.render(purchasePinViewRM.getPurchasePinViewState());
                    final HalfStackListener listener = purchasePinViewDA.getListener();
                    if (listener != null) {
                        purchasePinView.setPurchasePinListener(listener);
                        purchasePinView.setOnHelpClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.PurchasePinViewDA$ViewHolder$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                PurchasePinViewDA.ViewHolder.bind$lambda$4$lambda$3$lambda$2(listener, purchasePinViewRM, view);
                            }
                        });
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$4$lambda$3$lambda$2(HalfStackListener halfStackListener, PurchasePinViewRM purchasePinViewRM, View view) {
            if (halfStackListener instanceof GratuityHalfStackListener) {
                String helpUrl = purchasePinViewRM.getHelpUrl();
                if (helpUrl != null) {
                    ((GratuityHalfStackListener) halfStackListener).onHelpClicked(helpUrl);
                    return;
                }
                return;
            }
            AssemblyButtonModel helpActionButton = purchasePinViewRM.getHelpActionButton();
            if (helpActionButton != null) {
                halfStackListener.onItemClicked(helpActionButton);
            }
        }
    }
}
