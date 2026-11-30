package com.disney.wdpro.support.video;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.video.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010#\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u0004R\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u0017\u00105\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/video/b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", CBSpecialEventsConstants.TITLE, "Ljava/lang/String;", "k", "subtitle", "j", "ref", "i", "ctaText", "d", "ctaDeeplink", "c", "videoURL", "l", "imageURL", "h", "gifLoopCount", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "fill", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "volumeUnmuted", "m", "campaignCode", "b", "", "initialHideInfoWindowDelay", "Ljava/lang/Long;", "getInitialHideInfoWindowDelay", "()Ljava/lang/Long;", "", "", "chapterBreaks", "Ljava/util/List;", "getChapterBreaks", "()Ljava/util/List;", "Lcom/disney/wdpro/support/video/a;", "additionalCtas", "a", "enableCapture", "Z", "e", "()Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoContentData {
    public static final int $stable = 8;

    @Nullable
    private final List<Cta> additionalCtas;

    @Nullable
    private final String campaignCode;

    @Nullable
    private final List<Float> chapterBreaks;

    @Nullable
    private final String ctaDeeplink;

    @Nullable
    private final String ctaText;
    private final boolean enableCapture;

    @Nullable
    private final Boolean fill;

    @Nullable
    private final Integer gifLoopCount;

    @Nullable
    private final String imageURL;

    @Nullable
    private final Long initialHideInfoWindowDelay;

    @Nullable
    private final String ref;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Nullable
    private final String videoURL;

    @Nullable
    private final Boolean volumeUnmuted;

    @Nullable
    public final List<Cta> a() {
        return this.additionalCtas;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCampaignCode() {
        return this.campaignCode;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getEnableCapture() {
        return this.enableCapture;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoContentData)) {
            return false;
        }
        VideoContentData videoContentData = (VideoContentData) other;
        return Intrinsics.areEqual(this.title, videoContentData.title) && Intrinsics.areEqual(this.subtitle, videoContentData.subtitle) && Intrinsics.areEqual(this.ref, videoContentData.ref) && Intrinsics.areEqual(this.ctaText, videoContentData.ctaText) && Intrinsics.areEqual(this.ctaDeeplink, videoContentData.ctaDeeplink) && Intrinsics.areEqual(this.videoURL, videoContentData.videoURL) && Intrinsics.areEqual(this.imageURL, videoContentData.imageURL) && Intrinsics.areEqual(this.gifLoopCount, videoContentData.gifLoopCount) && Intrinsics.areEqual(this.fill, videoContentData.fill) && Intrinsics.areEqual(this.volumeUnmuted, videoContentData.volumeUnmuted) && Intrinsics.areEqual(this.campaignCode, videoContentData.campaignCode) && Intrinsics.areEqual(this.initialHideInfoWindowDelay, videoContentData.initialHideInfoWindowDelay) && Intrinsics.areEqual(this.chapterBreaks, videoContentData.chapterBreaks) && Intrinsics.areEqual(this.additionalCtas, videoContentData.additionalCtas) && this.enableCapture == videoContentData.enableCapture;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getFill() {
        return this.fill;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getGifLoopCount() {
        return this.gifLoopCount;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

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
        return ((iHashCode13 + (list2 != null ? list2.hashCode() : 0)) * 31) + Boolean.hashCode(this.enableCapture);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getVideoURL() {
        return this.videoURL;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getVolumeUnmuted() {
        return this.volumeUnmuted;
    }

    @NotNull
    public String toString() {
        return "VideoContentData(title=" + this.title + ", subtitle=" + this.subtitle + ", ref=" + this.ref + ", ctaText=" + this.ctaText + ", ctaDeeplink=" + this.ctaDeeplink + ", videoURL=" + this.videoURL + ", imageURL=" + this.imageURL + ", gifLoopCount=" + this.gifLoopCount + ", fill=" + this.fill + ", volumeUnmuted=" + this.volumeUnmuted + ", campaignCode=" + this.campaignCode + ", initialHideInfoWindowDelay=" + this.initialHideInfoWindowDelay + ", chapterBreaks=" + this.chapterBreaks + ", additionalCtas=" + this.additionalCtas + ", enableCapture=" + this.enableCapture + ")";
    }
}
