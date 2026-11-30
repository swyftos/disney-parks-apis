package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/CartModifierComboTitleAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA;", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "<init>", "()V", "holder", "model", OppStringUtils.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CartModifierComboTitleAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseCartModifierComboTitleDA.ViewHolder, ReceiptModifierComboMealRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull BaseCartModifierComboTitleDA.ViewHolder holder, @NotNull ReceiptModifierComboMealRecyclerModel model) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        Integer positionAccessibility = model.getPositionAccessibility();
        if (positionAccessibility == null || model.getTotalItemsAccessibility() == null) {
            return;
        }
        if (positionAccessibility.intValue() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(holder.getTitleFirstFormat(), Arrays.copyOf(new Object[]{model.getTotalItemsAccessibility(), positionAccessibility, model.getTitle()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(holder.getTitleRegularFormat(), Arrays.copyOf(new Object[]{positionAccessibility, model.getTitle()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        CharSequence charSequenceP = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext()).f(str).p();
        Intrinsics.checkNotNullExpressionValue(charSequenceP, "toCharSequence(...)");
        holder.setTitleContentDescription(charSequenceP);
    }
}
