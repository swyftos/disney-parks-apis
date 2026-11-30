package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "body", "link", "linkType", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "deeplinkId", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;Ljava/lang/String;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBody", "getLink", "getLinkType", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "getDeeplinkId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroParagraph {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility body;

    @NotNull
    private final String deeplinkId;

    @NotNull
    private final TextWithAccessibility header;

    @Nullable
    private final TextWithAccessibility link;

    @NotNull
    private final GenieIntroLinkType linkType;

    public MAGenieIntroParagraph(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3, @NotNull GenieIntroLinkType genieIntroLinkType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "body");
        Intrinsics.checkNotNullParameter(genieIntroLinkType, "linkType");
        Intrinsics.checkNotNullParameter(str, "deeplinkId");
        this.header = textWithAccessibility;
        this.body = textWithAccessibility2;
        this.link = textWithAccessibility3;
        this.linkType = genieIntroLinkType;
        this.deeplinkId = str;
    }

    public static /* synthetic */ MAGenieIntroParagraph copy$default(MAGenieIntroParagraph mAGenieIntroParagraph, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, GenieIntroLinkType genieIntroLinkType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAGenieIntroParagraph.header;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = mAGenieIntroParagraph.body;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = mAGenieIntroParagraph.link;
        }
        if ((i & 8) != 0) {
            genieIntroLinkType = mAGenieIntroParagraph.linkType;
        }
        if ((i & 16) != 0) {
            str = mAGenieIntroParagraph.deeplinkId;
        }
        String str2 = str;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        return mAGenieIntroParagraph.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility4, genieIntroLinkType, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getLink() {
        return this.link;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GenieIntroLinkType getLinkType() {
        return this.linkType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeeplinkId() {
        return this.deeplinkId;
    }

    @NotNull
    public final MAGenieIntroParagraph copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility body, @Nullable TextWithAccessibility link, @NotNull GenieIntroLinkType linkType, @NotNull String deeplinkId) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(deeplinkId, "deeplinkId");
        return new MAGenieIntroParagraph(header, body, link, linkType, deeplinkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroParagraph)) {
            return false;
        }
        MAGenieIntroParagraph mAGenieIntroParagraph = (MAGenieIntroParagraph) other;
        return Intrinsics.areEqual(this.header, mAGenieIntroParagraph.header) && Intrinsics.areEqual(this.body, mAGenieIntroParagraph.body) && Intrinsics.areEqual(this.link, mAGenieIntroParagraph.link) && this.linkType == mAGenieIntroParagraph.linkType && Intrinsics.areEqual(this.deeplinkId, mAGenieIntroParagraph.deeplinkId);
    }

    @NotNull
    public final TextWithAccessibility getBody() {
        return this.body;
    }

    @NotNull
    public final String getDeeplinkId() {
        return this.deeplinkId;
    }

    @NotNull
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @Nullable
    public final TextWithAccessibility getLink() {
        return this.link;
    }

    @NotNull
    public final GenieIntroLinkType getLinkType() {
        return this.linkType;
    }

    public int hashCode() {
        int iHashCode = ((this.header.hashCode() * 31) + this.body.hashCode()) * 31;
        TextWithAccessibility textWithAccessibility = this.link;
        return ((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.linkType.hashCode()) * 31) + this.deeplinkId.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroParagraph(header=" + this.header + ", body=" + this.body + ", link=" + this.link + ", linkType=" + this.linkType + ", deeplinkId=" + this.deeplinkId + ")";
    }
}
