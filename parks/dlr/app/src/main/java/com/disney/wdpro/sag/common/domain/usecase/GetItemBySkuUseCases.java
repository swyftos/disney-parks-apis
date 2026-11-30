package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;", "", "getSavedCart", "Lcom/disney/wdpro/sag/common/domain/usecase/GetSavedCartUseCase;", "deleteSavedCart", "Lcom/disney/wdpro/sag/common/domain/usecase/DeleteSavedCartUseCase;", "isTutorialAlreadySeen", "Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "<init>", "(Lcom/disney/wdpro/sag/common/domain/usecase/GetSavedCartUseCase;Lcom/disney/wdpro/sag/common/domain/usecase/DeleteSavedCartUseCase;Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;)V", "getGetSavedCart", "()Lcom/disney/wdpro/sag/common/domain/usecase/GetSavedCartUseCase;", "getDeleteSavedCart", "()Lcom/disney/wdpro/sag/common/domain/usecase/DeleteSavedCartUseCase;", "()Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetItemBySkuUseCases {
    public static final int $stable = 8;

    @NotNull
    private final DeleteSavedCartUseCase deleteSavedCart;

    @NotNull
    private final GetSavedCartUseCase getSavedCart;

    @NotNull
    private final IsTutorialAlreadySeenUseCase isTutorialAlreadySeen;

    @Inject
    public GetItemBySkuUseCases(@NotNull GetSavedCartUseCase getSavedCartUseCase, @NotNull DeleteSavedCartUseCase deleteSavedCartUseCase, @NotNull IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase) {
        Intrinsics.checkNotNullParameter(getSavedCartUseCase, "getSavedCart");
        Intrinsics.checkNotNullParameter(deleteSavedCartUseCase, "deleteSavedCart");
        Intrinsics.checkNotNullParameter(isTutorialAlreadySeenUseCase, "isTutorialAlreadySeen");
        this.getSavedCart = getSavedCartUseCase;
        this.deleteSavedCart = deleteSavedCartUseCase;
        this.isTutorialAlreadySeen = isTutorialAlreadySeenUseCase;
    }

    public static /* synthetic */ GetItemBySkuUseCases copy$default(GetItemBySkuUseCases getItemBySkuUseCases, GetSavedCartUseCase getSavedCartUseCase, DeleteSavedCartUseCase deleteSavedCartUseCase, IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            getSavedCartUseCase = getItemBySkuUseCases.getSavedCart;
        }
        if ((i & 2) != 0) {
            deleteSavedCartUseCase = getItemBySkuUseCases.deleteSavedCart;
        }
        if ((i & 4) != 0) {
            isTutorialAlreadySeenUseCase = getItemBySkuUseCases.isTutorialAlreadySeen;
        }
        return getItemBySkuUseCases.copy(getSavedCartUseCase, deleteSavedCartUseCase, isTutorialAlreadySeenUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetSavedCartUseCase getGetSavedCart() {
        return this.getSavedCart;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeleteSavedCartUseCase getDeleteSavedCart() {
        return this.deleteSavedCart;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IsTutorialAlreadySeenUseCase getIsTutorialAlreadySeen() {
        return this.isTutorialAlreadySeen;
    }

    @NotNull
    public final GetItemBySkuUseCases copy(@NotNull GetSavedCartUseCase getSavedCart, @NotNull DeleteSavedCartUseCase deleteSavedCart, @NotNull IsTutorialAlreadySeenUseCase isTutorialAlreadySeen) {
        Intrinsics.checkNotNullParameter(getSavedCart, "getSavedCart");
        Intrinsics.checkNotNullParameter(deleteSavedCart, "deleteSavedCart");
        Intrinsics.checkNotNullParameter(isTutorialAlreadySeen, "isTutorialAlreadySeen");
        return new GetItemBySkuUseCases(getSavedCart, deleteSavedCart, isTutorialAlreadySeen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetItemBySkuUseCases)) {
            return false;
        }
        GetItemBySkuUseCases getItemBySkuUseCases = (GetItemBySkuUseCases) other;
        return Intrinsics.areEqual(this.getSavedCart, getItemBySkuUseCases.getSavedCart) && Intrinsics.areEqual(this.deleteSavedCart, getItemBySkuUseCases.deleteSavedCart) && Intrinsics.areEqual(this.isTutorialAlreadySeen, getItemBySkuUseCases.isTutorialAlreadySeen);
    }

    @NotNull
    public final DeleteSavedCartUseCase getDeleteSavedCart() {
        return this.deleteSavedCart;
    }

    @NotNull
    public final GetSavedCartUseCase getGetSavedCart() {
        return this.getSavedCart;
    }

    public int hashCode() {
        return (((this.getSavedCart.hashCode() * 31) + this.deleteSavedCart.hashCode()) * 31) + this.isTutorialAlreadySeen.hashCode();
    }

    @NotNull
    public final IsTutorialAlreadySeenUseCase isTutorialAlreadySeen() {
        return this.isTutorialAlreadySeen;
    }

    @NotNull
    public String toString() {
        return "GetItemBySkuUseCases(getSavedCart=" + this.getSavedCart + ", deleteSavedCart=" + this.deleteSavedCart + ", isTutorialAlreadySeen=" + this.isTutorialAlreadySeen + ")";
    }
}
