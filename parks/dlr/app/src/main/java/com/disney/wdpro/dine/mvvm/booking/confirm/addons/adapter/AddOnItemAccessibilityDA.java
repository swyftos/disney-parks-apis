package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.content.Context;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.dine.mvvm.common.model.ContentDescriptionBuilderExtKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnItemAccessibilityDA implements com.disney.wdpro.commons.adapter.a<AddOnItemDA.ViewHolder, AddOnItemDA.Model> {
    @Inject
    public AddOnItemAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull AddOnItemDA.ViewHolder holder, @NotNull AddOnItemDA.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardView root = holder.getBinding().getRoot();
        d dVarM = new d(holder.getBinding().getRoot().getContext()).f(item.getName()).m(item.getDescription());
        Intrinsics.checkNotNullExpressionValue(dVarM, "appendWithSeparator(...)");
        Context context = holder.getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        root.setContentDescription(ContentDescriptionBuilderExtKt.appendPositionWithSeparator(ContentDescriptionBuilderExtKt.appendPriceRangeDescription(dVarM, context, item.getMinPrice(), item.getMaxPrice(), true), item.getAccessibilityPosition(), item.getAccessibilityTotalItems()).k(R.string.accessibility_button_suffix).p());
    }
}
