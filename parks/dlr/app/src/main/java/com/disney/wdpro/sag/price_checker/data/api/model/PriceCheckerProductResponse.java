package com.disney.wdpro.sag.price_checker.data.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.StoreStatus;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProductResponse;", "Landroid/os/Parcelable;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;", "store", "Lcom/disney/wdpro/sag/data/service/model/StoreStatus;", "<init>", "(Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;Lcom/disney/wdpro/sag/data/service/model/StoreStatus;)V", "getItem", "()Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;", "getStore", "()Lcom/disney/wdpro/sag/data/service/model/StoreStatus;", "getBagItem", "Lcom/disney/wdpro/sag/data/model/BagItem;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PriceCheckerProductResponse implements Parcelable {

    @NotNull
    private final PriceCheckerProduct item;

    @NotNull
    private final StoreStatus store;

    @NotNull
    public static final Parcelable.Creator<PriceCheckerProductResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PriceCheckerProductResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceCheckerProductResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PriceCheckerProductResponse(PriceCheckerProduct.CREATOR.createFromParcel(parcel), StoreStatus.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceCheckerProductResponse[] newArray(int i) {
            return new PriceCheckerProductResponse[i];
        }
    }

    public PriceCheckerProductResponse(@NotNull PriceCheckerProduct priceCheckerProduct, @NotNull StoreStatus storeStatus) {
        Intrinsics.checkNotNullParameter(priceCheckerProduct, ScanAndGoApiPathConstants.PATH_ITEM);
        Intrinsics.checkNotNullParameter(storeStatus, "store");
        this.item = priceCheckerProduct;
        this.store = storeStatus;
    }

    public static /* synthetic */ PriceCheckerProductResponse copy$default(PriceCheckerProductResponse priceCheckerProductResponse, PriceCheckerProduct priceCheckerProduct, StoreStatus storeStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            priceCheckerProduct = priceCheckerProductResponse.item;
        }
        if ((i & 2) != 0) {
            storeStatus = priceCheckerProductResponse.store;
        }
        return priceCheckerProductResponse.copy(priceCheckerProduct, storeStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PriceCheckerProduct getItem() {
        return this.item;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreStatus getStore() {
        return this.store;
    }

    @NotNull
    public final PriceCheckerProductResponse copy(@NotNull PriceCheckerProduct item, @NotNull StoreStatus store) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        Intrinsics.checkNotNullParameter(store, "store");
        return new PriceCheckerProductResponse(item, store);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceCheckerProductResponse)) {
            return false;
        }
        PriceCheckerProductResponse priceCheckerProductResponse = (PriceCheckerProductResponse) other;
        return Intrinsics.areEqual(this.item, priceCheckerProductResponse.item) && Intrinsics.areEqual(this.store, priceCheckerProductResponse.store);
    }

    @NotNull
    public final BagItem getBagItem() {
        return BagItemsExtKt.toBagItem(this.item);
    }

    @NotNull
    public final PriceCheckerProduct getItem() {
        return this.item;
    }

    @NotNull
    public final StoreStatus getStore() {
        return this.store;
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + this.store.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceCheckerProductResponse(item=" + this.item + ", store=" + this.store + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.item.writeToParcel(dest, flags);
        this.store.writeToParcel(dest, flags);
    }
}
