package com.disney.wdpro.ma.detail.services.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/Guest;", "", "xid", "", "firstName", "lastName", "mepSerialNumber", "", "active", "", "avatarId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getXid", "()Ljava/lang/String;", "getFirstName", "getLastName", "getMepSerialNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getActive", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvatarId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/ma/detail/services/models/Guest;", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "ma-detail-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Guest {
    private final Boolean active;
    private final String avatarId;
    private final String firstName;
    private final String lastName;
    private final Integer mepSerialNumber;
    private final String xid;

    public Guest(String str, String str2, String str3, Integer num, Boolean bool, String str4) {
        this.xid = str;
        this.firstName = str2;
        this.lastName = str3;
        this.mepSerialNumber = num;
        this.active = bool;
        this.avatarId = str4;
    }

    public static /* synthetic */ Guest copy$default(Guest guest, String str, String str2, String str3, Integer num, Boolean bool, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guest.xid;
        }
        if ((i & 2) != 0) {
            str2 = guest.firstName;
        }
        if ((i & 4) != 0) {
            str3 = guest.lastName;
        }
        if ((i & 8) != 0) {
            num = guest.mepSerialNumber;
        }
        if ((i & 16) != 0) {
            bool = guest.active;
        }
        if ((i & 32) != 0) {
            str4 = guest.avatarId;
        }
        Boolean bool2 = bool;
        String str5 = str4;
        return guest.copy(str, str2, str3, num, bool2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getXid() {
        return this.xid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAvatarId() {
        return this.avatarId;
    }

    public final Guest copy(String xid, String firstName, String lastName, Integer mepSerialNumber, Boolean active, String avatarId) {
        return new Guest(xid, firstName, lastName, mepSerialNumber, active, avatarId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(this.xid, guest.xid) && Intrinsics.areEqual(this.firstName, guest.firstName) && Intrinsics.areEqual(this.lastName, guest.lastName) && Intrinsics.areEqual(this.mepSerialNumber, guest.mepSerialNumber) && Intrinsics.areEqual(this.active, guest.active) && Intrinsics.areEqual(this.avatarId, guest.avatarId);
    }

    public final Boolean getActive() {
        return this.active;
    }

    public final String getAvatarId() {
        return this.avatarId;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final Integer getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    public final String getXid() {
        return this.xid;
    }

    public int hashCode() {
        String str = this.xid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.mepSerialNumber;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.active;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.avatarId;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Guest(xid=" + this.xid + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", mepSerialNumber=" + this.mepSerialNumber + ", active=" + this.active + ", avatarId=" + this.avatarId + ")";
    }
}
