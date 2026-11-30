package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00014Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0085\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuest;", "", "id", "", "isSelected", "", "displayName", "firstName", "lastName", "characterId", "primary", "passNumber", "ticketType", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuest$TicketType;", "orderDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderDetailsResponse;", "ineligibleReason", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuest$TicketType;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderDetailsResponse;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason;)V", "getId", "()Ljava/lang/String;", "()Z", "getDisplayName", "getFirstName", "getLastName", "getCharacterId", "getPrimary", "getPassNumber", "getTicketType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuest$TicketType;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderDetailsResponse;", "getIneligibleReason", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "TicketType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningGuest {

    @Nullable
    private final String characterId;

    @NotNull
    private final String displayName;

    @Nullable
    private final String firstName;

    @NotNull
    private final String id;

    @Nullable
    private final PlanningEligibilityReason ineligibleReason;
    private final boolean isSelected;

    @Nullable
    private final String lastName;

    @Nullable
    private final PlanningOrderDetailsResponse orderDetails;

    @Nullable
    private final String passNumber;
    private final boolean primary;

    @Nullable
    private final TicketType ticketType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuest$TicketType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum TicketType {
        TICKET,
        PASS,
        SPECIAL_EVENT,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<TicketType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningGuest(@NotNull String str, boolean z, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z2, @Nullable String str6, @Nullable TicketType ticketType, @Nullable PlanningOrderDetailsResponse planningOrderDetailsResponse, @Nullable PlanningEligibilityReason planningEligibilityReason) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.id = str;
        this.isSelected = z;
        this.displayName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.characterId = str5;
        this.primary = z2;
        this.passNumber = str6;
        this.ticketType = ticketType;
        this.orderDetails = planningOrderDetailsResponse;
        this.ineligibleReason = planningEligibilityReason;
    }

    public static /* synthetic */ PlanningGuest copy$default(PlanningGuest planningGuest, String str, boolean z, String str2, String str3, String str4, String str5, boolean z2, String str6, TicketType ticketType, PlanningOrderDetailsResponse planningOrderDetailsResponse, PlanningEligibilityReason planningEligibilityReason, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningGuest.id;
        }
        if ((i & 2) != 0) {
            z = planningGuest.isSelected;
        }
        if ((i & 4) != 0) {
            str2 = planningGuest.displayName;
        }
        if ((i & 8) != 0) {
            str3 = planningGuest.firstName;
        }
        if ((i & 16) != 0) {
            str4 = planningGuest.lastName;
        }
        if ((i & 32) != 0) {
            str5 = planningGuest.characterId;
        }
        if ((i & 64) != 0) {
            z2 = planningGuest.primary;
        }
        if ((i & 128) != 0) {
            str6 = planningGuest.passNumber;
        }
        if ((i & 256) != 0) {
            ticketType = planningGuest.ticketType;
        }
        if ((i & 512) != 0) {
            planningOrderDetailsResponse = planningGuest.orderDetails;
        }
        if ((i & 1024) != 0) {
            planningEligibilityReason = planningGuest.ineligibleReason;
        }
        PlanningOrderDetailsResponse planningOrderDetailsResponse2 = planningOrderDetailsResponse;
        PlanningEligibilityReason planningEligibilityReason2 = planningEligibilityReason;
        String str7 = str6;
        TicketType ticketType2 = ticketType;
        String str8 = str5;
        boolean z3 = z2;
        String str9 = str4;
        String str10 = str2;
        return planningGuest.copy(str, z, str10, str3, str9, str8, z3, str7, ticketType2, planningOrderDetailsResponse2, planningEligibilityReason2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PlanningOrderDetailsResponse getOrderDetails() {
        return this.orderDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PlanningEligibilityReason getIneligibleReason() {
        return this.ineligibleReason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCharacterId() {
        return this.characterId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPassNumber() {
        return this.passNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    @NotNull
    public final PlanningGuest copy(@NotNull String id, boolean isSelected, @NotNull String displayName, @Nullable String firstName, @Nullable String lastName, @Nullable String characterId, boolean primary, @Nullable String passNumber, @Nullable TicketType ticketType, @Nullable PlanningOrderDetailsResponse orderDetails, @Nullable PlanningEligibilityReason ineligibleReason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new PlanningGuest(id, isSelected, displayName, firstName, lastName, characterId, primary, passNumber, ticketType, orderDetails, ineligibleReason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningGuest)) {
            return false;
        }
        PlanningGuest planningGuest = (PlanningGuest) other;
        return Intrinsics.areEqual(this.id, planningGuest.id) && this.isSelected == planningGuest.isSelected && Intrinsics.areEqual(this.displayName, planningGuest.displayName) && Intrinsics.areEqual(this.firstName, planningGuest.firstName) && Intrinsics.areEqual(this.lastName, planningGuest.lastName) && Intrinsics.areEqual(this.characterId, planningGuest.characterId) && this.primary == planningGuest.primary && Intrinsics.areEqual(this.passNumber, planningGuest.passNumber) && this.ticketType == planningGuest.ticketType && Intrinsics.areEqual(this.orderDetails, planningGuest.orderDetails) && Intrinsics.areEqual(this.ineligibleReason, planningGuest.ineligibleReason);
    }

    @Nullable
    public final String getCharacterId() {
        return this.characterId;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PlanningEligibilityReason getIneligibleReason() {
        return this.ineligibleReason;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final PlanningOrderDetailsResponse getOrderDetails() {
        return this.orderDetails;
    }

    @Nullable
    public final String getPassNumber() {
        return this.passNumber;
    }

    public final boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.displayName.hashCode()) * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.characterId;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.primary)) * 31;
        String str4 = this.passNumber;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TicketType ticketType = this.ticketType;
        int iHashCode6 = (iHashCode5 + (ticketType == null ? 0 : ticketType.hashCode())) * 31;
        PlanningOrderDetailsResponse planningOrderDetailsResponse = this.orderDetails;
        int iHashCode7 = (iHashCode6 + (planningOrderDetailsResponse == null ? 0 : planningOrderDetailsResponse.hashCode())) * 31;
        PlanningEligibilityReason planningEligibilityReason = this.ineligibleReason;
        return iHashCode7 + (planningEligibilityReason != null ? planningEligibilityReason.hashCode() : 0);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "PlanningGuest(id=" + this.id + ", isSelected=" + this.isSelected + ", displayName=" + this.displayName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", characterId=" + this.characterId + ", primary=" + this.primary + ", passNumber=" + this.passNumber + ", ticketType=" + this.ticketType + ", orderDetails=" + this.orderDetails + ", ineligibleReason=" + this.ineligibleReason + ")";
    }
}
