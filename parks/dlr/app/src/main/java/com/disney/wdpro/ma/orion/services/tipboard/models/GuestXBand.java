package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003012BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jg\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand;", "", "xBandId", "", "externalNumber", "publicId", "primaryStatus", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$PrimaryStatus;", "secondaryStatus", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$SecondaryStatus;", "category", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$Category;", "productId", "associatedTicket", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket;", "xbandId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$PrimaryStatus;Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$SecondaryStatus;Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$Category;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket;Ljava/lang/String;)V", "getXBandId", "()Ljava/lang/String;", "getExternalNumber", "getPublicId", "getPrimaryStatus", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$PrimaryStatus;", "getSecondaryStatus", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$SecondaryStatus;", "getCategory", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$Category;", "getProductId", "getAssociatedTicket", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket;", "getXbandId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "PrimaryStatus", "SecondaryStatus", "Category", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestXBand {

    @Nullable
    private final AssociatedTicket associatedTicket;

    @NotNull
    private final Category category;

    @NotNull
    private final String externalNumber;

    @NotNull
    private final PrimaryStatus primaryStatus;

    @NotNull
    private final String productId;

    @NotNull
    private final String publicId;

    @NotNull
    private final SecondaryStatus secondaryStatus;

    @Nullable
    private final String xBandId;

    @NotNull
    private final String xbandId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$Category;", "", "<init>", "(Ljava/lang/String;I)V", "BAND", "BAND_PLUS", "CARD", "CAST_CARD", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Category {
        BAND,
        BAND_PLUS,
        CARD,
        CAST_CARD,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Category> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$PrimaryStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "INACTIVE", "VOID", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PrimaryStatus {
        ACTIVE,
        INACTIVE,
        VOID;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PrimaryStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/GuestXBand$SecondaryStatus;", "", "<init>", "(Ljava/lang/String;I)V", "DAMAGED", "RECALL", "KEEPSAKE", "LOST_IN_DELIVERY", "GUEST_LOST_OR_STOLEN", "INVENTORY", "TRANSFER_READY", "BUSINESS_NEED", "REPLACEMENT", "TRANSFER", "EXTERNAL_TRANSFER", "ORIGINAL", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SecondaryStatus {
        DAMAGED,
        RECALL,
        KEEPSAKE,
        LOST_IN_DELIVERY,
        GUEST_LOST_OR_STOLEN,
        INVENTORY,
        TRANSFER_READY,
        BUSINESS_NEED,
        REPLACEMENT,
        TRANSFER,
        EXTERNAL_TRANSFER,
        ORIGINAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<SecondaryStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public GuestXBand(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull PrimaryStatus primaryStatus, @NotNull SecondaryStatus secondaryStatus, @NotNull Category category, @NotNull String str4, @Nullable AssociatedTicket associatedTicket, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str2, "externalNumber");
        Intrinsics.checkNotNullParameter(str3, "publicId");
        Intrinsics.checkNotNullParameter(primaryStatus, "primaryStatus");
        Intrinsics.checkNotNullParameter(secondaryStatus, "secondaryStatus");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(str5, "xbandId");
        this.xBandId = str;
        this.externalNumber = str2;
        this.publicId = str3;
        this.primaryStatus = primaryStatus;
        this.secondaryStatus = secondaryStatus;
        this.category = category;
        this.productId = str4;
        this.associatedTicket = associatedTicket;
        this.xbandId = str5;
    }

    public static /* synthetic */ GuestXBand copy$default(GuestXBand guestXBand, String str, String str2, String str3, PrimaryStatus primaryStatus, SecondaryStatus secondaryStatus, Category category, String str4, AssociatedTicket associatedTicket, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestXBand.xBandId;
        }
        if ((i & 2) != 0) {
            str2 = guestXBand.externalNumber;
        }
        if ((i & 4) != 0) {
            str3 = guestXBand.publicId;
        }
        if ((i & 8) != 0) {
            primaryStatus = guestXBand.primaryStatus;
        }
        if ((i & 16) != 0) {
            secondaryStatus = guestXBand.secondaryStatus;
        }
        if ((i & 32) != 0) {
            category = guestXBand.category;
        }
        if ((i & 64) != 0) {
            str4 = guestXBand.productId;
        }
        if ((i & 128) != 0) {
            associatedTicket = guestXBand.associatedTicket;
        }
        if ((i & 256) != 0) {
            str5 = guestXBand.xbandId;
        }
        AssociatedTicket associatedTicket2 = associatedTicket;
        String str6 = str5;
        Category category2 = category;
        String str7 = str4;
        SecondaryStatus secondaryStatus2 = secondaryStatus;
        String str8 = str3;
        return guestXBand.copy(str, str2, str8, primaryStatus, secondaryStatus2, category2, str7, associatedTicket2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getXBandId() {
        return this.xBandId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPublicId() {
        return this.publicId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PrimaryStatus getPrimaryStatus() {
        return this.primaryStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SecondaryStatus getSecondaryStatus() {
        return this.secondaryStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Category getCategory() {
        return this.category;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AssociatedTicket getAssociatedTicket() {
        return this.associatedTicket;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getXbandId() {
        return this.xbandId;
    }

    @NotNull
    public final GuestXBand copy(@Nullable String xBandId, @NotNull String externalNumber, @NotNull String publicId, @NotNull PrimaryStatus primaryStatus, @NotNull SecondaryStatus secondaryStatus, @NotNull Category category, @NotNull String productId, @Nullable AssociatedTicket associatedTicket, @NotNull String xbandId) {
        Intrinsics.checkNotNullParameter(externalNumber, "externalNumber");
        Intrinsics.checkNotNullParameter(publicId, "publicId");
        Intrinsics.checkNotNullParameter(primaryStatus, "primaryStatus");
        Intrinsics.checkNotNullParameter(secondaryStatus, "secondaryStatus");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(xbandId, "xbandId");
        return new GuestXBand(xBandId, externalNumber, publicId, primaryStatus, secondaryStatus, category, productId, associatedTicket, xbandId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestXBand)) {
            return false;
        }
        GuestXBand guestXBand = (GuestXBand) other;
        return Intrinsics.areEqual(this.xBandId, guestXBand.xBandId) && Intrinsics.areEqual(this.externalNumber, guestXBand.externalNumber) && Intrinsics.areEqual(this.publicId, guestXBand.publicId) && this.primaryStatus == guestXBand.primaryStatus && this.secondaryStatus == guestXBand.secondaryStatus && this.category == guestXBand.category && Intrinsics.areEqual(this.productId, guestXBand.productId) && Intrinsics.areEqual(this.associatedTicket, guestXBand.associatedTicket) && Intrinsics.areEqual(this.xbandId, guestXBand.xbandId);
    }

    @Nullable
    public final AssociatedTicket getAssociatedTicket() {
        return this.associatedTicket;
    }

    @NotNull
    public final Category getCategory() {
        return this.category;
    }

    @NotNull
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    @NotNull
    public final PrimaryStatus getPrimaryStatus() {
        return this.primaryStatus;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getPublicId() {
        return this.publicId;
    }

    @NotNull
    public final SecondaryStatus getSecondaryStatus() {
        return this.secondaryStatus;
    }

    @Nullable
    public final String getXBandId() {
        return this.xBandId;
    }

    @NotNull
    public final String getXbandId() {
        return this.xbandId;
    }

    public int hashCode() {
        String str = this.xBandId;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.externalNumber.hashCode()) * 31) + this.publicId.hashCode()) * 31) + this.primaryStatus.hashCode()) * 31) + this.secondaryStatus.hashCode()) * 31) + this.category.hashCode()) * 31) + this.productId.hashCode()) * 31;
        AssociatedTicket associatedTicket = this.associatedTicket;
        return ((iHashCode + (associatedTicket != null ? associatedTicket.hashCode() : 0)) * 31) + this.xbandId.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestXBand(xBandId=" + this.xBandId + ", externalNumber=" + this.externalNumber + ", publicId=" + this.publicId + ", primaryStatus=" + this.primaryStatus + ", secondaryStatus=" + this.secondaryStatus + ", category=" + this.category + ", productId=" + this.productId + ", associatedTicket=" + this.associatedTicket + ", xbandId=" + this.xbandId + ")";
    }
}
