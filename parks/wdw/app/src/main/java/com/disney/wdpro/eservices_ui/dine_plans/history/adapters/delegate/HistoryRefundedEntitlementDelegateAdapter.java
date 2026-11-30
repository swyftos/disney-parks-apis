package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Coupon;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetailsKt;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DineHistoryRefundedContainerBinding;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DiningPlanHistoryItemBinding;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryRefundedViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRefundedEntitlementDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRefundedEntitlementDelegateAdapter$RefundedEntitlementDetailViewHolder;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRefundedEntitlementDelegateAdapter$RefundedEntitlementDetailViewHolder;", "holder", "viewModel", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRefundedEntitlementDelegateAdapter$RefundedEntitlementDetailViewHolder;Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "RefundedEntitlementDetailViewHolder", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HistoryRefundedEntitlementDelegateAdapter implements c<RefundedEntitlementDetailViewHolder, DineHistoryRefundedViewModel> {

    @Nullable
    private Context context;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRefundedEntitlementDelegateAdapter$RefundedEntitlementDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DineHistoryRefundedContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRefundedEntitlementDelegateAdapter;Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DineHistoryRefundedContainerBinding;)V", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "entitlement", "Landroid/view/View;", "getEntitlementView", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;)Landroid/view/View;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;", "viewModel", "", "bind", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;)V", "parent", "Landroid/view/View;", "getParent", "()Landroid/view/View;", "contentParent", "Landroid/widget/LinearLayout;", "refundedListLayout", "Landroid/widget/LinearLayout;", "Landroidx/appcompat/widget/AppCompatTextView;", "time", "Landroidx/appcompat/widget/AppCompatTextView;", "getTime", "()Landroidx/appcompat/widget/AppCompatTextView;", "divider", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RefundedEntitlementDetailViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View contentParent;

        @NotNull
        private final View divider;

        @NotNull
        private final View parent;

        @NotNull
        private final LinearLayout refundedListLayout;
        final /* synthetic */ HistoryRefundedEntitlementDelegateAdapter this$0;

        @NotNull
        private final AppCompatTextView time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RefundedEntitlementDetailViewHolder(@NotNull HistoryRefundedEntitlementDelegateAdapter historyRefundedEntitlementDelegateAdapter, DineHistoryRefundedContainerBinding dineHistoryRefundedContainerBinding) {
            super(dineHistoryRefundedContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(dineHistoryRefundedContainerBinding, "binding");
            this.this$0 = historyRefundedEntitlementDelegateAdapter;
            ConstraintLayout constraintLayout = dineHistoryRefundedContainerBinding.entitlementSection;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "entitlementSection");
            this.parent = constraintLayout;
            Group group = dineHistoryRefundedContainerBinding.entitlementSectionContent;
            Intrinsics.checkNotNullExpressionValue(group, "entitlementSectionContent");
            this.contentParent = group;
            LinearLayout linearLayout = dineHistoryRefundedContainerBinding.entitlementRefundedList;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "entitlementRefundedList");
            this.refundedListLayout = linearLayout;
            AppCompatTextView appCompatTextView = dineHistoryRefundedContainerBinding.entitlementTime;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "entitlementTime");
            this.time = appCompatTextView;
            View view = dineHistoryRefundedContainerBinding.itemDivider;
            Intrinsics.checkNotNullExpressionValue(view, "itemDivider");
            this.divider = view;
        }

        private final View getEntitlementView(Coupon entitlement) {
            DiningPlanHistoryItemBinding diningPlanHistoryItemBindingInflate = DiningPlanHistoryItemBinding.inflate(LayoutInflater.from(this.this$0.context));
            Intrinsics.checkNotNullExpressionValue(diningPlanHistoryItemBindingInflate, "inflate(...)");
            AppCompatTextView appCompatTextView = diningPlanHistoryItemBindingInflate.entitlementIcon;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "entitlementIcon");
            AppCompatTextView appCompatTextView2 = diningPlanHistoryItemBindingInflate.entitlementName;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "entitlementName");
            AppCompatTextView appCompatTextView3 = diningPlanHistoryItemBindingInflate.entitlementAmount;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "entitlementAmount");
            Context context = this.this$0.context;
            appCompatTextView.setText(context != null ? context.getString(DinePlansDetailsKt.getIcon(entitlement.getCouponCode())) : null);
            appCompatTextView2.setText(entitlement.getCouponDescription());
            appCompatTextView3.setText(entitlement.getCount());
            ConstraintLayout root = diningPlanHistoryItemBindingInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        public final void bind(@NotNull DineHistoryRefundedViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.time.setText(viewModel.getTime());
            this.refundedListLayout.removeAllViewsInLayout();
            Iterator<Coupon> it = viewModel.getCoupons().iterator();
            while (it.hasNext()) {
                this.refundedListLayout.addView(getEntitlementView(it.next()));
            }
            this.divider.setVisibility(viewModel.isLastItemOnSection() ? 4 : 0);
            this.parent.setContentDescription(viewModel.getContentDescription());
            this.contentParent.setContentDescription(viewModel.getTransactionContentDescription());
        }

        @NotNull
        public final View getParent() {
            return this.parent;
        }

        @NotNull
        public final AppCompatTextView getTime() {
            return this.time;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public RefundedEntitlementDetailViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        this.context = context;
        DineHistoryRefundedContainerBinding dineHistoryRefundedContainerBindingInflate = DineHistoryRefundedContainerBinding.inflate(LayoutInflater.from(context), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineHistoryRefundedContainerBindingInflate, "inflate(...)");
        return new RefundedEntitlementDetailViewHolder(this, dineHistoryRefundedContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull RefundedEntitlementDetailViewHolder holder, @NotNull DineHistoryRefundedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        holder.bind(viewModel);
    }
}
