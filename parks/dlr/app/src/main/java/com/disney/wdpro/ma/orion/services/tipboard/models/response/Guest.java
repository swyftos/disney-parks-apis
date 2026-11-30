package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002;<B\u0091\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003HÆ\u0003J°\u0001\u00104\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00032\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u000b\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest;", "", "identifiers", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestIdentifier;", "firstName", "", "lastName", "primary", "", "characterId", "isCastPass", "castMainEntrancePassNumber", "ticketName", "ticketType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$TicketType;", "relationship", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$Relationship;", "xBands", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestXBand;", "xbands", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$TicketType;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$Relationship;Ljava/util/List;Ljava/util/List;)V", "getIdentifiers", "()Ljava/util/List;", "getFirstName", "()Ljava/lang/String;", "getLastName", "getPrimary", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCharacterId", "getCastMainEntrancePassNumber", "getTicketName", "getTicketType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$TicketType;", "getRelationship", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$Relationship;", "getXBands", "getXbands", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$TicketType;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$Relationship;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest;", "equals", "other", "hashCode", "", "toString", "TicketType", "Relationship", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Guest {

    @Nullable
    private final String castMainEntrancePassNumber;

    @Nullable
    private final String characterId;

    @Nullable
    private final String firstName;

    @Nullable
    private final List<GuestIdentifier> identifiers;

    @Nullable
    private final Boolean isCastPass;

    @Nullable
    private final String lastName;

    @Nullable
    private final Boolean primary;

    @Nullable
    private final Relationship relationship;

    @Nullable
    private final String ticketName;

    @Nullable
    private final TicketType ticketType;

    @Nullable
    private final List<GuestXBand> xBands;

    @Nullable
    private final List<GuestXBand> xbands;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$Relationship;", "", "<init>", "(Ljava/lang/String;I)V", "OWNER", "OWNED", "FRIEND", "FRIENDSMANAGED", "MANAGEDTICKET", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Relationship {
        OWNER,
        OWNED,
        FRIEND,
        FRIENDSMANAGED,
        MANAGEDTICKET,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Relationship> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Guest$TicketType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public Guest(@Nullable List<GuestIdentifier> list, @Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable String str3, @Nullable Boolean bool2, @Nullable String str4, @Nullable String str5, @Nullable TicketType ticketType, @Nullable Relationship relationship, @Nullable List<GuestXBand> list2, @Nullable List<GuestXBand> list3) {
        this.identifiers = list;
        this.firstName = str;
        this.lastName = str2;
        this.primary = bool;
        this.characterId = str3;
        this.isCastPass = bool2;
        this.castMainEntrancePassNumber = str4;
        this.ticketName = str5;
        this.ticketType = ticketType;
        this.relationship = relationship;
        this.xBands = list2;
        this.xbands = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Guest copy$default(Guest guest, List list, String str, String str2, Boolean bool, String str3, Boolean bool2, String str4, String str5, TicketType ticketType, Relationship relationship, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guest.identifiers;
        }
        if ((i & 2) != 0) {
            str = guest.firstName;
        }
        if ((i & 4) != 0) {
            str2 = guest.lastName;
        }
        if ((i & 8) != 0) {
            bool = guest.primary;
        }
        if ((i & 16) != 0) {
            str3 = guest.characterId;
        }
        if ((i & 32) != 0) {
            bool2 = guest.isCastPass;
        }
        if ((i & 64) != 0) {
            str4 = guest.castMainEntrancePassNumber;
        }
        if ((i & 128) != 0) {
            str5 = guest.ticketName;
        }
        if ((i & 256) != 0) {
            ticketType = guest.ticketType;
        }
        if ((i & 512) != 0) {
            relationship = guest.relationship;
        }
        if ((i & 1024) != 0) {
            list2 = guest.xBands;
        }
        if ((i & NewHope.SENDB_BYTES) != 0) {
            list3 = guest.xbands;
        }
        List list4 = list2;
        List list5 = list3;
        TicketType ticketType2 = ticketType;
        Relationship relationship2 = relationship;
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Boolean bool3 = bool2;
        return guest.copy(list, str, str2, bool, str8, bool3, str6, str7, ticketType2, relationship2, list4, list5);
    }

    @Nullable
    public final List<GuestIdentifier> component1() {
        return this.identifiers;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Relationship getRelationship() {
        return this.relationship;
    }

    @Nullable
    public final List<GuestXBand> component11() {
        return this.xBands;
    }

    @Nullable
    public final List<GuestXBand> component12() {
        return this.xbands;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsCastPass() {
        return this.isCastPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCastMainEntrancePassNumber() {
        return this.castMainEntrancePassNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    @NotNull
    public final Guest copy(@Nullable List<GuestIdentifier> identifiers, @Nullable String firstName, @Nullable String lastName, @Nullable Boolean primary, @Nullable String characterId, @Nullable Boolean isCastPass, @Nullable String castMainEntrancePassNumber, @Nullable String ticketName, @Nullable TicketType ticketType, @Nullable Relationship relationship, @Nullable List<GuestXBand> xBands, @Nullable List<GuestXBand> xbands) {
        return new Guest(identifiers, firstName, lastName, primary, characterId, isCastPass, castMainEntrancePassNumber, ticketName, ticketType, relationship, xBands, xbands);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(this.identifiers, guest.identifiers) && Intrinsics.areEqual(this.firstName, guest.firstName) && Intrinsics.areEqual(this.lastName, guest.lastName) && Intrinsics.areEqual(this.primary, guest.primary) && Intrinsics.areEqual(this.characterId, guest.characterId) && Intrinsics.areEqual(this.isCastPass, guest.isCastPass) && Intrinsics.areEqual(this.castMainEntrancePassNumber, guest.castMainEntrancePassNumber) && Intrinsics.areEqual(this.ticketName, guest.ticketName) && this.ticketType == guest.ticketType && this.relationship == guest.relationship && Intrinsics.areEqual(this.xBands, guest.xBands) && Intrinsics.areEqual(this.xbands, guest.xbands);
    }

    @Nullable
    public final String getCastMainEntrancePassNumber() {
        return this.castMainEntrancePassNumber;
    }

    @Nullable
    public final String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final List<GuestIdentifier> getIdentifiers() {
        return this.identifiers;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    public final Relationship getRelationship() {
        return this.relationship;
    }

    @Nullable
    public final String getTicketName() {
        return this.ticketName;
    }

    @Nullable
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    @Nullable
    public final List<GuestXBand> getXBands() {
        return this.xBands;
    }

    @Nullable
    public final List<GuestXBand> getXbands() {
        return this.xbands;
    }

    public int hashCode() {
        List<GuestIdentifier> list = this.identifiers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.primary;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.characterId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.isCastPass;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.castMainEntrancePassNumber;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ticketName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TicketType ticketType = this.ticketType;
        int iHashCode9 = (iHashCode8 + (ticketType == null ? 0 : ticketType.hashCode())) * 31;
        Relationship relationship = this.relationship;
        int iHashCode10 = (iHashCode9 + (relationship == null ? 0 : relationship.hashCode())) * 31;
        List<GuestXBand> list2 = this.xBands;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<GuestXBand> list3 = this.xbands;
        return iHashCode11 + (list3 != null ? list3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isCastPass() {
        return this.isCastPass;
    }

    @NotNull
    public String toString() {
        return "Guest(identifiers=" + this.identifiers + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", primary=" + this.primary + ", characterId=" + this.characterId + ", isCastPass=" + this.isCastPass + ", castMainEntrancePassNumber=" + this.castMainEntrancePassNumber + ", ticketName=" + this.ticketName + ", ticketType=" + this.ticketType + ", relationship=" + this.relationship + ", xBands=" + this.xBands + ", xbands=" + this.xbands + ")";
    }
}
