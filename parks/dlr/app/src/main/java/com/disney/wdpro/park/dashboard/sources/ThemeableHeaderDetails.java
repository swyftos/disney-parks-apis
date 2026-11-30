package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.sources.m0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b(\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b.\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b/\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b0\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b1\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b2\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b3\u0010\u001dR\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b:\u0010\u001dR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b;\u0010\u001dR$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010,\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010>R$\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010,\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010>R)\u0010\u0018\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010,\u001a\u0004\bD\u0010\u001d¨\u0006E"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/m0;", "", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "logoMedia", "centerImageMedia", "Lcom/disney/wdpro/support/dashboard/CTA;", "avatarCTA", "", "gradientColorStart", "gradientColorEnd", "contextualMessage", "greeting", "guestName", "noNameGreeting", "profileBackground", "", "analyticsListValue", "Lcom/disney/wdpro/support/flex/ColorUI;", "gradientColors", "gradientDirection", "contextMessageTextColor", "minAppVersion", "maxAppVersion", "Lkotlin/Pair;", "badgeImages", "contentId", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/flex/ColorUI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "l", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "c", "Lcom/disney/wdpro/support/dashboard/CTA;", "b", "()Lcom/disney/wdpro/support/dashboard/CTA;", "Ljava/lang/String;", "h", "g", "f", "k", "getGuestName", "getNoNameGreeting", "m", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/support/flex/ColorUI;", "i", "()Lcom/disney/wdpro/support/flex/ColorUI;", "j", "e", "getMinAppVersion", "setMinAppVersion", "(Ljava/lang/String;)V", "getMaxAppVersion", "setMaxAppVersion", "Lkotlin/Pair;", "getBadgeImages", "()Lkotlin/Pair;", "d", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ThemeableHeaderDetails {
    public static final int $stable = 8;

    @Nullable
    private final List<String> analyticsListValue;

    @Nullable
    private final CTA avatarCTA;

    @Nullable
    private final Pair<ImageDefinition, ImageDefinition> badgeImages;

    @Nullable
    private final ImageDefinition centerImageMedia;

    @Nullable
    private final String contentId;

    @Nullable
    private final String contextMessageTextColor;

    @Nullable
    private final String contextualMessage;

    @Nullable
    private final String gradientColorEnd;

    @Nullable
    private final String gradientColorStart;

    @Nullable
    private final ColorUI gradientColors;

    @Nullable
    private final String gradientDirection;

    @Nullable
    private final String greeting;

    @Nullable
    private final String guestName;

    @Nullable
    private final ImageDefinition logoMedia;

    @Nullable
    private String maxAppVersion;

    @Nullable
    private String minAppVersion;

    @Nullable
    private final String noNameGreeting;

    @Nullable
    private final String profileBackground;

    public ThemeableHeaderDetails(@Nullable ImageDefinition imageDefinition, @Nullable ImageDefinition imageDefinition2, @Nullable CTA cta, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<String> list, @Nullable ColorUI colorUI, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Pair<ImageDefinition, ImageDefinition> pair, @Nullable String str12) {
        this.logoMedia = imageDefinition;
        this.centerImageMedia = imageDefinition2;
        this.avatarCTA = cta;
        this.gradientColorStart = str;
        this.gradientColorEnd = str2;
        this.contextualMessage = str3;
        this.greeting = str4;
        this.guestName = str5;
        this.noNameGreeting = str6;
        this.profileBackground = str7;
        this.analyticsListValue = list;
        this.gradientColors = colorUI;
        this.gradientDirection = str8;
        this.contextMessageTextColor = str9;
        this.minAppVersion = str10;
        this.maxAppVersion = str11;
        this.badgeImages = pair;
        this.contentId = str12;
    }

    @Nullable
    public final List<String> a() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getAvatarCTA() {
        return this.avatarCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ImageDefinition getCenterImageMedia() {
        return this.centerImageMedia;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getContextMessageTextColor() {
        return this.contextMessageTextColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeableHeaderDetails)) {
            return false;
        }
        ThemeableHeaderDetails themeableHeaderDetails = (ThemeableHeaderDetails) other;
        return Intrinsics.areEqual(this.logoMedia, themeableHeaderDetails.logoMedia) && Intrinsics.areEqual(this.centerImageMedia, themeableHeaderDetails.centerImageMedia) && Intrinsics.areEqual(this.avatarCTA, themeableHeaderDetails.avatarCTA) && Intrinsics.areEqual(this.gradientColorStart, themeableHeaderDetails.gradientColorStart) && Intrinsics.areEqual(this.gradientColorEnd, themeableHeaderDetails.gradientColorEnd) && Intrinsics.areEqual(this.contextualMessage, themeableHeaderDetails.contextualMessage) && Intrinsics.areEqual(this.greeting, themeableHeaderDetails.greeting) && Intrinsics.areEqual(this.guestName, themeableHeaderDetails.guestName) && Intrinsics.areEqual(this.noNameGreeting, themeableHeaderDetails.noNameGreeting) && Intrinsics.areEqual(this.profileBackground, themeableHeaderDetails.profileBackground) && Intrinsics.areEqual(this.analyticsListValue, themeableHeaderDetails.analyticsListValue) && Intrinsics.areEqual(this.gradientColors, themeableHeaderDetails.gradientColors) && Intrinsics.areEqual(this.gradientDirection, themeableHeaderDetails.gradientDirection) && Intrinsics.areEqual(this.contextMessageTextColor, themeableHeaderDetails.contextMessageTextColor) && Intrinsics.areEqual(this.minAppVersion, themeableHeaderDetails.minAppVersion) && Intrinsics.areEqual(this.maxAppVersion, themeableHeaderDetails.maxAppVersion) && Intrinsics.areEqual(this.badgeImages, themeableHeaderDetails.badgeImages) && Intrinsics.areEqual(this.contentId, themeableHeaderDetails.contentId);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getContextualMessage() {
        return this.contextualMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGradientColorEnd() {
        return this.gradientColorEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getGradientColorStart() {
        return this.gradientColorStart;
    }

    public int hashCode() {
        ImageDefinition imageDefinition = this.logoMedia;
        int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
        ImageDefinition imageDefinition2 = this.centerImageMedia;
        int iHashCode2 = (iHashCode + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        CTA cta = this.avatarCTA;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.gradientColorStart;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gradientColorEnd;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contextualMessage;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.greeting;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.guestName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.noNameGreeting;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.profileBackground;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list = this.analyticsListValue;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        ColorUI colorUI = this.gradientColors;
        int iHashCode12 = (iHashCode11 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        String str8 = this.gradientDirection;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.contextMessageTextColor;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.minAppVersion;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.maxAppVersion;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Pair<ImageDefinition, ImageDefinition> pair = this.badgeImages;
        int iHashCode17 = (iHashCode16 + (pair == null ? 0 : pair.hashCode())) * 31;
        String str12 = this.contentId;
        return iHashCode17 + (str12 != null ? str12.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final ColorUI getGradientColors() {
        return this.gradientColors;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getGradientDirection() {
        return this.gradientDirection;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getGreeting() {
        return this.greeting;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final ImageDefinition getLogoMedia() {
        return this.logoMedia;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getProfileBackground() {
        return this.profileBackground;
    }

    @NotNull
    public String toString() {
        return "ThemeableHeaderDetails(logoMedia=" + this.logoMedia + ", centerImageMedia=" + this.centerImageMedia + ", avatarCTA=" + this.avatarCTA + ", gradientColorStart=" + this.gradientColorStart + ", gradientColorEnd=" + this.gradientColorEnd + ", contextualMessage=" + this.contextualMessage + ", greeting=" + this.greeting + ", guestName=" + this.guestName + ", noNameGreeting=" + this.noNameGreeting + ", profileBackground=" + this.profileBackground + ", analyticsListValue=" + this.analyticsListValue + ", gradientColors=" + this.gradientColors + ", gradientDirection=" + this.gradientDirection + ", contextMessageTextColor=" + this.contextMessageTextColor + ", minAppVersion=" + this.minAppVersion + ", maxAppVersion=" + this.maxAppVersion + ", badgeImages=" + this.badgeImages + ", contentId=" + this.contentId + ")";
    }

    public /* synthetic */ ThemeableHeaderDetails(ImageDefinition imageDefinition, ImageDefinition imageDefinition2, CTA cta, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, ColorUI colorUI, String str8, String str9, String str10, String str11, Pair pair, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : imageDefinition, (i & 2) != 0 ? null : imageDefinition2, (i & 4) != 0 ? null : cta, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : list, (i & 2048) != 0 ? null : colorUI, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : str10, (i & 32768) != 0 ? null : str11, (i & 65536) != 0 ? null : pair, (i & 131072) != 0 ? null : str12);
    }
}
