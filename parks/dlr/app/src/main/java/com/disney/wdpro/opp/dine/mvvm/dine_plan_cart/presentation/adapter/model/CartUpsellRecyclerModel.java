package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.CartUpsellDA;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.common.base.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u001f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "product", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "titleLabel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gifLoopCount", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;Ljava/lang/String;I)V", "getViewType", "()I", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "obj", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "hashCode", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "Ljava/lang/String;", "getTitleLabel", "()Ljava/lang/String;", "I", "getGifLoopCount", "getImageUrl", "imageUrl", "getTitle", "title", "getPrice", "price", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CartUpsellRecyclerModel extends b {
    public static final int $stable = 8;
    private final int gifLoopCount;

    @NotNull
    private final MenuProduct product;

    @Nullable
    private final String titleLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartUpsellRecyclerModel(@NotNull MenuProduct menuProduct, @Nullable String str, int i) {
        super(false, 1, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(menuProduct, "product");
        this.product = menuProduct;
        this.titleLabel = str;
        this.gifLoopCount = i;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !Intrinsics.areEqual(CartUpsellRecyclerModel.class, obj.getClass())) {
            return false;
        }
        CartUpsellRecyclerModel cartUpsellRecyclerModel = (CartUpsellRecyclerModel) obj;
        return o.a(Boolean.valueOf(isEnabled()), Boolean.valueOf(cartUpsellRecyclerModel.isEnabled())) && o.a(this.product, cartUpsellRecyclerModel.product);
    }

    public final int getGifLoopCount() {
        return this.gifLoopCount;
    }

    @Nullable
    public final String getImageUrl() {
        return this.product.getFeaturedImageUrl();
    }

    public final int getPrice() {
        return this.product.getPrice();
    }

    @NotNull
    public final MenuProduct getProduct() {
        return this.product;
    }

    @Nullable
    public final String getTitle() {
        return this.product.getName();
    }

    @Nullable
    public final String getTitleLabel() {
        return this.titleLabel;
    }

    public int getViewType() {
        return CartUpsellDA.VIEW_TYPE;
    }

    public int hashCode() {
        return o.b(new Object[]{Boolean.valueOf(isEnabled()), this.product});
    }
}
