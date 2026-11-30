package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionMultiOptionViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionSingleOptionViewBinder;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.utils.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\"\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"getPriceAsCurrency", "Lcom/disney/wdpro/service/utils/Currency;", "Lcom/disney/wdpro/service/model/dining/AddOnProduct;", "toAddOnSelectionSingleOptionViewBinderModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionSingleOptionViewBinder$Model;", "groupId", "", "quantity", "", "toAddOnSelectionMultiOptionViewBinderModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionMultiOptionViewBinder$Model;", "isMultiplePricePoints", "", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AddOnProductExtKt {
    @NotNull
    public static final Currency getPriceAsCurrency(@NotNull AddOnProduct addOnProduct) {
        Intrinsics.checkNotNullParameter(addOnProduct, "<this>");
        return new Currency(addOnProduct.getPrice().getUnitPrice());
    }

    @NotNull
    public static final AddOnSelectionMultiOptionViewBinder.Model toAddOnSelectionMultiOptionViewBinderModel(@NotNull AddOnProduct addOnProduct, @NotNull String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(addOnProduct, "<this>");
        Intrinsics.checkNotNullParameter(str, "groupId");
        String id = addOnProduct.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = addOnProduct.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new AddOnSelectionMultiOptionViewBinder.Model(id, str, name, i, addOnProduct.getMaxQuantity(), getPriceAsCurrency(addOnProduct), z);
    }

    @NotNull
    public static final AddOnSelectionSingleOptionViewBinder.Model toAddOnSelectionSingleOptionViewBinderModel(@NotNull AddOnProduct addOnProduct, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(addOnProduct, "<this>");
        Intrinsics.checkNotNullParameter(str, "groupId");
        String id = addOnProduct.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return new AddOnSelectionSingleOptionViewBinder.Model(id, str, i, addOnProduct.getMaxQuantity(), getPriceAsCurrency(addOnProduct), false, null, 96, null);
    }
}
