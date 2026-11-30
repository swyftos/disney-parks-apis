package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreClickEvent;", "", "storeId", "", "storeName", "isButtonClick", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getStoreId", "()Ljava/lang/String;", "getStoreName", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoreClickEvent {
    public static final int $stable = 0;
    private final boolean isButtonClick;

    @NotNull
    private final String storeId;

    @NotNull
    private final String storeName;

    public StoreClickEvent(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "storeId");
        Intrinsics.checkNotNullParameter(str2, "storeName");
        this.storeId = str;
        this.storeName = str2;
        this.isButtonClick = z;
    }

    public static /* synthetic */ StoreClickEvent copy$default(StoreClickEvent storeClickEvent, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storeClickEvent.storeId;
        }
        if ((i & 2) != 0) {
            str2 = storeClickEvent.storeName;
        }
        if ((i & 4) != 0) {
            z = storeClickEvent.isButtonClick;
        }
        return storeClickEvent.copy(str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreName() {
        return this.storeName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsButtonClick() {
        return this.isButtonClick;
    }

    @NotNull
    public final StoreClickEvent copy(@NotNull String storeId, @NotNull String storeName, boolean isButtonClick) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        return new StoreClickEvent(storeId, storeName, isButtonClick);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreClickEvent)) {
            return false;
        }
        StoreClickEvent storeClickEvent = (StoreClickEvent) other;
        return Intrinsics.areEqual(this.storeId, storeClickEvent.storeId) && Intrinsics.areEqual(this.storeName, storeClickEvent.storeName) && this.isButtonClick == storeClickEvent.isButtonClick;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String getStoreName() {
        return this.storeName;
    }

    public int hashCode() {
        return (((this.storeId.hashCode() * 31) + this.storeName.hashCode()) * 31) + Boolean.hashCode(this.isButtonClick);
    }

    public final boolean isButtonClick() {
        return this.isButtonClick;
    }

    @NotNull
    public String toString() {
        return "StoreClickEvent(storeId=" + this.storeId + ", storeName=" + this.storeName + ", isButtonClick=" + this.isButtonClick + ")";
    }
}
