package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/OTHERTypeContent;", "", "typeDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceTitle", "experienceSubtitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTypeDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceTitle", "getExperienceSubtitle", "component1", "component2", "component3", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class OTHERTypeContent {

    @NotNull
    private final TextWithAccessibility experienceSubtitle;

    @NotNull
    private final TextWithAccessibility experienceTitle;

    @NotNull
    private final TextWithAccessibility typeDescription;

    public OTHERTypeContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "typeDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "experienceTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "experienceSubtitle");
        this.typeDescription = textWithAccessibility;
        this.experienceTitle = textWithAccessibility2;
        this.experienceSubtitle = textWithAccessibility3;
    }

    public static /* synthetic */ OTHERTypeContent copy$default(OTHERTypeContent oTHERTypeContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = oTHERTypeContent.typeDescription;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = oTHERTypeContent.experienceTitle;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = oTHERTypeContent.experienceSubtitle;
        }
        return oTHERTypeContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getExperienceTitle() {
        return this.experienceTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getExperienceSubtitle() {
        return this.experienceSubtitle;
    }

    @NotNull
    public final OTHERTypeContent copy(@NotNull TextWithAccessibility typeDescription, @NotNull TextWithAccessibility experienceTitle, @NotNull TextWithAccessibility experienceSubtitle) {
        Intrinsics.checkNotNullParameter(typeDescription, "typeDescription");
        Intrinsics.checkNotNullParameter(experienceTitle, "experienceTitle");
        Intrinsics.checkNotNullParameter(experienceSubtitle, "experienceSubtitle");
        return new OTHERTypeContent(typeDescription, experienceTitle, experienceSubtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OTHERTypeContent)) {
            return false;
        }
        OTHERTypeContent oTHERTypeContent = (OTHERTypeContent) other;
        return Intrinsics.areEqual(this.typeDescription, oTHERTypeContent.typeDescription) && Intrinsics.areEqual(this.experienceTitle, oTHERTypeContent.experienceTitle) && Intrinsics.areEqual(this.experienceSubtitle, oTHERTypeContent.experienceSubtitle);
    }

    @NotNull
    public final TextWithAccessibility getExperienceSubtitle() {
        return this.experienceSubtitle;
    }

    @NotNull
    public final TextWithAccessibility getExperienceTitle() {
        return this.experienceTitle;
    }

    @NotNull
    public final TextWithAccessibility getTypeDescription() {
        return this.typeDescription;
    }

    public int hashCode() {
        return (((this.typeDescription.hashCode() * 31) + this.experienceTitle.hashCode()) * 31) + this.experienceSubtitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OTHERTypeContent(typeDescription=" + this.typeDescription + ", experienceTitle=" + this.experienceTitle + ", experienceSubtitle=" + this.experienceSubtitle + ")";
    }
}
