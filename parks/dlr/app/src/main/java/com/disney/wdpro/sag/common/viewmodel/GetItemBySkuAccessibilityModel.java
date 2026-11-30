package com.disney.wdpro.sag.common.viewmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "Landroid/os/Parcelable;", "roleForBagIcon", "", "numberOfItemsItemsInBag", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRoleForBagIcon", "()Ljava/lang/String;", "getNumberOfItemsItemsInBag", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetItemBySkuAccessibilityModel implements Parcelable {

    @Nullable
    private final String numberOfItemsItemsInBag;

    @NotNull
    private final String roleForBagIcon;

    @NotNull
    public static final Parcelable.Creator<GetItemBySkuAccessibilityModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GetItemBySkuAccessibilityModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GetItemBySkuAccessibilityModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GetItemBySkuAccessibilityModel(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GetItemBySkuAccessibilityModel[] newArray(int i) {
            return new GetItemBySkuAccessibilityModel[i];
        }
    }

    public GetItemBySkuAccessibilityModel(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "roleForBagIcon");
        this.roleForBagIcon = str;
        this.numberOfItemsItemsInBag = str2;
    }

    public static /* synthetic */ GetItemBySkuAccessibilityModel copy$default(GetItemBySkuAccessibilityModel getItemBySkuAccessibilityModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getItemBySkuAccessibilityModel.roleForBagIcon;
        }
        if ((i & 2) != 0) {
            str2 = getItemBySkuAccessibilityModel.numberOfItemsItemsInBag;
        }
        return getItemBySkuAccessibilityModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoleForBagIcon() {
        return this.roleForBagIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumberOfItemsItemsInBag() {
        return this.numberOfItemsItemsInBag;
    }

    @NotNull
    public final GetItemBySkuAccessibilityModel copy(@NotNull String roleForBagIcon, @Nullable String numberOfItemsItemsInBag) {
        Intrinsics.checkNotNullParameter(roleForBagIcon, "roleForBagIcon");
        return new GetItemBySkuAccessibilityModel(roleForBagIcon, numberOfItemsItemsInBag);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetItemBySkuAccessibilityModel)) {
            return false;
        }
        GetItemBySkuAccessibilityModel getItemBySkuAccessibilityModel = (GetItemBySkuAccessibilityModel) other;
        return Intrinsics.areEqual(this.roleForBagIcon, getItemBySkuAccessibilityModel.roleForBagIcon) && Intrinsics.areEqual(this.numberOfItemsItemsInBag, getItemBySkuAccessibilityModel.numberOfItemsItemsInBag);
    }

    @Nullable
    public final String getNumberOfItemsItemsInBag() {
        return this.numberOfItemsItemsInBag;
    }

    @NotNull
    public final String getRoleForBagIcon() {
        return this.roleForBagIcon;
    }

    public int hashCode() {
        int iHashCode = this.roleForBagIcon.hashCode() * 31;
        String str = this.numberOfItemsItemsInBag;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "GetItemBySkuAccessibilityModel(roleForBagIcon=" + this.roleForBagIcon + ", numberOfItemsItemsInBag=" + this.numberOfItemsItemsInBag + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.roleForBagIcon);
        dest.writeString(this.numberOfItemsItemsInBag);
    }
}
