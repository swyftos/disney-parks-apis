package com.disney.wdpro.ma.orion.services.ea.models.response;

import com.disney.wdpro.support.dialog.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001(BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItem;", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItem$Type;", "productId", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductIdWrapper;", "quantity", "", "price", "partyMix", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix;", "configuration", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItem$Type;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductIdWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemConfiguration;)V", "getType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItem$Type;", "getProductId", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductIdWrapper;", "getQuantity", "()Ljava/lang/String;", "getPrice", "getPartyMix", "()Ljava/util/List;", "getConfiguration", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItem {

    @Nullable
    private final OrderItemConfiguration configuration;

    @Nullable
    private final List<PartyMix> partyMix;

    @Nullable
    private final String price;

    @Nullable
    private final ProductIdWrapper productId;

    @Nullable
    private final String quantity;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "EA", "GP", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        EA,
        GP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public OrderItem(@Nullable Type type, @Nullable ProductIdWrapper productIdWrapper, @Nullable String str, @Nullable String str2, @Nullable List<PartyMix> list, @Nullable OrderItemConfiguration orderItemConfiguration) {
        this.type = type;
        this.productId = productIdWrapper;
        this.quantity = str;
        this.price = str2;
        this.partyMix = list;
        this.configuration = orderItemConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, Type type, ProductIdWrapper productIdWrapper, String str, String str2, List list, OrderItemConfiguration orderItemConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            type = orderItem.type;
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
        return orderItem.copy(type, productIdWrapper, str, str2, list2, orderItemConfiguration2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProductIdWrapper getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @Nullable
    public final List<PartyMix> component5() {
        return this.partyMix;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrderItemConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final OrderItem copy(@Nullable Type type, @Nullable ProductIdWrapper productId, @Nullable String quantity, @Nullable String price, @Nullable List<PartyMix> partyMix, @Nullable OrderItemConfiguration configuration) {
        return new OrderItem(type, productId, quantity, price, partyMix, configuration);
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

    @Nullable
    public final OrderItemConfiguration getConfiguration() {
        return this.configuration;
    }

    @Nullable
    public final List<PartyMix> getPartyMix() {
        return this.partyMix;
    }

    @Nullable
    public final String getPrice() {
        return this.price;
    }

    @Nullable
    public final ProductIdWrapper getProductId() {
        return this.productId;
    }

    @Nullable
    public final String getQuantity() {
        return this.quantity;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        Type type = this.type;
        int iHashCode = (type == null ? 0 : type.hashCode()) * 31;
        ProductIdWrapper productIdWrapper = this.productId;
        int iHashCode2 = (iHashCode + (productIdWrapper == null ? 0 : productIdWrapper.hashCode())) * 31;
        String str = this.quantity;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.price;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PartyMix> list = this.partyMix;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        OrderItemConfiguration orderItemConfiguration = this.configuration;
        return iHashCode5 + (orderItemConfiguration != null ? orderItemConfiguration.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItem(type=" + this.type + ", productId=" + this.productId + ", quantity=" + this.quantity + ", price=" + this.price + ", partyMix=" + this.partyMix + ", configuration=" + this.configuration + ")";
    }
}
