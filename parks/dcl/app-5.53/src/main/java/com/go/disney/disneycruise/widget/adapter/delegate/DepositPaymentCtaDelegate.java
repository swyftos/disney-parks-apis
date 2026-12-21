package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCtaSectionItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentCtaDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCtaSectionItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate$DepositPaymentCtaListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate$DepositPaymentCtaListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "DepositPaymentCtaListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DepositPaymentCtaDelegate implements Delegate<ViewHolder, DepositPaymentCtaSectionItem> {
    private final DepositPaymentCtaListener listener;

    /* JADX INFO: compiled from: DepositPaymentCtaDelegate.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate$DepositPaymentCtaListener;", "", "onDepositPaymentCtaClicked", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DepositPaymentCtaListener {
        void onDepositPaymentCtaClicked();
    }

    public DepositPaymentCtaDelegate(DepositPaymentCtaListener depositPaymentCtaListener) {
        Intrinsics.checkNotNullParameter(depositPaymentCtaListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = depositPaymentCtaListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DepositPaymentCtaSectionItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DepositPaymentCtaDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate;Landroid/view/ViewGroup;)V", "depositPaymentCta", "Landroid/widget/Button;", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCtaSectionItem;", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final Button depositPaymentCta;
        final /* synthetic */ DepositPaymentCtaDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DepositPaymentCtaDelegate depositPaymentCtaDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_deposit_payment_cta, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = depositPaymentCtaDelegate;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.depositPaymentCta = (Button) viewFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(DepositPaymentCtaDelegate depositPaymentCtaDelegate, View view) {
            depositPaymentCtaDelegate.listener.onDepositPaymentCtaClicked();
        }

        public final void bind$dcl_commons_release(DepositPaymentCtaSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Button button = this.depositPaymentCta;
            final DepositPaymentCtaDelegate depositPaymentCtaDelegate = this.this$0;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCtaDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DepositPaymentCtaDelegate.ViewHolder.bind$lambda$0(depositPaymentCtaDelegate, view);
                }
            });
            this.depositPaymentCta.setText(item.getCtaText());
            this.depositPaymentCta.setEnabled(item.getEnabled());
        }
    }
}
