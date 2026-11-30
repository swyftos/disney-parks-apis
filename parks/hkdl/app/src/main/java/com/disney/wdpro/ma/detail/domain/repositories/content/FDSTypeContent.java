package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/FDSTypeContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "typeDescription", "experienceTitle", "experienceSubtitle", "validStarting", "validThrough", "partyHeader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTypeDescription", "getExperienceTitle", "getExperienceSubtitle", "getValidStarting", "getValidThrough", "getPartyHeader", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FDSTypeContent {
    private final TextWithAccessibility experienceSubtitle;
    private final TextWithAccessibility experienceTitle;
    private final TextWithAccessibility partyHeader;
    private final TextWithAccessibility title;
    private final TextWithAccessibility typeDescription;
    private final TextWithAccessibility validStarting;
    private final TextWithAccessibility validThrough;

    public FDSTypeContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "typeDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "experienceTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "experienceSubtitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "validStarting");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "validThrough");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "partyHeader");
        this.title = textWithAccessibility;
        this.typeDescription = textWithAccessibility2;
        this.experienceTitle = textWithAccessibility3;
        this.experienceSubtitle = textWithAccessibility4;
        this.validStarting = textWithAccessibility5;
        this.validThrough = textWithAccessibility6;
        this.partyHeader = textWithAccessibility7;
    }

    public static /* synthetic */ FDSTypeContent copy$default(FDSTypeContent fDSTypeContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = fDSTypeContent.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = fDSTypeContent.typeDescription;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = fDSTypeContent.experienceTitle;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = fDSTypeContent.experienceSubtitle;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = fDSTypeContent.validStarting;
        }
        if ((i & 32) != 0) {
            textWithAccessibility6 = fDSTypeContent.validThrough;
        }
        if ((i & 64) != 0) {
            textWithAccessibility7 = fDSTypeContent.partyHeader;
        }
        TextWithAccessibility textWithAccessibility8 = textWithAccessibility6;
        TextWithAccessibility textWithAccessibility9 = textWithAccessibility7;
        TextWithAccessibility textWithAccessibility10 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility11 = textWithAccessibility3;
        return fDSTypeContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility11, textWithAccessibility4, textWithAccessibility10, textWithAccessibility8, textWithAccessibility9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getExperienceTitle() {
        return this.experienceTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getExperienceSubtitle() {
        return this.experienceSubtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    public final FDSTypeContent copy(TextWithAccessibility title, TextWithAccessibility typeDescription, TextWithAccessibility experienceTitle, TextWithAccessibility experienceSubtitle, TextWithAccessibility validStarting, TextWithAccessibility validThrough, TextWithAccessibility partyHeader) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(typeDescription, "typeDescription");
        Intrinsics.checkNotNullParameter(experienceTitle, "experienceTitle");
        Intrinsics.checkNotNullParameter(experienceSubtitle, "experienceSubtitle");
        Intrinsics.checkNotNullParameter(validStarting, "validStarting");
        Intrinsics.checkNotNullParameter(validThrough, "validThrough");
        Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
        return new FDSTypeContent(title, typeDescription, experienceTitle, experienceSubtitle, validStarting, validThrough, partyHeader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FDSTypeContent)) {
            return false;
        }
        FDSTypeContent fDSTypeContent = (FDSTypeContent) other;
        return Intrinsics.areEqual(this.title, fDSTypeContent.title) && Intrinsics.areEqual(this.typeDescription, fDSTypeContent.typeDescription) && Intrinsics.areEqual(this.experienceTitle, fDSTypeContent.experienceTitle) && Intrinsics.areEqual(this.experienceSubtitle, fDSTypeContent.experienceSubtitle) && Intrinsics.areEqual(this.validStarting, fDSTypeContent.validStarting) && Intrinsics.areEqual(this.validThrough, fDSTypeContent.validThrough) && Intrinsics.areEqual(this.partyHeader, fDSTypeContent.partyHeader);
    }

    public final TextWithAccessibility getExperienceSubtitle() {
        return this.experienceSubtitle;
    }

    public final TextWithAccessibility getExperienceTitle() {
        return this.experienceTitle;
    }

    public final TextWithAccessibility getPartyHeader() {
        return this.partyHeader;
    }

    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    public int hashCode() {
        return (((((((((((this.title.hashCode() * 31) + this.typeDescription.hashCode()) * 31) + this.experienceTitle.hashCode()) * 31) + this.experienceSubtitle.hashCode()) * 31) + this.validStarting.hashCode()) * 31) + this.validThrough.hashCode()) * 31) + this.partyHeader.hashCode();
    }

    public String toString() {
        return "FDSTypeContent(title=" + this.title + ", typeDescription=" + this.typeDescription + ", experienceTitle=" + this.experienceTitle + ", experienceSubtitle=" + this.experienceSubtitle + ", validStarting=" + this.validStarting + ", validThrough=" + this.validThrough + ", partyHeader=" + this.partyHeader + ")";
    }
}
