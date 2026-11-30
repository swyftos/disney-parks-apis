package com.disney.wdpro.sag.scanner.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\bJ\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;", "Landroid/os/Parcelable;", "titleHeader", "", "typeBarcode", "showDismissIcon", "", "bubbleNumberOfItems", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)V", "getTitleHeader", "()Ljava/lang/String;", "getTypeBarcode", "getShowDismissIcon", "()Z", "getBubbleNumberOfItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ScannerContentModel implements Parcelable {

    @Nullable
    private final Integer bubbleNumberOfItems;
    private final boolean showDismissIcon;

    @NotNull
    private final String titleHeader;

    @NotNull
    private final String typeBarcode;

    @NotNull
    public static final Parcelable.Creator<ScannerContentModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScannerContentModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScannerContentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScannerContentModel(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScannerContentModel[] newArray(int i) {
            return new ScannerContentModel[i];
        }
    }

    public ScannerContentModel(@NotNull String str, @NotNull String str2, boolean z, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, "titleHeader");
        Intrinsics.checkNotNullParameter(str2, "typeBarcode");
        this.titleHeader = str;
        this.typeBarcode = str2;
        this.showDismissIcon = z;
        this.bubbleNumberOfItems = num;
    }

    public static /* synthetic */ ScannerContentModel copy$default(ScannerContentModel scannerContentModel, String str, String str2, boolean z, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scannerContentModel.titleHeader;
        }
        if ((i & 2) != 0) {
            str2 = scannerContentModel.typeBarcode;
        }
        if ((i & 4) != 0) {
            z = scannerContentModel.showDismissIcon;
        }
        if ((i & 8) != 0) {
            num = scannerContentModel.bubbleNumberOfItems;
        }
        return scannerContentModel.copy(str, str2, z, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleHeader() {
        return this.titleHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTypeBarcode() {
        return this.typeBarcode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowDismissIcon() {
        return this.showDismissIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBubbleNumberOfItems() {
        return this.bubbleNumberOfItems;
    }

    @NotNull
    public final ScannerContentModel copy(@NotNull String titleHeader, @NotNull String typeBarcode, boolean showDismissIcon, @Nullable Integer bubbleNumberOfItems) {
        Intrinsics.checkNotNullParameter(titleHeader, "titleHeader");
        Intrinsics.checkNotNullParameter(typeBarcode, "typeBarcode");
        return new ScannerContentModel(titleHeader, typeBarcode, showDismissIcon, bubbleNumberOfItems);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannerContentModel)) {
            return false;
        }
        ScannerContentModel scannerContentModel = (ScannerContentModel) other;
        return Intrinsics.areEqual(this.titleHeader, scannerContentModel.titleHeader) && Intrinsics.areEqual(this.typeBarcode, scannerContentModel.typeBarcode) && this.showDismissIcon == scannerContentModel.showDismissIcon && Intrinsics.areEqual(this.bubbleNumberOfItems, scannerContentModel.bubbleNumberOfItems);
    }

    @Nullable
    public final Integer getBubbleNumberOfItems() {
        return this.bubbleNumberOfItems;
    }

    public final boolean getShowDismissIcon() {
        return this.showDismissIcon;
    }

    @NotNull
    public final String getTitleHeader() {
        return this.titleHeader;
    }

    @NotNull
    public final String getTypeBarcode() {
        return this.typeBarcode;
    }

    public int hashCode() {
        int iHashCode = ((((this.titleHeader.hashCode() * 31) + this.typeBarcode.hashCode()) * 31) + Boolean.hashCode(this.showDismissIcon)) * 31;
        Integer num = this.bubbleNumberOfItems;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "ScannerContentModel(titleHeader=" + this.titleHeader + ", typeBarcode=" + this.typeBarcode + ", showDismissIcon=" + this.showDismissIcon + ", bubbleNumberOfItems=" + this.bubbleNumberOfItems + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.titleHeader);
        dest.writeString(this.typeBarcode);
        dest.writeInt(this.showDismissIcon ? 1 : 0);
        Integer num = this.bubbleNumberOfItems;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public /* synthetic */ ScannerContentModel(String str, String str2, boolean z, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, num);
    }
}
