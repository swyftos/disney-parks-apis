package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PricingSegmentContent;", "", "contentVersion", "", "pageTitle", "pageTitleAccessibility", "heading", "headingAccessibility", "paragraph", "paragraphAccessibility", "segmentHeading", "segmentHeadingAccessibility", "segmentCTACopy", "segmentCTACopyAccessibility", "segmentCTAStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentVersion", "()Ljava/lang/String;", "getPageTitle", "getPageTitleAccessibility", "getHeading", "getHeadingAccessibility", "getParagraph", "getParagraphAccessibility", "getSegmentHeading", "getSegmentHeadingAccessibility", "getSegmentCTACopy", "getSegmentCTACopyAccessibility", "getSegmentCTAStyle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PricingSegmentContent {

    @Nullable
    private final String contentVersion;

    @Nullable
    private final String heading;

    @Nullable
    private final String headingAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String paragraph;

    @Nullable
    private final String paragraphAccessibility;

    @Nullable
    private final String segmentCTACopy;

    @Nullable
    private final String segmentCTACopyAccessibility;

    @Nullable
    private final String segmentCTAStyle;

    @Nullable
    private final String segmentHeading;

    @Nullable
    private final String segmentHeadingAccessibility;

    public PricingSegmentContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this.contentVersion = str;
        this.pageTitle = str2;
        this.pageTitleAccessibility = str3;
        this.heading = str4;
        this.headingAccessibility = str5;
        this.paragraph = str6;
        this.paragraphAccessibility = str7;
        this.segmentHeading = str8;
        this.segmentHeadingAccessibility = str9;
        this.segmentCTACopy = str10;
        this.segmentCTACopyAccessibility = str11;
        this.segmentCTAStyle = str12;
    }

    public static /* synthetic */ PricingSegmentContent copy$default(PricingSegmentContent pricingSegmentContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pricingSegmentContent.contentVersion;
        }
        if ((i & 2) != 0) {
            str2 = pricingSegmentContent.pageTitle;
        }
        if ((i & 4) != 0) {
            str3 = pricingSegmentContent.pageTitleAccessibility;
        }
        if ((i & 8) != 0) {
            str4 = pricingSegmentContent.heading;
        }
        if ((i & 16) != 0) {
            str5 = pricingSegmentContent.headingAccessibility;
        }
        if ((i & 32) != 0) {
            str6 = pricingSegmentContent.paragraph;
        }
        if ((i & 64) != 0) {
            str7 = pricingSegmentContent.paragraphAccessibility;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = pricingSegmentContent.segmentHeading;
        }
        if ((i & 256) != 0) {
            str9 = pricingSegmentContent.segmentHeadingAccessibility;
        }
        if ((i & 512) != 0) {
            str10 = pricingSegmentContent.segmentCTACopy;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            str11 = pricingSegmentContent.segmentCTACopyAccessibility;
        }
        if ((i & 2048) != 0) {
            str12 = pricingSegmentContent.segmentCTAStyle;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return pricingSegmentContent.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSegmentCTACopy() {
        return this.segmentCTACopy;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSegmentCTACopyAccessibility() {
        return this.segmentCTACopyAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSegmentCTAStyle() {
        return this.segmentCTAStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeadingAccessibility() {
        return this.headingAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParagraphAccessibility() {
        return this.paragraphAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSegmentHeading() {
        return this.segmentHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSegmentHeadingAccessibility() {
        return this.segmentHeadingAccessibility;
    }

    @NotNull
    public final PricingSegmentContent copy(@Nullable String contentVersion, @Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String heading, @Nullable String headingAccessibility, @Nullable String paragraph, @Nullable String paragraphAccessibility, @Nullable String segmentHeading, @Nullable String segmentHeadingAccessibility, @Nullable String segmentCTACopy, @Nullable String segmentCTACopyAccessibility, @Nullable String segmentCTAStyle) {
        return new PricingSegmentContent(contentVersion, pageTitle, pageTitleAccessibility, heading, headingAccessibility, paragraph, paragraphAccessibility, segmentHeading, segmentHeadingAccessibility, segmentCTACopy, segmentCTACopyAccessibility, segmentCTAStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricingSegmentContent)) {
            return false;
        }
        PricingSegmentContent pricingSegmentContent = (PricingSegmentContent) other;
        return Intrinsics.areEqual(this.contentVersion, pricingSegmentContent.contentVersion) && Intrinsics.areEqual(this.pageTitle, pricingSegmentContent.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, pricingSegmentContent.pageTitleAccessibility) && Intrinsics.areEqual(this.heading, pricingSegmentContent.heading) && Intrinsics.areEqual(this.headingAccessibility, pricingSegmentContent.headingAccessibility) && Intrinsics.areEqual(this.paragraph, pricingSegmentContent.paragraph) && Intrinsics.areEqual(this.paragraphAccessibility, pricingSegmentContent.paragraphAccessibility) && Intrinsics.areEqual(this.segmentHeading, pricingSegmentContent.segmentHeading) && Intrinsics.areEqual(this.segmentHeadingAccessibility, pricingSegmentContent.segmentHeadingAccessibility) && Intrinsics.areEqual(this.segmentCTACopy, pricingSegmentContent.segmentCTACopy) && Intrinsics.areEqual(this.segmentCTACopyAccessibility, pricingSegmentContent.segmentCTACopyAccessibility) && Intrinsics.areEqual(this.segmentCTAStyle, pricingSegmentContent.segmentCTAStyle);
    }

    @Nullable
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    public final String getHeading() {
        return this.heading;
    }

    @Nullable
    public final String getHeadingAccessibility() {
        return this.headingAccessibility;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final String getParagraph() {
        return this.paragraph;
    }

    @Nullable
    public final String getParagraphAccessibility() {
        return this.paragraphAccessibility;
    }

    @Nullable
    public final String getSegmentCTACopy() {
        return this.segmentCTACopy;
    }

    @Nullable
    public final String getSegmentCTACopyAccessibility() {
        return this.segmentCTACopyAccessibility;
    }

    @Nullable
    public final String getSegmentCTAStyle() {
        return this.segmentCTAStyle;
    }

    @Nullable
    public final String getSegmentHeading() {
        return this.segmentHeading;
    }

    @Nullable
    public final String getSegmentHeadingAccessibility() {
        return this.segmentHeadingAccessibility;
    }

    public int hashCode() {
        String str = this.contentVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageTitleAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.heading;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.headingAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paragraph;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paragraphAccessibility;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.segmentHeading;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.segmentHeadingAccessibility;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.segmentCTACopy;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.segmentCTACopyAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.segmentCTAStyle;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PricingSegmentContent(contentVersion=" + this.contentVersion + ", pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", paragraph=" + this.paragraph + ", paragraphAccessibility=" + this.paragraphAccessibility + ", segmentHeading=" + this.segmentHeading + ", segmentHeadingAccessibility=" + this.segmentHeadingAccessibility + ", segmentCTACopy=" + this.segmentCTACopy + ", segmentCTACopyAccessibility=" + this.segmentCTACopyAccessibility + ", segmentCTAStyle=" + this.segmentCTAStyle + ")";
    }
}
