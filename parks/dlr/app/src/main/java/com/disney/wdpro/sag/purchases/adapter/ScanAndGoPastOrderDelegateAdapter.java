package com.disney.wdpro.sag.purchases.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.ItemScanngoPastOrderBinding;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OrderItemViewHolder;", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;", "orderSelectionListener", "<init>", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OrderItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OrderItemViewHolder;Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;", "Companion", "OnOrderSelectedListener", "Model", "OrderItemViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoPastOrderDelegateAdapter implements c<OrderItemViewHolder, Model> {
    public static final int VIEW_TYPE = 4257;

    @NotNull
    private final OnOrderSelectedListener orderSelectionListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b \u0010\u0019R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b$\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b%\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b&\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b)\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "id", "", "totalPrice", "", OrderConfirmationFragment.PURCHASE_DATE, "storeId", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "items", "storeName", "storeLocation", "storeAddress", "", "index", "total", "viewDetailsCta", "<init>", "(Ljava/lang/String;FJLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getViewType", "()I", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "F", "getTotalPrice", "()F", "J", "getPurchaseDate", "()J", "getStoreId", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getStoreName", "getStoreLocation", "getStoreAddress", "I", "getIndex", "getTotal", "getViewDetailsCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 8;

        @NotNull
        private final String id;
        private final int index;

        @NotNull
        private final List<OrderItem> items;
        private final long purchaseDate;

        @Nullable
        private final String storeAddress;

        @NotNull
        private final String storeId;

        @Nullable
        private final String storeLocation;

        @Nullable
        private final String storeName;
        private final int total;
        private final float totalPrice;

        @NotNull
        private final String viewDetailsCta;

        public Model(@NotNull String str, float f, long j, @NotNull String str2, @NotNull List<OrderItem> list, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i, int i2, @NotNull String str6) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "storeId");
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(str6, "viewDetailsCta");
            this.id = str;
            this.totalPrice = f;
            this.purchaseDate = j;
            this.storeId = str2;
            this.items = list;
            this.storeName = str3;
            this.storeLocation = str4;
            this.storeAddress = str5;
            this.index = i;
            this.total = i2;
            this.viewDetailsCta = str6;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final List<OrderItem> getItems() {
            return this.items;
        }

        public final long getPurchaseDate() {
            return this.purchaseDate;
        }

        @Nullable
        public final String getStoreAddress() {
            return this.storeAddress;
        }

        @NotNull
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        public final String getStoreLocation() {
            return this.storeLocation;
        }

        @Nullable
        public final String getStoreName() {
            return this.storeName;
        }

        public final int getTotal() {
            return this.total;
        }

        public final float getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        public final String getViewDetailsCta() {
            return this.viewDetailsCta;
        }

        public int getViewType() {
            return ScanAndGoPastOrderDelegateAdapter.VIEW_TYPE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;", "", "onOrderSelected", "", "model", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface OnOrderSelectedListener {
        void onOrderSelected(@NotNull Model model);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OrderItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;", "onOrderSelectedListener", "Lcom/disney/wdpro/sag/databinding/ItemScanngoPastOrderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;Lcom/disney/wdpro/sag/databinding/ItemScanngoPastOrderBinding;)V", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;", "Lcom/disney/wdpro/sag/databinding/ItemScanngoPastOrderBinding;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class OrderItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItemScanngoPastOrderBinding binding;

        @NotNull
        private final OnOrderSelectedListener onOrderSelectedListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderItemViewHolder(@NotNull OnOrderSelectedListener onOrderSelectedListener, @NotNull ItemScanngoPastOrderBinding itemScanngoPastOrderBinding) {
            super(itemScanngoPastOrderBinding.getRoot());
            Intrinsics.checkNotNullParameter(onOrderSelectedListener, "onOrderSelectedListener");
            Intrinsics.checkNotNullParameter(itemScanngoPastOrderBinding, "binding");
            this.onOrderSelectedListener = onOrderSelectedListener;
            this.binding = itemScanngoPastOrderBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1$0(OrderItemViewHolder orderItemViewHolder, Model model, View view) {
            orderItemViewHolder.onOrderSelectedListener.onOrderSelected(model);
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ItemScanngoPastOrderBinding itemScanngoPastOrderBinding = this.binding;
            itemScanngoPastOrderBinding.store.setText(model.getStoreName());
            itemScanngoPastOrderBinding.location.setText(model.getStoreLocation());
            itemScanngoPastOrderBinding.orderTotal.setText(((RecyclerView.g0) this).itemView.getResources().getString(R.string.scanngo_price_format, Float.valueOf(model.getTotalPrice())));
            TextView textView = itemScanngoPastOrderBinding.orderDate;
            String monthDayYearDate = ScanAndGoUtilsKt.formatMonthDayYearDate(model.getPurchaseDate());
            textView.setText(monthDayYearDate);
            textView.setContentDescription(textView.getResources().getQuantityString(R.plurals.scanngo_accessibility_purchase_history_item_date, model.getTotal(), Integer.valueOf(model.getTotal()), Integer.valueOf(model.getIndex() + 1), Integer.valueOf(model.getTotal()), monthDayYearDate));
            TextView textView2 = itemScanngoPastOrderBinding.viewDetails;
            textView2.setText(model.getViewDetailsCta());
            textView2.setOnClickListener(new View.OnClickListener() { // from class: v60.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScanAndGoPastOrderDelegateAdapter.OrderItemViewHolder.bind$lambda$0$1$0(this.a, model, view);
                }
            });
        }
    }

    public ScanAndGoPastOrderDelegateAdapter(@NotNull OnOrderSelectedListener onOrderSelectedListener) {
        Intrinsics.checkNotNullParameter(onOrderSelectedListener, "orderSelectionListener");
        this.orderSelectionListener = onOrderSelectedListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public OrderItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OnOrderSelectedListener onOrderSelectedListener = this.orderSelectionListener;
        ItemScanngoPastOrderBinding itemScanngoPastOrderBindingInflate = ItemScanngoPastOrderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemScanngoPastOrderBindingInflate, "inflate(...)");
        return new OrderItemViewHolder(onOrderSelectedListener, itemScanngoPastOrderBindingInflate);
    }

    public void onBindViewHolder(@NotNull OrderItemViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
