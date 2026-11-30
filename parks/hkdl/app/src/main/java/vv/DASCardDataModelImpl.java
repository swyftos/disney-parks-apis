package vv;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vv.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b.\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b/\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b0\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b2\u0010\u001cR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b3\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b4\u0010\u001cR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b5\u0010\u001cR\u001a\u0010\u0013\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b6\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u00107\u001a\u0004\b8\u00109R(\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b=\u0010\u001c¨\u0006>"}, d2 = {"Lvv/a;", "Ll10/a;", "", "badgeIcon", "contextText", "contextAccessibility", "headlineText", "headlineAccessibility", "thumbnailUrl", "Lw40/e;", "thumbnailType", "supportingText", "supportingTextAccessibility", "highlightText", "highlightTextAccessibility", "footnoteText", "footnoteAccessibility", "cardAccessibility", "deeplink", "cardID", "", "darkMode", "", "moduleCtaAnalytics", "analyticsListValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lw40/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "r", "j", "m", "g", "o", "c", "Lw40/e;", "q", "()Lw40/e;", "f", "h", "k", "e", "d", "i", "getCardAccessibility", "p", "b", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "Ljava/util/Map;", "n", "()Ljava/util/Map;", "l", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DASCardDataModelImpl implements l10.a {
    private final String analyticsListValue;
    private final String badgeIcon;
    private final String cardAccessibility;
    private final String cardID;
    private final String contextAccessibility;
    private final String contextText;
    private final Boolean darkMode;
    private final String deeplink;
    private final String footnoteAccessibility;
    private final String footnoteText;
    private final String headlineAccessibility;
    private final String headlineText;
    private final String highlightText;
    private final String highlightTextAccessibility;
    private final Map<String, String> moduleCtaAnalytics;
    private final String supportingText;
    private final String supportingTextAccessibility;
    private final w40.e thumbnailType;
    private final String thumbnailUrl;

    public DASCardDataModelImpl(String str, String str2, String str3, String str4, String str5, String str6, w40.e eVar, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Boolean bool, Map<String, String> map, String str16) {
        Intrinsics.checkNotNullParameter(str15, "cardID");
        this.badgeIcon = str;
        this.contextText = str2;
        this.contextAccessibility = str3;
        this.headlineText = str4;
        this.headlineAccessibility = str5;
        this.thumbnailUrl = str6;
        this.thumbnailType = eVar;
        this.supportingText = str7;
        this.supportingTextAccessibility = str8;
        this.highlightText = str9;
        this.highlightTextAccessibility = str10;
        this.footnoteText = str11;
        this.footnoteAccessibility = str12;
        this.cardAccessibility = str13;
        this.deeplink = str14;
        this.cardID = str15;
        this.darkMode = bool;
        this.moduleCtaAnalytics = map;
        this.analyticsListValue = str16;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public Boolean getDarkMode() {
        return this.darkMode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getCardID() {
        return this.cardID;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getFootnoteText() {
        return this.footnoteText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getHighlightTextAccessibility() {
        return this.highlightTextAccessibility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DASCardDataModelImpl)) {
            return false;
        }
        DASCardDataModelImpl dASCardDataModelImpl = (DASCardDataModelImpl) other;
        return Intrinsics.areEqual(this.badgeIcon, dASCardDataModelImpl.badgeIcon) && Intrinsics.areEqual(this.contextText, dASCardDataModelImpl.contextText) && Intrinsics.areEqual(this.contextAccessibility, dASCardDataModelImpl.contextAccessibility) && Intrinsics.areEqual(this.headlineText, dASCardDataModelImpl.headlineText) && Intrinsics.areEqual(this.headlineAccessibility, dASCardDataModelImpl.headlineAccessibility) && Intrinsics.areEqual(this.thumbnailUrl, dASCardDataModelImpl.thumbnailUrl) && this.thumbnailType == dASCardDataModelImpl.thumbnailType && Intrinsics.areEqual(this.supportingText, dASCardDataModelImpl.supportingText) && Intrinsics.areEqual(this.supportingTextAccessibility, dASCardDataModelImpl.supportingTextAccessibility) && Intrinsics.areEqual(this.highlightText, dASCardDataModelImpl.highlightText) && Intrinsics.areEqual(this.highlightTextAccessibility, dASCardDataModelImpl.highlightTextAccessibility) && Intrinsics.areEqual(this.footnoteText, dASCardDataModelImpl.footnoteText) && Intrinsics.areEqual(this.footnoteAccessibility, dASCardDataModelImpl.footnoteAccessibility) && Intrinsics.areEqual(this.cardAccessibility, dASCardDataModelImpl.cardAccessibility) && Intrinsics.areEqual(this.deeplink, dASCardDataModelImpl.deeplink) && Intrinsics.areEqual(this.cardID, dASCardDataModelImpl.cardID) && Intrinsics.areEqual(this.darkMode, dASCardDataModelImpl.darkMode) && Intrinsics.areEqual(this.moduleCtaAnalytics, dASCardDataModelImpl.moduleCtaAnalytics) && Intrinsics.areEqual(this.analyticsListValue, dASCardDataModelImpl.analyticsListValue);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getSupportingText() {
        return this.supportingText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public String getHeadlineText() {
        return this.headlineText;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public String getSupportingTextAccessibility() {
        return this.supportingTextAccessibility;
    }

    public int hashCode() {
        String str = this.badgeIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contextText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contextAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headlineText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.headlineAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.thumbnailUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        w40.e eVar = this.thumbnailType;
        int iHashCode7 = (iHashCode6 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str7 = this.supportingText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.supportingTextAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.highlightText;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.highlightTextAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.footnoteText;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.footnoteAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.cardAccessibility;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.deeplink;
        int iHashCode15 = (((iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31) + this.cardID.hashCode()) * 31;
        Boolean bool = this.darkMode;
        int iHashCode16 = (iHashCode15 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.moduleCtaAnalytics;
        int iHashCode17 = (iHashCode16 + (map == null ? 0 : map.hashCode())) * 31;
        String str15 = this.analyticsListValue;
        return iHashCode17 + (str15 != null ? str15.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getFootnoteAccessibility() {
        return this.footnoteAccessibility;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getContextText() {
        return this.contextText;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getHighlightText() {
        return this.highlightText;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getContextAccessibility() {
        return this.contextAccessibility;
    }

    public Map<String, String> n() {
        return this.moduleCtaAnalytics;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public String getHeadlineAccessibility() {
        return this.headlineAccessibility;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public w40.e getThumbnailType() {
        return this.thumbnailType;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getBadgeIcon() {
        return this.badgeIcon;
    }

    public String toString() {
        return "DASCardDataModelImpl(badgeIcon=" + this.badgeIcon + ", contextText=" + this.contextText + ", contextAccessibility=" + this.contextAccessibility + ", headlineText=" + this.headlineText + ", headlineAccessibility=" + this.headlineAccessibility + ", thumbnailUrl=" + this.thumbnailUrl + ", thumbnailType=" + this.thumbnailType + ", supportingText=" + this.supportingText + ", supportingTextAccessibility=" + this.supportingTextAccessibility + ", highlightText=" + this.highlightText + ", highlightTextAccessibility=" + this.highlightTextAccessibility + ", footnoteText=" + this.footnoteText + ", footnoteAccessibility=" + this.footnoteAccessibility + ", cardAccessibility=" + this.cardAccessibility + ", deeplink=" + this.deeplink + ", cardID=" + this.cardID + ", darkMode=" + this.darkMode + ", moduleCtaAnalytics=" + this.moduleCtaAnalytics + ", analyticsListValue=" + this.analyticsListValue + ")";
    }
}
