package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderItem;", "Landroid/os/Parcelable;", EADetailsManagerImpl.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionSalesType;", "productID", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionProductID;", "quantity", "", "price", "partyMix", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPartyMix;", "configuration", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceOrderConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionSalesType;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionProductID;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceOrderConfiguration;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionSalesType;", "getProductID", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionProductID;", "getQuantity", "()Ljava/lang/String;", "getPrice", "getPartyMix", "()Ljava/util/List;", "getConfiguration", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceOrderConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOrderItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionOrderItem> CREATOR = new Creator();

    @NotNull
    private final OrionCommerceOrderConfiguration configuration;

    @NotNull
    private final List<OrionPartyMix> partyMix;

    @NotNull
    private final String price;

    @NotNull
    private final OrionProductID productID;

    @NotNull
    private final String quantity;

    @NotNull
    private final OrionSalesType type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionOrderItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionOrderItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionSalesType orionSalesTypeCreateFromParcel = OrionSalesType.CREATOR.createFromParcel(parcel);
            OrionProductID orionProductIDCreateFromParcel = OrionProductID.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OrionPartyMix.CREATOR.createFromParcel(parcel));
            }
            return new OrionOrderItem(orionSalesTypeCreateFromParcel, orionProductIDCreateFromParcel, string, string2, arrayList, OrionCommerceOrderConfiguration.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionOrderItem[] newArray(int i) {
            return new OrionOrderItem[i];
        }
    }

    public OrionOrderItem(@NotNull OrionSalesType orionSalesType, @NotNull OrionProductID orionProductID, @NotNull String str, @NotNull String str2, @NotNull List<OrionPartyMix> list, @NotNull OrionCommerceOrderConfiguration orionCommerceOrderConfiguration) {
        Intrinsics.checkNotNullParameter(orionSalesType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(orionProductID, "productID");
        Intrinsics.checkNotNullParameter(str, "quantity");
        Intrinsics.checkNotNullParameter(str2, "price");
        Intrinsics.checkNotNullParameter(list, "partyMix");
        Intrinsics.checkNotNullParameter(orionCommerceOrderConfiguration, "configuration");
        this.type = orionSalesType;
        this.productID = orionProductID;
        this.quantity = str;
        this.price = str2;
        this.partyMix = list;
        this.configuration = orionCommerceOrderConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionOrderItem copy$default(OrionOrderItem orionOrderItem, OrionSalesType orionSalesType, OrionProductID orionProductID, String str, String str2, List list, OrionCommerceOrderConfiguration orionCommerceOrderConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            orionSalesType = orionOrderItem.type;
        }
        if ((i & 2) != 0) {
            orionProductID = orionOrderItem.productID;
        }
        if ((i & 4) != 0) {
            str = orionOrderItem.quantity;
        }
        if ((i & 8) != 0) {
            str2 = orionOrderItem.price;
        }
        if ((i & 16) != 0) {
            list = orionOrderItem.partyMix;
        }
        if ((i & 32) != 0) {
            orionCommerceOrderConfiguration = orionOrderItem.configuration;
        }
        List list2 = list;
        OrionCommerceOrderConfiguration orionCommerceOrderConfiguration2 = orionCommerceOrderConfiguration;
        return orionOrderItem.copy(orionSalesType, orionProductID, str, str2, list2, orionCommerceOrderConfiguration2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionSalesType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionProductID getProductID() {
        return this.productID;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final List<OrionPartyMix> component5() {
        return this.partyMix;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionCommerceOrderConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final OrionOrderItem copy(@NotNull OrionSalesType type, @NotNull OrionProductID productID, @NotNull String quantity, @NotNull String price, @NotNull List<OrionPartyMix> partyMix, @NotNull OrionCommerceOrderConfiguration configuration) {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(productID, "productID");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(partyMix, "partyMix");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new OrionOrderItem(type, productID, quantity, price, partyMix, configuration);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOrderItem)) {
            return false;
        }
        OrionOrderItem orionOrderItem = (OrionOrderItem) other;
        return this.type == orionOrderItem.type && Intrinsics.areEqual(this.productID, orionOrderItem.productID) && Intrinsics.areEqual(this.quantity, orionOrderItem.quantity) && Intrinsics.areEqual(this.price, orionOrderItem.price) && Intrinsics.areEqual(this.partyMix, orionOrderItem.partyMix) && Intrinsics.areEqual(this.configuration, orionOrderItem.configuration);
    }

    @NotNull
    public final OrionCommerceOrderConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final List<OrionPartyMix> getPartyMix() {
        return this.partyMix;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final OrionProductID getProductID() {
        return this.productID;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final OrionSalesType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.type.hashCode() * 31) + this.productID.hashCode()) * 31) + this.quantity.hashCode()) * 31) + this.price.hashCode()) * 31) + this.partyMix.hashCode()) * 31) + this.configuration.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionOrderItem(type=" + this.type + ", productID=" + this.productID + ", quantity=" + this.quantity + ", price=" + this.price + ", partyMix=" + this.partyMix + ", configuration=" + this.configuration + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.type.writeToParcel(dest, flags);
        this.productID.writeToParcel(dest, flags);
        dest.writeString(this.quantity);
        dest.writeString(this.price);
        List<OrionPartyMix> list = this.partyMix;
        dest.writeInt(list.size());
        Iterator<OrionPartyMix> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.configuration.writeToParcel(dest, flags);
    }
}
