package com.disney.wdpro.opp.dine.mvvm.product.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductDisplayDA;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0011J\u0010\u0010 \u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010\u0011J\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJb\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b%\u0010\u0011J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u001aR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b/\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u0011R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b3\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b4\u0010\u001aR\u0011\u00107\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppDisclaimer;", "iconDisclaimers", "description", "detailImageUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gifLoopCount", "price", "subtitleCustomized", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getViewType", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;", "toString", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Ljava/util/List;", "getIconDisclaimers", "getDescription", "getDetailImageUrl", "I", "getGifLoopCount", "getPrice", "getSubtitleCustomized", "getHasImageUrl", "()Z", "hasImageUrl", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductDisplayRecyclerModel implements g, Parcelable {

    @NotNull
    private final String description;

    @Nullable
    private final String detailImageUrl;
    private final int gifLoopCount;

    @Nullable
    private final List<OppDisclaimer> iconDisclaimers;

    @NotNull
    private final String name;
    private final int price;

    @Nullable
    private final String subtitleCustomized;

    @NotNull
    public static final Parcelable.Creator<ProductDisplayRecyclerModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProductDisplayRecyclerModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDisplayRecyclerModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(parcel.readSerializable());
                }
                arrayList = arrayList2;
            }
            return new ProductDisplayRecyclerModel(string, arrayList, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDisplayRecyclerModel[] newArray(int i) {
            return new ProductDisplayRecyclerModel[i];
        }
    }

    public ProductDisplayRecyclerModel(@NotNull String str, @Nullable List<OppDisclaimer> list, @NotNull String str2, @Nullable String str3, int i, int i2, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "description");
        this.name = str;
        this.iconDisclaimers = list;
        this.description = str2;
        this.detailImageUrl = str3;
        this.gifLoopCount = i;
        this.price = i2;
        this.subtitleCustomized = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDisplayRecyclerModel copy$default(ProductDisplayRecyclerModel productDisplayRecyclerModel, String str, List list, String str2, String str3, int i, int i2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = productDisplayRecyclerModel.name;
        }
        if ((i3 & 2) != 0) {
            list = productDisplayRecyclerModel.iconDisclaimers;
        }
        if ((i3 & 4) != 0) {
            str2 = productDisplayRecyclerModel.description;
        }
        if ((i3 & 8) != 0) {
            str3 = productDisplayRecyclerModel.detailImageUrl;
        }
        if ((i3 & 16) != 0) {
            i = productDisplayRecyclerModel.gifLoopCount;
        }
        if ((i3 & 32) != 0) {
            i2 = productDisplayRecyclerModel.price;
        }
        if ((i3 & 64) != 0) {
            str4 = productDisplayRecyclerModel.subtitleCustomized;
        }
        int i4 = i2;
        String str5 = str4;
        int i5 = i;
        String str6 = str2;
        return productDisplayRecyclerModel.copy(str, list, str6, str3, i5, i4, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<OppDisclaimer> component2() {
        return this.iconDisclaimers;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetailImageUrl() {
        return this.detailImageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getGifLoopCount() {
        return this.gifLoopCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubtitleCustomized() {
        return this.subtitleCustomized;
    }

    @NotNull
    public final ProductDisplayRecyclerModel copy(@NotNull String name, @Nullable List<OppDisclaimer> iconDisclaimers, @NotNull String description, @Nullable String detailImageUrl, int gifLoopCount, int price, @Nullable String subtitleCustomized) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        return new ProductDisplayRecyclerModel(name, iconDisclaimers, description, detailImageUrl, gifLoopCount, price, subtitleCustomized);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDisplayRecyclerModel)) {
            return false;
        }
        ProductDisplayRecyclerModel productDisplayRecyclerModel = (ProductDisplayRecyclerModel) other;
        return Intrinsics.areEqual(this.name, productDisplayRecyclerModel.name) && Intrinsics.areEqual(this.iconDisclaimers, productDisplayRecyclerModel.iconDisclaimers) && Intrinsics.areEqual(this.description, productDisplayRecyclerModel.description) && Intrinsics.areEqual(this.detailImageUrl, productDisplayRecyclerModel.detailImageUrl) && this.gifLoopCount == productDisplayRecyclerModel.gifLoopCount && this.price == productDisplayRecyclerModel.price && Intrinsics.areEqual(this.subtitleCustomized, productDisplayRecyclerModel.subtitleCustomized);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDetailImageUrl() {
        return this.detailImageUrl;
    }

    public final int getGifLoopCount() {
        return this.gifLoopCount;
    }

    public final boolean getHasImageUrl() {
        String str = this.detailImageUrl;
        return !(str == null || StringsKt.isBlank(str));
    }

    @Nullable
    public final List<OppDisclaimer> getIconDisclaimers() {
        return this.iconDisclaimers;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPrice() {
        return this.price;
    }

    @Nullable
    public final String getSubtitleCustomized() {
        return this.subtitleCustomized;
    }

    public int getViewType() {
        return ProductDisplayDA.VIEW_TYPE;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        List<OppDisclaimer> list = this.iconDisclaimers;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.description.hashCode()) * 31;
        String str = this.detailImageUrl;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.gifLoopCount)) * 31) + Integer.hashCode(this.price)) * 31;
        String str2 = this.subtitleCustomized;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductDisplayRecyclerModel(name=" + this.name + ", iconDisclaimers=" + this.iconDisclaimers + ", description=" + this.description + ", detailImageUrl=" + this.detailImageUrl + ", gifLoopCount=" + this.gifLoopCount + ", price=" + this.price + ", subtitleCustomized=" + this.subtitleCustomized + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        List<OppDisclaimer> list = this.iconDisclaimers;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OppDisclaimer> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable((Serializable) it.next());
            }
        }
        dest.writeString(this.description);
        dest.writeString(this.detailImageUrl);
        dest.writeInt(this.gifLoopCount);
        dest.writeInt(this.price);
        dest.writeString(this.subtitleCustomized);
    }

    public /* synthetic */ ProductDisplayRecyclerModel(String str, List list, String str2, String str3, int i, int i2, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, str3, i, i2, (i3 & 64) != 0 ? null : str4);
    }
}
