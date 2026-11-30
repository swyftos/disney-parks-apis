package com.disney.wdpro.sag.price_checker.data.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u00014BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Je\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020*HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u0010\u000e\u001a\u00020*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u00065"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;", "Landroid/os/Parcelable;", "id", "", ServicesConstants.NAME, "cost", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "friendlyName", "", "prop65Warnings", "", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "flags", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct$Flags;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct$Flags;)V", "getId", "()Ljava/lang/String;", "getName", "getCost", "()F", "getSku", "getImage", "getFriendlyName", "()Z", "getProp65Warnings", "()Ljava/util/List;", "getFlags", "()Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct$Flags;", "isAlcoholOrTobacco", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "Flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PriceCheckerProduct implements Parcelable {
    private final float cost;

    @Nullable
    private final Flags flags;
    private final boolean friendlyName;

    @NotNull
    private final String id;

    @Nullable
    private final String image;

    @NotNull
    private final String name;

    @Nullable
    private final List<Prop65Warning> prop65Warnings;

    @NotNull
    private final String sku;

    @NotNull
    public static final Parcelable.Creator<PriceCheckerProduct> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PriceCheckerProduct> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceCheckerProduct createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            float f = parcel.readFloat();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(Prop65Warning.CREATOR.createFromParcel(parcel));
                }
            }
            return new PriceCheckerProduct(string, string2, f, string3, string4, z, arrayList, parcel.readInt() != 0 ? Flags.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceCheckerProduct[] newArray(int i) {
            return new PriceCheckerProduct[i];
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\rHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct$Flags;", "Landroid/os/Parcelable;", "restrictPurchase", "", "<init>", "(Ljava/lang/Boolean;)V", "getRestrictPurchase", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct$Flags;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Flags implements Parcelable {

        @Nullable
        private final Boolean restrictPurchase;

        @NotNull
        public static final Parcelable.Creator<Flags> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Flags> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Flags createFromParcel(Parcel parcel) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new Flags(boolValueOf);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Flags[] newArray(int i) {
                return new Flags[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Flags() {
            Boolean bool = null;
            this(bool, 1, bool);
        }

        public static /* synthetic */ Flags copy$default(Flags flags, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = flags.restrictPurchase;
            }
            return flags.copy(bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getRestrictPurchase() {
            return this.restrictPurchase;
        }

        @NotNull
        public final Flags copy(@Nullable Boolean restrictPurchase) {
            return new Flags(restrictPurchase);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Flags) && Intrinsics.areEqual(this.restrictPurchase, ((Flags) other).restrictPurchase);
        }

        @Nullable
        public final Boolean getRestrictPurchase() {
            return this.restrictPurchase;
        }

        public int hashCode() {
            Boolean bool = this.restrictPurchase;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flags(restrictPurchase=" + this.restrictPurchase + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Boolean bool = this.restrictPurchase;
            if (bool == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool.booleanValue() ? 1 : 0);
            }
        }

        public Flags(@Nullable Boolean bool) {
            this.restrictPurchase = bool;
        }

        public /* synthetic */ Flags(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Boolean.FALSE : bool);
        }
    }

    public PriceCheckerProduct(@NotNull String str, @NotNull String str2, float f, @NotNull String str3, @Nullable String str4, boolean z, @Nullable List<Prop65Warning> list, @Nullable Flags flags) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str3, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        this.id = str;
        this.name = str2;
        this.cost = f;
        this.sku = str3;
        this.image = str4;
        this.friendlyName = z;
        this.prop65Warnings = list;
        this.flags = flags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceCheckerProduct copy$default(PriceCheckerProduct priceCheckerProduct, String str, String str2, float f, String str3, String str4, boolean z, List list, Flags flags, int i, Object obj) {
        if ((i & 1) != 0) {
            str = priceCheckerProduct.id;
        }
        if ((i & 2) != 0) {
            str2 = priceCheckerProduct.name;
        }
        if ((i & 4) != 0) {
            f = priceCheckerProduct.cost;
        }
        if ((i & 8) != 0) {
            str3 = priceCheckerProduct.sku;
        }
        if ((i & 16) != 0) {
            str4 = priceCheckerProduct.image;
        }
        if ((i & 32) != 0) {
            z = priceCheckerProduct.friendlyName;
        }
        if ((i & 64) != 0) {
            list = priceCheckerProduct.prop65Warnings;
        }
        if ((i & 128) != 0) {
            flags = priceCheckerProduct.flags;
        }
        List list2 = list;
        Flags flags2 = flags;
        String str5 = str4;
        boolean z2 = z;
        return priceCheckerProduct.copy(str, str2, f, str3, str5, z2, list2, flags2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    @Nullable
    public final List<Prop65Warning> component7() {
        return this.prop65Warnings;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Flags getFlags() {
        return this.flags;
    }

    @NotNull
    public final PriceCheckerProduct copy(@NotNull String id, @NotNull String name, float cost, @NotNull String sku, @Nullable String image, boolean friendlyName, @Nullable List<Prop65Warning> prop65Warnings, @Nullable Flags flags) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        return new PriceCheckerProduct(id, name, cost, sku, image, friendlyName, prop65Warnings, flags);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceCheckerProduct)) {
            return false;
        }
        PriceCheckerProduct priceCheckerProduct = (PriceCheckerProduct) other;
        return Intrinsics.areEqual(this.id, priceCheckerProduct.id) && Intrinsics.areEqual(this.name, priceCheckerProduct.name) && Float.compare(this.cost, priceCheckerProduct.cost) == 0 && Intrinsics.areEqual(this.sku, priceCheckerProduct.sku) && Intrinsics.areEqual(this.image, priceCheckerProduct.image) && this.friendlyName == priceCheckerProduct.friendlyName && Intrinsics.areEqual(this.prop65Warnings, priceCheckerProduct.prop65Warnings) && Intrinsics.areEqual(this.flags, priceCheckerProduct.flags);
    }

    public final float getCost() {
        return this.cost;
    }

    @Nullable
    public final Flags getFlags() {
        return this.flags;
    }

    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<Prop65Warning> getProp65Warnings() {
        return this.prop65Warnings;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.cost)) * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.friendlyName)) * 31;
        List<Prop65Warning> list = this.prop65Warnings;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Flags flags = this.flags;
        return iHashCode3 + (flags != null ? flags.hashCode() : 0);
    }

    public final boolean isAlcoholOrTobacco() {
        Boolean restrictPurchase;
        Flags flags = this.flags;
        if (flags == null || (restrictPurchase = flags.getRestrictPurchase()) == null) {
            return false;
        }
        return restrictPurchase.booleanValue();
    }

    @NotNull
    public String toString() {
        return "PriceCheckerProduct(id=" + this.id + ", name=" + this.name + ", cost=" + this.cost + ", sku=" + this.sku + ", image=" + this.image + ", friendlyName=" + this.friendlyName + ", prop65Warnings=" + this.prop65Warnings + ", flags=" + this.flags + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeFloat(this.cost);
        dest.writeString(this.sku);
        dest.writeString(this.image);
        dest.writeInt(this.friendlyName ? 1 : 0);
        List<Prop65Warning> list = this.prop65Warnings;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Prop65Warning> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Flags flags2 = this.flags;
        if (flags2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            flags2.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ PriceCheckerProduct(String str, String str2, float f, String str3, String str4, boolean z, List list, Flags flags, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, f, str3, (i & 16) != 0 ? "" : str4, z, list, flags);
    }
}
