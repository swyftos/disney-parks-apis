package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/LRTTypeContent;", "", "typeDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validStarting", "validThrough", "forText", "partyHeader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTypeDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidStarting", "getValidThrough", "getForText", "getPartyHeader", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class LRTTypeContent {

    @NotNull
    private final TextWithAccessibility forText;

    @NotNull
    private final TextWithAccessibility partyHeader;

    @NotNull
    private final TextWithAccessibility typeDescription;

    @NotNull
    private final TextWithAccessibility validStarting;

    @NotNull
    private final TextWithAccessibility validThrough;

    public LRTTypeContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "typeDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "validStarting");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "validThrough");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "forText");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "partyHeader");
        this.typeDescription = textWithAccessibility;
        this.validStarting = textWithAccessibility2;
        this.validThrough = textWithAccessibility3;
        this.forText = textWithAccessibility4;
        this.partyHeader = textWithAccessibility5;
    }

    public static /* synthetic */ LRTTypeContent copy$default(LRTTypeContent lRTTypeContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = lRTTypeContent.typeDescription;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = lRTTypeContent.validStarting;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = lRTTypeContent.validThrough;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = lRTTypeContent.forText;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = lRTTypeContent.partyHeader;
        }
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility3;
        return lRTTypeContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility7, textWithAccessibility4, textWithAccessibility6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getForText() {
        return this.forText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    @NotNull
    public final LRTTypeContent copy(@NotNull TextWithAccessibility typeDescription, @NotNull TextWithAccessibility validStarting, @NotNull TextWithAccessibility validThrough, @NotNull TextWithAccessibility forText, @NotNull TextWithAccessibility partyHeader) {
        Intrinsics.checkNotNullParameter(typeDescription, "typeDescription");
        Intrinsics.checkNotNullParameter(validStarting, "validStarting");
        Intrinsics.checkNotNullParameter(validThrough, "validThrough");
        Intrinsics.checkNotNullParameter(forText, "forText");
        Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
        return new LRTTypeContent(typeDescription, validStarting, validThrough, forText, partyHeader);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LRTTypeContent)) {
            return false;
        }
        LRTTypeContent lRTTypeContent = (LRTTypeContent) other;
        return Intrinsics.areEqual(this.typeDescription, lRTTypeContent.typeDescription) && Intrinsics.areEqual(this.validStarting, lRTTypeContent.validStarting) && Intrinsics.areEqual(this.validThrough, lRTTypeContent.validThrough) && Intrinsics.areEqual(this.forText, lRTTypeContent.forText) && Intrinsics.areEqual(this.partyHeader, lRTTypeContent.partyHeader);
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
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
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
        return (((((((this.typeDescription.hashCode() * 31) + this.validStarting.hashCode()) * 31) + this.validThrough.hashCode()) * 31) + this.forText.hashCode()) * 31) + this.partyHeader.hashCode();
    }

    @NotNull
    public String toString() {
        return "LRTTypeContent(typeDescription=" + this.typeDescription + ", validStarting=" + this.validStarting + ", validThrough=" + this.validThrough + ", forText=" + this.forText + ", partyHeader=" + this.partyHeader + ")";
    }
}
