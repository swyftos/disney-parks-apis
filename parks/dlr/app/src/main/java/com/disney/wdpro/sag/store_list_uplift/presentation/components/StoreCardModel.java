package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;", "", "storeId", "", "storeName", "parkName", "scheduledHours", "", "imageUrl", "buttonLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getStoreId", "()Ljava/lang/String;", "getStoreName", "getParkName", "getScheduledHours", "()Ljava/util/List;", "getImageUrl", "getButtonLabel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoreCardModel {
    public static final int $stable = 8;

    @Nullable
    private final String buttonLabel;

    @Nullable
    private final String imageUrl;

    @NotNull
    private final String parkName;

    @NotNull
    private final List<String> scheduledHours;

    @NotNull
    private final String storeId;

    @NotNull
    private final String storeName;

    public StoreCardModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "storeId");
        Intrinsics.checkNotNullParameter(str2, "storeName");
        Intrinsics.checkNotNullParameter(str3, "parkName");
        Intrinsics.checkNotNullParameter(list, "scheduledHours");
        this.storeId = str;
        this.storeName = str2;
        this.parkName = str3;
        this.scheduledHours = list;
        this.imageUrl = str4;
        this.buttonLabel = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreCardModel copy$default(StoreCardModel storeCardModel, String str, String str2, String str3, List list, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storeCardModel.storeId;
        }
        if ((i & 2) != 0) {
            str2 = storeCardModel.storeName;
        }
        if ((i & 4) != 0) {
            str3 = storeCardModel.parkName;
        }
        if ((i & 8) != 0) {
            list = storeCardModel.scheduledHours;
        }
        if ((i & 16) != 0) {
            str4 = storeCardModel.imageUrl;
        }
        if ((i & 32) != 0) {
            str5 = storeCardModel.buttonLabel;
        }
        String str6 = str4;
        String str7 = str5;
        return storeCardModel.copy(str, str2, str3, list, str6, str7);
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

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final List<String> component4() {
        return this.scheduledHours;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final StoreCardModel copy(@NotNull String storeId, @NotNull String storeName, @NotNull String parkName, @NotNull List<String> scheduledHours, @Nullable String imageUrl, @Nullable String buttonLabel) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(scheduledHours, "scheduledHours");
        return new StoreCardModel(storeId, storeName, parkName, scheduledHours, imageUrl, buttonLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreCardModel)) {
            return false;
        }
        StoreCardModel storeCardModel = (StoreCardModel) other;
        return Intrinsics.areEqual(this.storeId, storeCardModel.storeId) && Intrinsics.areEqual(this.storeName, storeCardModel.storeName) && Intrinsics.areEqual(this.parkName, storeCardModel.parkName) && Intrinsics.areEqual(this.scheduledHours, storeCardModel.scheduledHours) && Intrinsics.areEqual(this.imageUrl, storeCardModel.imageUrl) && Intrinsics.areEqual(this.buttonLabel, storeCardModel.buttonLabel);
    }

    @Nullable
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final List<String> getScheduledHours() {
        return this.scheduledHours;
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
        int iHashCode = ((((((this.storeId.hashCode() * 31) + this.storeName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.scheduledHours.hashCode()) * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoreCardModel(storeId=" + this.storeId + ", storeName=" + this.storeName + ", parkName=" + this.parkName + ", scheduledHours=" + this.scheduledHours + ", imageUrl=" + this.imageUrl + ", buttonLabel=" + this.buttonLabel + ")";
    }

    public /* synthetic */ StoreCardModel(String str, String str2, String str3, List list, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, str4, (i & 32) != 0 ? null : str5);
    }
}
