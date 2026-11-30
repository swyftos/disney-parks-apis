package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/BasketResponse;", "", "basket", "Lcom/disney/wdpro/ma/orion/services/ea/models/Basket;", "commerceInput", "Lcom/disney/wdpro/ma/orion/services/ea/models/CommerceInput;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/Basket;Lcom/disney/wdpro/ma/orion/services/ea/models/CommerceInput;)V", "getBasket", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Basket;", "getCommerceInput", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CommerceInput;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BasketResponse {

    @NotNull
    private final Basket basket;

    @NotNull
    private final CommerceInput commerceInput;

    public BasketResponse(@NotNull Basket basket, @NotNull CommerceInput commerceInput) {
        Intrinsics.checkNotNullParameter(basket, "basket");
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        this.basket = basket;
        this.commerceInput = commerceInput;
    }

    public static /* synthetic */ BasketResponse copy$default(BasketResponse basketResponse, Basket basket, CommerceInput commerceInput, int i, Object obj) {
        if ((i & 1) != 0) {
            basket = basketResponse.basket;
        }
        if ((i & 2) != 0) {
            commerceInput = basketResponse.commerceInput;
        }
        return basketResponse.copy(basket, commerceInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Basket getBasket() {
        return this.basket;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    public final BasketResponse copy(@NotNull Basket basket, @NotNull CommerceInput commerceInput) {
        Intrinsics.checkNotNullParameter(basket, "basket");
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        return new BasketResponse(basket, commerceInput);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketResponse)) {
            return false;
        }
        BasketResponse basketResponse = (BasketResponse) other;
        return Intrinsics.areEqual(this.basket, basketResponse.basket) && Intrinsics.areEqual(this.commerceInput, basketResponse.commerceInput);
    }

    @NotNull
    public final Basket getBasket() {
        return this.basket;
    }

    @NotNull
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    public int hashCode() {
        return (this.basket.hashCode() * 31) + this.commerceInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "BasketResponse(basket=" + this.basket + ", commerceInput=" + this.commerceInput + ")";
    }
}
