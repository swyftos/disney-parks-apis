package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryContainerDisplayModel;", "Landroid/os/Parcelable;", "toolbarLabel", C4Constants.LogDomain.DEFAULT, "title", "subtitle", "remark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToolbarLabel", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getRemark", "component1", "component2", "component3", "component4", "copy", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductInformationSummaryContainerDisplayModel implements Parcelable {
    private final String remark;
    private final String subtitle;
    private final String title;
    private final String toolbarLabel;
    public static final Parcelable.Creator<ProductInformationSummaryContainerDisplayModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ProductInformationSummaryContainerDisplayModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInformationSummaryContainerDisplayModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductInformationSummaryContainerDisplayModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInformationSummaryContainerDisplayModel[] newArray(int i) {
            return new ProductInformationSummaryContainerDisplayModel[i];
        }
    }

    public ProductInformationSummaryContainerDisplayModel(String str, String str2, String str3, String str4) {
        this.toolbarLabel = str;
        this.title = str2;
        this.subtitle = str3;
        this.remark = str4;
    }

    public static /* synthetic */ ProductInformationSummaryContainerDisplayModel copy$default(ProductInformationSummaryContainerDisplayModel productInformationSummaryContainerDisplayModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productInformationSummaryContainerDisplayModel.toolbarLabel;
        }
        if ((i & 2) != 0) {
            str2 = productInformationSummaryContainerDisplayModel.title;
        }
        if ((i & 4) != 0) {
            str3 = productInformationSummaryContainerDisplayModel.subtitle;
        }
        if ((i & 8) != 0) {
            str4 = productInformationSummaryContainerDisplayModel.remark;
        }
        return productInformationSummaryContainerDisplayModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolbarLabel() {
        return this.toolbarLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    public final ProductInformationSummaryContainerDisplayModel copy(String toolbarLabel, String title, String subtitle, String remark) {
        return new ProductInformationSummaryContainerDisplayModel(toolbarLabel, title, subtitle, remark);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInformationSummaryContainerDisplayModel)) {
            return false;
        }
        ProductInformationSummaryContainerDisplayModel productInformationSummaryContainerDisplayModel = (ProductInformationSummaryContainerDisplayModel) other;
        return Intrinsics.areEqual(this.toolbarLabel, productInformationSummaryContainerDisplayModel.toolbarLabel) && Intrinsics.areEqual(this.title, productInformationSummaryContainerDisplayModel.title) && Intrinsics.areEqual(this.subtitle, productInformationSummaryContainerDisplayModel.subtitle) && Intrinsics.areEqual(this.remark, productInformationSummaryContainerDisplayModel.remark);
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToolbarLabel() {
        return this.toolbarLabel;
    }

    public int hashCode() {
        String str = this.toolbarLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.remark;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ProductInformationSummaryContainerDisplayModel(toolbarLabel=" + this.toolbarLabel + ", title=" + this.title + ", subtitle=" + this.subtitle + ", remark=" + this.remark + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.toolbarLabel);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.remark);
    }
}
