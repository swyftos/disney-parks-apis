package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/CartCardCopyModel;", OppStringUtils.EMPTY_STRING, "ddpItemModifyCopyModel", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyCopyModel;", "ddpCartItemFooterCopyModel", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemFooterCopyModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyCopyModel;Lcom/disney/wdpro/opp/dine/ui/model/CartItemFooterCopyModel;)V", "getDdpItemModifyCopyModel", "()Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyCopyModel;", "getDdpCartItemFooterCopyModel", "()Lcom/disney/wdpro/opp/dine/ui/model/CartItemFooterCopyModel;", "component1", "component2", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CartCardCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final CartItemFooterCopyModel ddpCartItemFooterCopyModel;

    @NotNull
    private final DinePlanCartItemModifyCopyModel ddpItemModifyCopyModel;

    public CartCardCopyModel(@NotNull DinePlanCartItemModifyCopyModel dinePlanCartItemModifyCopyModel, @NotNull CartItemFooterCopyModel cartItemFooterCopyModel) {
        Intrinsics.checkNotNullParameter(dinePlanCartItemModifyCopyModel, "ddpItemModifyCopyModel");
        Intrinsics.checkNotNullParameter(cartItemFooterCopyModel, "ddpCartItemFooterCopyModel");
        this.ddpItemModifyCopyModel = dinePlanCartItemModifyCopyModel;
        this.ddpCartItemFooterCopyModel = cartItemFooterCopyModel;
    }

    public static /* synthetic */ CartCardCopyModel copy$default(CartCardCopyModel cartCardCopyModel, DinePlanCartItemModifyCopyModel dinePlanCartItemModifyCopyModel, CartItemFooterCopyModel cartItemFooterCopyModel, int i, Object obj) {
        if ((i & 1) != 0) {
            dinePlanCartItemModifyCopyModel = cartCardCopyModel.ddpItemModifyCopyModel;
        }
        if ((i & 2) != 0) {
            cartItemFooterCopyModel = cartCardCopyModel.ddpCartItemFooterCopyModel;
        }
        return cartCardCopyModel.copy(dinePlanCartItemModifyCopyModel, cartItemFooterCopyModel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DinePlanCartItemModifyCopyModel getDdpItemModifyCopyModel() {
        return this.ddpItemModifyCopyModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CartItemFooterCopyModel getDdpCartItemFooterCopyModel() {
        return this.ddpCartItemFooterCopyModel;
    }

    @NotNull
    public final CartCardCopyModel copy(@NotNull DinePlanCartItemModifyCopyModel ddpItemModifyCopyModel, @NotNull CartItemFooterCopyModel ddpCartItemFooterCopyModel) {
        Intrinsics.checkNotNullParameter(ddpItemModifyCopyModel, "ddpItemModifyCopyModel");
        Intrinsics.checkNotNullParameter(ddpCartItemFooterCopyModel, "ddpCartItemFooterCopyModel");
        return new CartCardCopyModel(ddpItemModifyCopyModel, ddpCartItemFooterCopyModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartCardCopyModel)) {
            return false;
        }
        CartCardCopyModel cartCardCopyModel = (CartCardCopyModel) other;
        return Intrinsics.areEqual(this.ddpItemModifyCopyModel, cartCardCopyModel.ddpItemModifyCopyModel) && Intrinsics.areEqual(this.ddpCartItemFooterCopyModel, cartCardCopyModel.ddpCartItemFooterCopyModel);
    }

    @NotNull
    public final CartItemFooterCopyModel getDdpCartItemFooterCopyModel() {
        return this.ddpCartItemFooterCopyModel;
    }

    @NotNull
    public final DinePlanCartItemModifyCopyModel getDdpItemModifyCopyModel() {
        return this.ddpItemModifyCopyModel;
    }

    public int hashCode() {
        return (this.ddpItemModifyCopyModel.hashCode() * 31) + this.ddpCartItemFooterCopyModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "CartCardCopyModel(ddpItemModifyCopyModel=" + this.ddpItemModifyCopyModel + ", ddpCartItemFooterCopyModel=" + this.ddpCartItemFooterCopyModel + ")";
    }
}
