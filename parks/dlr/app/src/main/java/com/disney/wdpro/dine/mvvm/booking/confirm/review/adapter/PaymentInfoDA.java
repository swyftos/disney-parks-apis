package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiPaymentInfoRecyclerItemBinding;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.squareup.picasso.v;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "getActionsListener", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentInfoDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, PaymentInfoRecyclerModel> {
    public static final int VIEW_TYPE = 104;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "", "onViewGuestPolicies", "", "onPaymentViewAttached", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onPaymentViewAttached();

        void onViewGuestPolicies();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiPaymentInfoRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA;Landroid/view/ViewGroup;)V", "paymentTitle", "Landroid/widget/TextView;", "getPaymentTitle$dine_ui_release", "()Landroid/widget/TextView;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPaymentInfoDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentInfoDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,79:1\n20#2:80\n*S KotlinDebug\n*F\n+ 1 PaymentInfoDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ViewHolder\n*L\n36#1:80\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiPaymentInfoRecyclerItemBinding> {

        @NotNull
        private final TextView paymentTitle;
        final /* synthetic */ PaymentInfoDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final PaymentInfoDA paymentInfoDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = paymentInfoDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiPaymentInfoRecyclerItemBinding dineUiPaymentInfoRecyclerItemBindingInflate = DineUiPaymentInfoRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiPaymentInfoRecyclerItemBindingInflate, "create(...)");
            super(dineUiPaymentInfoRecyclerItemBindingInflate);
            TextView textView = getBinding().dinePaymentTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "dinePaymentTitle");
            this.paymentTitle = textView;
            Context context = getBinding().getRoot().getContext();
            DineViewUtils.buildCreditCardPoliciesLink(getBinding().tvGuestPoliciesLink, context, paymentInfoDA.getActionsListener());
            if (com.disney.wdpro.support.util.b.r(context).u()) {
                getBinding().tvGuestPoliciesLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaymentInfoDA.ViewHolder._init_$lambda$0(paymentInfoDA, view);
                    }
                });
            }
            getBinding().getRoot().postDelayed(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.d
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentInfoDA.ViewHolder._init_$lambda$1(paymentInfoDA);
                }
            }, 100L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(PaymentInfoDA paymentInfoDA, View view) {
            paymentInfoDA.getActionsListener().onViewGuestPolicies();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(PaymentInfoDA paymentInfoDA) {
            paymentInfoDA.getActionsListener().onPaymentViewAttached();
        }

        public final void bind$dine_ui_release(@NotNull PaymentInfoRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Boolean isPrepaymentRequired = item.getIsPrepaymentRequired();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(isPrepaymentRequired, bool)) {
                TextView textView = this.paymentTitle;
                Context context = getBinding().getRoot().getContext();
                textView.setText(context != null ? context.getString(R.string.dine_dpay_payment_methods_header) : null);
                AppCompatTextView appCompatTextView = getBinding().tvGuestPoliciesLink;
                Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvGuestPoliciesLink");
                ViewExtensionsKt.setAsGone(appCompatTextView);
                LinearLayout linearLayout = getBinding().modsViewPaymentInfoPopulated;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "modsViewPaymentInfoPopulated");
                ViewExtensionsKt.setAsGone(linearLayout);
                return;
            }
            TextView textView2 = this.paymentTitle;
            Context context2 = getBinding().getRoot().getContext();
            textView2.setText(context2 != null ? context2.getString(R.string.dine_credit_card_guarantee_required) : null);
            AppCompatTextView appCompatTextView2 = getBinding().tvGuestPoliciesLink;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "tvGuestPoliciesLink");
            ViewExtensionsKt.setAsVisible(appCompatTextView2);
            if (!Intrinsics.areEqual(item.getIsModsFlow(), bool)) {
                LinearLayout linearLayout2 = getBinding().modsViewPaymentInfoPopulated;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "modsViewPaymentInfoPopulated");
                ViewExtensionsKt.setAsGone(linearLayout2);
                return;
            }
            LinearLayout linearLayout3 = getBinding().modsViewPaymentInfoPopulated;
            Intrinsics.checkNotNullExpressionValue(linearLayout3, "modsViewPaymentInfoPopulated");
            ViewExtensionsKt.setAsVisible(linearLayout3);
            getBinding().txtCreditCard.setText(item.getCardEntryText());
            String cardImageUrl = item.getCardImageUrl();
            if (cardImageUrl == null || cardImageUrl.length() == 0) {
                getBinding().imageCreditCard.setImageResource(0);
            } else {
                v.h().l(item.getCardImageUrl()).j(getBinding().imageCreditCard);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: getPaymentTitle$dine_ui_release, reason: from getter */
        public final TextView getPaymentTitle() {
            return this.paymentTitle;
        }
    }

    @Inject
    public PaymentInfoDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @NotNull
    public final ActionsListener getActionsListener() {
        return this.actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PaymentInfoRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
