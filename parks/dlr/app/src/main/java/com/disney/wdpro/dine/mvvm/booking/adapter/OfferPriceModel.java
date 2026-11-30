package com.disney.wdpro.dine.mvvm.booking.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/OfferPriceModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "ageGroup", "", "offerLink", AnalyticsContextData.KEY_PRICE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getAgeGroup", "()Ljava/lang/String;", "getOfferLink", "getPrice", "writeToParcel", "", "flags", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOfferPriceModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OfferPriceModel.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/OfferPriceModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,35:1\n12#2,4:36\n*S KotlinDebug\n*F\n+ 1 OfferPriceModel.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/OfferPriceModel\n*L\n31#1:36,4\n*E\n"})
public final /* data */ class OfferPriceModel implements KParcelable {

    @NotNull
    private final String ageGroup;

    @NotNull
    private final String offerLink;

    @NotNull
    private final String price;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<OfferPriceModel> CREATOR = new Parcelable.Creator<OfferPriceModel>() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.OfferPriceModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public OfferPriceModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new OfferPriceModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public OfferPriceModel[] newArray(int size) {
            return new OfferPriceModel[size];
        }
    };

    public OfferPriceModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "ageGroup");
        Intrinsics.checkNotNullParameter(str2, "offerLink");
        Intrinsics.checkNotNullParameter(str3, AnalyticsContextData.KEY_PRICE);
        this.ageGroup = str;
        this.offerLink = str2;
        this.price = str3;
    }

    public static /* synthetic */ OfferPriceModel copy$default(OfferPriceModel offerPriceModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offerPriceModel.ageGroup;
        }
        if ((i & 2) != 0) {
            str2 = offerPriceModel.offerLink;
        }
        if ((i & 4) != 0) {
            str3 = offerPriceModel.price;
        }
        return offerPriceModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferLink() {
        return this.offerLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final OfferPriceModel copy(@NotNull String ageGroup, @NotNull String offerLink, @NotNull String price) {
        Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
        Intrinsics.checkNotNullParameter(offerLink, "offerLink");
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        return new OfferPriceModel(ageGroup, offerLink, price);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferPriceModel)) {
            return false;
        }
        OfferPriceModel offerPriceModel = (OfferPriceModel) other;
        return Intrinsics.areEqual(this.ageGroup, offerPriceModel.ageGroup) && Intrinsics.areEqual(this.offerLink, offerPriceModel.offerLink) && Intrinsics.areEqual(this.price, offerPriceModel.price);
    }

    @NotNull
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @NotNull
    public final String getOfferLink() {
        return this.offerLink;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    public int hashCode() {
        return (((this.ageGroup.hashCode() * 31) + this.offerLink.hashCode()) * 31) + this.price.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfferPriceModel(ageGroup=" + this.ageGroup + ", offerLink=" + this.offerLink + ", price=" + this.price + ")";
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.ageGroup);
        parcel.writeString(this.offerLink);
        parcel.writeString(this.price);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OfferPriceModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this(string, string2, string3 != null ? string3 : "");
    }
}
