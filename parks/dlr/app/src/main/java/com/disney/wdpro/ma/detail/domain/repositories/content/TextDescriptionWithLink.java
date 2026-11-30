package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "", "description", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "link", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/LinkInfo;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/detail/domain/repositories/content/LinkInfo;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLink", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/LinkInfo;", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class TextDescriptionWithLink {

    @NotNull
    private final TextWithAccessibility description;

    @Nullable
    private final LinkInfo link;

    public TextDescriptionWithLink(@NotNull TextWithAccessibility textWithAccessibility, @Nullable LinkInfo linkInfo) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "description");
        this.description = textWithAccessibility;
        this.link = linkInfo;
    }

    public static /* synthetic */ TextDescriptionWithLink copy$default(TextDescriptionWithLink textDescriptionWithLink, TextWithAccessibility textWithAccessibility, LinkInfo linkInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = textDescriptionWithLink.description;
        }
        if ((i & 2) != 0) {
            linkInfo = textDescriptionWithLink.link;
        }
        return textDescriptionWithLink.copy(textWithAccessibility, linkInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LinkInfo getLink() {
        return this.link;
    }

    @NotNull
    public final TextDescriptionWithLink copy(@NotNull TextWithAccessibility description, @Nullable LinkInfo link) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new TextDescriptionWithLink(description, link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextDescriptionWithLink)) {
            return false;
        }
        TextDescriptionWithLink textDescriptionWithLink = (TextDescriptionWithLink) other;
        return Intrinsics.areEqual(this.description, textDescriptionWithLink.description) && Intrinsics.areEqual(this.link, textDescriptionWithLink.link);
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @Nullable
    public final LinkInfo getLink() {
        return this.link;
    }

    public int hashCode() {
        int iHashCode = this.description.hashCode() * 31;
        LinkInfo linkInfo = this.link;
        return iHashCode + (linkInfo == null ? 0 : linkInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "TextDescriptionWithLink(description=" + this.description + ", link=" + this.link + ")";
    }

    public /* synthetic */ TextDescriptionWithLink(TextWithAccessibility textWithAccessibility, LinkInfo linkInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? null : linkInfo);
    }
}
