package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00011BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003Jn\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020&HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020&R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "Landroid/os/Parcelable;", "id", "", "displayName", "firstName", "lastName", "characterId", "primary", "", "passNumber", "ticketType", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest$TicketType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest$TicketType;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getFirstName", "getLastName", "getCharacterId", "getPrimary", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPassNumber", "getTicketType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest$TicketType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest$TicketType;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "TicketType", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionParkEligibilityGuest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionParkEligibilityGuest> CREATOR = new Creator();

    @Nullable
    private final String characterId;

    @Nullable
    private final String displayName;

    @Nullable
    private final String firstName;

    @Nullable
    private final String id;

    @Nullable
    private final String lastName;

    @Nullable
    private final String passNumber;

    @Nullable
    private final Boolean primary;

    @Nullable
    private final TicketType ticketType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionParkEligibilityGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionParkEligibilityGuest createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new OrionParkEligibilityGuest(string, string2, string3, string4, string5, boolValueOf, parcel.readString(), parcel.readInt() != 0 ? TicketType.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionParkEligibilityGuest[] newArray(int i) {
            return new OrionParkEligibilityGuest[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest$TicketType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public OrionParkEligibilityGuest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable TicketType ticketType) {
        this.id = str;
        this.displayName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.characterId = str5;
        this.primary = bool;
        this.passNumber = str6;
        this.ticketType = ticketType;
    }

    public static /* synthetic */ OrionParkEligibilityGuest copy$default(OrionParkEligibilityGuest orionParkEligibilityGuest, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, TicketType ticketType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionParkEligibilityGuest.id;
        }
        if ((i & 2) != 0) {
            str2 = orionParkEligibilityGuest.displayName;
        }
        if ((i & 4) != 0) {
            str3 = orionParkEligibilityGuest.firstName;
        }
        if ((i & 8) != 0) {
            str4 = orionParkEligibilityGuest.lastName;
        }
        if ((i & 16) != 0) {
            str5 = orionParkEligibilityGuest.characterId;
        }
        if ((i & 32) != 0) {
            bool = orionParkEligibilityGuest.primary;
        }
        if ((i & 64) != 0) {
            str6 = orionParkEligibilityGuest.passNumber;
        }
        if ((i & 128) != 0) {
            ticketType = orionParkEligibilityGuest.ticketType;
        }
        String str7 = str6;
        TicketType ticketType2 = ticketType;
        String str8 = str5;
        Boolean bool2 = bool;
        return orionParkEligibilityGuest.copy(str, str2, str3, str4, str8, bool2, str7, ticketType2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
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

    @NotNull
    public final OrionParkEligibilityGuest copy(@Nullable String id, @Nullable String displayName, @Nullable String firstName, @Nullable String lastName, @Nullable String characterId, @Nullable Boolean primary, @Nullable String passNumber, @Nullable TicketType ticketType) {
        return new OrionParkEligibilityGuest(id, displayName, firstName, lastName, characterId, primary, passNumber, ticketType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionParkEligibilityGuest)) {
            return false;
        }
        OrionParkEligibilityGuest orionParkEligibilityGuest = (OrionParkEligibilityGuest) other;
        return Intrinsics.areEqual(this.id, orionParkEligibilityGuest.id) && Intrinsics.areEqual(this.displayName, orionParkEligibilityGuest.displayName) && Intrinsics.areEqual(this.firstName, orionParkEligibilityGuest.firstName) && Intrinsics.areEqual(this.lastName, orionParkEligibilityGuest.lastName) && Intrinsics.areEqual(this.characterId, orionParkEligibilityGuest.characterId) && Intrinsics.areEqual(this.primary, orionParkEligibilityGuest.primary) && Intrinsics.areEqual(this.passNumber, orionParkEligibilityGuest.passNumber) && this.ticketType == orionParkEligibilityGuest.ticketType;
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
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getId() {
        return this.id;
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
        return iHashCode7 + (ticketType != null ? ticketType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionParkEligibilityGuest(id=" + this.id + ", displayName=" + this.displayName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", characterId=" + this.characterId + ", primary=" + this.primary + ", passNumber=" + this.passNumber + ", ticketType=" + this.ticketType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.displayName);
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.characterId);
        Boolean bool = this.primary;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.passNumber);
        TicketType ticketType = this.ticketType;
        if (ticketType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(ticketType.name());
        }
    }
}
