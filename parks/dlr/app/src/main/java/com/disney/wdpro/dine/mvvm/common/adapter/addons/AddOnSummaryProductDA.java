package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.mvvm.common.model.CurrencyExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnInfoItemBinding;
import com.disney.wdpro.service.utils.Currency;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$Model;)V", "Companion", "ViewHolder", "Model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryProductDA implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 805;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnInfoItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", f0.NAME_PROPERTY, "Landroid/widget/TextView;", AnalyticsContextData.KEY_PRICE, "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddOnSummaryProductDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnSummaryProductDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,46:1\n20#2:47\n*S KotlinDebug\n*F\n+ 1 AddOnSummaryProductDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder\n*L\n25#1:47\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiAddOnInfoItemBinding> {

        @NotNull
        private final TextView name;

        @NotNull
        private final TextView price;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiAddOnInfoItemBinding dineUiAddOnInfoItemBindingInflate = DineUiAddOnInfoItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiAddOnInfoItemBindingInflate, "create(...)");
            super(dineUiAddOnInfoItemBindingInflate);
            TextView textView = getBinding().addOnItemName;
            Intrinsics.checkNotNullExpressionValue(textView, "addOnItemName");
            this.name = textView;
            TextView textView2 = getBinding().addOnItemPrice;
            Intrinsics.checkNotNullExpressionValue(textView2, "addOnItemPrice");
            this.price = textView2;
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.name.setText(item.getName());
            TextView textView = this.price;
            Currency totalPrice = item.getTotalPrice();
            TextViewExtensionsKt.setTextWithVisibility(textView, totalPrice != null ? CurrencyExtensionsKt.getDollarAmountString(totalPrice, true) : null);
        }
    }

    @Inject
    public AddOnSummaryProductDA() {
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$Model;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductRecyclerViewType;", f0.NAME_PROPERTY, "", "accessibilityQuantity", "", "accessibilityUnitPrice", "Lcom/disney/wdpro/service/utils/Currency;", "totalPrice", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/service/utils/Currency;)V", "getName", "()Ljava/lang/String;", "getAccessibilityQuantity", "()I", "getAccessibilityUnitPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "getTotalPrice", "getViewType", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements AddOnSummaryProductRecyclerViewType {
        private final int accessibilityQuantity;

        @NotNull
        private final Currency accessibilityUnitPrice;

        @NotNull
        private final String name;

        @Nullable
        private final Currency totalPrice;

        public Model(@NotNull String str, int i, @NotNull Currency currency, @Nullable Currency currency2) {
            Intrinsics.checkNotNullParameter(str, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(currency, "accessibilityUnitPrice");
            this.name = str;
            this.accessibilityQuantity = i;
            this.accessibilityUnitPrice = currency;
            this.totalPrice = currency2;
        }

        public final int getAccessibilityQuantity() {
            return this.accessibilityQuantity;
        }

        @NotNull
        public final Currency getAccessibilityUnitPrice() {
            return this.accessibilityUnitPrice;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final Currency getTotalPrice() {
            return this.totalPrice;
        }

        @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductRecyclerViewType, com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 805;
        }

        public /* synthetic */ Model(String str, int i, Currency currency, Currency currency2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, currency, (i2 & 8) != 0 ? null : currency2);
        }
    }
}
