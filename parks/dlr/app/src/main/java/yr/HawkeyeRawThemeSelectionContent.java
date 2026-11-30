package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.a0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010(\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'¨\u0006*"}, d2 = {"Lyr/a0;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "g", "titleAccessibility", "h", "subtitle", "e", "subtitleAccessibility", "f", "updatingText", "l", "updatingTextAccessibility", "m", "updateSuccessText", "j", "updateSuccessTextAccessibility", "k", "updateSuccessAssetId", "i", "ctaText", "b", "ctaTextAccessibility", "c", "Lyr/k;", "fetchingError", "Lyr/k;", "d", "()Lyr/k;", "bandUpdateError", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawThemeSelectionContent {

    @Nullable
    private final HawkeyeRawBannerError bandUpdateError;

    @Nullable
    private final String ctaText;

    @Nullable
    private final String ctaTextAccessibility;

    @Nullable
    private final HawkeyeRawBannerError fetchingError;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String subtitleAccessibility;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    private final String updateSuccessAssetId;

    @Nullable
    private final String updateSuccessText;

    @Nullable
    private final String updateSuccessTextAccessibility;

    @Nullable
    private final String updatingText;

    @Nullable
    private final String updatingTextAccessibility;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawBannerError getBandUpdateError() {
        return this.bandUpdateError;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCtaTextAccessibility() {
        return this.ctaTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawBannerError getFetchingError() {
        return this.fetchingError;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawThemeSelectionContent)) {
            return false;
        }
        HawkeyeRawThemeSelectionContent hawkeyeRawThemeSelectionContent = (HawkeyeRawThemeSelectionContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeRawThemeSelectionContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawThemeSelectionContent.titleAccessibility) && Intrinsics.areEqual(this.subtitle, hawkeyeRawThemeSelectionContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, hawkeyeRawThemeSelectionContent.subtitleAccessibility) && Intrinsics.areEqual(this.updatingText, hawkeyeRawThemeSelectionContent.updatingText) && Intrinsics.areEqual(this.updatingTextAccessibility, hawkeyeRawThemeSelectionContent.updatingTextAccessibility) && Intrinsics.areEqual(this.updateSuccessText, hawkeyeRawThemeSelectionContent.updateSuccessText) && Intrinsics.areEqual(this.updateSuccessTextAccessibility, hawkeyeRawThemeSelectionContent.updateSuccessTextAccessibility) && Intrinsics.areEqual(this.updateSuccessAssetId, hawkeyeRawThemeSelectionContent.updateSuccessAssetId) && Intrinsics.areEqual(this.ctaText, hawkeyeRawThemeSelectionContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, hawkeyeRawThemeSelectionContent.ctaTextAccessibility) && Intrinsics.areEqual(this.fetchingError, hawkeyeRawThemeSelectionContent.fetchingError) && Intrinsics.areEqual(this.bandUpdateError, hawkeyeRawThemeSelectionContent.bandUpdateError);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSubtitleAccessibility() {
        return this.subtitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.updatingText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.updatingTextAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.updateSuccessText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.updateSuccessTextAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.updateSuccessAssetId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ctaText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.ctaTextAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        HawkeyeRawBannerError hawkeyeRawBannerError = this.fetchingError;
        int iHashCode12 = (iHashCode11 + (hawkeyeRawBannerError == null ? 0 : hawkeyeRawBannerError.hashCode())) * 31;
        HawkeyeRawBannerError hawkeyeRawBannerError2 = this.bandUpdateError;
        return iHashCode12 + (hawkeyeRawBannerError2 != null ? hawkeyeRawBannerError2.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getUpdateSuccessAssetId() {
        return this.updateSuccessAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUpdateSuccessText() {
        return this.updateSuccessText;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUpdateSuccessTextAccessibility() {
        return this.updateSuccessTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUpdatingText() {
        return this.updatingText;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getUpdatingTextAccessibility() {
        return this.updatingTextAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawThemeSelectionContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", updatingText=" + this.updatingText + ", updatingTextAccessibility=" + this.updatingTextAccessibility + ", updateSuccessText=" + this.updateSuccessText + ", updateSuccessTextAccessibility=" + this.updateSuccessTextAccessibility + ", updateSuccessAssetId=" + this.updateSuccessAssetId + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", fetchingError=" + this.fetchingError + ", bandUpdateError=" + this.bandUpdateError + ")";
    }
}
