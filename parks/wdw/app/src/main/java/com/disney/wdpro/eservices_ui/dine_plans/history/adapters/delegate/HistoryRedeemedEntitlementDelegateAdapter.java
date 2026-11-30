package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate;

import android.content.Context;
import android.text.TextUtils;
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
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DineHistoryRedeemedContainerBinding;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DiningPlanHistoryItemBinding;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryRedeemedViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRedeemedEntitlementDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRedeemedEntitlementDelegateAdapter$RedeemedEntitlementDetailViewHolder;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRedeemedEntitlementDelegateAdapter$RedeemedEntitlementDetailViewHolder;", "holder", "viewModel", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRedeemedEntitlementDelegateAdapter$RedeemedEntitlementDetailViewHolder;Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "RedeemedEntitlementDetailViewHolder", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HistoryRedeemedEntitlementDelegateAdapter implements c<RedeemedEntitlementDetailViewHolder, DineHistoryRedeemedViewModel> {
    private Context context;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRedeemedEntitlementDelegateAdapter$RedeemedEntitlementDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DineHistoryRedeemedContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/HistoryRedeemedEntitlementDelegateAdapter;Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DineHistoryRedeemedContainerBinding;)V", "Landroid/widget/LinearLayout;", "holder", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "entitlement", "Landroid/view/View;", "getEntitlementView", "(Landroid/widget/LinearLayout;Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;)Landroid/view/View;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;", "viewModel", "", "bind", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;)V", "parent", "Landroid/view/View;", "getParent", "()Landroid/view/View;", "contentParent", "entitlementListLayout", "Landroid/widget/LinearLayout;", "Landroidx/appcompat/widget/AppCompatTextView;", "restaurant", "Landroidx/appcompat/widget/AppCompatTextView;", "time", "getTime", "()Landroidx/appcompat/widget/AppCompatTextView;", "type", "getType", "transactionBy", "divider", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RedeemedEntitlementDetailViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View contentParent;

        @NotNull
        private final View divider;

        @NotNull
        private final LinearLayout entitlementListLayout;

        @NotNull
        private final View parent;

        @NotNull
        private final AppCompatTextView restaurant;
        final /* synthetic */ HistoryRedeemedEntitlementDelegateAdapter this$0;

        @NotNull
        private final AppCompatTextView time;

        @NotNull
        private final AppCompatTextView transactionBy;

        @NotNull
        private final AppCompatTextView type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RedeemedEntitlementDetailViewHolder(@NotNull HistoryRedeemedEntitlementDelegateAdapter historyRedeemedEntitlementDelegateAdapter, DineHistoryRedeemedContainerBinding dineHistoryRedeemedContainerBinding) {
            super(dineHistoryRedeemedContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(dineHistoryRedeemedContainerBinding, "binding");
            this.this$0 = historyRedeemedEntitlementDelegateAdapter;
            ConstraintLayout constraintLayout = dineHistoryRedeemedContainerBinding.entitlementSection;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "entitlementSection");
            this.parent = constraintLayout;
            Group group = dineHistoryRedeemedContainerBinding.entitlementSectionContent;
            Intrinsics.checkNotNullExpressionValue(group, "entitlementSectionContent");
            this.contentParent = group;
            LinearLayout linearLayout = dineHistoryRedeemedContainerBinding.entitlementConsumedList;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "entitlementConsumedList");
            this.entitlementListLayout = linearLayout;
            AppCompatTextView appCompatTextView = dineHistoryRedeemedContainerBinding.entitlementRestaurant;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "entitlementRestaurant");
            this.restaurant = appCompatTextView;
            AppCompatTextView appCompatTextView2 = dineHistoryRedeemedContainerBinding.entitlementTime;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "entitlementTime");
            this.time = appCompatTextView2;
            AppCompatTextView appCompatTextView3 = dineHistoryRedeemedContainerBinding.entitlementType;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "entitlementType");
            this.type = appCompatTextView3;
            AppCompatTextView appCompatTextView4 = dineHistoryRedeemedContainerBinding.entitlementBy;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView4, "entitlementBy");
            this.transactionBy = appCompatTextView4;
            View view = dineHistoryRedeemedContainerBinding.itemDivider;
            Intrinsics.checkNotNullExpressionValue(view, "itemDivider");
            this.divider = view;
        }

        private final View getEntitlementView(LinearLayout holder, Coupon entitlement) {
            Context context = this.this$0.context;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            DiningPlanHistoryItemBinding diningPlanHistoryItemBindingInflate = DiningPlanHistoryItemBinding.inflate(LayoutInflater.from(context), holder, false);
            Intrinsics.checkNotNullExpressionValue(diningPlanHistoryItemBindingInflate, "inflate(...)");
            AppCompatTextView appCompatTextView = diningPlanHistoryItemBindingInflate.entitlementIcon;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "entitlementIcon");
            AppCompatTextView appCompatTextView2 = diningPlanHistoryItemBindingInflate.entitlementName;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "entitlementName");
            AppCompatTextView appCompatTextView3 = diningPlanHistoryItemBindingInflate.entitlementAmount;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "entitlementAmount");
            Context context3 = this.this$0.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context2 = context3;
            }
            appCompatTextView.setText(context2.getString(DinePlansDetailsKt.getIcon(entitlement.getCouponCode())));
            appCompatTextView2.setText(entitlement.getCouponDescription());
            appCompatTextView3.setText(entitlement.getCount());
            ConstraintLayout root = diningPlanHistoryItemBindingInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        public final void bind(@NotNull DineHistoryRedeemedViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.restaurant.setText(viewModel.getRestaurant());
            this.time.setText(viewModel.getTime());
            this.type.setText(viewModel.getType());
            if (TextUtils.isEmpty(viewModel.getRedeemedBy())) {
                this.transactionBy.setVisibility(8);
            } else {
                this.transactionBy.setText(viewModel.getRedeemedBy());
                this.transactionBy.setVisibility(0);
            }
            this.entitlementListLayout.removeAllViewsInLayout();
            Iterator<Coupon> it = viewModel.getCoupons().iterator();
            while (it.hasNext()) {
                this.entitlementListLayout.addView(getEntitlementView(this.entitlementListLayout, it.next()));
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

        @NotNull
        public final AppCompatTextView getType() {
            return this.type;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public RedeemedEntitlementDetailViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        DineHistoryRedeemedContainerBinding dineHistoryRedeemedContainerBindingInflate = DineHistoryRedeemedContainerBinding.inflate(LayoutInflater.from(context), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineHistoryRedeemedContainerBindingInflate, "inflate(...)");
        return new RedeemedEntitlementDetailViewHolder(this, dineHistoryRedeemedContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull RedeemedEntitlementDetailViewHolder holder, @NotNull DineHistoryRedeemedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        holder.bind(viewModel);
    }
}
