package com.disney.wdpro.friendsservices.model.dto;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/LinkDTO;", "Ljava/io/Serializable;", "href", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;)V", "getHref", "()Ljava/lang/String;", "setHref", "component1", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LinkDTO implements Serializable {

    @Nullable
    private String href;

    /* JADX WARN: Illegal instructions before constructor call */
    public LinkDTO() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ LinkDTO copy$default(LinkDTO linkDTO, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkDTO.href;
        }
        return linkDTO.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    @NotNull
    public final LinkDTO copy(@Nullable String href) {
        return new LinkDTO(href);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LinkDTO) && Intrinsics.areEqual(this.href, ((LinkDTO) other).href);
    }

    @Nullable
    public final String getHref() {
        return this.href;
    }

    public int hashCode() {
        String str = this.href;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setHref(@Nullable String str) {
        this.href = str;
    }

    @NotNull
    public String toString() {
        return "LinkDTO(href=" + this.href + ")";
    }

    public LinkDTO(@Nullable String str) {
        this.href = str;
    }

    public /* synthetic */ LinkDTO(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
