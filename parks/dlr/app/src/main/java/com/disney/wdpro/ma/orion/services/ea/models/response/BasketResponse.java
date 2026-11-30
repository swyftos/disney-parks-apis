package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/BasketResponse;", "", "basket", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Basket;", "commerceInput", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Basket;Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;)V", "getBasket", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Basket;", "getCommerceInput", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BasketResponse {

    @Nullable
    private final Basket basket;

    @Nullable
    private final CommerceInput commerceInput;

    public BasketResponse(@Nullable Basket basket, @Nullable CommerceInput commerceInput) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Basket getBasket() {
        return this.basket;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    public final BasketResponse copy(@Nullable Basket basket, @Nullable CommerceInput commerceInput) {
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

    @Nullable
    public final Basket getBasket() {
        return this.basket;
    }

    @Nullable
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    public int hashCode() {
        Basket basket = this.basket;
        int iHashCode = (basket == null ? 0 : basket.hashCode()) * 31;
        CommerceInput commerceInput = this.commerceInput;
        return iHashCode + (commerceInput != null ? commerceInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BasketResponse(basket=" + this.basket + ", commerceInput=" + this.commerceInput + ")";
    }
}
