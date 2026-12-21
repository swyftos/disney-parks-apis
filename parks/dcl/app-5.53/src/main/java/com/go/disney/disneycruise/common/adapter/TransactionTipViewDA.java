package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.TransactionTipView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransactionTipViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$TransactionTipViewListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$TransactionTipViewListener;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$TransactionTipViewListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "TransactionTipViewListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TransactionTipViewDA implements DelegateAdapter<ViewHolder, TransactionTipViewRM> {
    private final TransactionTipViewListener listener;

    /* JADX INFO: compiled from: TransactionTipViewDA.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$TransactionTipViewListener;", "", "onAddOrModifyTipClicked", "", "onConfirmTipClicked", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface TransactionTipViewListener {
        void onAddOrModifyTipClicked();

        void onConfirmTipClicked();
    }

    public TransactionTipViewDA(TransactionTipViewListener transactionTipViewListener) {
        Intrinsics.checkNotNullParameter(transactionTipViewListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = transactionTipViewListener;
    }

    public final TransactionTipViewListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, TransactionTipViewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: TransactionTipViewDA.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA;Landroid/view/ViewGroup;)V", "transactionTipView", "Lcom/go/disney/disneycruise/common/view/TransactionTipView;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/TransactionTipView;", "bind", "", "item", "Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewRM;", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ TransactionTipViewDA this$0;
        private final TransactionTipView transactionTipView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TransactionTipViewDA transactionTipViewDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.layout_transaction_tip_view, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = transactionTipViewDA;
            this.transactionTipView = (TransactionTipView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.transactionTipView);
        }

        public final void bind$dcl_commons_release(TransactionTipViewRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TransactionTipView transactionTipView = this.transactionTipView;
            final TransactionTipViewDA transactionTipViewDA = this.this$0;
            transactionTipView.setTipButtonText(item.getTipButtonText());
            transactionTipView.setConfirmButtonText(item.getConfirmButtonText());
            transactionTipView.setTransactionDisclaimerText(item.getDisclaimerText());
            transactionTipView.setOnConfirmButtonListener(new Function0() { // from class: com.go.disney.disneycruise.common.adapter.TransactionTipViewDA$ViewHolder$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return TransactionTipViewDA.ViewHolder.bind$lambda$2$lambda$0(transactionTipViewDA);
                }
            });
            transactionTipView.setOnTipButtonListener(new Function0() { // from class: com.go.disney.disneycruise.common.adapter.TransactionTipViewDA$ViewHolder$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return TransactionTipViewDA.ViewHolder.bind$lambda$2$lambda$1(transactionTipViewDA);
                }
            });
            transactionTipView.setConfirmButtonEnabled(item.getIsConfirmButtonEnabled());
            transactionTipView.setTipButtonContentDescription(item.getTipButtonContentDescription());
            transactionTipView.setExpiryDisclaimerContentDescription(item.getExpiryDisclaimerContentDescription());
            transactionTipView.setConfirmButtonContentDescription(item.getConfirmButtonContentDescription());
            transactionTipView.setTipButtonAccessibilityFocus(item.getIsTipButtonFocusedForAccessibility());
            transactionTipView.setConfirmButtonAccessibilityFocus(item.getIsConfirmButtonFocusedForAccessibility());
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                int iIntValue = marginTop.intValue();
                View view = ((RecyclerView.ViewHolder) this).itemView;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(iIntValue);
                view.setLayoutParams(marginLayoutParams);
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue2 = marginBottom.intValue();
                View view2 = ((RecyclerView.ViewHolder) this).itemView;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(iIntValue2);
                view2.setLayoutParams(marginLayoutParams2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$2$lambda$0(TransactionTipViewDA transactionTipViewDA) {
            transactionTipViewDA.getListener().onConfirmTipClicked();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$2$lambda$1(TransactionTipViewDA transactionTipViewDA) {
            transactionTipViewDA.getListener().onAddOrModifyTipClicked();
            return Unit.INSTANCE;
        }
    }
}
