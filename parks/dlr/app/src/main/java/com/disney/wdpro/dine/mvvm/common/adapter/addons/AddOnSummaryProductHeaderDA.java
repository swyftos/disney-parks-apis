package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.AddOnConstants;
import com.disney.wdpro.dine.mvvm.common.model.CurrencyExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnInfoItemHeaderBinding;
import com.disney.wdpro.service.utils.Currency;
import com.disney.wdpro.support.util.b;
import com.google.common.base.p;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0006\u0014\u0015\u0016\u0017\u0018\u0013B\u0017\b\u0007\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Listener;", "summaryListener", "<init>", "(Lcom/google/common/base/p;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;)V", "Lcom/google/common/base/p;", "Companion", "ViewHolder", "Model", "AccessibilityInfo", "Editable", "Listener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryProductHeaderDA implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 804;

    @NotNull
    private final p<Listener> summaryListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;", "", "groupId", "", "<init>", "(Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Editable {

        @NotNull
        private final String groupId;

        public Editable(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "groupId");
            this.groupId = str;
        }

        @NotNull
        public final String getGroupId() {
            return this.groupId;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Listener;", "", "onProductHeaderEditButtonClicked", "", "model", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onProductHeaderEditButtonClicked(@NotNull Model model);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnInfoItemHeaderBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;Landroid/view/ViewGroup;)V", "header", "Landroid/widget/TextView;", AnalyticsContextData.KEY_PRICE, "editButton", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;", "getHeaderTextView", "getEditButton", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddOnSummaryProductHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnSummaryProductHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,87:1\n20#2:88\n*S KotlinDebug\n*F\n+ 1 AddOnSummaryProductHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder\n*L\n34#1:88\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiAddOnInfoItemHeaderBinding> {

        @NotNull
        private final TextView editButton;

        @NotNull
        private final TextView header;

        @NotNull
        private final TextView price;
        final /* synthetic */ AddOnSummaryProductHeaderDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = addOnSummaryProductHeaderDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiAddOnInfoItemHeaderBinding dineUiAddOnInfoItemHeaderBindingInflate = DineUiAddOnInfoItemHeaderBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiAddOnInfoItemHeaderBindingInflate, "create(...)");
            super(dineUiAddOnInfoItemHeaderBindingInflate);
            TextView textView = getBinding().addOnCategoryHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "addOnCategoryHeader");
            this.header = textView;
            TextView textView2 = getBinding().addOnCategoryHeaderPrice;
            Intrinsics.checkNotNullExpressionValue(textView2, "addOnCategoryHeaderPrice");
            this.price = textView2;
            TextView textView3 = getBinding().addOnCategoryHeaderEditButton;
            Intrinsics.checkNotNullExpressionValue(textView3, "addOnCategoryHeaderEditButton");
            this.editButton = textView3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, Model model, View view) {
            ((Listener) addOnSummaryProductHeaderDA.summaryListener.c()).onProductHeaderEditButtonClicked(model);
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.header.setText(item.getTitle());
            if (item.getEditable() == null) {
                if (item.getTotalPrice() == null) {
                    ViewExtensionsKt.setAsGone(this.editButton);
                    ViewExtensionsKt.setAsGone(this.price);
                    return;
                } else {
                    ViewExtensionsKt.setAsGone(this.editButton);
                    ViewExtensionsKt.setAsVisible(this.price);
                    this.price.setText(CurrencyExtensionsKt.getDollarAmountString(item.getTotalPrice(), true));
                    return;
                }
            }
            ViewExtensionsKt.setAsGone(this.price);
            ViewExtensionsKt.setAsVisible(this.editButton);
            TextView textView = this.editButton;
            b.g(textView, ((Object) textView.getText()) + ",");
            if (this.this$0.summaryListener.d()) {
                TextView textView2 = this.editButton;
                final AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA = this.this$0;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.addons.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AddOnSummaryProductHeaderDA.ViewHolder.bind$lambda$0(addOnSummaryProductHeaderDA, item, view);
                    }
                });
            }
        }

        @NotNull
        public final TextView getEditButton() {
            return this.editButton;
        }

        @NotNull
        /* JADX INFO: renamed from: getHeaderTextView, reason: from getter */
        public final TextView getHeader() {
            return this.header;
        }
    }

    @Inject
    public AddOnSummaryProductHeaderDA(@NotNull p<Listener> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "summaryListener");
        this.summaryListener = pVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$AccessibilityInfo;", "", "quantity", "", AddOnConstants.GROUP_PRICE_KEY, "Lcom/disney/wdpro/service/utils/Currency;", "totalPrice", "quantityAccessibilityLabel", "", "quantityPriceEachAccessibilityLabel", "<init>", "(ILcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;Ljava/lang/String;)V", "getQuantity", "()I", "getUnitPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "getTotalPrice", "getQuantityAccessibilityLabel", "()Ljava/lang/String;", "getQuantityPriceEachAccessibilityLabel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccessibilityInfo {
        private final int quantity;

        @Nullable
        private final String quantityAccessibilityLabel;

        @Nullable
        private final String quantityPriceEachAccessibilityLabel;

        @Nullable
        private final Currency totalPrice;

        @NotNull
        private final Currency unitPrice;

        public AccessibilityInfo(int i, @NotNull Currency currency, @Nullable Currency currency2, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(currency, AddOnConstants.GROUP_PRICE_KEY);
            this.quantity = i;
            this.unitPrice = currency;
            this.totalPrice = currency2;
            this.quantityAccessibilityLabel = str;
            this.quantityPriceEachAccessibilityLabel = str2;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final String getQuantityAccessibilityLabel() {
            return this.quantityAccessibilityLabel;
        }

        @Nullable
        public final String getQuantityPriceEachAccessibilityLabel() {
            return this.quantityPriceEachAccessibilityLabel;
        }

        @Nullable
        public final Currency getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        public final Currency getUnitPrice() {
            return this.unitPrice;
        }

        public /* synthetic */ AccessibilityInfo(int i, Currency currency, Currency currency2, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, currency, (i2 & 4) != 0 ? null : currency2, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductRecyclerViewType;", "title", "", "editable", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;", "totalPrice", "Lcom/disney/wdpro/service/utils/Currency;", "accessibilityInfo", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$AccessibilityInfo;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;Lcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$AccessibilityInfo;)V", "getTitle", "()Ljava/lang/String;", "getEditable", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;", "getTotalPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "getAccessibilityInfo", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$AccessibilityInfo;", "getViewType", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements AddOnSummaryProductRecyclerViewType {

        @Nullable
        private final AccessibilityInfo accessibilityInfo;

        @Nullable
        private final Editable editable;

        @NotNull
        private final String title;

        @Nullable
        private final Currency totalPrice;

        public Model(@NotNull String str, @Nullable Editable editable, @Nullable Currency currency, @Nullable AccessibilityInfo accessibilityInfo) {
            Intrinsics.checkNotNullParameter(str, "title");
            this.title = str;
            this.editable = editable;
            this.totalPrice = currency;
            this.accessibilityInfo = accessibilityInfo;
        }

        @Nullable
        public final AccessibilityInfo getAccessibilityInfo() {
            return this.accessibilityInfo;
        }

        @Nullable
        public final Editable getEditable() {
            return this.editable;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final Currency getTotalPrice() {
            return this.totalPrice;
        }

        @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductRecyclerViewType, com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 804;
        }

        public /* synthetic */ Model(String str, Editable editable, Currency currency, AccessibilityInfo accessibilityInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : editable, (i & 4) != 0 ? null : currency, (i & 8) != 0 ? null : accessibilityInfo);
        }
    }
}
