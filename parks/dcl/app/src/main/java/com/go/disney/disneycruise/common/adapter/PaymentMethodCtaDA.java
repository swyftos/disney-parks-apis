package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.view.PaymentMethodCtaView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: PaymentMethodCtaDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaRM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentMethodCtaDA implements DelegateAdapter<ViewHolder, PaymentMethodCtaRM> {
    private final DelegateClickEventListener delegateClickEventListener;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentMethodCtaDA() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PaymentMethodCtaDA(DelegateClickEventListener delegateClickEventListener) {
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public /* synthetic */ PaymentMethodCtaDA(DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateClickEventListener);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, PaymentMethodCtaRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_payment_method_cta_view, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: compiled from: PaymentMethodCtaDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaDA;Landroid/view/View;)V", Bind.ELEMENT, "", "paymentMethodCtaRM", "Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ PaymentMethodCtaDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PaymentMethodCtaDA paymentMethodCtaDA, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = paymentMethodCtaDA;
        }

        public final void bind(final PaymentMethodCtaRM paymentMethodCtaRM) {
            AssemblyButtonModel cardInfo;
            AssemblyButtonModel cardInfo2;
            View view = this.itemView;
            if (view instanceof PaymentMethodCtaView) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.PaymentMethodCtaView");
                String alt = null;
                ((PaymentMethodCtaView) view).setCardInfoText((paymentMethodCtaRM == null || (cardInfo2 = paymentMethodCtaRM.getCardInfo()) == null) ? null : cardInfo2.getLabel());
                View view2 = this.itemView;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.PaymentMethodCtaView");
                ((PaymentMethodCtaView) view2).setCardInfoMediaUrl(paymentMethodCtaRM != null ? paymentMethodCtaRM.getCardInfoMediaUrl() : null);
                View view3 = this.itemView;
                if (paymentMethodCtaRM != null && (cardInfo = paymentMethodCtaRM.getCardInfo()) != null) {
                    alt = cardInfo.getAlt();
                }
                view3.setContentDescription(alt);
                View view4 = this.itemView;
                final PaymentMethodCtaDA paymentMethodCtaDA = this.this$0;
                view4.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.PaymentMethodCtaDA$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        PaymentMethodCtaDA.ViewHolder.bind$lambda$0(paymentMethodCtaDA, paymentMethodCtaRM, view5);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(PaymentMethodCtaDA paymentMethodCtaDA, PaymentMethodCtaRM paymentMethodCtaRM, View view) {
            DelegateClickEventListener delegateClickEventListener = paymentMethodCtaDA.delegateClickEventListener;
            if (delegateClickEventListener != null) {
                delegateClickEventListener.onClickEvent(1106, paymentMethodCtaRM != null ? paymentMethodCtaRM.getCardInfo() : null);
            }
        }
    }
}
