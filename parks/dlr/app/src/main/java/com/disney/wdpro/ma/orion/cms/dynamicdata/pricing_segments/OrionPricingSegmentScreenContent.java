package com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentScreenContent;", "", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heading", "paragraph", "segmentHeading", "segmentCTACopy", "segmentCTAStyle", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeading", "getParagraph", "getSegmentHeading", "getSegmentCTACopy", "getSegmentCTAStyle", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPricingSegmentScreenContent {

    @NotNull
    private final TextWithAccessibility heading;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility paragraph;

    @NotNull
    private final TextWithAccessibility segmentCTACopy;

    @NotNull
    private final String segmentCTAStyle;

    @NotNull
    private final TextWithAccessibility segmentHeading;

    public OrionPricingSegmentScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "heading");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "paragraph");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "segmentHeading");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "segmentCTACopy");
        Intrinsics.checkNotNullParameter(str, "segmentCTAStyle");
        this.pageTitle = textWithAccessibility;
        this.heading = textWithAccessibility2;
        this.paragraph = textWithAccessibility3;
        this.segmentHeading = textWithAccessibility4;
        this.segmentCTACopy = textWithAccessibility5;
        this.segmentCTAStyle = str;
    }

    public static /* synthetic */ OrionPricingSegmentScreenContent copy$default(OrionPricingSegmentScreenContent orionPricingSegmentScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionPricingSegmentScreenContent.pageTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionPricingSegmentScreenContent.heading;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionPricingSegmentScreenContent.paragraph;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = orionPricingSegmentScreenContent.segmentHeading;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = orionPricingSegmentScreenContent.segmentCTACopy;
        }
        if ((i & 32) != 0) {
            str = orionPricingSegmentScreenContent.segmentCTAStyle;
        }
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
        String str2 = str;
        return orionPricingSegmentScreenContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility6, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getParagraph() {
        return this.paragraph;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSegmentHeading() {
        return this.segmentHeading;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getSegmentCTACopy() {
        return this.segmentCTACopy;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSegmentCTAStyle() {
        return this.segmentCTAStyle;
    }

    @NotNull
    public final OrionPricingSegmentScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility heading, @NotNull TextWithAccessibility paragraph, @NotNull TextWithAccessibility segmentHeading, @NotNull TextWithAccessibility segmentCTACopy, @NotNull String segmentCTAStyle) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(segmentHeading, "segmentHeading");
        Intrinsics.checkNotNullParameter(segmentCTACopy, "segmentCTACopy");
        Intrinsics.checkNotNullParameter(segmentCTAStyle, "segmentCTAStyle");
        return new OrionPricingSegmentScreenContent(pageTitle, heading, paragraph, segmentHeading, segmentCTACopy, segmentCTAStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPricingSegmentScreenContent)) {
            return false;
        }
        OrionPricingSegmentScreenContent orionPricingSegmentScreenContent = (OrionPricingSegmentScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionPricingSegmentScreenContent.pageTitle) && Intrinsics.areEqual(this.heading, orionPricingSegmentScreenContent.heading) && Intrinsics.areEqual(this.paragraph, orionPricingSegmentScreenContent.paragraph) && Intrinsics.areEqual(this.segmentHeading, orionPricingSegmentScreenContent.segmentHeading) && Intrinsics.areEqual(this.segmentCTACopy, orionPricingSegmentScreenContent.segmentCTACopy) && Intrinsics.areEqual(this.segmentCTAStyle, orionPricingSegmentScreenContent.segmentCTAStyle);
    }

    @NotNull
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final TextWithAccessibility getParagraph() {
        return this.paragraph;
    }

    @NotNull
    public final TextWithAccessibility getSegmentCTACopy() {
        return this.segmentCTACopy;
    }

    @NotNull
    public final String getSegmentCTAStyle() {
        return this.segmentCTAStyle;
    }

    @NotNull
    public final TextWithAccessibility getSegmentHeading() {
        return this.segmentHeading;
    }

    public int hashCode() {
        return (((((((((this.pageTitle.hashCode() * 31) + this.heading.hashCode()) * 31) + this.paragraph.hashCode()) * 31) + this.segmentHeading.hashCode()) * 31) + this.segmentCTACopy.hashCode()) * 31) + this.segmentCTAStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPricingSegmentScreenContent(pageTitle=" + this.pageTitle + ", heading=" + this.heading + ", paragraph=" + this.paragraph + ", segmentHeading=" + this.segmentHeading + ", segmentCTACopy=" + this.segmentCTACopy + ", segmentCTAStyle=" + this.segmentCTAStyle + ")";
    }
}
