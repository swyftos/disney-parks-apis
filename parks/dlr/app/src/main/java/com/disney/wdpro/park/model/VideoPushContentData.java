package com.disney.wdpro.park.model;

import com.disney.wdpro.park.analytics.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003Jt\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/park/model/VideoPushContentData;", "", "title", "", "subtitle", "ctaText", "ctaDeeplink", "videoURL", a.CAMPAIGN_CODE, "initialHideInfoWindowDelay", "", "chapterBreaks", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCtaText", "getCtaDeeplink", "getVideoURL", "getCampaignCode", "getInitialHideInfoWindowDelay", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getChapterBreaks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)Lcom/disney/wdpro/park/model/VideoPushContentData;", "equals", "", "other", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoPushContentData {
    public static final int $stable = 8;

    @Nullable
    private final String campaignCode;

    @Nullable
    private final List<Double> chapterBreaks;

    @Nullable
    private final String ctaDeeplink;

    @Nullable
    private final String ctaText;

    @Nullable
    private final Long initialHideInfoWindowDelay;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Nullable
    private final String videoURL;

    public VideoPushContentData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Long l, @Nullable List<Double> list) {
        this.title = str;
        this.subtitle = str2;
        this.ctaText = str3;
        this.ctaDeeplink = str4;
        this.videoURL = str5;
        this.campaignCode = str6;
        this.initialHideInfoWindowDelay = l;
        this.chapterBreaks = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoPushContentData copy$default(VideoPushContentData videoPushContentData, String str, String str2, String str3, String str4, String str5, String str6, Long l, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoPushContentData.title;
        }
        if ((i & 2) != 0) {
            str2 = videoPushContentData.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = videoPushContentData.ctaText;
        }
        if ((i & 8) != 0) {
            str4 = videoPushContentData.ctaDeeplink;
        }
        if ((i & 16) != 0) {
            str5 = videoPushContentData.videoURL;
        }
        if ((i & 32) != 0) {
            str6 = videoPushContentData.campaignCode;
        }
        if ((i & 64) != 0) {
            l = videoPushContentData.initialHideInfoWindowDelay;
        }
        if ((i & 128) != 0) {
            list = videoPushContentData.chapterBreaks;
        }
        Long l2 = l;
        List list2 = list;
        String str7 = str5;
        String str8 = str6;
        return videoPushContentData.copy(str, str2, str3, str4, str7, str8, l2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVideoURL() {
        return this.videoURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCampaignCode() {
        return this.campaignCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getInitialHideInfoWindowDelay() {
        return this.initialHideInfoWindowDelay;
    }

    @Nullable
    public final List<Double> component8() {
        return this.chapterBreaks;
    }

    @NotNull
    public final VideoPushContentData copy(@Nullable String title, @Nullable String subtitle, @Nullable String ctaText, @Nullable String ctaDeeplink, @Nullable String videoURL, @Nullable String campaignCode, @Nullable Long initialHideInfoWindowDelay, @Nullable List<Double> chapterBreaks) {
        return new VideoPushContentData(title, subtitle, ctaText, ctaDeeplink, videoURL, campaignCode, initialHideInfoWindowDelay, chapterBreaks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPushContentData)) {
            return false;
        }
        VideoPushContentData videoPushContentData = (VideoPushContentData) other;
        return Intrinsics.areEqual(this.title, videoPushContentData.title) && Intrinsics.areEqual(this.subtitle, videoPushContentData.subtitle) && Intrinsics.areEqual(this.ctaText, videoPushContentData.ctaText) && Intrinsics.areEqual(this.ctaDeeplink, videoPushContentData.ctaDeeplink) && Intrinsics.areEqual(this.videoURL, videoPushContentData.videoURL) && Intrinsics.areEqual(this.campaignCode, videoPushContentData.campaignCode) && Intrinsics.areEqual(this.initialHideInfoWindowDelay, videoPushContentData.initialHideInfoWindowDelay) && Intrinsics.areEqual(this.chapterBreaks, videoPushContentData.chapterBreaks);
    }

    @Nullable
    public final String getCampaignCode() {
        return this.campaignCode;
    }

    @Nullable
    public final List<Double> getChapterBreaks() {
        return this.chapterBreaks;
    }

    @Nullable
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    @Nullable
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public final Long getInitialHideInfoWindowDelay() {
        return this.initialHideInfoWindowDelay;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getVideoURL() {
        return this.videoURL;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaDeeplink;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoURL;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.campaignCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.initialHideInfoWindowDelay;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        List<Double> list = this.chapterBreaks;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoPushContentData(title=" + this.title + ", subtitle=" + this.subtitle + ", ctaText=" + this.ctaText + ", ctaDeeplink=" + this.ctaDeeplink + ", videoURL=" + this.videoURL + ", campaignCode=" + this.campaignCode + ", initialHideInfoWindowDelay=" + this.initialHideInfoWindowDelay + ", chapterBreaks=" + this.chapterBreaks + ")";
    }
}
