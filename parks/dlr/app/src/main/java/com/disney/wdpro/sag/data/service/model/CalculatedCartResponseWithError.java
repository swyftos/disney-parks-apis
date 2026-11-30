package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponseWithError;", "", "calculatedCart", "Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponse;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponse;Ljava/lang/Exception;)V", "getCalculatedCart", "()Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponse;", "getError", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CalculatedCartResponseWithError {
    public static final int $stable = 8;

    @Nullable
    private final CalculatedCartResponse calculatedCart;

    @Nullable
    private final Exception error;

    public CalculatedCartResponseWithError(@Nullable CalculatedCartResponse calculatedCartResponse, @Nullable Exception exc) {
        this.calculatedCart = calculatedCartResponse;
        this.error = exc;
    }

    public static /* synthetic */ CalculatedCartResponseWithError copy$default(CalculatedCartResponseWithError calculatedCartResponseWithError, CalculatedCartResponse calculatedCartResponse, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            calculatedCartResponse = calculatedCartResponseWithError.calculatedCart;
        }
        if ((i & 2) != 0) {
            exc = calculatedCartResponseWithError.error;
        }
        return calculatedCartResponseWithError.copy(calculatedCartResponse, exc);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CalculatedCartResponse getCalculatedCart() {
        return this.calculatedCart;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    @NotNull
    public final CalculatedCartResponseWithError copy(@Nullable CalculatedCartResponse calculatedCart, @Nullable Exception error) {
        return new CalculatedCartResponseWithError(calculatedCart, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculatedCartResponseWithError)) {
            return false;
        }
        CalculatedCartResponseWithError calculatedCartResponseWithError = (CalculatedCartResponseWithError) other;
        return Intrinsics.areEqual(this.calculatedCart, calculatedCartResponseWithError.calculatedCart) && Intrinsics.areEqual(this.error, calculatedCartResponseWithError.error);
    }

    @Nullable
    public final CalculatedCartResponse getCalculatedCart() {
        return this.calculatedCart;
    }

    @Nullable
    public final Exception getError() {
        return this.error;
    }

    public int hashCode() {
        CalculatedCartResponse calculatedCartResponse = this.calculatedCart;
        int iHashCode = (calculatedCartResponse == null ? 0 : calculatedCartResponse.hashCode()) * 31;
        Exception exc = this.error;
        return iHashCode + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CalculatedCartResponseWithError(calculatedCart=" + this.calculatedCart + ", error=" + this.error + ")";
    }
}
