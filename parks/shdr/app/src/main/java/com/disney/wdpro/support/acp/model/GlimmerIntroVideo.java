package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerIntroVideo;", "Ljava/io/Serializable;", ParkLibAnalyticsConstants.SKIP, "", "networkError", "introVideoLandingPopupText", "introVideoLandingHaveStar", "introVideoLandingLearnMore", "introVideoLandingText", "introVideoLandingPopupImage", "introVideoLandingPopupClickBlank", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSkip", "()Ljava/lang/String;", "getNetworkError", "getIntroVideoLandingPopupText", "getIntroVideoLandingHaveStar", "getIntroVideoLandingLearnMore", "getIntroVideoLandingText", "getIntroVideoLandingPopupImage", "getIntroVideoLandingPopupClickBlank", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerIntroVideo implements Serializable {

    @SerializedName("glimmerIntroVideoLandingHaveStar")
    private final String introVideoLandingHaveStar;

    @SerializedName("glimmerIntroVideoLandingLearnMore")
    private final String introVideoLandingLearnMore;

    @SerializedName("glimmerIntroVideoLandingPopupClickBlank")
    private final String introVideoLandingPopupClickBlank;

    @SerializedName("glimmerIntroVideoLandingPopupImage")
    private final String introVideoLandingPopupImage;

    @SerializedName("glimmerIntroVideoLandingPopupText")
    private final String introVideoLandingPopupText;

    @SerializedName("glimmerIntroVideoLandingText")
    private final String introVideoLandingText;

    @SerializedName("glimmerIntroVideoNetworkError")
    private final String networkError;

    @SerializedName("glimmerIntroVideoSkip")
    private final String skip;

    public GlimmerIntroVideo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public GlimmerIntroVideo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.skip = str;
        this.networkError = str2;
        this.introVideoLandingPopupText = str3;
        this.introVideoLandingHaveStar = str4;
        this.introVideoLandingLearnMore = str5;
        this.introVideoLandingText = str6;
        this.introVideoLandingPopupImage = str7;
        this.introVideoLandingPopupClickBlank = str8;
    }

    public /* synthetic */ GlimmerIntroVideo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8);
    }

    public static /* synthetic */ GlimmerIntroVideo copy$default(GlimmerIntroVideo glimmerIntroVideo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerIntroVideo.skip;
        }
        if ((i & 2) != 0) {
            str2 = glimmerIntroVideo.networkError;
        }
        if ((i & 4) != 0) {
            str3 = glimmerIntroVideo.introVideoLandingPopupText;
        }
        if ((i & 8) != 0) {
            str4 = glimmerIntroVideo.introVideoLandingHaveStar;
        }
        if ((i & 16) != 0) {
            str5 = glimmerIntroVideo.introVideoLandingLearnMore;
        }
        if ((i & 32) != 0) {
            str6 = glimmerIntroVideo.introVideoLandingText;
        }
        if ((i & 64) != 0) {
            str7 = glimmerIntroVideo.introVideoLandingPopupImage;
        }
        if ((i & 128) != 0) {
            str8 = glimmerIntroVideo.introVideoLandingPopupClickBlank;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return glimmerIntroVideo.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSkip() {
        return this.skip;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNetworkError() {
        return this.networkError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIntroVideoLandingPopupText() {
        return this.introVideoLandingPopupText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIntroVideoLandingHaveStar() {
        return this.introVideoLandingHaveStar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIntroVideoLandingLearnMore() {
        return this.introVideoLandingLearnMore;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIntroVideoLandingText() {
        return this.introVideoLandingText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIntroVideoLandingPopupImage() {
        return this.introVideoLandingPopupImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIntroVideoLandingPopupClickBlank() {
        return this.introVideoLandingPopupClickBlank;
    }

    public final GlimmerIntroVideo copy(String skip, String networkError, String introVideoLandingPopupText, String introVideoLandingHaveStar, String introVideoLandingLearnMore, String introVideoLandingText, String introVideoLandingPopupImage, String introVideoLandingPopupClickBlank) {
        return new GlimmerIntroVideo(skip, networkError, introVideoLandingPopupText, introVideoLandingHaveStar, introVideoLandingLearnMore, introVideoLandingText, introVideoLandingPopupImage, introVideoLandingPopupClickBlank);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerIntroVideo)) {
            return false;
        }
        GlimmerIntroVideo glimmerIntroVideo = (GlimmerIntroVideo) other;
        return Intrinsics.areEqual(this.skip, glimmerIntroVideo.skip) && Intrinsics.areEqual(this.networkError, glimmerIntroVideo.networkError) && Intrinsics.areEqual(this.introVideoLandingPopupText, glimmerIntroVideo.introVideoLandingPopupText) && Intrinsics.areEqual(this.introVideoLandingHaveStar, glimmerIntroVideo.introVideoLandingHaveStar) && Intrinsics.areEqual(this.introVideoLandingLearnMore, glimmerIntroVideo.introVideoLandingLearnMore) && Intrinsics.areEqual(this.introVideoLandingText, glimmerIntroVideo.introVideoLandingText) && Intrinsics.areEqual(this.introVideoLandingPopupImage, glimmerIntroVideo.introVideoLandingPopupImage) && Intrinsics.areEqual(this.introVideoLandingPopupClickBlank, glimmerIntroVideo.introVideoLandingPopupClickBlank);
    }

    public final String getIntroVideoLandingHaveStar() {
        return this.introVideoLandingHaveStar;
    }

    public final String getIntroVideoLandingLearnMore() {
        return this.introVideoLandingLearnMore;
    }

    public final String getIntroVideoLandingPopupClickBlank() {
        return this.introVideoLandingPopupClickBlank;
    }

    public final String getIntroVideoLandingPopupImage() {
        return this.introVideoLandingPopupImage;
    }

    public final String getIntroVideoLandingPopupText() {
        return this.introVideoLandingPopupText;
    }

    public final String getIntroVideoLandingText() {
        return this.introVideoLandingText;
    }

    public final String getNetworkError() {
        return this.networkError;
    }

    public final String getSkip() {
        return this.skip;
    }

    public int hashCode() {
        String str = this.skip;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.networkError;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.introVideoLandingPopupText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.introVideoLandingHaveStar;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.introVideoLandingLearnMore;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.introVideoLandingText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.introVideoLandingPopupImage;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.introVideoLandingPopupClickBlank;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerIntroVideo(skip=" + this.skip + ", networkError=" + this.networkError + ", introVideoLandingPopupText=" + this.introVideoLandingPopupText + ", introVideoLandingHaveStar=" + this.introVideoLandingHaveStar + ", introVideoLandingLearnMore=" + this.introVideoLandingLearnMore + ", introVideoLandingText=" + this.introVideoLandingText + ", introVideoLandingPopupImage=" + this.introVideoLandingPopupImage + ", introVideoLandingPopupClickBlank=" + this.introVideoLandingPopupClickBlank + ")";
    }
}
