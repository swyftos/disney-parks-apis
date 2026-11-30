package com.disney.wdpro.dine.mvvm.restaurant;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u0018\u0010(\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", PassesResourceConstants.AffiliationConstants.NAME, "", "locationPark", "locationLand", "imageUrl", "description", "displayPriceRange", "displaySymbolPriceRange", "diningExperienceFacetString", "cuisineTypesFaceString", "addOnsAvailableString", "hasPriceRangeFacet", "", "annualDiscountFacets", "", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel;", "accessibilityFacets", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getName", "()Ljava/lang/String;", "getLocationPark", "getLocationLand", "getImageUrl", "getDescription", "getDisplayPriceRange", "getDisplaySymbolPriceRange", "getDiningExperienceFacetString", "getCuisineTypesFaceString", "getAddOnsAvailableString", "getHasPriceRangeFacet", "()Z", "getAnnualDiscountFacets", "()Ljava/util/List;", "getAccessibilityFacets", "writeToParcel", "", "flags", "", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/FacilityModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,66:1\n12#2,4:67\n*S KotlinDebug\n*F\n+ 1 FacilityModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/FacilityModel\n*L\n62#1:67,4\n*E\n"})
public final class FacilityModel implements KParcelable {

    @NotNull
    private final List<DineFacilityFacetModel> accessibilityFacets;

    @Nullable
    private final String addOnsAvailableString;

    @NotNull
    private final List<DineFacilityFacetModel> annualDiscountFacets;

    @NotNull
    private final String cuisineTypesFaceString;

    @NotNull
    private final String description;

    @NotNull
    private final String diningExperienceFacetString;

    @NotNull
    private final String displayPriceRange;

    @NotNull
    private final String displaySymbolPriceRange;
    private final boolean hasPriceRangeFacet;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final String locationLand;

    @NotNull
    private final String locationPark;

    @NotNull
    private final String name;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<FacilityModel> CREATOR = new Parcelable.Creator<FacilityModel>() { // from class: com.disney.wdpro.dine.mvvm.restaurant.FacilityModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public FacilityModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new FacilityModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public FacilityModel[] newArray(int size) {
            return new FacilityModel[size];
        }
    };

    public FacilityModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @Nullable String str10, boolean z, @NotNull List<DineFacilityFacetModel> list, @NotNull List<DineFacilityFacetModel> list2) {
        Intrinsics.checkNotNullParameter(str, PassesResourceConstants.AffiliationConstants.NAME);
        Intrinsics.checkNotNullParameter(str2, "locationPark");
        Intrinsics.checkNotNullParameter(str3, "locationLand");
        Intrinsics.checkNotNullParameter(str4, "imageUrl");
        Intrinsics.checkNotNullParameter(str5, "description");
        Intrinsics.checkNotNullParameter(str6, "displayPriceRange");
        Intrinsics.checkNotNullParameter(str7, "displaySymbolPriceRange");
        Intrinsics.checkNotNullParameter(str8, "diningExperienceFacetString");
        Intrinsics.checkNotNullParameter(str9, "cuisineTypesFaceString");
        Intrinsics.checkNotNullParameter(list, "annualDiscountFacets");
        Intrinsics.checkNotNullParameter(list2, "accessibilityFacets");
        this.name = str;
        this.locationPark = str2;
        this.locationLand = str3;
        this.imageUrl = str4;
        this.description = str5;
        this.displayPriceRange = str6;
        this.displaySymbolPriceRange = str7;
        this.diningExperienceFacetString = str8;
        this.cuisineTypesFaceString = str9;
        this.addOnsAvailableString = str10;
        this.hasPriceRangeFacet = z;
        this.annualDiscountFacets = list;
        this.accessibilityFacets = list2;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @NotNull
    public final List<DineFacilityFacetModel> getAccessibilityFacets() {
        return this.accessibilityFacets;
    }

    @Nullable
    public final String getAddOnsAvailableString() {
        return this.addOnsAvailableString;
    }

    @NotNull
    public final List<DineFacilityFacetModel> getAnnualDiscountFacets() {
        return this.annualDiscountFacets;
    }

    @NotNull
    public final String getCuisineTypesFaceString() {
        return this.cuisineTypesFaceString;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDiningExperienceFacetString() {
        return this.diningExperienceFacetString;
    }

    @NotNull
    public final String getDisplayPriceRange() {
        return this.displayPriceRange;
    }

    @NotNull
    public final String getDisplaySymbolPriceRange() {
        return this.displaySymbolPriceRange;
    }

    public final boolean getHasPriceRangeFacet() {
        return this.hasPriceRangeFacet;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getLocationLand() {
        return this.locationLand;
    }

    @NotNull
    public final String getLocationPark() {
        return this.locationPark;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.locationPark);
        parcel.writeString(this.locationLand);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.description);
        parcel.writeString(this.displayPriceRange);
        parcel.writeString(this.displaySymbolPriceRange);
        parcel.writeString(this.diningExperienceFacetString);
        parcel.writeString(this.cuisineTypesFaceString);
        parcel.writeString(this.addOnsAvailableString);
        parcel.writeByte(this.hasPriceRangeFacet ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.annualDiscountFacets);
        parcel.writeTypedList(this.accessibilityFacets);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FacilityModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        String str5 = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        String str6 = string6 == null ? "" : string6;
        String string7 = parcel.readString();
        String str7 = string7 == null ? "" : string7;
        String string8 = parcel.readString();
        String str8 = string8 == null ? "" : string8;
        String string9 = parcel.readString();
        String str9 = string9 == null ? "" : string9;
        String string10 = parcel.readString();
        boolean z = parcel.readByte() == 1;
        Parcelable.Creator<DineFacilityFacetModel> creator = DineFacilityFacetModel.CREATOR;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        Intrinsics.checkNotNull(arrayListCreateTypedArrayList);
        ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(creator);
        Intrinsics.checkNotNull(arrayListCreateTypedArrayList2);
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, string10, z, arrayListCreateTypedArrayList, arrayListCreateTypedArrayList2);
    }
}
