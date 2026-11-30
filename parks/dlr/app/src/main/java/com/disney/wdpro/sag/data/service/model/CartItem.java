package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010%J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010*J\u008c\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\fHÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CartItem;", "", "id", "", "cost", "", ServicesConstants.NAME, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "friendlyName", "", "quantity", "", "maxQuantity", "alcohol", "prop65Warnings", "", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "itemId", "", "<init>", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getCost", "()F", "getName", "getSku", "getImage", "getFriendlyName", "()Z", "getQuantity", "()I", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAlcohol", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProp65Warnings", "()Ljava/util/List;", "getItemId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Long;)Lcom/disney/wdpro/sag/data/service/model/CartItem;", "equals", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CartItem {
    public static final int $stable = 8;

    @Nullable
    private final Boolean alcohol;
    private final float cost;
    private final boolean friendlyName;

    @NotNull
    private final String id;

    @Nullable
    private final String image;

    @Nullable
    private final Long itemId;

    @Nullable
    private final Integer maxQuantity;

    @NotNull
    private final String name;

    @Nullable
    private final List<Prop65Warning> prop65Warnings;
    private final int quantity;

    @NotNull
    private final String sku;

    public CartItem(@NotNull String str, float f, @NotNull String str2, @NotNull String str3, @Nullable String str4, boolean z, int i, @Nullable Integer num, @Nullable Boolean bool, @Nullable List<Prop65Warning> list, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str3, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        this.id = str;
        this.cost = f;
        this.name = str2;
        this.sku = str3;
        this.image = str4;
        this.friendlyName = z;
        this.quantity = i;
        this.maxQuantity = num;
        this.alcohol = bool;
        this.prop65Warnings = list;
        this.itemId = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartItem copy$default(CartItem cartItem, String str, float f, String str2, String str3, String str4, boolean z, int i, Integer num, Boolean bool, List list, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cartItem.id;
        }
        if ((i2 & 2) != 0) {
            f = cartItem.cost;
        }
        if ((i2 & 4) != 0) {
            str2 = cartItem.name;
        }
        if ((i2 & 8) != 0) {
            str3 = cartItem.sku;
        }
        if ((i2 & 16) != 0) {
            str4 = cartItem.image;
        }
        if ((i2 & 32) != 0) {
            z = cartItem.friendlyName;
        }
        if ((i2 & 64) != 0) {
            i = cartItem.quantity;
        }
        if ((i2 & 128) != 0) {
            num = cartItem.maxQuantity;
        }
        if ((i2 & 256) != 0) {
            bool = cartItem.alcohol;
        }
        if ((i2 & 512) != 0) {
            list = cartItem.prop65Warnings;
        }
        if ((i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            l = cartItem.itemId;
        }
        List list2 = list;
        Long l2 = l;
        Integer num2 = num;
        Boolean bool2 = bool;
        boolean z2 = z;
        int i3 = i;
        String str5 = str4;
        String str6 = str2;
        return cartItem.copy(str, f, str6, str3, str5, z2, i3, num2, bool2, list2, l2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<Prop65Warning> component10() {
        return this.prop65Warnings;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getItemId() {
        return this.itemId;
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
    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getAlcohol() {
        return this.alcohol;
    }

    @NotNull
    public final CartItem copy(@NotNull String id, float cost, @NotNull String name, @NotNull String sku, @Nullable String image, boolean friendlyName, int quantity, @Nullable Integer maxQuantity, @Nullable Boolean alcohol, @Nullable List<Prop65Warning> prop65Warnings, @Nullable Long itemId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        return new CartItem(id, cost, name, sku, image, friendlyName, quantity, maxQuantity, alcohol, prop65Warnings, itemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartItem)) {
            return false;
        }
        CartItem cartItem = (CartItem) other;
        return Intrinsics.areEqual(this.id, cartItem.id) && Float.compare(this.cost, cartItem.cost) == 0 && Intrinsics.areEqual(this.name, cartItem.name) && Intrinsics.areEqual(this.sku, cartItem.sku) && Intrinsics.areEqual(this.image, cartItem.image) && this.friendlyName == cartItem.friendlyName && this.quantity == cartItem.quantity && Intrinsics.areEqual(this.maxQuantity, cartItem.maxQuantity) && Intrinsics.areEqual(this.alcohol, cartItem.alcohol) && Intrinsics.areEqual(this.prop65Warnings, cartItem.prop65Warnings) && Intrinsics.areEqual(this.itemId, cartItem.itemId);
    }

    @Nullable
    public final Boolean getAlcohol() {
        return this.alcohol;
    }

    public final float getCost() {
        return this.cost;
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
    public final Long getItemId() {
        return this.itemId;
    }

    @Nullable
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @NotNull
    public final String getName() {
        return this.name;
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

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + Float.hashCode(this.cost)) * 31) + this.name.hashCode()) * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.friendlyName)) * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.maxQuantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.alcohol;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Prop65Warning> list = this.prop65Warnings;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.itemId;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CartItem(id=" + this.id + ", cost=" + this.cost + ", name=" + this.name + ", sku=" + this.sku + ", image=" + this.image + ", friendlyName=" + this.friendlyName + ", quantity=" + this.quantity + ", maxQuantity=" + this.maxQuantity + ", alcohol=" + this.alcohol + ", prop65Warnings=" + this.prop65Warnings + ", itemId=" + this.itemId + ")";
    }

    public /* synthetic */ CartItem(String str, float f, String str2, String str3, String str4, boolean z, int i, Integer num, Boolean bool, List list, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, str2, str3, str4, z, (i2 & 64) != 0 ? 1 : i, num, bool, list, (i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : l);
    }
}
