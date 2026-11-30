package com.disney.wdpro.friendsservices.model.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\bJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\u00102\b\u0010\u0002\u001a\u0004\u0018\u00010\u0007J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000e\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;", "Ljava/io/Serializable;", "avatarLink", "Lcom/disney/wdpro/friendsservices/model/dto/LinkDTO;", "selfLink", "<init>", "(Lcom/disney/wdpro/friendsservices/model/dto/LinkDTO;Lcom/disney/wdpro/friendsservices/model/dto/LinkDTO;)V", StringUtils.EMPTY, "(Ljava/lang/String;Ljava/lang/String;)V", "getAvatarLink", "()Lcom/disney/wdpro/friendsservices/model/dto/LinkDTO;", "setAvatarLink", "(Lcom/disney/wdpro/friendsservices/model/dto/LinkDTO;)V", "getSelfLink", "setSelfLink", "getAvatarLinkHref", StringUtils.EMPTY, "getSelfLinkHref", "component1", "component2", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinksDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinksDTO.kt\ncom/disney/wdpro/friendsservices/model/dto/LinksDTO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final /* data */ class LinksDTO implements Serializable {

    @SerializedName("wdproAvatar")
    @Nullable
    private LinkDTO avatarLink;

    @SerializedName("self")
    @Nullable
    private LinkDTO selfLink;

    /* JADX WARN: Illegal instructions before constructor call */
    public LinksDTO() {
        LinkDTO linkDTO = null;
        this(linkDTO, linkDTO, 3, linkDTO);
    }

    public static /* synthetic */ LinksDTO copy$default(LinksDTO linksDTO, LinkDTO linkDTO, LinkDTO linkDTO2, int i, Object obj) {
        if ((i & 1) != 0) {
            linkDTO = linksDTO.avatarLink;
        }
        if ((i & 2) != 0) {
            linkDTO2 = linksDTO.selfLink;
        }
        return linksDTO.copy(linkDTO, linkDTO2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LinkDTO getAvatarLink() {
        return this.avatarLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LinkDTO getSelfLink() {
        return this.selfLink;
    }

    @NotNull
    public final LinksDTO copy(@Nullable LinkDTO avatarLink, @Nullable LinkDTO selfLink) {
        return new LinksDTO(avatarLink, selfLink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinksDTO)) {
            return false;
        }
        LinksDTO linksDTO = (LinksDTO) other;
        return Intrinsics.areEqual(this.avatarLink, linksDTO.avatarLink) && Intrinsics.areEqual(this.selfLink, linksDTO.selfLink);
    }

    @Nullable
    public final LinkDTO getAvatarLink() {
        return this.avatarLink;
    }

    @Nullable
    public final String getAvatarLinkHref() {
        LinkDTO linkDTO = this.avatarLink;
        if (linkDTO != null) {
            return linkDTO.getHref();
        }
        return null;
    }

    @Nullable
    public final LinkDTO getSelfLink() {
        return this.selfLink;
    }

    @Nullable
    public final String getSelfLinkHref() {
        LinkDTO linkDTO = this.selfLink;
        if (linkDTO != null) {
            return linkDTO.getHref();
        }
        return null;
    }

    public int hashCode() {
        LinkDTO linkDTO = this.avatarLink;
        int iHashCode = (linkDTO == null ? 0 : linkDTO.hashCode()) * 31;
        LinkDTO linkDTO2 = this.selfLink;
        return iHashCode + (linkDTO2 != null ? linkDTO2.hashCode() : 0);
    }

    public final void setAvatarLink(@Nullable LinkDTO linkDTO) {
        this.avatarLink = linkDTO;
    }

    public final void setSelfLink(@Nullable LinkDTO linkDTO) {
        this.selfLink = linkDTO;
    }

    @NotNull
    public String toString() {
        return "LinksDTO(avatarLink=" + this.avatarLink + ", selfLink=" + this.selfLink + ")";
    }

    public LinksDTO(@Nullable LinkDTO linkDTO, @Nullable LinkDTO linkDTO2) {
        this.avatarLink = linkDTO;
        this.selfLink = linkDTO2;
    }

    public final void setAvatarLink(@Nullable String avatarLink) {
        this.avatarLink = avatarLink != null ? new LinkDTO(avatarLink) : null;
    }

    public final void setSelfLink(@Nullable String selfLink) {
        this.selfLink = selfLink != null ? new LinkDTO(selfLink) : null;
    }

    public /* synthetic */ LinksDTO(LinkDTO linkDTO, LinkDTO linkDTO2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : linkDTO, (i & 2) != 0 ? null : linkDTO2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LinksDTO(@Nullable String str, @Nullable String str2) {
        LinkDTO linkDTO = null;
        this(linkDTO, linkDTO, 3, linkDTO);
        setAvatarLink(str);
        setSelfLink(str2);
    }
}
