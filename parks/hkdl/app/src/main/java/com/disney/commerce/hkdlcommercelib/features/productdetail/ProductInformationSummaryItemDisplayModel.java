package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.DpepDatabasePlugin;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001dHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006)"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;", "Landroid/os/Parcelable;", MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "imageUrl", DpepDatabasePlugin.HEADER_PROPERTY, "title", "subtitle", "informationTitle", "informationContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImageUrl", "getHeader", "getTitle", "getSubtitle", "getInformationTitle", "getInformationContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductInformationSummaryItemDisplayModel implements Parcelable {
    private final String header;
    private final String id;
    private final String imageUrl;
    private final String informationContent;
    private final String informationTitle;
    private final String subtitle;
    private final String title;
    public static final Parcelable.Creator<ProductInformationSummaryItemDisplayModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ProductInformationSummaryItemDisplayModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInformationSummaryItemDisplayModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductInformationSummaryItemDisplayModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInformationSummaryItemDisplayModel[] newArray(int i) {
            return new ProductInformationSummaryItemDisplayModel[i];
        }
    }

    public ProductInformationSummaryItemDisplayModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        this.id = str;
        this.imageUrl = str2;
        this.header = str3;
        this.title = str4;
        this.subtitle = str5;
        this.informationTitle = str6;
        this.informationContent = str7;
    }

    public static /* synthetic */ ProductInformationSummaryItemDisplayModel copy$default(ProductInformationSummaryItemDisplayModel productInformationSummaryItemDisplayModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productInformationSummaryItemDisplayModel.id;
        }
        if ((i & 2) != 0) {
            str2 = productInformationSummaryItemDisplayModel.imageUrl;
        }
        if ((i & 4) != 0) {
            str3 = productInformationSummaryItemDisplayModel.header;
        }
        if ((i & 8) != 0) {
            str4 = productInformationSummaryItemDisplayModel.title;
        }
        if ((i & 16) != 0) {
            str5 = productInformationSummaryItemDisplayModel.subtitle;
        }
        if ((i & 32) != 0) {
            str6 = productInformationSummaryItemDisplayModel.informationTitle;
        }
        if ((i & 64) != 0) {
            str7 = productInformationSummaryItemDisplayModel.informationContent;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return productInformationSummaryItemDisplayModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInformationTitle() {
        return this.informationTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInformationContent() {
        return this.informationContent;
    }

    public final ProductInformationSummaryItemDisplayModel copy(String id, String imageUrl, String header, String title, String subtitle, String informationTitle, String informationContent) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        return new ProductInformationSummaryItemDisplayModel(id, imageUrl, header, title, subtitle, informationTitle, informationContent);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInformationSummaryItemDisplayModel)) {
            return false;
        }
        ProductInformationSummaryItemDisplayModel productInformationSummaryItemDisplayModel = (ProductInformationSummaryItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, productInformationSummaryItemDisplayModel.id) && Intrinsics.areEqual(this.imageUrl, productInformationSummaryItemDisplayModel.imageUrl) && Intrinsics.areEqual(this.header, productInformationSummaryItemDisplayModel.header) && Intrinsics.areEqual(this.title, productInformationSummaryItemDisplayModel.title) && Intrinsics.areEqual(this.subtitle, productInformationSummaryItemDisplayModel.subtitle) && Intrinsics.areEqual(this.informationTitle, productInformationSummaryItemDisplayModel.informationTitle) && Intrinsics.areEqual(this.informationContent, productInformationSummaryItemDisplayModel.informationContent);
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getInformationContent() {
        return this.informationContent;
    }

    public final String getInformationTitle() {
        return this.informationTitle;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.header;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.informationTitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.informationContent;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ProductInformationSummaryItemDisplayModel(id=" + this.id + ", imageUrl=" + this.imageUrl + ", header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", informationTitle=" + this.informationTitle + ", informationContent=" + this.informationContent + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.imageUrl);
        dest.writeString(this.header);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.informationTitle);
        dest.writeString(this.informationContent);
    }
}
