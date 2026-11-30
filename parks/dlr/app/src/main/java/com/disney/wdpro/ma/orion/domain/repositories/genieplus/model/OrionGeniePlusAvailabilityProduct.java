package com.disney.wdpro.ma.orion.domain.repositories.genieplus.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J_\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020&HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "Landroid/os/Parcelable;", "productId", "", "productContentId", "productDisplayName", "parkIds", "", "pricePer", "", "displayPricePer", "available", "", "selected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;FLjava/lang/String;ZZ)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getProductDisplayName", "getParkIds", "()Ljava/util/List;", "getPricePer", "()F", "getDisplayPricePer", "getAvailable", "()Z", "getSelected", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusAvailabilityProduct implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusAvailabilityProduct> CREATOR = new Creator();
    private final boolean available;

    @NotNull
    private final String displayPricePer;

    @NotNull
    private final List<String> parkIds;
    private final float pricePer;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productDisplayName;

    @NotNull
    private final String productId;
    private final boolean selected;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusAvailabilityProduct> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusAvailabilityProduct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            float f = parcel.readFloat();
            String string4 = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new OrionGeniePlusAvailabilityProduct(string, string2, string3, arrayListCreateStringArrayList, f, string4, z, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusAvailabilityProduct[] newArray(int i) {
            return new OrionGeniePlusAvailabilityProduct[i];
        }
    }

    public OrionGeniePlusAvailabilityProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, float f, @NotNull String str4, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(str3, "productDisplayName");
        Intrinsics.checkNotNullParameter(list, "parkIds");
        Intrinsics.checkNotNullParameter(str4, "displayPricePer");
        this.productId = str;
        this.productContentId = str2;
        this.productDisplayName = str3;
        this.parkIds = list;
        this.pricePer = f;
        this.displayPricePer = str4;
        this.available = z;
        this.selected = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusAvailabilityProduct copy$default(OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct, String str, String str2, String str3, List list, float f, String str4, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePlusAvailabilityProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = orionGeniePlusAvailabilityProduct.productContentId;
        }
        if ((i & 4) != 0) {
            str3 = orionGeniePlusAvailabilityProduct.productDisplayName;
        }
        if ((i & 8) != 0) {
            list = orionGeniePlusAvailabilityProduct.parkIds;
        }
        if ((i & 16) != 0) {
            f = orionGeniePlusAvailabilityProduct.pricePer;
        }
        if ((i & 32) != 0) {
            str4 = orionGeniePlusAvailabilityProduct.displayPricePer;
        }
        if ((i & 64) != 0) {
            z = orionGeniePlusAvailabilityProduct.available;
        }
        if ((i & 128) != 0) {
            z2 = orionGeniePlusAvailabilityProduct.selected;
        }
        boolean z3 = z;
        boolean z4 = z2;
        float f2 = f;
        String str5 = str4;
        return orionGeniePlusAvailabilityProduct.copy(str, str2, str3, list, f2, str5, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductDisplayName() {
        return this.productDisplayName;
    }

    @NotNull
    public final List<String> component4() {
        return this.parkIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final OrionGeniePlusAvailabilityProduct copy(@NotNull String productId, @NotNull String productContentId, @NotNull String productDisplayName, @NotNull List<String> parkIds, float pricePer, @NotNull String displayPricePer, boolean available, boolean selected) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(productDisplayName, "productDisplayName");
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        Intrinsics.checkNotNullParameter(displayPricePer, "displayPricePer");
        return new OrionGeniePlusAvailabilityProduct(productId, productContentId, productDisplayName, parkIds, pricePer, displayPricePer, available, selected);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusAvailabilityProduct)) {
            return false;
        }
        OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct = (OrionGeniePlusAvailabilityProduct) other;
        return Intrinsics.areEqual(this.productId, orionGeniePlusAvailabilityProduct.productId) && Intrinsics.areEqual(this.productContentId, orionGeniePlusAvailabilityProduct.productContentId) && Intrinsics.areEqual(this.productDisplayName, orionGeniePlusAvailabilityProduct.productDisplayName) && Intrinsics.areEqual(this.parkIds, orionGeniePlusAvailabilityProduct.parkIds) && Float.compare(this.pricePer, orionGeniePlusAvailabilityProduct.pricePer) == 0 && Intrinsics.areEqual(this.displayPricePer, orionGeniePlusAvailabilityProduct.displayPricePer) && this.available == orionGeniePlusAvailabilityProduct.available && this.selected == orionGeniePlusAvailabilityProduct.selected;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductDisplayName() {
        return this.productDisplayName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (((((((((((((this.productId.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.productDisplayName.hashCode()) * 31) + this.parkIds.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + this.displayPricePer.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.selected);
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusAvailabilityProduct(productId=" + this.productId + ", productContentId=" + this.productContentId + ", productDisplayName=" + this.productDisplayName + ", parkIds=" + this.parkIds + ", pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ", available=" + this.available + ", selected=" + this.selected + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.productContentId);
        dest.writeString(this.productDisplayName);
        dest.writeStringList(this.parkIds);
        dest.writeFloat(this.pricePer);
        dest.writeString(this.displayPricePer);
        dest.writeInt(this.available ? 1 : 0);
        dest.writeInt(this.selected ? 1 : 0);
    }
}
