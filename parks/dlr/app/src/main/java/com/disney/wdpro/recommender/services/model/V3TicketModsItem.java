package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JP\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;", "", "type", "", "productId", "Lcom/disney/wdpro/recommender/services/model/TicketModProduct;", "quantity", "", "partyMix", "", "Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;", "productConfiguration", "Lcom/disney/wdpro/recommender/services/model/TicketModConfiguration;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/TicketModProduct;Ljava/lang/Integer;[Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;Lcom/disney/wdpro/recommender/services/model/TicketModConfiguration;)V", "getType", "()Ljava/lang/String;", "getProductId", "()Lcom/disney/wdpro/recommender/services/model/TicketModProduct;", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPartyMix", "()[Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;", "[Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;", "getProductConfiguration", "()Lcom/disney/wdpro/recommender/services/model/TicketModConfiguration;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/TicketModProduct;Ljava/lang/Integer;[Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;Lcom/disney/wdpro/recommender/services/model/TicketModConfiguration;)Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;", "equals", "", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3TicketModsItem {

    @Nullable
    private final TicketModPartyMix[] partyMix;

    @Nullable
    private final TicketModConfiguration productConfiguration;

    @Nullable
    private final TicketModProduct productId;

    @Nullable
    private final Integer quantity;

    @Nullable
    private final String type;

    public V3TicketModsItem() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ V3TicketModsItem copy$default(V3TicketModsItem v3TicketModsItem, String str, TicketModProduct ticketModProduct, Integer num, TicketModPartyMix[] ticketModPartyMixArr, TicketModConfiguration ticketModConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3TicketModsItem.type;
        }
        if ((i & 2) != 0) {
            ticketModProduct = v3TicketModsItem.productId;
        }
        if ((i & 4) != 0) {
            num = v3TicketModsItem.quantity;
        }
        if ((i & 8) != 0) {
            ticketModPartyMixArr = v3TicketModsItem.partyMix;
        }
        if ((i & 16) != 0) {
            ticketModConfiguration = v3TicketModsItem.productConfiguration;
        }
        TicketModConfiguration ticketModConfiguration2 = ticketModConfiguration;
        Integer num2 = num;
        return v3TicketModsItem.copy(str, ticketModProduct, num2, ticketModPartyMixArr, ticketModConfiguration2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TicketModProduct getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TicketModPartyMix[] getPartyMix() {
        return this.partyMix;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TicketModConfiguration getProductConfiguration() {
        return this.productConfiguration;
    }

    @NotNull
    public final V3TicketModsItem copy(@Nullable String type, @Nullable TicketModProduct productId, @Nullable Integer quantity, @Nullable TicketModPartyMix[] partyMix, @Nullable TicketModConfiguration productConfiguration) {
        return new V3TicketModsItem(type, productId, quantity, partyMix, productConfiguration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3TicketModsItem)) {
            return false;
        }
        V3TicketModsItem v3TicketModsItem = (V3TicketModsItem) other;
        return Intrinsics.areEqual(this.type, v3TicketModsItem.type) && Intrinsics.areEqual(this.productId, v3TicketModsItem.productId) && Intrinsics.areEqual(this.quantity, v3TicketModsItem.quantity) && Intrinsics.areEqual(this.partyMix, v3TicketModsItem.partyMix) && Intrinsics.areEqual(this.productConfiguration, v3TicketModsItem.productConfiguration);
    }

    @Nullable
    public final TicketModPartyMix[] getPartyMix() {
        return this.partyMix;
    }

    @Nullable
    public final TicketModConfiguration getProductConfiguration() {
        return this.productConfiguration;
    }

    @Nullable
    public final TicketModProduct getProductId() {
        return this.productId;
    }

    @Nullable
    public final Integer getQuantity() {
        return this.quantity;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TicketModProduct ticketModProduct = this.productId;
        int iHashCode2 = (iHashCode + (ticketModProduct == null ? 0 : ticketModProduct.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        TicketModPartyMix[] ticketModPartyMixArr = this.partyMix;
        int iHashCode4 = (iHashCode3 + (ticketModPartyMixArr == null ? 0 : Arrays.hashCode(ticketModPartyMixArr))) * 31;
        TicketModConfiguration ticketModConfiguration = this.productConfiguration;
        return iHashCode4 + (ticketModConfiguration != null ? ticketModConfiguration.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3TicketModsItem(type=" + this.type + ", productId=" + this.productId + ", quantity=" + this.quantity + ", partyMix=" + Arrays.toString(this.partyMix) + ", productConfiguration=" + this.productConfiguration + ")";
    }

    public V3TicketModsItem(@Nullable String str, @Nullable TicketModProduct ticketModProduct, @Nullable Integer num, @Nullable TicketModPartyMix[] ticketModPartyMixArr, @Nullable TicketModConfiguration ticketModConfiguration) {
        this.type = str;
        this.productId = ticketModProduct;
        this.quantity = num;
        this.partyMix = ticketModPartyMixArr;
        this.productConfiguration = ticketModConfiguration;
    }

    public /* synthetic */ V3TicketModsItem(String str, TicketModProduct ticketModProduct, Integer num, TicketModPartyMix[] ticketModPartyMixArr, TicketModConfiguration ticketModConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : ticketModProduct, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : ticketModPartyMixArr, (i & 16) != 0 ? null : ticketModConfiguration);
    }
}
