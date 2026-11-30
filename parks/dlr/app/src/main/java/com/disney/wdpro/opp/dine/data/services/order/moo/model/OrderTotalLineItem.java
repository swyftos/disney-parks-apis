package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalLineItem;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.PRODUCT_ID, "", "itemTrackerId", "", "taxAmountInCents", "totalAmountInCents", ServicesConstants.PROMOTIONS, "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppMooOrderLineItemPromotion;", "totalProductOriginalPrice", "totalProductAmountAfterDiscountsInCents", "<init>", "(Ljava/lang/String;IIILjava/util/List;II)V", "getItemVNId", "()Ljava/lang/String;", "getItemTrackerId", "()I", "getTaxAmountInCents", "getTotalAmountInCents", "getPromotions", "()Ljava/util/List;", "getTotalProductOriginalPrice", "getTotalProductAmountAfterDiscountsInCents", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderTotalLineItem implements OppSerializable {
    public static final int $stable = 8;
    private final int itemTrackerId;

    @NotNull
    private final String itemVNId;

    @NotNull
    private final List<OppMooOrderLineItemPromotion> promotions;
    private final int taxAmountInCents;
    private final int totalAmountInCents;
    private final int totalProductAmountAfterDiscountsInCents;
    private final int totalProductOriginalPrice;

    /* JADX WARN: Multi-variable type inference failed */
    private OrderTotalLineItem(String str, int i, int i2, int i3, List<? extends OppMooOrderLineItemPromotion> list, int i4, int i5) {
        this.itemVNId = str;
        this.itemTrackerId = i;
        this.taxAmountInCents = i2;
        this.totalAmountInCents = i3;
        this.promotions = list;
        this.totalProductOriginalPrice = i4;
        this.totalProductAmountAfterDiscountsInCents = i5;
    }

    public final int getItemTrackerId() {
        return this.itemTrackerId;
    }

    @NotNull
    public final String getItemVNId() {
        return this.itemVNId;
    }

    @NotNull
    public final List<OppMooOrderLineItemPromotion> getPromotions() {
        return this.promotions;
    }

    public final int getTaxAmountInCents() {
        return this.taxAmountInCents;
    }

    public final int getTotalAmountInCents() {
        return this.totalAmountInCents;
    }

    public final int getTotalProductAmountAfterDiscountsInCents() {
        return this.totalProductAmountAfterDiscountsInCents;
    }

    public final int getTotalProductOriginalPrice() {
        return this.totalProductOriginalPrice;
    }
}
