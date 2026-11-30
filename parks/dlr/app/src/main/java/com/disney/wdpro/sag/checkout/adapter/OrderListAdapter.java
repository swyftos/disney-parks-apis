package com.disney.wdpro.sag.checkout.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.bag.components.MobileCheckoutBagItemKt;
import com.disney.wdpro.sag.bag.components.MobileCheckoutBagItemModel;
import com.disney.wdpro.sag.checkout.adapter.OrderListAdapter;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.common.viewholder.ProductItemViewHolder;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.databinding.ItemScanngoProductComposeBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/checkout/adapter/OrderListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/sag/checkout/adapter/OrderListAdapter$OrderItemViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/sag/checkout/adapter/OrderListAdapter$OrderItemViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/checkout/adapter/OrderListAdapter$OrderItemViewHolder;I)V", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", ServicesConstants.VALUE, "orderItemList", "Ljava/util/List;", "getOrderItemList", "()Ljava/util/List;", "setOrderItemList", "(Ljava/util/List;)V", "OrderItemViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class OrderListAdapter extends RecyclerView.h<OrderItemViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private List<CheckoutItem> orderItemList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/checkout/adapter/OrderListAdapter$OrderItemViewHolder;", "Lcom/disney/wdpro/sag/common/viewholder/ProductItemViewHolder;", "binding", "Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;", "getParent", "()Landroid/view/ViewGroup;", "bind", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "itemCountForAccessibility", "", "getItemCountForAccessibility", "()I", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class OrderItemViewHolder extends ProductItemViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final ItemScanngoProductComposeBinding binding;

        @NotNull
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderItemViewHolder(@NotNull ItemScanngoProductComposeBinding itemScanngoProductComposeBinding, @NotNull ViewGroup viewGroup) {
            super(itemScanngoProductComposeBinding, viewGroup, 0, 4, null);
            Intrinsics.checkNotNullParameter(itemScanngoProductComposeBinding, "binding");
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.binding = itemScanngoProductComposeBinding;
            this.parent = viewGroup;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(CheckoutItem checkoutItem, OrderItemViewHolder orderItemViewHolder, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-266428507, i, -1, "com.disney.wdpro.sag.checkout.adapter.OrderListAdapter.OrderItemViewHolder.bind.<anonymous> (OrderListAdapter.kt:46)");
                }
                MobileCheckoutBagItemKt.MobileCheckoutBagItem(new MobileCheckoutBagItemModel(checkoutItem.getName(), checkoutItem.getSku(), checkoutItem.getImage(), checkoutItem.getCost(), checkoutItem.getTotal(), checkoutItem.getQuantity(), null, null, checkoutItem.getDiscounts(), orderItemViewHolder.getContentDescriptionForProductSku$scan_and_go_lib_release(checkoutItem.getName(), ScanAndGoExtensionsKt.separateCharsBySpace(checkoutItem.getSku())), 192, null), null, null, mVar, 0, 6);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final CheckoutItem item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            this.binding.composeViewProduct.setContent(v.c(-266428507, true, new Function2() { // from class: h60.a
                public final Object invoke(Object obj, Object obj2) {
                    return OrderListAdapter.OrderItemViewHolder.bind$lambda$0(item, this, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }

        @NotNull
        public final ItemScanngoProductComposeBinding getBinding() {
            return this.binding;
        }

        @Override // com.disney.wdpro.sag.common.viewholder.ProductItemViewHolder
        public int getItemCountForAccessibility() {
            RecyclerView.h<RecyclerView.g0> adapter = getAdapter();
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        @NotNull
        public final ViewGroup getParent() {
            return this.parent;
        }
    }

    public int getItemCount() {
        return this.orderItemList.size();
    }

    @NotNull
    public final List<CheckoutItem> getOrderItemList() {
        return this.orderItemList;
    }

    public final void setOrderItemList(@NotNull List<CheckoutItem> list) {
        Intrinsics.checkNotNullParameter(list, ServicesConstants.VALUE);
        this.orderItemList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull OrderItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.orderItemList.get(position));
        holder.setIsRecyclable(false);
    }

    @NotNull
    public OrderItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemScanngoProductComposeBinding itemScanngoProductComposeBindingInflate = ItemScanngoProductComposeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemScanngoProductComposeBindingInflate, "inflate(...)");
        return new OrderItemViewHolder(itemScanngoProductComposeBindingInflate, parent);
    }
}
