package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/DeleteProductResponseWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isCartEmpty", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "errorModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/DeleteProductErrorModel;", "<init>", "(ZLcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/DeleteProductErrorModel;)V", "()Z", "getCartEntry", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "getErrorModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/DeleteProductErrorModel;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeleteProductResponseWrapper {
    public static final int $stable = 8;

    @Nullable
    private final CartEntry cartEntry;

    @Nullable
    private final DeleteProductErrorModel errorModel;
    private final boolean isCartEmpty;

    public DeleteProductResponseWrapper() {
        this(false, null, null, 7, null);
    }

    public static /* synthetic */ DeleteProductResponseWrapper copy$default(DeleteProductResponseWrapper deleteProductResponseWrapper, boolean z, CartEntry cartEntry, DeleteProductErrorModel deleteProductErrorModel, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deleteProductResponseWrapper.isCartEmpty;
        }
        if ((i & 2) != 0) {
            cartEntry = deleteProductResponseWrapper.cartEntry;
        }
        if ((i & 4) != 0) {
            deleteProductErrorModel = deleteProductResponseWrapper.errorModel;
        }
        return deleteProductResponseWrapper.copy(z, cartEntry, deleteProductErrorModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCartEmpty() {
        return this.isCartEmpty;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CartEntry getCartEntry() {
        return this.cartEntry;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeleteProductErrorModel getErrorModel() {
        return this.errorModel;
    }

    @NotNull
    public final DeleteProductResponseWrapper copy(boolean isCartEmpty, @Nullable CartEntry cartEntry, @Nullable DeleteProductErrorModel errorModel) {
        return new DeleteProductResponseWrapper(isCartEmpty, cartEntry, errorModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteProductResponseWrapper)) {
            return false;
        }
        DeleteProductResponseWrapper deleteProductResponseWrapper = (DeleteProductResponseWrapper) other;
        return this.isCartEmpty == deleteProductResponseWrapper.isCartEmpty && Intrinsics.areEqual(this.cartEntry, deleteProductResponseWrapper.cartEntry) && Intrinsics.areEqual(this.errorModel, deleteProductResponseWrapper.errorModel);
    }

    @Nullable
    public final CartEntry getCartEntry() {
        return this.cartEntry;
    }

    @Nullable
    public final DeleteProductErrorModel getErrorModel() {
        return this.errorModel;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isCartEmpty) * 31;
        CartEntry cartEntry = this.cartEntry;
        int iHashCode2 = (iHashCode + (cartEntry == null ? 0 : cartEntry.hashCode())) * 31;
        DeleteProductErrorModel deleteProductErrorModel = this.errorModel;
        return iHashCode2 + (deleteProductErrorModel != null ? deleteProductErrorModel.hashCode() : 0);
    }

    public final boolean isCartEmpty() {
        return this.isCartEmpty;
    }

    @NotNull
    public String toString() {
        return "DeleteProductResponseWrapper(isCartEmpty=" + this.isCartEmpty + ", cartEntry=" + this.cartEntry + ", errorModel=" + this.errorModel + ")";
    }

    public DeleteProductResponseWrapper(boolean z, @Nullable CartEntry cartEntry, @Nullable DeleteProductErrorModel deleteProductErrorModel) {
        this.isCartEmpty = z;
        this.cartEntry = cartEntry;
        this.errorModel = deleteProductErrorModel;
    }

    public /* synthetic */ DeleteProductResponseWrapper(boolean z, CartEntry cartEntry, DeleteProductErrorModel deleteProductErrorModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : cartEntry, (i & 4) != 0 ? null : deleteProductErrorModel);
    }
}
