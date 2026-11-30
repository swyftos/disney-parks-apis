package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", "Ljava/io/Serializable;", "guestName", "", "guest_xid", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestName", "()Ljava/lang/String;", "setGuestName", "(Ljava/lang/String;)V", "getGuest_xid", "setGuest_xid", "getMessage", "setMessage", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConflictMember implements Serializable {
    private String guestName;
    private String guest_xid;
    private String message;

    public ConflictMember(String guestName, String guest_xid, String message) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(guest_xid, "guest_xid");
        Intrinsics.checkNotNullParameter(message, "message");
        this.guestName = guestName;
        this.guest_xid = guest_xid;
        this.message = message;
    }

    public static /* synthetic */ ConflictMember copy$default(ConflictMember conflictMember, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conflictMember.guestName;
        }
        if ((i & 2) != 0) {
            str2 = conflictMember.guest_xid;
        }
        if ((i & 4) != 0) {
            str3 = conflictMember.message;
        }
        return conflictMember.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuest_xid() {
        return this.guest_xid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final ConflictMember copy(String guestName, String guest_xid, String message) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(guest_xid, "guest_xid");
        Intrinsics.checkNotNullParameter(message, "message");
        return new ConflictMember(guestName, guest_xid, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConflictMember)) {
            return false;
        }
        ConflictMember conflictMember = (ConflictMember) other;
        return Intrinsics.areEqual(this.guestName, conflictMember.guestName) && Intrinsics.areEqual(this.guest_xid, conflictMember.guest_xid) && Intrinsics.areEqual(this.message, conflictMember.message);
    }

    public final String getGuestName() {
        return this.guestName;
    }

    public final String getGuest_xid() {
        return this.guest_xid;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return (((this.guestName.hashCode() * 31) + this.guest_xid.hashCode()) * 31) + this.message.hashCode();
    }

    public final void setGuestName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestName = str;
    }

    public final void setGuest_xid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guest_xid = str;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public String toString() {
        return "ConflictMember(guestName=" + this.guestName + ", guest_xid=" + this.guest_xid + ", message=" + this.message + ")";
    }
}
