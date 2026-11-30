package com.disney.wdpro.opp.dine.order.details.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineOrderDetailItemSummaryBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$OrderDetailItemSummaryViewHolder;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$OrderDetailItemSummaryViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$OrderDetailItemSummaryViewHolder;Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;)V", "Companion", "OrderDetailItemSummaryViewHolder", "ItemSummary", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailItemSummaryDA implements c<OrderDetailItemSummaryViewHolder, ItemSummary> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2409;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ0\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "titleLabel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_STATE, "packagingOption", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/String;)Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "toString", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitleLabel", "I", "getOrderState", "getPackagingOption", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ItemSummary extends b {
        public static final int $stable = b.$stable;
        private final int orderState;

        @Nullable
        private final String packagingOption;

        @NotNull
        private final String titleLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemSummary(@NotNull String str, int i, @Nullable String str2) {
            super(false, 1, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(str, "titleLabel");
            this.titleLabel = str;
            this.orderState = i;
            this.packagingOption = str2;
        }

        public static /* synthetic */ ItemSummary copy$default(ItemSummary itemSummary, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = itemSummary.titleLabel;
            }
            if ((i2 & 2) != 0) {
                i = itemSummary.orderState;
            }
            if ((i2 & 4) != 0) {
                str2 = itemSummary.packagingOption;
            }
            return itemSummary.copy(str, i, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitleLabel() {
            return this.titleLabel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOrderState() {
            return this.orderState;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPackagingOption() {
            return this.packagingOption;
        }

        @NotNull
        public final ItemSummary copy(@NotNull String titleLabel, int orderState, @Nullable String packagingOption) {
            Intrinsics.checkNotNullParameter(titleLabel, "titleLabel");
            return new ItemSummary(titleLabel, orderState, packagingOption);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemSummary)) {
                return false;
            }
            ItemSummary itemSummary = (ItemSummary) other;
            return Intrinsics.areEqual(this.titleLabel, itemSummary.titleLabel) && this.orderState == itemSummary.orderState && Intrinsics.areEqual(this.packagingOption, itemSummary.packagingOption);
        }

        public final int getOrderState() {
            return this.orderState;
        }

        @Nullable
        public final String getPackagingOption() {
            return this.packagingOption;
        }

        @NotNull
        public final String getTitleLabel() {
            return this.titleLabel;
        }

        public int getViewType() {
            return 2409;
        }

        public int hashCode() {
            int iHashCode = ((this.titleLabel.hashCode() * 31) + Integer.hashCode(this.orderState)) * 31;
            String str = this.packagingOption;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ItemSummary(titleLabel=" + this.titleLabel + ", orderState=" + this.orderState + ", packagingOption=" + this.packagingOption + ")";
        }

        public /* synthetic */ ItemSummary(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$OrderDetailItemSummaryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isReadyForPickUp", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setViewsColor", "(Z)V", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "item", "bind", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "charSequence", "setPackagingAccessibility", "(Ljava/lang/CharSequence;)V", "setTitleAccessibility", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "packagingSelection", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lightBlue", "I", "darkBlue", "twentyPercentBackground", "cartBackground", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrderDetailItemSummaryViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineOrderDetailItemSummaryBinding binding;
        private final int cartBackground;

        @NotNull
        private ConstraintLayout container;
        private final int darkBlue;
        private final int lightBlue;

        @NotNull
        private TextView packagingSelection;
        final /* synthetic */ OrderDetailItemSummaryDA this$0;

        @NotNull
        private TextView title;
        private final int twentyPercentBackground;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderDetailItemSummaryViewHolder(@NotNull OrderDetailItemSummaryDA orderDetailItemSummaryDA, OppDineOrderDetailItemSummaryBinding oppDineOrderDetailItemSummaryBinding) {
            super(oppDineOrderDetailItemSummaryBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineOrderDetailItemSummaryBinding, "binding");
            this.this$0 = orderDetailItemSummaryDA;
            this.binding = oppDineOrderDetailItemSummaryBinding;
            TextView textView = oppDineOrderDetailItemSummaryBinding.itemSummary;
            Intrinsics.checkNotNullExpressionValue(textView, "itemSummary");
            this.title = textView;
            TextView textView2 = oppDineOrderDetailItemSummaryBinding.packagingSelection;
            Intrinsics.checkNotNullExpressionValue(textView2, "packagingSelection");
            this.packagingSelection = textView2;
            ConstraintLayout constraintLayout = oppDineOrderDetailItemSummaryBinding.itemSummaryContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "itemSummaryContainer");
            this.container = constraintLayout;
            this.lightBlue = a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.sb_BB);
            this.darkBlue = a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.sb_NB);
            this.twentyPercentBackground = a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.opp_dine_order_detail_ready_for_pick_up_expanded_items_background_at_20_percent);
            this.cartBackground = a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.opp_dine_order_detail_cart_background);
        }

        private final void setViewsColor(boolean isReadyForPickUp) {
            int i = isReadyForPickUp ? this.lightBlue : this.darkBlue;
            this.title.setTextColor(i);
            this.packagingSelection.setTextColor(i);
            this.container.setBackgroundColor(isReadyForPickUp ? this.twentyPercentBackground : this.cartBackground);
        }

        public final void bind(@NotNull ItemSummary item) {
            Intrinsics.checkNotNullParameter(item, "item");
            setViewsColor(item.getOrderState() == 3);
            ViewExtensionKt.setTextAndChangeVisbility(this.packagingSelection, item.getPackagingOption());
        }

        @NotNull
        public final OppDineOrderDetailItemSummaryBinding getBinding() {
            return this.binding;
        }

        public final void setPackagingAccessibility(@NotNull CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            this.packagingSelection.setContentDescription(charSequence);
        }

        public final void setTitleAccessibility(@NotNull CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            this.title.setContentDescription(charSequence);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public OrderDetailItemSummaryViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineOrderDetailItemSummaryBinding oppDineOrderDetailItemSummaryBindingInflate = OppDineOrderDetailItemSummaryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineOrderDetailItemSummaryBindingInflate, "inflate(...)");
        return new OrderDetailItemSummaryViewHolder(this, oppDineOrderDetailItemSummaryBindingInflate);
    }

    public void onBindViewHolder(@NotNull OrderDetailItemSummaryViewHolder holder, @NotNull ItemSummary item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
