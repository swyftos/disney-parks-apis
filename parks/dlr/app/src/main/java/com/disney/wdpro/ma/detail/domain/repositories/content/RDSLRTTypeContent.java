package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/RDSLRTTypeContent;", "", "validStarting", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validThrough", "forText", "partyHeader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getValidStarting", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidThrough", "getForText", "getPartyHeader", "component1", "component2", "component3", "component4", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class RDSLRTTypeContent {

    @NotNull
    private final TextWithAccessibility forText;

    @NotNull
    private final TextWithAccessibility partyHeader;

    @NotNull
    private final TextWithAccessibility validStarting;

    @NotNull
    private final TextWithAccessibility validThrough;

    public RDSLRTTypeContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "validStarting");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "validThrough");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "forText");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "partyHeader");
        this.validStarting = textWithAccessibility;
        this.validThrough = textWithAccessibility2;
        this.forText = textWithAccessibility3;
        this.partyHeader = textWithAccessibility4;
    }

    public static /* synthetic */ RDSLRTTypeContent copy$default(RDSLRTTypeContent rDSLRTTypeContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = rDSLRTTypeContent.validStarting;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = rDSLRTTypeContent.validThrough;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = rDSLRTTypeContent.forText;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = rDSLRTTypeContent.partyHeader;
        }
        return rDSLRTTypeContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getForText() {
        return this.forText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    @NotNull
    public final RDSLRTTypeContent copy(@NotNull TextWithAccessibility validStarting, @NotNull TextWithAccessibility validThrough, @NotNull TextWithAccessibility forText, @NotNull TextWithAccessibility partyHeader) {
        Intrinsics.checkNotNullParameter(validStarting, "validStarting");
        Intrinsics.checkNotNullParameter(validThrough, "validThrough");
        Intrinsics.checkNotNullParameter(forText, "forText");
        Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
        return new RDSLRTTypeContent(validStarting, validThrough, forText, partyHeader);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RDSLRTTypeContent)) {
            return false;
        }
        RDSLRTTypeContent rDSLRTTypeContent = (RDSLRTTypeContent) other;
        return Intrinsics.areEqual(this.validStarting, rDSLRTTypeContent.validStarting) && Intrinsics.areEqual(this.validThrough, rDSLRTTypeContent.validThrough) && Intrinsics.areEqual(this.forText, rDSLRTTypeContent.forText) && Intrinsics.areEqual(this.partyHeader, rDSLRTTypeContent.partyHeader);
    }

    @NotNull
    public final TextWithAccessibility getForText() {
        return this.forText;
    }

    @NotNull
    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    @NotNull
    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    @NotNull
    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    public int hashCode() {
        return (((((this.validStarting.hashCode() * 31) + this.validThrough.hashCode()) * 31) + this.forText.hashCode()) * 31) + this.partyHeader.hashCode();
    }

    @NotNull
    public String toString() {
        return "RDSLRTTypeContent(validStarting=" + this.validStarting + ", validThrough=" + this.validThrough + ", forText=" + this.forText + ", partyHeader=" + this.partyHeader + ")";
    }
}
