package com.disney.wdpro.opp.dine.order.details.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineOrderDetailItemSummaryBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryWasabiDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryWasabiDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryWasabiDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryWasabiDA$ViewHolder;Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;)V", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailItemSummaryWasabiDA implements c<ViewHolder, OrderDetailItemSummaryDA.ItemSummary> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2409;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryWasabiDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryWasabiDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;)V", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "charSequence", "setPackagingAccessibility", "(Ljava/lang/CharSequence;)V", "setTitleAccessibility", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailItemSummaryBinding;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "packagingSelection", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lightText", "I", "wasabiBackground", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineOrderDetailItemSummaryBinding binding;

        @NotNull
        private final ConstraintLayout container;
        private final int lightText;

        @NotNull
        private final TextView packagingSelection;
        final /* synthetic */ OrderDetailItemSummaryWasabiDA this$0;

        @NotNull
        private final TextView title;
        private final int wasabiBackground;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrderDetailItemSummaryWasabiDA orderDetailItemSummaryWasabiDA, OppDineOrderDetailItemSummaryBinding oppDineOrderDetailItemSummaryBinding) {
            super(oppDineOrderDetailItemSummaryBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineOrderDetailItemSummaryBinding, "binding");
            this.this$0 = orderDetailItemSummaryWasabiDA;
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
            this.lightText = a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.sb_BB);
            this.wasabiBackground = a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.wasabi_order_summary_background);
        }

        public final void bind(@NotNull OrderDetailItemSummaryDA.ItemSummary item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setTextColor(this.lightText);
            this.packagingSelection.setTextColor(this.lightText);
            this.container.setBackgroundColor(this.wasabiBackground);
            ViewExtensionKt.setTextAndChangeVisbility(this.packagingSelection, item.getPackagingOption());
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
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineOrderDetailItemSummaryBinding oppDineOrderDetailItemSummaryBindingInflate = OppDineOrderDetailItemSummaryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineOrderDetailItemSummaryBindingInflate, "inflate(...)");
        return new ViewHolder(this, oppDineOrderDetailItemSummaryBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull OrderDetailItemSummaryDA.ItemSummary item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
