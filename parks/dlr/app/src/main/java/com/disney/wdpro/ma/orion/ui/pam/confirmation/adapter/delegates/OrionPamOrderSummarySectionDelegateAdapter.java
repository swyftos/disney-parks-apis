package com.disney.wdpro.ma.orion.ui.pam.confirmation.adapter.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionPamOrderSummarySectionBinding;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewHolder;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;)V", "Companion", "OrderSummarySectionViewHolder", "OrderSummarySectionViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOrderSummarySectionDelegateAdapter implements c<OrderSummarySectionViewHolder, OrderSummarySectionViewType> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_order_summary_section_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionPamOrderSummarySectionDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamOrderSummarySectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamOrderSummarySectionBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamOrderSummarySectionBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamOrderSummarySectionBinding;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView;", "detailsView", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrderSummarySectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionPamOrderSummarySectionBinding binding;

        @NotNull
        private final OrionPamOrderSummaryDetailsView detailsView;
        final /* synthetic */ OrionPamOrderSummarySectionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderSummarySectionViewHolder(@NotNull OrionPamOrderSummarySectionDelegateAdapter orionPamOrderSummarySectionDelegateAdapter, OrionPamOrderSummarySectionBinding orionPamOrderSummarySectionBinding) {
            super(orionPamOrderSummarySectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionPamOrderSummarySectionBinding, "binding");
            this.this$0 = orionPamOrderSummarySectionDelegateAdapter;
            this.binding = orionPamOrderSummarySectionBinding;
            OrionPamOrderSummaryDetailsView orionPamOrderSummaryDetailsView = orionPamOrderSummarySectionBinding.orderSummaryDetailsView;
            Intrinsics.checkNotNullExpressionValue(orionPamOrderSummaryDetailsView, "orderSummaryDetailsView");
            this.detailsView = orionPamOrderSummaryDetailsView;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull OrderSummarySectionViewType item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            ViewMargins viewMargins = item.getViewMargins();
            if (viewMargins != null) {
                Intrinsics.checkNotNull(resources);
                marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            }
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            this.detailsView.setUpView(item.getOrderSummary());
        }

        @NotNull
        public final OrionPamOrderSummarySectionBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public OrderSummarySectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionPamOrderSummarySectionBinding orionPamOrderSummarySectionBindingInflate = OrionPamOrderSummarySectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionPamOrderSummarySectionBindingInflate, "inflate(...)");
        return new OrderSummarySectionViewHolder(this, orionPamOrderSummarySectionBindingInflate);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamOrderSummarySectionDelegateAdapter$OrderSummarySectionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "orderSummary", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getOrderSummary", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderSummarySectionViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final OrionPamOrderSummaryDetailsView.OrderSummaryDetails orderSummary;

        @Nullable
        private final ViewMargins viewMargins;

        public OrderSummarySectionViewType(@NotNull OrionPamOrderSummaryDetailsView.OrderSummaryDetails orderSummaryDetails, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(orderSummaryDetails, "orderSummary");
            this.orderSummary = orderSummaryDetails;
            this.viewMargins = viewMargins;
        }

        public static /* synthetic */ OrderSummarySectionViewType copy$default(OrderSummarySectionViewType orderSummarySectionViewType, OrionPamOrderSummaryDetailsView.OrderSummaryDetails orderSummaryDetails, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                orderSummaryDetails = orderSummarySectionViewType.orderSummary;
            }
            if ((i & 2) != 0) {
                viewMargins = orderSummarySectionViewType.viewMargins;
            }
            return orderSummarySectionViewType.copy(orderSummaryDetails, viewMargins);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof OrderSummarySectionViewType) && Intrinsics.areEqual(this.orderSummary, ((OrderSummarySectionViewType) other).orderSummary);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionPamOrderSummaryDetailsView.OrderSummaryDetails getOrderSummary() {
            return this.orderSummary;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final OrderSummarySectionViewType copy(@NotNull OrionPamOrderSummaryDetailsView.OrderSummaryDetails orderSummary, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            return new OrderSummarySectionViewType(orderSummary, viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderSummarySectionViewType)) {
                return false;
            }
            OrderSummarySectionViewType orderSummarySectionViewType = (OrderSummarySectionViewType) other;
            return Intrinsics.areEqual(this.orderSummary, orderSummarySectionViewType.orderSummary) && Intrinsics.areEqual(this.viewMargins, orderSummarySectionViewType.viewMargins);
        }

        @NotNull
        public final OrionPamOrderSummaryDetailsView.OrderSummaryDetails getOrderSummary() {
            return this.orderSummary;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return OrionPamOrderSummarySectionDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = this.orderSummary.hashCode() * 31;
            ViewMargins viewMargins = this.viewMargins;
            return iHashCode + (viewMargins == null ? 0 : viewMargins.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof OrderSummarySectionViewType)) {
                return false;
            }
            OrderSummarySectionViewType orderSummarySectionViewType = (OrderSummarySectionViewType) other;
            return Intrinsics.areEqual(this.orderSummary.getTitle(), orderSummarySectionViewType.orderSummary.getTitle()) && Intrinsics.areEqual(this.orderSummary.getValidOn(), orderSummarySectionViewType.orderSummary.getValidOn()) && Intrinsics.areEqual(this.orderSummary.getGuestPricing(), orderSummarySectionViewType.orderSummary.getGuestPricing());
        }

        @NotNull
        public String toString() {
            return "OrderSummarySectionViewType(orderSummary=" + this.orderSummary + ", viewMargins=" + this.viewMargins + ")";
        }

        public /* synthetic */ OrderSummarySectionViewType(OrionPamOrderSummaryDetailsView.OrderSummaryDetails orderSummaryDetails, ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orderSummaryDetails, (i & 2) != 0 ? null : viewMargins);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull OrderSummarySectionViewHolder holder, @NotNull OrderSummarySectionViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
