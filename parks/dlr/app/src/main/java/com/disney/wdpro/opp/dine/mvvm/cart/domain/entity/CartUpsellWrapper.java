package com.disney.wdpro.opp.dine.mvvm.cart.domain.entity;

import com.disney.wdpro.fnb.commons.util.o;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSellModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.UpsellGif;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "upsellProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "upsellError", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;Ljava/lang/Throwable;)V", "getUpsellProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getUpsellError", "()Ljava/lang/Throwable;", "toCartUpsellModel", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "upsellTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gif", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/UpsellGif;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CartUpsellWrapper {
    public static final int $stable = 8;

    @Nullable
    private final Throwable upsellError;

    @Nullable
    private final MenuProduct upsellProduct;

    public CartUpsellWrapper(@Nullable MenuProduct menuProduct, @Nullable Throwable th) {
        this.upsellProduct = menuProduct;
        this.upsellError = th;
    }

    public static /* synthetic */ CartUpsellWrapper copy$default(CartUpsellWrapper cartUpsellWrapper, MenuProduct menuProduct, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            menuProduct = cartUpsellWrapper.upsellProduct;
        }
        if ((i & 2) != 0) {
            th = cartUpsellWrapper.upsellError;
        }
        return cartUpsellWrapper.copy(menuProduct, th);
    }

    public static /* synthetic */ MobileOrderCartUpSellModel toCartUpsellModel$default(CartUpsellWrapper cartUpsellWrapper, String str, UpsellGif upsellGif, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            upsellGif = null;
        }
        return cartUpsellWrapper.toCartUpsellModel(str, upsellGif);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MenuProduct getUpsellProduct() {
        return this.upsellProduct;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getUpsellError() {
        return this.upsellError;
    }

    @NotNull
    public final CartUpsellWrapper copy(@Nullable MenuProduct upsellProduct, @Nullable Throwable upsellError) {
        return new CartUpsellWrapper(upsellProduct, upsellError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartUpsellWrapper)) {
            return false;
        }
        CartUpsellWrapper cartUpsellWrapper = (CartUpsellWrapper) other;
        return Intrinsics.areEqual(this.upsellProduct, cartUpsellWrapper.upsellProduct) && Intrinsics.areEqual(this.upsellError, cartUpsellWrapper.upsellError);
    }

    @Nullable
    public final Throwable getUpsellError() {
        return this.upsellError;
    }

    @Nullable
    public final MenuProduct getUpsellProduct() {
        return this.upsellProduct;
    }

    public int hashCode() {
        MenuProduct menuProduct = this.upsellProduct;
        int iHashCode = (menuProduct == null ? 0 : menuProduct.hashCode()) * 31;
        Throwable th = this.upsellError;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    @Nullable
    public final MobileOrderCartUpSellModel toCartUpsellModel(@Nullable String upsellTitle, @Nullable UpsellGif gif) {
        MenuProduct menuProduct = this.upsellProduct;
        if (menuProduct == null) {
            return null;
        }
        String id = menuProduct.getId();
        String upsellImageUrl = menuProduct.getUpsellImageUrl();
        String name = menuProduct.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new MobileOrderCartUpSellModel(id, upsellImageUrl, upsellTitle, name, "$" + o.a(Double.valueOf(((double) menuProduct.getPrice()) / 100.0d)), gif);
    }

    @NotNull
    public String toString() {
        return "CartUpsellWrapper(upsellProduct=" + this.upsellProduct + ", upsellError=" + this.upsellError + ")";
    }
}
