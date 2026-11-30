package com.disney.wdpro.sag.data.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001XB£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\r\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0014HÆ\u0003J\t\u0010H\u001a\u00020\u0014HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\rHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÄ\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010LJ\u0006\u0010M\u001a\u00020\nJ\u0013\u0010N\u001a\u00020\u00142\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020\nHÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001J\u0016\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u00102R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010*\"\u0004\b7\u0010,R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010:¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "Landroid/os/Parcelable;", "id", "", "cost", "", ServicesConstants.NAME, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "quantity", "", "maxQuantity", "discounts", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "originalUnitCost", "originalTotal", "unitCost", "total", "friendlyName", "", "alcohol", "prop65Warnings", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "uuid", "<init>", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;FFFFZZLjava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCost", "()F", "getName", "getSku", "getImage", "getQuantity", "()I", "setQuantity", "(I)V", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDiscounts", "()Ljava/util/List;", "setDiscounts", "(Ljava/util/List;)V", "getOriginalUnitCost", "getOriginalTotal", "getUnitCost", "getTotal", "setTotal", "(F)V", "getFriendlyName", "()Z", "getAlcohol", "getProp65Warnings", "setProp65Warnings", "getUuid", "setUuid", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;FFFFZZLjava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "DiscountResponse", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CartItemWithDiscounts implements Parcelable {
    private final boolean alcohol;
    private final float cost;

    @Nullable
    private List<DiscountResponse> discounts;
    private final boolean friendlyName;

    @NotNull
    private final String id;

    @Nullable
    private final String image;

    @Nullable
    private final Integer maxQuantity;

    @NotNull
    private final String name;
    private final float originalTotal;
    private final float originalUnitCost;

    @Nullable
    private List<Prop65Warning> prop65Warnings;
    private int quantity;

    @NotNull
    private final String sku;
    private float total;
    private final float unitCost;

    @Nullable
    private String uuid;

    @NotNull
    public static final Parcelable.Creator<CartItemWithDiscounts> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CartItemWithDiscounts> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartItemWithDiscounts createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            float f = parcel.readFloat();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList2 = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(DiscountResponse.CREATOR.createFromParcel(parcel));
                }
            }
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                int i4 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList3.add(Prop65Warning.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList3;
            }
            return new CartItemWithDiscounts(string, f, string2, string3, string4, i, numValueOf, arrayList, f2, f3, f4, f5, z, z2, arrayList2, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartItemWithDiscounts[] newArray(int i) {
            return new CartItemWithDiscounts[i];
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "Landroid/os/Parcelable;", ServicesConstants.NAME, "", "shortDescription", "discountValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;F)V", "getName", "()Ljava/lang/String;", "getShortDescription", "getDiscountValue", "()F", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class DiscountResponse implements Parcelable {
        private final float discountValue;

        @NotNull
        private final String name;

        @NotNull
        private final String shortDescription;

        @NotNull
        public static final Parcelable.Creator<DiscountResponse> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DiscountResponse> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DiscountResponse createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DiscountResponse(parcel.readString(), parcel.readString(), parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DiscountResponse[] newArray(int i) {
                return new DiscountResponse[i];
            }
        }

        public DiscountResponse(@NotNull String str, @NotNull String str2, float f) {
            Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
            Intrinsics.checkNotNullParameter(str2, "shortDescription");
            this.name = str;
            this.shortDescription = str2;
            this.discountValue = f;
        }

        public static /* synthetic */ DiscountResponse copy$default(DiscountResponse discountResponse, String str, String str2, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = discountResponse.name;
            }
            if ((i & 2) != 0) {
                str2 = discountResponse.shortDescription;
            }
            if ((i & 4) != 0) {
                f = discountResponse.discountValue;
            }
            return discountResponse.copy(str, str2, f);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShortDescription() {
            return this.shortDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getDiscountValue() {
            return this.discountValue;
        }

        @NotNull
        public final DiscountResponse copy(@NotNull String name, @NotNull String shortDescription, float discountValue) {
            Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
            Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
            return new DiscountResponse(name, shortDescription, discountValue);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscountResponse)) {
                return false;
            }
            DiscountResponse discountResponse = (DiscountResponse) other;
            return Intrinsics.areEqual(this.name, discountResponse.name) && Intrinsics.areEqual(this.shortDescription, discountResponse.shortDescription) && Float.compare(this.discountValue, discountResponse.discountValue) == 0;
        }

        public final float getDiscountValue() {
            return this.discountValue;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getShortDescription() {
            return this.shortDescription;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.shortDescription.hashCode()) * 31) + Float.hashCode(this.discountValue);
        }

        @NotNull
        public String toString() {
            return "DiscountResponse(name=" + this.name + ", shortDescription=" + this.shortDescription + ", discountValue=" + this.discountValue + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.name);
            dest.writeString(this.shortDescription);
            dest.writeFloat(this.discountValue);
        }
    }

    public CartItemWithDiscounts(@NotNull String str, float f, @NotNull String str2, @NotNull String str3, @Nullable String str4, int i, @Nullable Integer num, @Nullable List<DiscountResponse> list, float f2, float f3, float f4, float f5, boolean z, boolean z2, @Nullable List<Prop65Warning> list2, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str3, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        this.id = str;
        this.cost = f;
        this.name = str2;
        this.sku = str3;
        this.image = str4;
        this.quantity = i;
        this.maxQuantity = num;
        this.discounts = list;
        this.originalUnitCost = f2;
        this.originalTotal = f3;
        this.unitCost = f4;
        this.total = f5;
        this.friendlyName = z;
        this.alcohol = z2;
        this.prop65Warnings = list2;
        this.uuid = str5;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getOriginalTotal() {
        return this.originalTotal;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getAlcohol() {
        return this.alcohol;
    }

    @Nullable
    public final List<Prop65Warning> component15() {
        return this.prop65Warnings;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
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
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @Nullable
    public final List<DiscountResponse> component8() {
        return this.discounts;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getOriginalUnitCost() {
        return this.originalUnitCost;
    }

    @NotNull
    public final CartItemWithDiscounts copy(@NotNull String id, float cost, @NotNull String name, @NotNull String sku, @Nullable String image, int quantity, @Nullable Integer maxQuantity, @Nullable List<DiscountResponse> discounts, float originalUnitCost, float originalTotal, float unitCost, float total, boolean friendlyName, boolean alcohol, @Nullable List<Prop65Warning> prop65Warnings, @Nullable String uuid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        return new CartItemWithDiscounts(id, cost, name, sku, image, quantity, maxQuantity, discounts, originalUnitCost, originalTotal, unitCost, total, friendlyName, alcohol, prop65Warnings, uuid);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartItemWithDiscounts)) {
            return false;
        }
        CartItemWithDiscounts cartItemWithDiscounts = (CartItemWithDiscounts) other;
        return Intrinsics.areEqual(this.id, cartItemWithDiscounts.id) && Float.compare(this.cost, cartItemWithDiscounts.cost) == 0 && Intrinsics.areEqual(this.name, cartItemWithDiscounts.name) && Intrinsics.areEqual(this.sku, cartItemWithDiscounts.sku) && Intrinsics.areEqual(this.image, cartItemWithDiscounts.image) && this.quantity == cartItemWithDiscounts.quantity && Intrinsics.areEqual(this.maxQuantity, cartItemWithDiscounts.maxQuantity) && Intrinsics.areEqual(this.discounts, cartItemWithDiscounts.discounts) && Float.compare(this.originalUnitCost, cartItemWithDiscounts.originalUnitCost) == 0 && Float.compare(this.originalTotal, cartItemWithDiscounts.originalTotal) == 0 && Float.compare(this.unitCost, cartItemWithDiscounts.unitCost) == 0 && Float.compare(this.total, cartItemWithDiscounts.total) == 0 && this.friendlyName == cartItemWithDiscounts.friendlyName && this.alcohol == cartItemWithDiscounts.alcohol && Intrinsics.areEqual(this.prop65Warnings, cartItemWithDiscounts.prop65Warnings) && Intrinsics.areEqual(this.uuid, cartItemWithDiscounts.uuid);
    }

    public final boolean getAlcohol() {
        return this.alcohol;
    }

    public final float getCost() {
        return this.cost;
    }

    @Nullable
    public final List<DiscountResponse> getDiscounts() {
        return this.discounts;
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

    @Nullable
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getOriginalTotal() {
        return this.originalTotal;
    }

    public final float getOriginalUnitCost() {
        return this.originalUnitCost;
    }

    @Nullable
    public final List<Prop65Warning> getProp65Warnings() {
        return this.prop65Warnings;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final float getTotal() {
        return this.total;
    }

    public final float getUnitCost() {
        return this.unitCost;
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + Float.hashCode(this.cost)) * 31) + this.name.hashCode()) * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.maxQuantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<DiscountResponse> list = this.discounts;
        int iHashCode4 = (((((((((((((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + Float.hashCode(this.originalUnitCost)) * 31) + Float.hashCode(this.originalTotal)) * 31) + Float.hashCode(this.unitCost)) * 31) + Float.hashCode(this.total)) * 31) + Boolean.hashCode(this.friendlyName)) * 31) + Boolean.hashCode(this.alcohol)) * 31;
        List<Prop65Warning> list2 = this.prop65Warnings;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.uuid;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setDiscounts(@Nullable List<DiscountResponse> list) {
        this.discounts = list;
    }

    public final void setProp65Warnings(@Nullable List<Prop65Warning> list) {
        this.prop65Warnings = list;
    }

    public final void setQuantity(int i) {
        this.quantity = i;
    }

    public final void setTotal(float f) {
        this.total = f;
    }

    public final void setUuid(@Nullable String str) {
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "CartItemWithDiscounts(id=" + this.id + ", cost=" + this.cost + ", name=" + this.name + ", sku=" + this.sku + ", image=" + this.image + ", quantity=" + this.quantity + ", maxQuantity=" + this.maxQuantity + ", discounts=" + this.discounts + ", originalUnitCost=" + this.originalUnitCost + ", originalTotal=" + this.originalTotal + ", unitCost=" + this.unitCost + ", total=" + this.total + ", friendlyName=" + this.friendlyName + ", alcohol=" + this.alcohol + ", prop65Warnings=" + this.prop65Warnings + ", uuid=" + this.uuid + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeFloat(this.cost);
        dest.writeString(this.name);
        dest.writeString(this.sku);
        dest.writeString(this.image);
        dest.writeInt(this.quantity);
        Integer num = this.maxQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<DiscountResponse> list = this.discounts;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<DiscountResponse> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeFloat(this.originalUnitCost);
        dest.writeFloat(this.originalTotal);
        dest.writeFloat(this.unitCost);
        dest.writeFloat(this.total);
        dest.writeInt(this.friendlyName ? 1 : 0);
        dest.writeInt(this.alcohol ? 1 : 0);
        List<Prop65Warning> list2 = this.prop65Warnings;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Prop65Warning> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.uuid);
    }

    public /* synthetic */ CartItemWithDiscounts(String str, float f, String str2, String str3, String str4, int i, Integer num, List list, float f2, float f3, float f4, float f5, boolean z, boolean z2, List list2, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, str2, str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? 1 : i, (i2 & 64) != 0 ? null : num, list, f2, f3, f4, f5, z, z2, list2, str5);
    }
}
