package com.disney.wdpro.sag.common.domain.usecase.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/model/GetSavedCartUseCaseModel;", "", "cartSession", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "restoredCartCopyModel", "Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;)V", "getCartSession", "()Lcom/disney/wdpro/sag/checkout/model/CartSession;", "getRestoredCartCopyModel", "()Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetSavedCartUseCaseModel {
    public static final int $stable = 8;

    @NotNull
    private final CartSession cartSession;

    @NotNull
    private final RestoredCartCopyModel restoredCartCopyModel;

    public GetSavedCartUseCaseModel(@NotNull CartSession cartSession, @NotNull RestoredCartCopyModel restoredCartCopyModel) {
        Intrinsics.checkNotNullParameter(cartSession, "cartSession");
        Intrinsics.checkNotNullParameter(restoredCartCopyModel, "restoredCartCopyModel");
        this.cartSession = cartSession;
        this.restoredCartCopyModel = restoredCartCopyModel;
    }

    public static /* synthetic */ GetSavedCartUseCaseModel copy$default(GetSavedCartUseCaseModel getSavedCartUseCaseModel, CartSession cartSession, RestoredCartCopyModel restoredCartCopyModel, int i, Object obj) {
        if ((i & 1) != 0) {
            cartSession = getSavedCartUseCaseModel.cartSession;
        }
        if ((i & 2) != 0) {
            restoredCartCopyModel = getSavedCartUseCaseModel.restoredCartCopyModel;
        }
        return getSavedCartUseCaseModel.copy(cartSession, restoredCartCopyModel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CartSession getCartSession() {
        return this.cartSession;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RestoredCartCopyModel getRestoredCartCopyModel() {
        return this.restoredCartCopyModel;
    }

    @NotNull
    public final GetSavedCartUseCaseModel copy(@NotNull CartSession cartSession, @NotNull RestoredCartCopyModel restoredCartCopyModel) {
        Intrinsics.checkNotNullParameter(cartSession, "cartSession");
        Intrinsics.checkNotNullParameter(restoredCartCopyModel, "restoredCartCopyModel");
        return new GetSavedCartUseCaseModel(cartSession, restoredCartCopyModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetSavedCartUseCaseModel)) {
            return false;
        }
        GetSavedCartUseCaseModel getSavedCartUseCaseModel = (GetSavedCartUseCaseModel) other;
        return Intrinsics.areEqual(this.cartSession, getSavedCartUseCaseModel.cartSession) && Intrinsics.areEqual(this.restoredCartCopyModel, getSavedCartUseCaseModel.restoredCartCopyModel);
    }

    @NotNull
    public final CartSession getCartSession() {
        return this.cartSession;
    }

    @NotNull
    public final RestoredCartCopyModel getRestoredCartCopyModel() {
        return this.restoredCartCopyModel;
    }

    public int hashCode() {
        return (this.cartSession.hashCode() * 31) + this.restoredCartCopyModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetSavedCartUseCaseModel(cartSession=" + this.cartSession + ", restoredCartCopyModel=" + this.restoredCartCopyModel + ")";
    }
}
