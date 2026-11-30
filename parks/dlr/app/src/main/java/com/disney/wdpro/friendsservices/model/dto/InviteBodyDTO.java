package com.disney.wdpro.friendsservices.model.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/InviteBodyDTO;", "Ljava/io/Serializable;", "invitationID", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;)V", "getInvitationID", "()Ljava/lang/String;", "setInvitationID", "component1", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InviteBodyDTO implements Serializable {

    @SerializedName("invitation-id")
    @Nullable
    private String invitationID;

    /* JADX WARN: Illegal instructions before constructor call */
    public InviteBodyDTO() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ InviteBodyDTO copy$default(InviteBodyDTO inviteBodyDTO, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inviteBodyDTO.invitationID;
        }
        return inviteBodyDTO.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInvitationID() {
        return this.invitationID;
    }

    @NotNull
    public final InviteBodyDTO copy(@Nullable String invitationID) {
        return new InviteBodyDTO(invitationID);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InviteBodyDTO) && Intrinsics.areEqual(this.invitationID, ((InviteBodyDTO) other).invitationID);
    }

    @Nullable
    public final String getInvitationID() {
        return this.invitationID;
    }

    public int hashCode() {
        String str = this.invitationID;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setInvitationID(@Nullable String str) {
        this.invitationID = str;
    }

    @NotNull
    public String toString() {
        return "InviteBodyDTO(invitationID=" + this.invitationID + ")";
    }

    public InviteBodyDTO(@Nullable String str) {
        this.invitationID = str;
    }

    public /* synthetic */ InviteBodyDTO(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
