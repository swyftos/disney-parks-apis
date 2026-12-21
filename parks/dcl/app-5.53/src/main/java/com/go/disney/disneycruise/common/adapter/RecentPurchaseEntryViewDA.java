package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RecentPurchasesModel;
import com.go.disney.disneycruise.common.view.RecentPurchaseEntryView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentPurchaseEntryViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0016\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0001:\u0002\u0015\u0016B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewRM;", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$PurchaseEntryListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$PurchaseEntryListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$ViewHolder;", "holder", "recentPurchaseEntryViewRM", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$ViewHolder;Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewRM;)V", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$PurchaseEntryListener;", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$PurchaseEntryListener;", "setListener", "ViewHolder", "PurchaseEntryListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RecentPurchaseEntryViewDA implements DelegateAdapter<ViewHolder, RecentPurchaseEntryViewRM<?>> {
    private PurchaseEntryListener listener;

    /* JADX INFO: compiled from: RecentPurchaseEntryViewDA.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$PurchaseEntryListener;", "", "onPurchaseItemClicked", "", "item", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface PurchaseEntryListener {
        void onPurchaseItemClicked(RecentPurchaseEntryViewRM<?> item);
    }

    public RecentPurchaseEntryViewDA(PurchaseEntryListener purchaseEntryListener) {
        Intrinsics.checkNotNullParameter(purchaseEntryListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = purchaseEntryListener;
    }

    public final PurchaseEntryListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_recent_purchase_entry_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, RecentPurchaseEntryViewRM<?> recentPurchaseEntryViewRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(recentPurchaseEntryViewRM);
    }

    /* JADX INFO: compiled from: RecentPurchaseEntryViewDA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rR\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA;Landroid/view/View;)V", "recentTransactionEntryView", "Lcom/go/disney/disneycruise/common/view/RecentPurchaseEntryView;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/RecentPurchaseEntryView;", "bind", "", "recentPurchaseEntryViewRM", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final RecentPurchaseEntryView recentTransactionEntryView;
        final /* synthetic */ RecentPurchaseEntryViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RecentPurchaseEntryViewDA recentPurchaseEntryViewDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = recentPurchaseEntryViewDA;
            this.recentTransactionEntryView = (RecentPurchaseEntryView) view.findViewById(R$id.recentTransactionEntryView);
        }

        public final void bind(final RecentPurchaseEntryViewRM<?> recentPurchaseEntryViewRM) {
            if (((RecyclerView.ViewHolder) this).itemView instanceof RecentPurchaseEntryView) {
                if ((recentPurchaseEntryViewRM != null ? recentPurchaseEntryViewRM.getRecentPurchasesViewState() : null) instanceof RecentPurchasesModel) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.RecentPurchaseEntryView");
                    ((RecentPurchaseEntryView) obj).render(recentPurchaseEntryViewRM.getRecentPurchasesViewState());
                    CardView cardView = this.recentTransactionEntryView;
                    final RecentPurchaseEntryViewDA recentPurchaseEntryViewDA = this.this$0;
                    cardView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewDA$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RecentPurchaseEntryViewDA.ViewHolder.bind$lambda$1$lambda$0(recentPurchaseEntryViewDA, recentPurchaseEntryViewRM, view);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1$lambda$0(RecentPurchaseEntryViewDA recentPurchaseEntryViewDA, RecentPurchaseEntryViewRM recentPurchaseEntryViewRM, View view) {
            recentPurchaseEntryViewDA.getListener().onPurchaseItemClicked(recentPurchaseEntryViewRM);
        }
    }
}
