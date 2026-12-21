package com.disney.wdpro.support.video;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoContentData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010#\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u0004R\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u0017\u00105\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/video/VideoContentData;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "subtitle", "getSubtitle", "ref", "getRef", "ctaText", "getCtaText", "ctaDeeplink", "getCtaDeeplink", "videoURL", "getVideoURL", "imageURL", "getImageURL", "gifLoopCount", "Ljava/lang/Integer;", "getGifLoopCount", "()Ljava/lang/Integer;", "fill", "Ljava/lang/Boolean;", "getFill", "()Ljava/lang/Boolean;", "volumeUnmuted", "getVolumeUnmuted", "campaignCode", "getCampaignCode", "", "initialHideInfoWindowDelay", "Ljava/lang/Long;", "getInitialHideInfoWindowDelay", "()Ljava/lang/Long;", "", "", "chapterBreaks", "Ljava/util/List;", "getChapterBreaks", "()Ljava/util/List;", "Lcom/disney/wdpro/support/video/Cta;", "additionalCtas", "getAdditionalCtas", "enableCapture", "Z", "getEnableCapture", "()Z", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
        return "VideoContentData(title=" + this.title + ", subtitle=" + this.subtitle + ", ref=" + this.ref + ", ctaText=" + this.ctaText + ", ctaDeeplink=" + this.ctaDeeplink + ", videoURL=" + this.videoURL + ", imageURL=" + this.imageURL + ", gifLoopCount=" + this.gifLoopCount + ", fill=" + this.fill + ", volumeUnmuted=" + this.volumeUnmuted + ", campaignCode=" + this.campaignCode + ", initialHideInfoWindowDelay=" + this.initialHideInfoWindowDelay + ", chapterBreaks=" + this.chapterBreaks + ", additionalCtas=" + this.additionalCtas + ", enableCapture=" + this.enableCapture + ")";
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

    public final List<Cta> getAdditionalCtas() {
        return this.additionalCtas;
    }

    public final boolean getEnableCapture() {
        return this.enableCapture;
    }
}
