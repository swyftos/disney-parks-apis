package com.disney.wdpro.opp.dine.mvvm.cart.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooterModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartDataWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "items", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "footer", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;)V", "getItems", "()Ljava/util/List;", "getFooter", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CartDataWrapper {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCartFooterModel footer;

    @NotNull
    private final List<MobileOrderCartItemModel> items;

    public CartDataWrapper(@NotNull List<MobileOrderCartItemModel> list, @NotNull MobileOrderCartFooterModel mobileOrderCartFooterModel) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(mobileOrderCartFooterModel, "footer");
        this.items = list;
        this.footer = mobileOrderCartFooterModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartDataWrapper copy$default(CartDataWrapper cartDataWrapper, List list, MobileOrderCartFooterModel mobileOrderCartFooterModel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cartDataWrapper.items;
        }
        if ((i & 2) != 0) {
            mobileOrderCartFooterModel = cartDataWrapper.footer;
        }
        return cartDataWrapper.copy(list, mobileOrderCartFooterModel);
    }

    @NotNull
    public final List<MobileOrderCartItemModel> component1() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileOrderCartFooterModel getFooter() {
        return this.footer;
    }

    @NotNull
    public final CartDataWrapper copy(@NotNull List<MobileOrderCartItemModel> items, @NotNull MobileOrderCartFooterModel footer) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(footer, "footer");
        return new CartDataWrapper(items, footer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartDataWrapper)) {
            return false;
        }
        CartDataWrapper cartDataWrapper = (CartDataWrapper) other;
        return Intrinsics.areEqual(this.items, cartDataWrapper.items) && Intrinsics.areEqual(this.footer, cartDataWrapper.footer);
    }

    @NotNull
    public final MobileOrderCartFooterModel getFooter() {
        return this.footer;
    }

    @NotNull
    public final List<MobileOrderCartItemModel> getItems() {
        return this.items;
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.footer.hashCode();
    }

    @NotNull
    public String toString() {
        return "CartDataWrapper(items=" + this.items + ", footer=" + this.footer + ")";
    }
}
