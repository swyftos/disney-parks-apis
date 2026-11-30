package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket;", "", "id", "", "castMainEntrancePassNumber", "characterId", "displayName", "primary", "", "ticketType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket$TicketType;", "ticketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket$TicketType;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCastMainEntrancePassNumber", "getCharacterId", "getDisplayName", "getPrimary", "()Z", "getTicketType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket$TicketType;", "getTicketName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "TicketType", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AssociatedTicket {

    @Nullable
    private final String castMainEntrancePassNumber;

    @Nullable
    private final String characterId;

    @Nullable
    private final String displayName;

    @NotNull
    private final String id;
    private final boolean primary;

    @Nullable
    private final String ticketName;

    @NotNull
    private final TicketType ticketType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/AssociatedTicket$TicketType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public AssociatedTicket(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z, @NotNull TicketType ticketType, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(ticketType, "ticketType");
        this.id = str;
        this.castMainEntrancePassNumber = str2;
        this.characterId = str3;
        this.displayName = str4;
        this.primary = z;
        this.ticketType = ticketType;
        this.ticketName = str5;
    }

    public static /* synthetic */ AssociatedTicket copy$default(AssociatedTicket associatedTicket, String str, String str2, String str3, String str4, boolean z, TicketType ticketType, String str5, int i, Object obj) {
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
            z = associatedTicket.primary;
        }
        if ((i & 32) != 0) {
            ticketType = associatedTicket.ticketType;
        }
        if ((i & 64) != 0) {
            str5 = associatedTicket.ticketName;
        }
        TicketType ticketType2 = ticketType;
        String str6 = str5;
        boolean z2 = z;
        String str7 = str3;
        return associatedTicket.copy(str, str2, str7, str4, z2, ticketType2, str6);
    }

    @NotNull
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPrimary() {
        return this.primary;
    }

    @NotNull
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
    public final AssociatedTicket copy(@NotNull String id, @Nullable String castMainEntrancePassNumber, @Nullable String characterId, @Nullable String displayName, boolean primary, @NotNull TicketType ticketType, @Nullable String ticketName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ticketType, "ticketType");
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
        return Intrinsics.areEqual(this.id, associatedTicket.id) && Intrinsics.areEqual(this.castMainEntrancePassNumber, associatedTicket.castMainEntrancePassNumber) && Intrinsics.areEqual(this.characterId, associatedTicket.characterId) && Intrinsics.areEqual(this.displayName, associatedTicket.displayName) && this.primary == associatedTicket.primary && this.ticketType == associatedTicket.ticketType && Intrinsics.areEqual(this.ticketName, associatedTicket.ticketName);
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

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    public final String getTicketName() {
        return this.ticketName;
    }

    @NotNull
    public final TicketType getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.castMainEntrancePassNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.characterId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.primary)) * 31) + this.ticketType.hashCode()) * 31;
        String str4 = this.ticketName;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssociatedTicket(id=" + this.id + ", castMainEntrancePassNumber=" + this.castMainEntrancePassNumber + ", characterId=" + this.characterId + ", displayName=" + this.displayName + ", primary=" + this.primary + ", ticketType=" + this.ticketType + ", ticketName=" + this.ticketName + ")";
    }
}
