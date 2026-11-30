package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.AddOnConstants;
import com.disney.wdpro.dine.mvvm.common.model.CurrencyExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnInfoQuantityItemBinding;
import com.disney.wdpro.service.utils.Currency;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$Model;)V", "Companion", "ViewHolder", "Model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryProductQuantityDA implements c<ViewHolder, Model> {

    @NotNull
    public static final String PRICE_KEYWORD = "[price]";

    @NotNull
    public static final String QUANTITY_KEYWORD = "[quantity]";
    public static final int VIEW_TYPE = 807;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnInfoQuantityItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddOnSummaryProductQuantityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnSummaryProductQuantityDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,58:1\n20#2:59\n*S KotlinDebug\n*F\n+ 1 AddOnSummaryProductQuantityDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$ViewHolder\n*L\n28#1:59\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiAddOnInfoQuantityItemBinding> {
        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiAddOnInfoQuantityItemBinding dineUiAddOnInfoQuantityItemBindingInflate = DineUiAddOnInfoQuantityItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiAddOnInfoQuantityItemBindingInflate, "create(...)");
            super(dineUiAddOnInfoQuantityItemBindingInflate);
        }

        public final void bind(@NotNull Model item) {
            String strReplace$default;
            Intrinsics.checkNotNullParameter(item, "item");
            DineUiAddOnInfoQuantityItemBinding binding = getBinding();
            TextView textView = binding.addOnItemQuantity;
            String quantityLabel = item.getQuantityLabel();
            String strReplace$default2 = null;
            if (quantityLabel != null && (strReplace$default = StringsKt.replace$default(quantityLabel, "[quantity]", String.valueOf(item.getQuantity()), false, 4, (Object) null)) != null) {
                strReplace$default2 = StringsKt.replace$default(strReplace$default, "[price]", CurrencyExtensionsKt.getDollarAmountString$default(item.getUnitPrice(), false, 1, null), false, 4, (Object) null);
            }
            textView.setText(strReplace$default2);
            if (item.getShowTotalPrice()) {
                TextView textView2 = binding.addOnCategoryHeaderPrice;
                Intrinsics.checkNotNullExpressionValue(textView2, "addOnCategoryHeaderPrice");
                TextViewExtensionsKt.setTextWithVisibility(textView2, item.getTotalPriceAmountString());
            } else {
                TextView textView3 = binding.addOnCategoryHeaderPrice;
                Intrinsics.checkNotNullExpressionValue(textView3, "addOnCategoryHeaderPrice");
                ViewExtensionsKt.setAsGone(textView3);
            }
        }
    }

    @Inject
    public AddOnSummaryProductQuantityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0006\u0010\u0015\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA$Model;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductRecyclerViewType;", "quantity", "", AddOnConstants.GROUP_PRICE_KEY, "Lcom/disney/wdpro/service/utils/Currency;", "quantityLabel", "", "showTotalPrice", "", "<init>", "(ILcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;Z)V", "getQuantity", "()I", "getUnitPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "getQuantityLabel", "()Ljava/lang/String;", "getShowTotalPrice", "()Z", "getViewType", "getTotalPriceAmountString", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements AddOnSummaryProductRecyclerViewType {
        private final int quantity;

        @Nullable
        private final String quantityLabel;
        private final boolean showTotalPrice;

        @NotNull
        private final Currency unitPrice;

        public Model(int i, @NotNull Currency currency, @Nullable String str, boolean z) {
            Intrinsics.checkNotNullParameter(currency, AddOnConstants.GROUP_PRICE_KEY);
            this.quantity = i;
            this.unitPrice = currency;
            this.quantityLabel = str;
            this.showTotalPrice = z;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final String getQuantityLabel() {
            return this.quantityLabel;
        }

        public final boolean getShowTotalPrice() {
            return this.showTotalPrice;
        }

        @NotNull
        public final String getTotalPriceAmountString() {
            return CurrencyExtensionsKt.toDollarAmountString(this.unitPrice.getTotalFor(this.quantity), true);
        }

        @NotNull
        public final Currency getUnitPrice() {
            return this.unitPrice;
        }

        @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductRecyclerViewType, com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 807;
        }

        public /* synthetic */ Model(int i, Currency currency, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, currency, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? false : z);
        }
    }
}
