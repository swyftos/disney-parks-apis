package com.disney.wdpro.support.video;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoContentData.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r¢\u0006\u0002\u0010\u0018J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010*J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013HÆ\u0003J\t\u00107\u001a\u00020\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010#JÌ\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00132\b\b\u0002\u0010\u0017\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020\r2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u000bHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010$\u001a\u0004\b0\u0010#¨\u0006F"}, d2 = {"Lcom/disney/wdpro/support/video/VideoContentData;", "", "title", "", "subtitle", "ref", "ctaText", "ctaDeeplink", "videoURL", "imageURL", "gifLoopCount", "", "fill", "", "volumeUnmuted", "campaignCode", "initialHideInfoWindowDelay", "", "chapterBreaks", "", "", "additionalCtas", "Lcom/disney/wdpro/support/video/Cta;", "enableCapture", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Z)V", "getAdditionalCtas", "()Ljava/util/List;", "getCampaignCode", "()Ljava/lang/String;", "getChapterBreaks", "getCtaDeeplink", "getCtaText", "getEnableCapture", "()Z", "getFill", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGifLoopCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImageURL", "getInitialHideInfoWindowDelay", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRef", "getSubtitle", "getTitle", "getVideoURL", "getVolumeUnmuted", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Z)Lcom/disney/wdpro/support/video/VideoContentData;", "equals", "other", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VideoContentData {
    private final List<Cta> additionalCtas;
    private final String campaignCode;
    private final List<Float> chapterBreaks;
    private final String ctaDeeplink;
    private final String ctaText;
    private final boolean enableCapture;
    private final Boolean fill;
    private final Integer gifLoopCount;
    private final String imageURL;
    private final Long initialHideInfoWindowDelay;
    private final String ref;
    private final String subtitle;
    private final String title;
    private final String videoURL;
    private final Boolean volumeUnmuted;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getVolumeUnmuted() {
        return this.volumeUnmuted;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCampaignCode() {
        return this.campaignCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getInitialHideInfoWindowDelay() {
        return this.initialHideInfoWindowDelay;
    }

    public final List<Float> component13() {
        return this.chapterBreaks;
    }

    public final List<Cta> component14() {
        return this.additionalCtas;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getEnableCapture() {
        return this.enableCapture;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVideoURL() {
        return this.videoURL;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getGifLoopCount() {
        return this.gifLoopCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getFill() {
        return this.fill;
    }

    public final VideoContentData copy(String title, String subtitle, String ref, String ctaText, String ctaDeeplink, String videoURL, String imageURL, Integer gifLoopCount, Boolean fill, Boolean volumeUnmuted, String campaignCode, Long initialHideInfoWindowDelay, List<Float> chapterBreaks, List<Cta> additionalCtas, boolean enableCapture) {
        return new VideoContentData(title, subtitle, ref, ctaText, ctaDeeplink, videoURL, imageURL, gifLoopCount, fill, volumeUnmuted, campaignCode, initialHideInfoWindowDelay, chapterBreaks, additionalCtas, enableCapture);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoContentData)) {
            return false;
        }
        VideoContentData videoContentData = (VideoContentData) other;
        return Intrinsics.areEqual(this.title, videoContentData.title) && Intrinsics.areEqual(this.subtitle, videoContentData.subtitle) && Intrinsics.areEqual(this.ref, videoContentData.ref) && Intrinsics.areEqual(this.ctaText, videoContentData.ctaText) && Intrinsics.areEqual(this.ctaDeeplink, videoContentData.ctaDeeplink) && Intrinsics.areEqual(this.videoURL, videoContentData.videoURL) && Intrinsics.areEqual(this.imageURL, videoContentData.imageURL) && Intrinsics.areEqual(this.gifLoopCount, videoContentData.gifLoopCount) && Intrinsics.areEqual(this.fill, videoContentData.fill) && Intrinsics.areEqual(this.volumeUnmuted, videoContentData.volumeUnmuted) && Intrinsics.areEqual(this.campaignCode, videoContentData.campaignCode) && Intrinsics.areEqual(this.initialHideInfoWindowDelay, videoContentData.initialHideInfoWindowDelay) && Intrinsics.areEqual(this.chapterBreaks, videoContentData.chapterBreaks) && Intrinsics.areEqual(this.additionalCtas, videoContentData.additionalCtas) && this.enableCapture == videoContentData.enableCapture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ref;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaDeeplink;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.videoURL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.imageURL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.gifLoopCount;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.fill;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.volumeUnmuted;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.campaignCode;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l = this.initialHideInfoWindowDelay;
        int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
        List<Float> list = this.chapterBreaks;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        List<Cta> list2 = this.additionalCtas;
        int iHashCode14 = (iHashCode13 + (list2 != null ? list2.hashCode() : 0)) * 31;
        boolean z = this.enableCapture;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode14 + r3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VideoContentData(title=");
        sb.append(this.title).append(", subtitle=").append(this.subtitle).append(", ref=").append(this.ref).append(", ctaText=").append(this.ctaText).append(", ctaDeeplink=").append(this.ctaDeeplink).append(", videoURL=").append(this.videoURL).append(", imageURL=").append(this.imageURL).append(", gifLoopCount=").append(this.gifLoopCount).append(", fill=").append(this.fill).append(", volumeUnmuted=").append(this.volumeUnmuted).append(", campaignCode=").append(this.campaignCode).append(", initialHideInfoWindowDelay=");
        sb.append(this.initialHideInfoWindowDelay).append(", chapterBreaks=").append(this.chapterBreaks).append(", additionalCtas=").append(this.additionalCtas).append(", enableCapture=").append(this.enableCapture).append(')');
        return sb.toString();
    }

    public VideoContentData(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Boolean bool, Boolean bool2, String str8, Long l, List<Float> list, List<Cta> list2, boolean z) {
        this.title = str;
        this.subtitle = str2;
        this.ref = str3;
        this.ctaText = str4;
        this.ctaDeeplink = str5;
        this.videoURL = str6;
        this.imageURL = str7;
        this.gifLoopCount = num;
        this.fill = bool;
        this.volumeUnmuted = bool2;
        this.campaignCode = str8;
        this.initialHideInfoWindowDelay = l;
        this.chapterBreaks = list;
        this.additionalCtas = list2;
        this.enableCapture = z;
    }

    public /* synthetic */ VideoContentData(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Boolean bool, Boolean bool2, String str8, Long l, List list, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, num, bool, bool2, str8, l, list, list2, (i & 16384) != 0 ? false : z);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getRef() {
        return this.ref;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public final String getVideoURL() {
        return this.videoURL;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final Integer getGifLoopCount() {
        return this.gifLoopCount;
    }

    public final Boolean getFill() {
        return this.fill;
    }

    public final Boolean getVolumeUnmuted() {
        return this.volumeUnmuted;
    }

    public final String getCampaignCode() {
        return this.campaignCode;
    }

    public final Long getInitialHideInfoWindowDelay() {
        return this.initialHideInfoWindowDelay;
    }

    public final List<Float> getChapterBreaks() {
        return this.chapterBreaks;
    }

    public final List<Cta> getAdditionalCtas() {
        return this.additionalCtas;
    }

    public final boolean getEnableCapture() {
        return this.enableCapture;
    }
}
