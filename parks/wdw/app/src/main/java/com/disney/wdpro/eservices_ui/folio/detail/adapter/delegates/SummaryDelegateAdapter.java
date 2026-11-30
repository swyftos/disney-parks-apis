package com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.eservices_ui.folio.databinding.FolioTransactionSummaryBinding;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.SummaryViewModel;
import com.disney.wdpro.support.views.GlueTextView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/SummaryDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/SummaryDelegateAdapter$SummaryViewHolder;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/SummaryViewModel;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/SummaryDelegateAdapter$SummaryViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/SummaryDelegateAdapter$SummaryViewHolder;Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/SummaryViewModel;)V", "Landroid/content/Context;", "SummaryViewHolder", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SummaryDelegateAdapter implements c<SummaryViewHolder, SummaryViewModel> {

    @NotNull
    private final Context context;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/SummaryDelegateAdapter$SummaryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionSummaryBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/SummaryDelegateAdapter;Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionSummaryBinding;)V", "Landroid/view/View;", "totalChargesContainer", "Landroid/view/View;", "getTotalChargesContainer", "()Landroid/view/View;", "totalPaymentsContainer", "getTotalPaymentsContainer", "Landroidx/appcompat/widget/AppCompatTextView;", "totalCharges", "Landroidx/appcompat/widget/AppCompatTextView;", "getTotalCharges", "()Landroidx/appcompat/widget/AppCompatTextView;", "totalPayments", "getTotalPayments", "disclaimer", "getDisclaimer", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SummaryViewHolder extends RecyclerView.g0 {

        @NotNull
        private final AppCompatTextView disclaimer;
        final /* synthetic */ SummaryDelegateAdapter this$0;

        @NotNull
        private final AppCompatTextView totalCharges;

        @NotNull
        private final View totalChargesContainer;

        @NotNull
        private final AppCompatTextView totalPayments;

        @NotNull
        private final View totalPaymentsContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryViewHolder(@NotNull SummaryDelegateAdapter summaryDelegateAdapter, FolioTransactionSummaryBinding folioTransactionSummaryBinding) {
            super(folioTransactionSummaryBinding.getRoot());
            Intrinsics.checkNotNullParameter(folioTransactionSummaryBinding, "binding");
            this.this$0 = summaryDelegateAdapter;
            ConstraintLayout constraintLayout = folioTransactionSummaryBinding.folioTotalChargesLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "folioTotalChargesLayout");
            this.totalChargesContainer = constraintLayout;
            ConstraintLayout constraintLayout2 = folioTransactionSummaryBinding.folioTotalPaymentsLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "folioTotalPaymentsLayout");
            this.totalPaymentsContainer = constraintLayout2;
            GlueTextView glueTextView = folioTransactionSummaryBinding.folioTotalCharges;
            Intrinsics.checkNotNullExpressionValue(glueTextView, "folioTotalCharges");
            this.totalCharges = glueTextView;
            GlueTextView glueTextView2 = folioTransactionSummaryBinding.folioTotalPayments;
            Intrinsics.checkNotNullExpressionValue(glueTextView2, "folioTotalPayments");
            this.totalPayments = glueTextView2;
            GlueTextView glueTextView3 = folioTransactionSummaryBinding.folioDisclaimer;
            Intrinsics.checkNotNullExpressionValue(glueTextView3, "folioDisclaimer");
            this.disclaimer = glueTextView3;
        }

        @NotNull
        public final AppCompatTextView getDisclaimer() {
            return this.disclaimer;
        }

        @NotNull
        public final AppCompatTextView getTotalCharges() {
            return this.totalCharges;
        }

        @NotNull
        public final View getTotalChargesContainer() {
            return this.totalChargesContainer;
        }

        @NotNull
        public final AppCompatTextView getTotalPayments() {
            return this.totalPayments;
        }

        @NotNull
        public final View getTotalPaymentsContainer() {
            return this.totalPaymentsContainer;
        }
    }

    @Inject
    public SummaryDelegateAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SummaryViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FolioTransactionSummaryBinding folioTransactionSummaryBindingInflate = FolioTransactionSummaryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(folioTransactionSummaryBindingInflate, "inflate(...)");
        return new SummaryViewHolder(this, folioTransactionSummaryBindingInflate);
    }

    public void onBindViewHolder(@NotNull SummaryViewHolder holder, @NotNull SummaryViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getTotalCharges().setText(item.getTotalChargeAmount());
        holder.getTotalPayments().setText(item.getTotalPaymentAmount());
        holder.getTotalChargesContainer().setContentDescription(item.getTotalChargesContainerContentDescription());
        holder.getTotalPaymentsContainer().setContentDescription(item.getTotalPaymentsContainerContentDescription());
        if (item.hasTransactions()) {
            return;
        }
        holder.getDisclaimer().setPadding(0, 0, 0, (int) this.context.getResources().getDimension(R.dimen.margin_large));
    }
}
