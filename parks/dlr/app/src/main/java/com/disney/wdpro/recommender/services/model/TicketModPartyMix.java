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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;", "", "ageGroup", "", "quantity", "", "entitlementIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;)V", "getAgeGroup", "()Ljava/lang/String;", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEntitlementIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/TicketModPartyMix;", "equals", "", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TicketModPartyMix {

    @Nullable
    private final String ageGroup;

    @Nullable
    private final String[] entitlementIds;

    @Nullable
    private final Integer quantity;

    public TicketModPartyMix() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ TicketModPartyMix copy$default(TicketModPartyMix ticketModPartyMix, String str, Integer num, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ticketModPartyMix.ageGroup;
        }
        if ((i & 2) != 0) {
            num = ticketModPartyMix.quantity;
        }
        if ((i & 4) != 0) {
            strArr = ticketModPartyMix.entitlementIds;
        }
        return ticketModPartyMix.copy(str, num, strArr);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getEntitlementIds() {
        return this.entitlementIds;
    }

    @NotNull
    public final TicketModPartyMix copy(@Nullable String ageGroup, @Nullable Integer quantity, @Nullable String[] entitlementIds) {
        return new TicketModPartyMix(ageGroup, quantity, entitlementIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketModPartyMix)) {
            return false;
        }
        TicketModPartyMix ticketModPartyMix = (TicketModPartyMix) other;
        return Intrinsics.areEqual(this.ageGroup, ticketModPartyMix.ageGroup) && Intrinsics.areEqual(this.quantity, ticketModPartyMix.quantity) && Intrinsics.areEqual(this.entitlementIds, ticketModPartyMix.entitlementIds);
    }

    @Nullable
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    public final String[] getEntitlementIds() {
        return this.entitlementIds;
    }

    @Nullable
    public final Integer getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        String str = this.ageGroup;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.quantity;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String[] strArr = this.entitlementIds;
        return iHashCode2 + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    @NotNull
    public String toString() {
        return "TicketModPartyMix(ageGroup=" + this.ageGroup + ", quantity=" + this.quantity + ", entitlementIds=" + Arrays.toString(this.entitlementIds) + ")";
    }

    public TicketModPartyMix(@Nullable String str, @Nullable Integer num, @Nullable String[] strArr) {
        this.ageGroup = str;
        this.quantity = num;
        this.entitlementIds = strArr;
    }

    public /* synthetic */ TicketModPartyMix(String str, Integer num, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : strArr);
    }
}
