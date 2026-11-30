package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;", "", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "update", "singleExperienceDescription", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "multipleExperiencesDescription", "singleExperienceUpdateDescription", "multipleExperienceUpdateDescription", "ctaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getUpdate", "getSingleExperienceDescription", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "getMultipleExperiencesDescription", "getSingleExperienceUpdateDescription", "getMultipleExperienceUpdateDescription", "getCtaText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "Companion", "ma-detail-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WhatsThisContent {
    public static final String NAME_TEMPLATE = "{name}";
    private final TextWithAccessibility ctaText;
    private final TextWithAccessibility heading;
    private final TextDescriptionWithLink multipleExperienceUpdateDescription;
    private final TextDescriptionWithLink multipleExperiencesDescription;
    private final TextDescriptionWithLink singleExperienceDescription;
    private final TextDescriptionWithLink singleExperienceUpdateDescription;
    private final TextWithAccessibility update;

    public WhatsThisContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextDescriptionWithLink textDescriptionWithLink, TextDescriptionWithLink textDescriptionWithLink2, TextDescriptionWithLink textDescriptionWithLink3, TextDescriptionWithLink textDescriptionWithLink4, TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "update");
        Intrinsics.checkNotNullParameter(textDescriptionWithLink, "singleExperienceDescription");
        Intrinsics.checkNotNullParameter(textDescriptionWithLink2, "multipleExperiencesDescription");
        Intrinsics.checkNotNullParameter(textDescriptionWithLink3, "singleExperienceUpdateDescription");
        Intrinsics.checkNotNullParameter(textDescriptionWithLink4, "multipleExperienceUpdateDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaText");
        this.heading = textWithAccessibility;
        this.update = textWithAccessibility2;
        this.singleExperienceDescription = textDescriptionWithLink;
        this.multipleExperiencesDescription = textDescriptionWithLink2;
        this.singleExperienceUpdateDescription = textDescriptionWithLink3;
        this.multipleExperienceUpdateDescription = textDescriptionWithLink4;
        this.ctaText = textWithAccessibility3;
    }

    public static /* synthetic */ WhatsThisContent copy$default(WhatsThisContent whatsThisContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextDescriptionWithLink textDescriptionWithLink, TextDescriptionWithLink textDescriptionWithLink2, TextDescriptionWithLink textDescriptionWithLink3, TextDescriptionWithLink textDescriptionWithLink4, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = whatsThisContent.heading;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = whatsThisContent.update;
        }
        if ((i & 4) != 0) {
            textDescriptionWithLink = whatsThisContent.singleExperienceDescription;
        }
        if ((i & 8) != 0) {
            textDescriptionWithLink2 = whatsThisContent.multipleExperiencesDescription;
        }
        if ((i & 16) != 0) {
            textDescriptionWithLink3 = whatsThisContent.singleExperienceUpdateDescription;
        }
        if ((i & 32) != 0) {
            textDescriptionWithLink4 = whatsThisContent.multipleExperienceUpdateDescription;
        }
        if ((i & 64) != 0) {
            textWithAccessibility3 = whatsThisContent.ctaText;
        }
        TextDescriptionWithLink textDescriptionWithLink5 = textDescriptionWithLink4;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        TextDescriptionWithLink textDescriptionWithLink6 = textDescriptionWithLink3;
        TextDescriptionWithLink textDescriptionWithLink7 = textDescriptionWithLink;
        return whatsThisContent.copy(textWithAccessibility, textWithAccessibility2, textDescriptionWithLink7, textDescriptionWithLink2, textDescriptionWithLink6, textDescriptionWithLink5, textWithAccessibility4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getUpdate() {
        return this.update;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextDescriptionWithLink getSingleExperienceDescription() {
        return this.singleExperienceDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextDescriptionWithLink getMultipleExperiencesDescription() {
        return this.multipleExperiencesDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextDescriptionWithLink getSingleExperienceUpdateDescription() {
        return this.singleExperienceUpdateDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextDescriptionWithLink getMultipleExperienceUpdateDescription() {
        return this.multipleExperienceUpdateDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    public final WhatsThisContent copy(TextWithAccessibility heading, TextWithAccessibility update, TextDescriptionWithLink singleExperienceDescription, TextDescriptionWithLink multipleExperiencesDescription, TextDescriptionWithLink singleExperienceUpdateDescription, TextDescriptionWithLink multipleExperienceUpdateDescription, TextWithAccessibility ctaText) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(singleExperienceDescription, "singleExperienceDescription");
        Intrinsics.checkNotNullParameter(multipleExperiencesDescription, "multipleExperiencesDescription");
        Intrinsics.checkNotNullParameter(singleExperienceUpdateDescription, "singleExperienceUpdateDescription");
        Intrinsics.checkNotNullParameter(multipleExperienceUpdateDescription, "multipleExperienceUpdateDescription");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        return new WhatsThisContent(heading, update, singleExperienceDescription, multipleExperiencesDescription, singleExperienceUpdateDescription, multipleExperienceUpdateDescription, ctaText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsThisContent)) {
            return false;
        }
        WhatsThisContent whatsThisContent = (WhatsThisContent) other;
        return Intrinsics.areEqual(this.heading, whatsThisContent.heading) && Intrinsics.areEqual(this.update, whatsThisContent.update) && Intrinsics.areEqual(this.singleExperienceDescription, whatsThisContent.singleExperienceDescription) && Intrinsics.areEqual(this.multipleExperiencesDescription, whatsThisContent.multipleExperiencesDescription) && Intrinsics.areEqual(this.singleExperienceUpdateDescription, whatsThisContent.singleExperienceUpdateDescription) && Intrinsics.areEqual(this.multipleExperienceUpdateDescription, whatsThisContent.multipleExperienceUpdateDescription) && Intrinsics.areEqual(this.ctaText, whatsThisContent.ctaText);
    }

    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    public final TextDescriptionWithLink getMultipleExperienceUpdateDescription() {
        return this.multipleExperienceUpdateDescription;
    }

    public final TextDescriptionWithLink getMultipleExperiencesDescription() {
        return this.multipleExperiencesDescription;
    }

    public final TextDescriptionWithLink getSingleExperienceDescription() {
        return this.singleExperienceDescription;
    }

    public final TextDescriptionWithLink getSingleExperienceUpdateDescription() {
        return this.singleExperienceUpdateDescription;
    }

    public final TextWithAccessibility getUpdate() {
        return this.update;
    }

    public int hashCode() {
        return (((((((((((this.heading.hashCode() * 31) + this.update.hashCode()) * 31) + this.singleExperienceDescription.hashCode()) * 31) + this.multipleExperiencesDescription.hashCode()) * 31) + this.singleExperienceUpdateDescription.hashCode()) * 31) + this.multipleExperienceUpdateDescription.hashCode()) * 31) + this.ctaText.hashCode();
    }

    public String toString() {
        return "WhatsThisContent(heading=" + this.heading + ", update=" + this.update + ", singleExperienceDescription=" + this.singleExperienceDescription + ", multipleExperiencesDescription=" + this.multipleExperiencesDescription + ", singleExperienceUpdateDescription=" + this.singleExperienceUpdateDescription + ", multipleExperienceUpdateDescription=" + this.multipleExperienceUpdateDescription + ", ctaText=" + this.ctaText + ")";
    }
}
