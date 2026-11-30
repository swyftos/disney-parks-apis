package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/AssociatedGuest;", "", "id", "", "castMainEntrancePassNumber", LinkBandReceiver.CHARACTER_ID, LinkBandReceiver.DISPLAY_NAME, "primary", "", "ticketType", "ticketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCastMainEntrancePassNumber", "getCharacterId", "getDisplayName", "getPrimary", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTicketType", "getTicketName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/AssociatedGuest;", "equals", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AssociatedGuest {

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
    private final String ticketType;

    public AssociatedGuest() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ AssociatedGuest copy$default(AssociatedGuest associatedGuest, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = associatedGuest.getId();
        }
        if ((i & 2) != 0) {
            str2 = associatedGuest.getCastMainEntrancePassNumber();
        }
        if ((i & 4) != 0) {
            str3 = associatedGuest.getCharacterId();
        }
        if ((i & 8) != 0) {
            str4 = associatedGuest.getDisplayName();
        }
        if ((i & 16) != 0) {
            bool = associatedGuest.getPrimary();
        }
        if ((i & 32) != 0) {
            str5 = associatedGuest.getTicketType();
        }
        if ((i & 64) != 0) {
            str6 = associatedGuest.getTicketName();
        }
        String str7 = str5;
        String str8 = str6;
        Boolean bool2 = bool;
        String str9 = str3;
        return associatedGuest.copy(str, str2, str9, str4, bool2, str7, str8);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final String component2() {
        return getCastMainEntrancePassNumber();
    }

    @Nullable
    public final String component3() {
        return getCharacterId();
    }

    @Nullable
    public final String component4() {
        return getDisplayName();
    }

    @Nullable
    public final Boolean component5() {
        return getPrimary();
    }

    @Nullable
    public final String component6() {
        return getTicketType();
    }

    @Nullable
    public final String component7() {
        return getTicketName();
    }

    @NotNull
    public final AssociatedGuest copy(@Nullable String id, @Nullable String castMainEntrancePassNumber, @Nullable String characterId, @Nullable String displayName, @Nullable Boolean primary, @Nullable String ticketType, @Nullable String ticketName) {
        return new AssociatedGuest(id, castMainEntrancePassNumber, characterId, displayName, primary, ticketType, ticketName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssociatedGuest)) {
            return false;
        }
        AssociatedGuest associatedGuest = (AssociatedGuest) other;
        return Intrinsics.areEqual(getId(), associatedGuest.getId()) && Intrinsics.areEqual(getCastMainEntrancePassNumber(), associatedGuest.getCastMainEntrancePassNumber()) && Intrinsics.areEqual(getCharacterId(), associatedGuest.getCharacterId()) && Intrinsics.areEqual(getDisplayName(), associatedGuest.getDisplayName()) && Intrinsics.areEqual(getPrimary(), associatedGuest.getPrimary()) && Intrinsics.areEqual(getTicketType(), associatedGuest.getTicketType()) && Intrinsics.areEqual(getTicketName(), associatedGuest.getTicketName());
    }

    @Nullable
    public String getCastMainEntrancePassNumber() {
        return this.castMainEntrancePassNumber;
    }

    @Nullable
    public String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    public String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    public String getTicketName() {
        return this.ticketName;
    }

    @Nullable
    public String getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        return ((((((((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getCastMainEntrancePassNumber() == null ? 0 : getCastMainEntrancePassNumber().hashCode())) * 31) + (getCharacterId() == null ? 0 : getCharacterId().hashCode())) * 31) + (getDisplayName() == null ? 0 : getDisplayName().hashCode())) * 31) + (getPrimary() == null ? 0 : getPrimary().hashCode())) * 31) + (getTicketType() == null ? 0 : getTicketType().hashCode())) * 31) + (getTicketName() != null ? getTicketName().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssociatedGuest(id=" + getId() + ", castMainEntrancePassNumber=" + getCastMainEntrancePassNumber() + ", characterId=" + getCharacterId() + ", displayName=" + getDisplayName() + ", primary=" + getPrimary() + ", ticketType=" + getTicketType() + ", ticketName=" + getTicketName() + ")";
    }

    public AssociatedGuest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable String str5, @Nullable String str6) {
        this.id = str;
        this.castMainEntrancePassNumber = str2;
        this.characterId = str3;
        this.displayName = str4;
        this.primary = bool;
        this.ticketType = str5;
        this.ticketName = str6;
    }

    public /* synthetic */ AssociatedGuest(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }
}
