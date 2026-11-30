package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartViewModeWrapper;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", OppStringUtils.EMPTY_STRING, "imageUrl", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;", "cartItemTitleRecyclerModel", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "modifiers", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "comboModifiers", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;Ljava/util/List;Ljava/util/List;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;", "getCartItemTitleRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;", "Ljava/util/List;", "getModifiers", "()Ljava/util/List;", "getComboModifiers", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartViewModeWrapper extends com.disney.wdpro.fnb.commons.adapter.b {
    public static final int $stable = 8;

    @NotNull
    private final CartItemTitleRecyclerModel cartItemTitleRecyclerModel;

    @NotNull
    private final List<ReceiptModifierComboMealRecyclerModel> comboModifiers;

    @Nullable
    private final String imageUrl;

    @NotNull
    private final List<ReceiptModifierRecyclerModel> modifiers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DinePlanCartViewModeWrapper(@Nullable String str, @NotNull CartItemTitleRecyclerModel cartItemTitleRecyclerModel, @NotNull List<? extends ReceiptModifierRecyclerModel> list, @NotNull List<ReceiptModifierComboMealRecyclerModel> list2) {
        super(false, 1, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(cartItemTitleRecyclerModel, "cartItemTitleRecyclerModel");
        Intrinsics.checkNotNullParameter(list, "modifiers");
        Intrinsics.checkNotNullParameter(list2, "comboModifiers");
        this.imageUrl = str;
        this.cartItemTitleRecyclerModel = cartItemTitleRecyclerModel;
        this.modifiers = list;
        this.comboModifiers = list2;
    }

    @NotNull
    public final CartItemTitleRecyclerModel getCartItemTitleRecyclerModel() {
        return this.cartItemTitleRecyclerModel;
    }

    @NotNull
    public final List<ReceiptModifierComboMealRecyclerModel> getComboModifiers() {
        return this.comboModifiers;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final List<ReceiptModifierRecyclerModel> getModifiers() {
        return this.modifiers;
    }

    public int getViewType() {
        return 2902;
    }
}
