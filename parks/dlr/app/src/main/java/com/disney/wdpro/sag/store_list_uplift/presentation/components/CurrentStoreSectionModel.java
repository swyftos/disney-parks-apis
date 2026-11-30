package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "", "title", "", "store", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;)V", "getTitle", "()Ljava/lang/String;", "getStore", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CurrentStoreSectionModel {
    public static final int $stable = 8;

    @NotNull
    private final StoreCardModel store;

    @NotNull
    private final String title;

    public CurrentStoreSectionModel(@NotNull String str, @NotNull StoreCardModel storeCardModel) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(storeCardModel, "store");
        this.title = str;
        this.store = storeCardModel;
    }

    public static /* synthetic */ CurrentStoreSectionModel copy$default(CurrentStoreSectionModel currentStoreSectionModel, String str, StoreCardModel storeCardModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = currentStoreSectionModel.title;
        }
        if ((i & 2) != 0) {
            storeCardModel = currentStoreSectionModel.store;
        }
        return currentStoreSectionModel.copy(str, storeCardModel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreCardModel getStore() {
        return this.store;
    }

    @NotNull
    public final CurrentStoreSectionModel copy(@NotNull String title, @NotNull StoreCardModel store) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(store, "store");
        return new CurrentStoreSectionModel(title, store);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentStoreSectionModel)) {
            return false;
        }
        CurrentStoreSectionModel currentStoreSectionModel = (CurrentStoreSectionModel) other;
        return Intrinsics.areEqual(this.title, currentStoreSectionModel.title) && Intrinsics.areEqual(this.store, currentStoreSectionModel.store);
    }

    @NotNull
    public final StoreCardModel getStore() {
        return this.store;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.store.hashCode();
    }

    @NotNull
    public String toString() {
        return "CurrentStoreSectionModel(title=" + this.title + ", store=" + this.store + ")";
    }
}
