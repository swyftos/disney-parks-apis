package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00015Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0092\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "", "id", "", "displayName", "firstName", "lastName", "characterId", "primary", "", "passNumber", "ticketType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest$TicketType;", "ineligibleReason", "eligibleAfter", "Ljava/time/LocalTime;", "displayEligibleAfter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest$TicketType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getFirstName", "getLastName", "getCharacterId", "getPrimary", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPassNumber", "getTicketType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest$TicketType;", "getIneligibleReason", "getEligibleAfter", "()Ljava/time/LocalTime;", "getDisplayEligibleAfter", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest$TicketType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "equals", "other", "hashCode", "", "toString", "TicketType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Guest {

    @Nullable
    private final String characterId;

    @Nullable
    private final String displayEligibleAfter;

    @Nullable
    private final String displayName;

    @Nullable
    private final LocalTime eligibleAfter;

    @Nullable
    private final String firstName;

    @Nullable
    private final String id;

    @Nullable
    private final String ineligibleReason;

    @Nullable
    private final String lastName;

    @Nullable
    private final String passNumber;

    @Nullable
    private final Boolean primary;

    @Nullable
    private final TicketType ticketType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest$TicketType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public Guest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable TicketType ticketType, @Nullable String str7, @Nullable LocalTime localTime, @Nullable String str8) {
        this.id = str;
        this.displayName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.characterId = str5;
        this.primary = bool;
        this.passNumber = str6;
        this.ticketType = ticketType;
        this.ineligibleReason = str7;
        this.eligibleAfter = localTime;
        this.displayEligibleAfter = str8;
    }

    public static /* synthetic */ Guest copy$default(Guest guest, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, TicketType ticketType, String str7, LocalTime localTime, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guest.id;
        }
        if ((i & 2) != 0) {
            str2 = guest.displayName;
        }
        if ((i & 4) != 0) {
            str3 = guest.firstName;
        }
        if ((i & 8) != 0) {
            str4 = guest.lastName;
        }
        if ((i & 16) != 0) {
            str5 = guest.characterId;
        }
        if ((i & 32) != 0) {
            bool = guest.primary;
        }
        if ((i & 64) != 0) {
            str6 = guest.passNumber;
        }
        if ((i & 128) != 0) {
            ticketType = guest.ticketType;
        }
        if ((i & 256) != 0) {
            str7 = guest.ineligibleReason;
        }
        if ((i & 512) != 0) {
            localTime = guest.eligibleAfter;
        }
        if ((i & 1024) != 0) {
            str8 = guest.displayEligibleAfter;
        }
        LocalTime localTime2 = localTime;
        String str9 = str8;
        TicketType ticketType2 = ticketType;
        String str10 = str7;
        Boolean bool2 = bool;
        String str11 = str6;
        String str12 = str5;
        String str13 = str3;
        return guest.copy(str, str2, str13, str4, str12, bool2, str11, ticketType2, str10, localTime2, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LocalTime getEligibleAfter() {
        return this.eligibleAfter;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDisplayEligibleAfter() {
        return this.displayEligibleAfter;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPassNumber() {
        return this.passNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    public final Guest copy(@Nullable String id, @Nullable String displayName, @Nullable String firstName, @Nullable String lastName, @Nullable String characterId, @Nullable Boolean primary, @Nullable String passNumber, @Nullable TicketType ticketType, @Nullable String ineligibleReason, @Nullable LocalTime eligibleAfter, @Nullable String displayEligibleAfter) {
        return new Guest(id, displayName, firstName, lastName, characterId, primary, passNumber, ticketType, ineligibleReason, eligibleAfter, displayEligibleAfter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(this.id, guest.id) && Intrinsics.areEqual(this.displayName, guest.displayName) && Intrinsics.areEqual(this.firstName, guest.firstName) && Intrinsics.areEqual(this.lastName, guest.lastName) && Intrinsics.areEqual(this.characterId, guest.characterId) && Intrinsics.areEqual(this.primary, guest.primary) && Intrinsics.areEqual(this.passNumber, guest.passNumber) && this.ticketType == guest.ticketType && Intrinsics.areEqual(this.ineligibleReason, guest.ineligibleReason) && Intrinsics.areEqual(this.eligibleAfter, guest.eligibleAfter) && Intrinsics.areEqual(this.displayEligibleAfter, guest.displayEligibleAfter);
    }

    @Nullable
    public final String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    public final String getDisplayEligibleAfter() {
        return this.displayEligibleAfter;
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final LocalTime getEligibleAfter() {
        return this.eligibleAfter;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getPassNumber() {
        return this.passNumber;
    }

    @Nullable
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.characterId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.primary;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.passNumber;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        TicketType ticketType = this.ticketType;
        int iHashCode8 = (iHashCode7 + (ticketType == null ? 0 : ticketType.hashCode())) * 31;
        String str7 = this.ineligibleReason;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        LocalTime localTime = this.eligibleAfter;
        int iHashCode10 = (iHashCode9 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str8 = this.displayEligibleAfter;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Guest(id=" + this.id + ", displayName=" + this.displayName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", characterId=" + this.characterId + ", primary=" + this.primary + ", passNumber=" + this.passNumber + ", ticketType=" + this.ticketType + ", ineligibleReason=" + this.ineligibleReason + ", eligibleAfter=" + this.eligibleAfter + ", displayEligibleAfter=" + this.displayEligibleAfter + ")";
    }
}
