package com.disney.wdpro.sag.manual_enter_barcode.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0006\u0010 \u001a\u00020\nJ\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;", "Landroid/os/Parcelable;", "title", "", "mainText", "placeholder", "barcodeLength", "scanBarcode", "submitCTA", "bubbleNumberOfItems", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "getMainText", "getPlaceholder", "getBarcodeLength", "getScanBarcode", "getSubmitCTA", "getBubbleNumberOfItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ManualEnterCodeContentModel implements Parcelable {

    @NotNull
    private final String barcodeLength;

    @Nullable
    private final Integer bubbleNumberOfItems;

    @NotNull
    private final String mainText;

    @NotNull
    private final String placeholder;

    @NotNull
    private final String scanBarcode;

    @NotNull
    private final String submitCTA;

    @NotNull
    private final String title;

    @NotNull
    public static final Parcelable.Creator<ManualEnterCodeContentModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ManualEnterCodeContentModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ManualEnterCodeContentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ManualEnterCodeContentModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ManualEnterCodeContentModel[] newArray(int i) {
            return new ManualEnterCodeContentModel[i];
        }
    }

    public ManualEnterCodeContentModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "mainText");
        Intrinsics.checkNotNullParameter(str3, "placeholder");
        Intrinsics.checkNotNullParameter(str4, "barcodeLength");
        Intrinsics.checkNotNullParameter(str5, "scanBarcode");
        Intrinsics.checkNotNullParameter(str6, "submitCTA");
        this.title = str;
        this.mainText = str2;
        this.placeholder = str3;
        this.barcodeLength = str4;
        this.scanBarcode = str5;
        this.submitCTA = str6;
        this.bubbleNumberOfItems = num;
    }

    public static /* synthetic */ ManualEnterCodeContentModel copy$default(ManualEnterCodeContentModel manualEnterCodeContentModel, String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manualEnterCodeContentModel.title;
        }
        if ((i & 2) != 0) {
            str2 = manualEnterCodeContentModel.mainText;
        }
        if ((i & 4) != 0) {
            str3 = manualEnterCodeContentModel.placeholder;
        }
        if ((i & 8) != 0) {
            str4 = manualEnterCodeContentModel.barcodeLength;
        }
        if ((i & 16) != 0) {
            str5 = manualEnterCodeContentModel.scanBarcode;
        }
        if ((i & 32) != 0) {
            str6 = manualEnterCodeContentModel.submitCTA;
        }
        if ((i & 64) != 0) {
            num = manualEnterCodeContentModel.bubbleNumberOfItems;
        }
        String str7 = str6;
        Integer num2 = num;
        String str8 = str5;
        String str9 = str3;
        return manualEnterCodeContentModel.copy(str, str2, str9, str4, str8, str7, num2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMainText() {
        return this.mainText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBarcodeLength() {
        return this.barcodeLength;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScanBarcode() {
        return this.scanBarcode;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubmitCTA() {
        return this.submitCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getBubbleNumberOfItems() {
        return this.bubbleNumberOfItems;
    }

    @NotNull
    public final ManualEnterCodeContentModel copy(@NotNull String title, @NotNull String mainText, @NotNull String placeholder, @NotNull String barcodeLength, @NotNull String scanBarcode, @NotNull String submitCTA, @Nullable Integer bubbleNumberOfItems) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(barcodeLength, "barcodeLength");
        Intrinsics.checkNotNullParameter(scanBarcode, "scanBarcode");
        Intrinsics.checkNotNullParameter(submitCTA, "submitCTA");
        return new ManualEnterCodeContentModel(title, mainText, placeholder, barcodeLength, scanBarcode, submitCTA, bubbleNumberOfItems);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualEnterCodeContentModel)) {
            return false;
        }
        ManualEnterCodeContentModel manualEnterCodeContentModel = (ManualEnterCodeContentModel) other;
        return Intrinsics.areEqual(this.title, manualEnterCodeContentModel.title) && Intrinsics.areEqual(this.mainText, manualEnterCodeContentModel.mainText) && Intrinsics.areEqual(this.placeholder, manualEnterCodeContentModel.placeholder) && Intrinsics.areEqual(this.barcodeLength, manualEnterCodeContentModel.barcodeLength) && Intrinsics.areEqual(this.scanBarcode, manualEnterCodeContentModel.scanBarcode) && Intrinsics.areEqual(this.submitCTA, manualEnterCodeContentModel.submitCTA) && Intrinsics.areEqual(this.bubbleNumberOfItems, manualEnterCodeContentModel.bubbleNumberOfItems);
    }

    @NotNull
    public final String getBarcodeLength() {
        return this.barcodeLength;
    }

    @Nullable
    public final Integer getBubbleNumberOfItems() {
        return this.bubbleNumberOfItems;
    }

    @NotNull
    public final String getMainText() {
        return this.mainText;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final String getScanBarcode() {
        return this.scanBarcode;
    }

    @NotNull
    public final String getSubmitCTA() {
        return this.submitCTA;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.title.hashCode() * 31) + this.mainText.hashCode()) * 31) + this.placeholder.hashCode()) * 31) + this.barcodeLength.hashCode()) * 31) + this.scanBarcode.hashCode()) * 31) + this.submitCTA.hashCode()) * 31;
        Integer num = this.bubbleNumberOfItems;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "ManualEnterCodeContentModel(title=" + this.title + ", mainText=" + this.mainText + ", placeholder=" + this.placeholder + ", barcodeLength=" + this.barcodeLength + ", scanBarcode=" + this.scanBarcode + ", submitCTA=" + this.submitCTA + ", bubbleNumberOfItems=" + this.bubbleNumberOfItems + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.mainText);
        dest.writeString(this.placeholder);
        dest.writeString(this.barcodeLength);
        dest.writeString(this.scanBarcode);
        dest.writeString(this.submitCTA);
        Integer num = this.bubbleNumberOfItems;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
