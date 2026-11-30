package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0006\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\b\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KTicketDay;", "Ljava/io/Serializable;", "numDays", "", "startingFromPrice", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KStartingFromPrice;", "isTiered", "", "isVariablePricing", "<init>", "(Ljava/lang/Integer;Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KStartingFromPrice;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getNumDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartingFromPrice", "()Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KStartingFromPrice;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KStartingFromPrice;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KTicketDay;", "equals", "other", "", "hashCode", "toString", "", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KTicketDay implements Serializable {

    @Nullable
    private final Boolean isTiered;

    @Nullable
    private final Boolean isVariablePricing;

    @Nullable
    private final Integer numDays;

    @Nullable
    private final KStartingFromPrice startingFromPrice;

    public KTicketDay(@Nullable Integer num, @Nullable KStartingFromPrice kStartingFromPrice, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.numDays = num;
        this.startingFromPrice = kStartingFromPrice;
        this.isTiered = bool;
        this.isVariablePricing = bool2;
    }

    public static /* synthetic */ KTicketDay copy$default(KTicketDay kTicketDay, Integer num, KStartingFromPrice kStartingFromPrice, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = kTicketDay.numDays;
        }
        if ((i & 2) != 0) {
            kStartingFromPrice = kTicketDay.startingFromPrice;
        }
        if ((i & 4) != 0) {
            bool = kTicketDay.isTiered;
        }
        if ((i & 8) != 0) {
            bool2 = kTicketDay.isVariablePricing;
        }
        return kTicketDay.copy(num, kStartingFromPrice, bool, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getNumDays() {
        return this.numDays;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final KStartingFromPrice getStartingFromPrice() {
        return this.startingFromPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsTiered() {
        return this.isTiered;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsVariablePricing() {
        return this.isVariablePricing;
    }

    @NotNull
    public final KTicketDay copy(@Nullable Integer numDays, @Nullable KStartingFromPrice startingFromPrice, @Nullable Boolean isTiered, @Nullable Boolean isVariablePricing) {
        return new KTicketDay(numDays, startingFromPrice, isTiered, isVariablePricing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KTicketDay)) {
            return false;
        }
        KTicketDay kTicketDay = (KTicketDay) other;
        return Intrinsics.areEqual(this.numDays, kTicketDay.numDays) && Intrinsics.areEqual(this.startingFromPrice, kTicketDay.startingFromPrice) && Intrinsics.areEqual(this.isTiered, kTicketDay.isTiered) && Intrinsics.areEqual(this.isVariablePricing, kTicketDay.isVariablePricing);
    }

    @Nullable
    public final Integer getNumDays() {
        return this.numDays;
    }

    @Nullable
    public final KStartingFromPrice getStartingFromPrice() {
        return this.startingFromPrice;
    }

    public int hashCode() {
        Integer num = this.numDays;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        KStartingFromPrice kStartingFromPrice = this.startingFromPrice;
        int iHashCode2 = (iHashCode + (kStartingFromPrice == null ? 0 : kStartingFromPrice.hashCode())) * 31;
        Boolean bool = this.isTiered;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isVariablePricing;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isTiered() {
        return this.isTiered;
    }

    @Nullable
    public final Boolean isVariablePricing() {
        return this.isVariablePricing;
    }

    @NotNull
    public String toString() {
        return "KTicketDay(numDays=" + this.numDays + ", startingFromPrice=" + this.startingFromPrice + ", isTiered=" + this.isTiered + ", isVariablePricing=" + this.isVariablePricing + ")";
    }

    public /* synthetic */ KTicketDay(Integer num, KStartingFromPrice kStartingFromPrice, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i & 2) != 0 ? null : kStartingFromPrice, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? Boolean.FALSE : bool2);
    }
}
