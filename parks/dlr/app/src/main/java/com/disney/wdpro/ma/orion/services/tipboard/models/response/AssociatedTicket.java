package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001'BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket;", "", "id", "", "castMainEntrancePassNumber", "characterId", "displayName", "primary", "", "ticketType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket$TicketType;", "ticketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket$TicketType;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCastMainEntrancePassNumber", "getCharacterId", "getDisplayName", "getPrimary", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTicketType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket$TicketType;", "getTicketName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket$TicketType;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket;", "equals", "other", "hashCode", "", "toString", "TicketType", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AssociatedTicket {

    @Nullable
    private final String castMainEntrancePassNumber;

    @Nullable
    private final String characterId;

    @Nullable
    private final String displayName;

    @Nullable
    private final String id;

    @Nullable
    private final Boolean primary;

    @Nullable
    private final String ticketName;

    @Nullable
    private final TicketType ticketType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AssociatedTicket$TicketType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public AssociatedTicket(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable TicketType ticketType, @Nullable String str5) {
        this.id = str;
        this.castMainEntrancePassNumber = str2;
        this.characterId = str3;
        this.displayName = str4;
        this.primary = bool;
        this.ticketType = ticketType;
        this.ticketName = str5;
    }

    public static /* synthetic */ AssociatedTicket copy$default(AssociatedTicket associatedTicket, String str, String str2, String str3, String str4, Boolean bool, TicketType ticketType, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = associatedTicket.id;
        }
        if ((i & 2) != 0) {
            str2 = associatedTicket.castMainEntrancePassNumber;
        }
        if ((i & 4) != 0) {
            str3 = associatedTicket.characterId;
        }
        if ((i & 8) != 0) {
            str4 = associatedTicket.displayName;
        }
        if ((i & 16) != 0) {
            bool = associatedTicket.primary;
        }
        if ((i & 32) != 0) {
            ticketType = associatedTicket.ticketType;
        }
        if ((i & 64) != 0) {
            str5 = associatedTicket.ticketName;
        }
        TicketType ticketType2 = ticketType;
        String str6 = str5;
        Boolean bool2 = bool;
        String str7 = str3;
        return associatedTicket.copy(str, str2, str7, str4, bool2, ticketType2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCastMainEntrancePassNumber() {
        return this.castMainEntrancePassNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    @NotNull
    public final AssociatedTicket copy(@Nullable String id, @Nullable String castMainEntrancePassNumber, @Nullable String characterId, @Nullable String displayName, @Nullable Boolean primary, @Nullable TicketType ticketType, @Nullable String ticketName) {
        return new AssociatedTicket(id, castMainEntrancePassNumber, characterId, displayName, primary, ticketType, ticketName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssociatedTicket)) {
            return false;
        }
        AssociatedTicket associatedTicket = (AssociatedTicket) other;
        return Intrinsics.areEqual(this.id, associatedTicket.id) && Intrinsics.areEqual(this.castMainEntrancePassNumber, associatedTicket.castMainEntrancePassNumber) && Intrinsics.areEqual(this.characterId, associatedTicket.characterId) && Intrinsics.areEqual(this.displayName, associatedTicket.displayName) && Intrinsics.areEqual(this.primary, associatedTicket.primary) && this.ticketType == associatedTicket.ticketType && Intrinsics.areEqual(this.ticketName, associatedTicket.ticketName);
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
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    public final String getTicketName() {
        return this.ticketName;
    }

    @Nullable
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.castMainEntrancePassNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.characterId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.primary;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        TicketType ticketType = this.ticketType;
        int iHashCode6 = (iHashCode5 + (ticketType == null ? 0 : ticketType.hashCode())) * 31;
        String str5 = this.ticketName;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssociatedTicket(id=" + this.id + ", castMainEntrancePassNumber=" + this.castMainEntrancePassNumber + ", characterId=" + this.characterId + ", displayName=" + this.displayName + ", primary=" + this.primary + ", ticketType=" + this.ticketType + ", ticketName=" + this.ticketName + ")";
    }
}
