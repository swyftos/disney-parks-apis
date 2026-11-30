package com.disney.wdpro.friendsservices.model.dto;

import com.google.common.base.p;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/InviteStateDTO;", "Ljava/io/Serializable;", StringUtils.EMPTY, "status", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/friendsservices/model/dto/InviteLinksDTO;", "links", "<init>", "(Ljava/lang/String;Lcom/google/common/base/p;)V", "component2", "()Lcom/google/common/base/p;", "getLinks", "()Lcom/disney/wdpro/friendsservices/model/dto/InviteLinksDTO;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Lcom/google/common/base/p;)Lcom/disney/wdpro/friendsservices/model/dto/InviteStateDTO;", "toString", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "Lcom/google/common/base/p;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InviteStateDTO implements Serializable {

    @NotNull
    private p<InviteLinksDTO> links;

    @Nullable
    private String status;

    /* JADX WARN: Illegal instructions before constructor call */
    public InviteStateDTO() {
        String str = null;
        this(str, str, 3, str);
    }

    private final p<InviteLinksDTO> component2() {
        return this.links;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InviteStateDTO copy$default(InviteStateDTO inviteStateDTO, String str, p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inviteStateDTO.status;
        }
        if ((i & 2) != 0) {
            pVar = inviteStateDTO.links;
        }
        return inviteStateDTO.copy(str, pVar);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final InviteStateDTO copy(@Nullable String status, @NotNull p<InviteLinksDTO> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        return new InviteStateDTO(status, links);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteStateDTO)) {
            return false;
        }
        InviteStateDTO inviteStateDTO = (InviteStateDTO) other;
        return Intrinsics.areEqual(this.status, inviteStateDTO.status) && Intrinsics.areEqual(this.links, inviteStateDTO.links);
    }

    @Nullable
    public final InviteLinksDTO getLinks() {
        return (InviteLinksDTO) this.links.h();
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.links.hashCode();
    }

    public final void setStatus(@Nullable String str) {
        this.status = str;
    }

    @NotNull
    public String toString() {
        return "InviteStateDTO(status=" + this.status + ", links=" + this.links + ")";
    }

    public InviteStateDTO(@Nullable String str, @NotNull p<InviteLinksDTO> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "links");
        this.status = str;
        this.links = pVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InviteStateDTO(String str, p pVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            pVar = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar, "absent(...)");
        }
        this(str, pVar);
    }
}
