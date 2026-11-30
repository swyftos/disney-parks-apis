package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DineHistoryLastUpdatedBinding;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryLastUpdatedViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/LastUpdatedDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/LastUpdatedDelegateAdapter$LastUpdatedViewHolder;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryLastUpdatedViewModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/LastUpdatedDelegateAdapter$LastUpdatedViewHolder;", "holder", "viewModel", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/LastUpdatedDelegateAdapter$LastUpdatedViewHolder;Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryLastUpdatedViewModel;)V", "LastUpdatedViewHolder", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LastUpdatedDelegateAdapter implements c<LastUpdatedViewHolder, DineHistoryLastUpdatedViewModel> {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/LastUpdatedDelegateAdapter$LastUpdatedViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DineHistoryLastUpdatedBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/LastUpdatedDelegateAdapter;Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DineHistoryLastUpdatedBinding;)V", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryLastUpdatedViewModel;", "viewModel", "", "bind", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryLastUpdatedViewModel;)V", "Landroidx/appcompat/widget/AppCompatTextView;", "lastUpdated", "Landroidx/appcompat/widget/AppCompatTextView;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class LastUpdatedViewHolder extends RecyclerView.g0 {

        @NotNull
        private final AppCompatTextView lastUpdated;
        final /* synthetic */ LastUpdatedDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LastUpdatedViewHolder(@NotNull LastUpdatedDelegateAdapter lastUpdatedDelegateAdapter, DineHistoryLastUpdatedBinding dineHistoryLastUpdatedBinding) {
            super(dineHistoryLastUpdatedBinding.getRoot());
            Intrinsics.checkNotNullParameter(dineHistoryLastUpdatedBinding, "binding");
            this.this$0 = lastUpdatedDelegateAdapter;
            AppCompatTextView appCompatTextView = dineHistoryLastUpdatedBinding.diningPlanHistoryLastUpdated;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "diningPlanHistoryLastUpdated");
            this.lastUpdated = appCompatTextView;
        }

        public final void bind(@NotNull DineHistoryLastUpdatedViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.lastUpdated.setText(viewModel.getLastUpdated());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LastUpdatedViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineHistoryLastUpdatedBinding dineHistoryLastUpdatedBindingInflate = DineHistoryLastUpdatedBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineHistoryLastUpdatedBindingInflate, "inflate(...)");
        return new LastUpdatedViewHolder(this, dineHistoryLastUpdatedBindingInflate);
    }

    public void onBindViewHolder(@NotNull LastUpdatedViewHolder holder, @NotNull DineHistoryLastUpdatedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        holder.bind(viewModel);
    }
}
