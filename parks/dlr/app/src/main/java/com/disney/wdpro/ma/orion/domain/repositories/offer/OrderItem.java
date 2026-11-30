package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflictConstantsKt;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001/B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItem;", "Landroid/os/Parcelable;", EADetailsManagerImpl.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItem$OrderItemType;", "productId", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ProductIdWrapper;", "quantity", "", "price", "partyMix", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/PartyMix;", "configuration", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItem$OrderItemType;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ProductIdWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItem$OrderItemType;", "getProductId", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ProductIdWrapper;", "getQuantity", "()Ljava/lang/String;", "getPrice", "getPartyMix", "()Ljava/util/List;", "getConfiguration", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "OrderItemType", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrderItem> CREATOR = new Creator();

    @NotNull
    private final OrderItemConfiguration configuration;

    @NotNull
    private final List<PartyMix> partyMix;

    @NotNull
    private final String price;

    @NotNull
    private final ProductIdWrapper productId;

    @NotNull
    private final String quantity;

    @NotNull
    private final OrderItemType type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrderItemType orderItemTypeCreateFromParcel = OrderItemType.CREATOR.createFromParcel(parcel);
            ProductIdWrapper productIdWrapperCreateFromParcel = ProductIdWrapper.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(PartyMix.CREATOR.createFromParcel(parcel));
            }
            return new OrderItem(orderItemTypeCreateFromParcel, productIdWrapperCreateFromParcel, string, string2, arrayList, (OrderItemConfiguration) parcel.readParcelable(OrderItem.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderItem[] newArray(int i) {
            return new OrderItem[i];
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItem$OrderItemType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "GP", OrionPamPaymentAnalyticsConstants.VALUE_ORION_PRODUCT_CATEGORY, "PAM", OrionConflictConstantsKt.UNKNOWN, "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrderItemType implements Parcelable {
        GP,
        EA,
        PAM,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static final Parcelable.Creator<OrderItemType> CREATOR = new Creator();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrderItemType> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrderItemType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return OrderItemType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrderItemType[] newArray(int i) {
                return new OrderItemType[i];
            }
        }

        @NotNull
        public static EnumEntries<OrderItemType> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }
    }

    public OrderItem(@NotNull OrderItemType orderItemType, @NotNull ProductIdWrapper productIdWrapper, @NotNull String str, @NotNull String str2, @NotNull List<PartyMix> list, @NotNull OrderItemConfiguration orderItemConfiguration) {
        Intrinsics.checkNotNullParameter(orderItemType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(productIdWrapper, "productId");
        Intrinsics.checkNotNullParameter(str, "quantity");
        Intrinsics.checkNotNullParameter(str2, "price");
        Intrinsics.checkNotNullParameter(list, "partyMix");
        Intrinsics.checkNotNullParameter(orderItemConfiguration, "configuration");
        this.type = orderItemType;
        this.productId = productIdWrapper;
        this.quantity = str;
        this.price = str2;
        this.partyMix = list;
        this.configuration = orderItemConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, OrderItemType orderItemType, ProductIdWrapper productIdWrapper, String str, String str2, List list, OrderItemConfiguration orderItemConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            orderItemType = orderItem.type;
        }
        if ((i & 2) != 0) {
            productIdWrapper = orderItem.productId;
        }
        if ((i & 4) != 0) {
            str = orderItem.quantity;
        }
        if ((i & 8) != 0) {
            str2 = orderItem.price;
        }
        if ((i & 16) != 0) {
            list = orderItem.partyMix;
        }
        if ((i & 32) != 0) {
            orderItemConfiguration = orderItem.configuration;
        }
        List list2 = list;
        OrderItemConfiguration orderItemConfiguration2 = orderItemConfiguration;
        return orderItem.copy(orderItemType, productIdWrapper, str, str2, list2, orderItemConfiguration2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderItemType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProductIdWrapper getProductId() {
        return this.productId;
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
    public final List<PartyMix> component5() {
        return this.partyMix;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrderItemConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final OrderItem copy(@NotNull OrderItemType type, @NotNull ProductIdWrapper productId, @NotNull String quantity, @NotNull String price, @NotNull List<PartyMix> partyMix, @NotNull OrderItemConfiguration configuration) {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(partyMix, "partyMix");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new OrderItem(type, productId, quantity, price, partyMix, configuration);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItem)) {
            return false;
        }
        OrderItem orderItem = (OrderItem) other;
        return this.type == orderItem.type && Intrinsics.areEqual(this.productId, orderItem.productId) && Intrinsics.areEqual(this.quantity, orderItem.quantity) && Intrinsics.areEqual(this.price, orderItem.price) && Intrinsics.areEqual(this.partyMix, orderItem.partyMix) && Intrinsics.areEqual(this.configuration, orderItem.configuration);
    }

    @NotNull
    public final OrderItemConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final List<PartyMix> getPartyMix() {
        return this.partyMix;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final ProductIdWrapper getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final OrderItemType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.type.hashCode() * 31) + this.productId.hashCode()) * 31) + this.quantity.hashCode()) * 31) + this.price.hashCode()) * 31) + this.partyMix.hashCode()) * 31) + this.configuration.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderItem(type=" + this.type + ", productId=" + this.productId + ", quantity=" + this.quantity + ", price=" + this.price + ", partyMix=" + this.partyMix + ", configuration=" + this.configuration + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.type.writeToParcel(dest, flags);
        this.productId.writeToParcel(dest, flags);
        dest.writeString(this.quantity);
        dest.writeString(this.price);
        List<PartyMix> list = this.partyMix;
        dest.writeInt(list.size());
        Iterator<PartyMix> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.configuration, flags);
    }
}
