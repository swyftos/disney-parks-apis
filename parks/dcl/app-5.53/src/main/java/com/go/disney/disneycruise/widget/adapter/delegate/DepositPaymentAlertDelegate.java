package com.go.disney.disneycruise.widget.adapter.delegate;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentAlertSectionItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentAlertDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentAlertDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentAlertDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentAlertSectionItem;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DepositPaymentAlertDelegate implements Delegate<ViewHolder, DepositPaymentAlertSectionItem> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DepositPaymentAlertSectionItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DepositPaymentAlertDelegate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentAlertDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentAlertDelegate;Landroid/view/ViewGroup;)V", "icon", "Landroid/widget/TextView;", "note", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentAlertSectionItem;", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView icon;
        private final TextView note;
        final /* synthetic */ DepositPaymentAlertDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DepositPaymentAlertDelegate depositPaymentAlertDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_deposit_payment_alert, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = depositPaymentAlertDelegate;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.icon = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_note);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.note = (TextView) viewFindViewById2;
        }

        public final void bind$dcl_commons_release(DepositPaymentAlertSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.icon.setText(Html.fromHtml(item.getIcon()));
            this.note.setText(item.getShowTitle() ? item.getNote() : item.getAltTitle());
        }
    }
}
