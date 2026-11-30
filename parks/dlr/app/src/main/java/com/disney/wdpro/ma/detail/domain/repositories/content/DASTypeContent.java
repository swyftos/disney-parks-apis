package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/DASTypeContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "typeDescription", "returnAt", "validOn", "partyHeader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTypeDescription", "getReturnAt", "getValidOn", "getPartyHeader", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class DASTypeContent {

    @NotNull
    private final TextWithAccessibility partyHeader;

    @NotNull
    private final TextWithAccessibility returnAt;

    @NotNull
    private final TextWithAccessibility title;

    @NotNull
    private final TextWithAccessibility typeDescription;

    @NotNull
    private final TextWithAccessibility validOn;

    public DASTypeContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "typeDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "returnAt");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "validOn");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "partyHeader");
        this.title = textWithAccessibility;
        this.typeDescription = textWithAccessibility2;
        this.returnAt = textWithAccessibility3;
        this.validOn = textWithAccessibility4;
        this.partyHeader = textWithAccessibility5;
    }

    public static /* synthetic */ DASTypeContent copy$default(DASTypeContent dASTypeContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = dASTypeContent.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = dASTypeContent.typeDescription;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = dASTypeContent.returnAt;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = dASTypeContent.validOn;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = dASTypeContent.partyHeader;
        }
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility3;
        return dASTypeContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility7, textWithAccessibility4, textWithAccessibility6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getReturnAt() {
        return this.returnAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    @NotNull
    public final DASTypeContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility typeDescription, @NotNull TextWithAccessibility returnAt, @NotNull TextWithAccessibility validOn, @NotNull TextWithAccessibility partyHeader) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(typeDescription, "typeDescription");
        Intrinsics.checkNotNullParameter(returnAt, "returnAt");
        Intrinsics.checkNotNullParameter(validOn, "validOn");
        Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
        return new DASTypeContent(title, typeDescription, returnAt, validOn, partyHeader);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DASTypeContent)) {
            return false;
        }
        DASTypeContent dASTypeContent = (DASTypeContent) other;
        return Intrinsics.areEqual(this.title, dASTypeContent.title) && Intrinsics.areEqual(this.typeDescription, dASTypeContent.typeDescription) && Intrinsics.areEqual(this.returnAt, dASTypeContent.returnAt) && Intrinsics.areEqual(this.validOn, dASTypeContent.validOn) && Intrinsics.areEqual(this.partyHeader, dASTypeContent.partyHeader);
    }

    @NotNull
    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    @NotNull
    public final TextWithAccessibility getReturnAt() {
        return this.returnAt;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    @NotNull
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.typeDescription.hashCode()) * 31) + this.returnAt.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.partyHeader.hashCode();
    }

    @NotNull
    public String toString() {
        return "DASTypeContent(title=" + this.title + ", typeDescription=" + this.typeDescription + ", returnAt=" + this.returnAt + ", validOn=" + this.validOn + ", partyHeader=" + this.partyHeader + ")";
    }
}
