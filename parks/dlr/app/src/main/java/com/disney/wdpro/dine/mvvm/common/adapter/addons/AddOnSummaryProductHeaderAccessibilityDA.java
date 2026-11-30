package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.content.Context;
import android.widget.TextView;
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
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryProductHeaderAccessibilityDA implements com.disney.wdpro.commons.adapter.a<AddOnSummaryProductHeaderDA.ViewHolder, AddOnSummaryProductHeaderDA.Model> {
    @Inject
    public AddOnSummaryProductHeaderAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull AddOnSummaryProductHeaderDA.ViewHolder holder, @NotNull AddOnSummaryProductHeaderDA.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = holder.getBinding().getRoot().getContext();
        d dVarK = new d(context).f(item.getTitle()).k(R.string.dine_accessibility_heading_suffix);
        Currency totalPrice = item.getTotalPrice();
        if (item.getEditable() == null && totalPrice != null) {
            Intrinsics.checkNotNull(dVarK);
            Intrinsics.checkNotNull(context);
            ContentDescriptionBuilderExtKt.appendPriceDescription(dVarK, context, totalPrice, true);
        }
        AddOnSummaryProductHeaderDA.AccessibilityInfo accessibilityInfo = item.getAccessibilityInfo();
        if (accessibilityInfo != null) {
            String quantityAccessibilityLabel = accessibilityInfo.getQuantityAccessibilityLabel();
            dVarK.m(quantityAccessibilityLabel != null ? StringsKt.replace$default(quantityAccessibilityLabel, "[quantity]", String.valueOf(accessibilityInfo.getQuantity()), false, 4, (Object) null) : null);
            Intrinsics.checkNotNull(dVarK);
            Intrinsics.checkNotNull(context);
            ContentDescriptionBuilderExtKt.appendPriceDescription$default(dVarK, context, accessibilityInfo.getUnitPrice(), false, 4, null);
            dVarK.f(accessibilityInfo.getQuantityPriceEachAccessibilityLabel());
            if (accessibilityInfo.getTotalPrice() != null) {
                ContentDescriptionBuilderExtKt.appendPriceDescription(dVarK, context, accessibilityInfo.getTotalPrice(), true);
            }
        }
        TextView header = holder.getHeader();
        header.setContentDescription(dVarK.p());
        ViewExtensionsKt.setAccessibilityDelegateActions(header, true, new Pair[0]);
        ViewExtensionsKt.setAccessibilityDelegateActions(holder.getEditButton(), true, new Pair[0]);
    }
}
