package com.disney.wdpro.friendsservices.model.dto;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/InvitePostDTO;", "Ljava/io/Serializable;", "body", "Lcom/disney/wdpro/friendsservices/model/dto/InviteBodyDTO;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/dto/InviteBodyDTO;)V", "getBody", "()Lcom/disney/wdpro/friendsservices/model/dto/InviteBodyDTO;", "setBody", "component1", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InvitePostDTO implements Serializable {

    @Nullable
    private InviteBodyDTO body;

    /* JADX WARN: Illegal instructions before constructor call */
    public InvitePostDTO() {
        InviteBodyDTO inviteBodyDTO = null;
        this(inviteBodyDTO, 1, inviteBodyDTO);
    }

    public static /* synthetic */ InvitePostDTO copy$default(InvitePostDTO invitePostDTO, InviteBodyDTO inviteBodyDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            inviteBodyDTO = invitePostDTO.body;
        }
        return invitePostDTO.copy(inviteBodyDTO);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InviteBodyDTO getBody() {
        return this.body;
    }

    @NotNull
    public final InvitePostDTO copy(@Nullable InviteBodyDTO body) {
        return new InvitePostDTO(body);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InvitePostDTO) && Intrinsics.areEqual(this.body, ((InvitePostDTO) other).body);
    }

    @Nullable
    public final InviteBodyDTO getBody() {
        return this.body;
    }

    public int hashCode() {
        InviteBodyDTO inviteBodyDTO = this.body;
        if (inviteBodyDTO == null) {
            return 0;
        }
        return inviteBodyDTO.hashCode();
    }

    public final void setBody(@Nullable InviteBodyDTO inviteBodyDTO) {
        this.body = inviteBodyDTO;
    }

    @NotNull
    public String toString() {
        return "InvitePostDTO(body=" + this.body + ")";
    }

    public InvitePostDTO(@Nullable InviteBodyDTO inviteBodyDTO) {
        this.body = inviteBodyDTO;
    }

    public /* synthetic */ InvitePostDTO(InviteBodyDTO inviteBodyDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : inviteBodyDTO);
    }
}
