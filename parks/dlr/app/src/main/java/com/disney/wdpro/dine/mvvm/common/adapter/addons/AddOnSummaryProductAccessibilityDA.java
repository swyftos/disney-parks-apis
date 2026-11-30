package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.mvvm.common.model.ContentDescriptionBuilderExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.utils.Currency;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$Model;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA$Model;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryProductAccessibilityDA implements com.disney.wdpro.commons.adapter.a<AddOnSummaryProductDA.ViewHolder, AddOnSummaryProductDA.Model> {
    @Inject
    public AddOnSummaryProductAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull AddOnSummaryProductDA.ViewHolder holder, @NotNull AddOnSummaryProductDA.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ConstraintLayout root = holder.getBinding().getRoot();
        Intrinsics.checkNotNull(root);
        ViewExtensionsKt.setAccessibilityDelegateActions(root, true, new Pair[0]);
        d dVarF = new d(root.getContext()).f(item.getName());
        Currency totalPrice = item.getTotalPrice();
        if (totalPrice != null) {
            Intrinsics.checkNotNull(dVarF);
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ContentDescriptionBuilderExtKt.appendPriceDescription(dVarF, context, totalPrice, true);
        }
        dVarF.m(root.getContext().getString(R.string.dine_add_on_summary_quantity_accessibility, Integer.valueOf(item.getAccessibilityQuantity())));
        Intrinsics.checkNotNull(dVarF);
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ContentDescriptionBuilderExtKt.appendPriceDescription$default(dVarF, context2, item.getAccessibilityUnitPrice(), false, 4, null);
        dVarF.a(R.string.dine_add_on_summary_price_each_accessibility);
        root.setContentDescription(dVarF.p());
    }
}
