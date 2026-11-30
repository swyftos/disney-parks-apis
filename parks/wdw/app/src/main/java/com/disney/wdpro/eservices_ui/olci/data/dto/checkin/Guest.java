package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jn\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0005\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0096\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;", "", "firstName", "", "lastName", "isPrimaryGuest", "", "primaryAddress", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "partyId", "", c.GUEST_ID, "avatarId", "guestIdReferences", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestIdReferences;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestIdReferences;)V", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "()Ljava/lang/Boolean;", "setPrimaryGuest", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPrimaryAddress", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "getPartyId", "()Ljava/lang/Long;", "setPartyId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getGuestId", "setGuestId", "getAvatarId", "setAvatarId", "getGuestIdReferences", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestIdReferences;", "setGuestIdReferences", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestIdReferences;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestIdReferences;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Guest {
    public static final int $stable = 8;

    @Nullable
    private String avatarId;

    @Nullable
    private String firstName;

    @Nullable
    private Long guestId;

    @SerializedName("guestIdReferences")
    @Nullable
    private GuestIdReferences guestIdReferences;

    @SerializedName("primaryGuest")
    @Nullable
    private Boolean isPrimaryGuest;

    @Nullable
    private String lastName;

    @Nullable
    private Long partyId;

    @Nullable
    private final GuestAddress primaryAddress;

    public Guest() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ Guest copy$default(Guest guest, String str, String str2, Boolean bool, GuestAddress guestAddress, Long l, Long l2, String str3, GuestIdReferences guestIdReferences, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = guest.getFirstName();
        }
        if ((i & 2) != 0) {
            str2 = guest.getLastName();
        }
        if ((i & 4) != 0) {
            bool = guest.getIsPrimaryGuest();
        }
        if ((i & 8) != 0) {
            guestAddress = guest.getPrimaryAddress();
        }
        if ((i & 16) != 0) {
            l = guest.getPartyId();
        }
        if ((i & 32) != 0) {
            l2 = guest.getGuestId();
        }
        if ((i & 64) != 0) {
            str3 = guest.getAvatarId();
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            guestIdReferences = guest.getGuestIdReferences();
        }
        String str4 = str3;
        GuestIdReferences guestIdReferences2 = guestIdReferences;
        Long l3 = l;
        Long l4 = l2;
        return guest.copy(str, str2, bool, guestAddress, l3, l4, str4, guestIdReferences2);
    }

    @Nullable
    public final String component1() {
        return getFirstName();
    }

    @Nullable
    public final String component2() {
        return getLastName();
    }

    @Nullable
    public final Boolean component3() {
        return getIsPrimaryGuest();
    }

    @Nullable
    public final GuestAddress component4() {
        return getPrimaryAddress();
    }

    @Nullable
    public final Long component5() {
        return getPartyId();
    }

    @Nullable
    public final Long component6() {
        return getGuestId();
    }

    @Nullable
    public final String component7() {
        return getAvatarId();
    }

    @Nullable
    public final GuestIdReferences component8() {
        return getGuestIdReferences();
    }

    @NotNull
    public final Guest copy(@Nullable String firstName, @Nullable String lastName, @Nullable Boolean isPrimaryGuest, @Nullable GuestAddress primaryAddress, @Nullable Long partyId, @Nullable Long guestId, @Nullable String avatarId, @Nullable GuestIdReferences guestIdReferences) {
        return new Guest(firstName, lastName, isPrimaryGuest, primaryAddress, partyId, guestId, avatarId, guestIdReferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(getFirstName(), guest.getFirstName()) && Intrinsics.areEqual(getLastName(), guest.getLastName()) && Intrinsics.areEqual(getIsPrimaryGuest(), guest.getIsPrimaryGuest()) && Intrinsics.areEqual(getPrimaryAddress(), guest.getPrimaryAddress()) && Intrinsics.areEqual(getPartyId(), guest.getPartyId()) && Intrinsics.areEqual(getGuestId(), guest.getGuestId()) && Intrinsics.areEqual(getAvatarId(), guest.getAvatarId()) && Intrinsics.areEqual(getGuestIdReferences(), guest.getGuestIdReferences());
    }

    @Nullable
    public String getAvatarId() {
        return this.avatarId;
    }

    @Nullable
    public String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public Long getGuestId() {
        return this.guestId;
    }

    @Nullable
    public GuestIdReferences getGuestIdReferences() {
        return this.guestIdReferences;
    }

    @Nullable
    public String getLastName() {
        return this.lastName;
    }

    @Nullable
    public Long getPartyId() {
        return this.partyId;
    }

    @Nullable
    public GuestAddress getPrimaryAddress() {
        return this.primaryAddress;
    }

    public int hashCode() {
        return ((((((((((((((getFirstName() == null ? 0 : getFirstName().hashCode()) * 31) + (getLastName() == null ? 0 : getLastName().hashCode())) * 31) + (getIsPrimaryGuest() == null ? 0 : getIsPrimaryGuest().hashCode())) * 31) + (getPrimaryAddress() == null ? 0 : getPrimaryAddress().hashCode())) * 31) + (getPartyId() == null ? 0 : getPartyId().hashCode())) * 31) + (getGuestId() == null ? 0 : getGuestId().hashCode())) * 31) + (getAvatarId() == null ? 0 : getAvatarId().hashCode())) * 31) + (getGuestIdReferences() != null ? getGuestIdReferences().hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isPrimaryGuest, reason: from getter */
    public Boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    public void setAvatarId(@Nullable String str) {
        this.avatarId = str;
    }

    public void setFirstName(@Nullable String str) {
        this.firstName = str;
    }

    public void setGuestId(@Nullable Long l) {
        this.guestId = l;
    }

    public void setGuestIdReferences(@Nullable GuestIdReferences guestIdReferences) {
        this.guestIdReferences = guestIdReferences;
    }

    public void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public void setPartyId(@Nullable Long l) {
        this.partyId = l;
    }

    public void setPrimaryGuest(@Nullable Boolean bool) {
        this.isPrimaryGuest = bool;
    }

    @NotNull
    public String toString() {
        return "Guest(firstName=" + getFirstName() + ", lastName=" + getLastName() + ", isPrimaryGuest=" + getIsPrimaryGuest() + ", primaryAddress=" + getPrimaryAddress() + ", partyId=" + getPartyId() + ", guestId=" + getGuestId() + ", avatarId=" + getAvatarId() + ", guestIdReferences=" + getGuestIdReferences() + ")";
    }

    public Guest(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable GuestAddress guestAddress, @Nullable Long l, @Nullable Long l2, @Nullable String str3, @Nullable GuestIdReferences guestIdReferences) {
        this.firstName = str;
        this.lastName = str2;
        this.isPrimaryGuest = bool;
        this.primaryAddress = guestAddress;
        this.partyId = l;
        this.guestId = l2;
        this.avatarId = str3;
        this.guestIdReferences = guestIdReferences;
    }

    public /* synthetic */ Guest(String str, String str2, Boolean bool, GuestAddress guestAddress, Long l, Long l2, String str3, GuestIdReferences guestIdReferences, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? null : guestAddress, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : str3, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : guestIdReferences);
    }
}
