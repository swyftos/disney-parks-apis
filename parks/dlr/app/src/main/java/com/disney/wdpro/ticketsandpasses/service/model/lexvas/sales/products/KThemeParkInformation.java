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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KThemeParkInformation;", "Ljava/io/Serializable;", "name", "", "facilityId", "startingFromPrice", "imageURL", "sortOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getFacilityId", "getStartingFromPrice", "getImageURL", "getSortOrder", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KThemeParkInformation implements Serializable {

    @Nullable
    private final String facilityId;

    @Nullable
    private final String imageURL;

    @Nullable
    private final String name;

    @Nullable
    private final String sortOrder;

    @Nullable
    private final String startingFromPrice;

    public KThemeParkInformation() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ KThemeParkInformation copy$default(KThemeParkInformation kThemeParkInformation, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kThemeParkInformation.name;
        }
        if ((i & 2) != 0) {
            str2 = kThemeParkInformation.facilityId;
        }
        if ((i & 4) != 0) {
            str3 = kThemeParkInformation.startingFromPrice;
        }
        if ((i & 8) != 0) {
            str4 = kThemeParkInformation.imageURL;
        }
        if ((i & 16) != 0) {
            str5 = kThemeParkInformation.sortOrder;
        }
        String str6 = str5;
        String str7 = str3;
        return kThemeParkInformation.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartingFromPrice() {
        return this.startingFromPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSortOrder() {
        return this.sortOrder;
    }

    @NotNull
    public final KThemeParkInformation copy(@Nullable String name, @Nullable String facilityId, @Nullable String startingFromPrice, @Nullable String imageURL, @Nullable String sortOrder) {
        return new KThemeParkInformation(name, facilityId, startingFromPrice, imageURL, sortOrder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KThemeParkInformation)) {
            return false;
        }
        KThemeParkInformation kThemeParkInformation = (KThemeParkInformation) other;
        return Intrinsics.areEqual(this.name, kThemeParkInformation.name) && Intrinsics.areEqual(this.facilityId, kThemeParkInformation.facilityId) && Intrinsics.areEqual(this.startingFromPrice, kThemeParkInformation.startingFromPrice) && Intrinsics.areEqual(this.imageURL, kThemeParkInformation.imageURL) && Intrinsics.areEqual(this.sortOrder, kThemeParkInformation.sortOrder);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getImageURL() {
        return this.imageURL;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSortOrder() {
        return this.sortOrder;
    }

    @Nullable
    public final String getStartingFromPrice() {
        return this.startingFromPrice;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.facilityId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startingFromPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageURL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sortOrder;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "KThemeParkInformation(name=" + this.name + ", facilityId=" + this.facilityId + ", startingFromPrice=" + this.startingFromPrice + ", imageURL=" + this.imageURL + ", sortOrder=" + this.sortOrder + ")";
    }

    public KThemeParkInformation(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.name = str;
        this.facilityId = str2;
        this.startingFromPrice = str3;
        this.imageURL = str4;
        this.sortOrder = str5;
    }

    public /* synthetic */ KThemeParkInformation(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
