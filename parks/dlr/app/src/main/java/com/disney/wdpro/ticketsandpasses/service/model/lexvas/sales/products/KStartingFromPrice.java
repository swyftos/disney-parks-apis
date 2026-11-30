package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ8\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KStartingFromPrice;", "Ljava/io/Serializable;", "currency", "", "pricePerDay", "priceDates", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getPricePerDay", "getPriceDates", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KStartingFromPrice;", "equals", "", "other", "", "hashCode", "", "toString", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KStartingFromPrice implements Serializable {

    @Nullable
    private final String currency;

    @Nullable
    private final String[] priceDates;

    @Nullable
    private final String pricePerDay;

    public KStartingFromPrice() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ KStartingFromPrice copy$default(KStartingFromPrice kStartingFromPrice, String str, String str2, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kStartingFromPrice.currency;
        }
        if ((i & 2) != 0) {
            str2 = kStartingFromPrice.pricePerDay;
        }
        if ((i & 4) != 0) {
            strArr = kStartingFromPrice.priceDates;
        }
        return kStartingFromPrice.copy(str, str2, strArr);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPricePerDay() {
        return this.pricePerDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getPriceDates() {
        return this.priceDates;
    }

    @NotNull
    public final KStartingFromPrice copy(@Nullable String currency, @Nullable String pricePerDay, @Nullable String[] priceDates) {
        return new KStartingFromPrice(currency, pricePerDay, priceDates);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KStartingFromPrice)) {
            return false;
        }
        KStartingFromPrice kStartingFromPrice = (KStartingFromPrice) other;
        return Intrinsics.areEqual(this.currency, kStartingFromPrice.currency) && Intrinsics.areEqual(this.pricePerDay, kStartingFromPrice.pricePerDay) && Intrinsics.areEqual(this.priceDates, kStartingFromPrice.priceDates);
    }

    @Nullable
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final String[] getPriceDates() {
        return this.priceDates;
    }

    @Nullable
    public final String getPricePerDay() {
        return this.pricePerDay;
    }

    public int hashCode() {
        String str = this.currency;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pricePerDay;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String[] strArr = this.priceDates;
        return iHashCode2 + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    @NotNull
    public String toString() {
        return "KStartingFromPrice(currency=" + this.currency + ", pricePerDay=" + this.pricePerDay + ", priceDates=" + Arrays.toString(this.priceDates) + ")";
    }

    public KStartingFromPrice(@Nullable String str, @Nullable String str2, @Nullable String[] strArr) {
        this.currency = str;
        this.pricePerDay = str2;
        this.priceDates = strArr;
    }

    public /* synthetic */ KStartingFromPrice(String str, String str2, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : strArr);
    }
}
