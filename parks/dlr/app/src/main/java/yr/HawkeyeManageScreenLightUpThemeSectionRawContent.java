package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lyr/e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "e", "titleAccessibility", "f", "subtitle", "c", "subtitleAccessibility", "d", "ctaText", "a", "ctaTextAccessibility", "b", "assetId", "getAssetId", "Lyr/e$a;", "ctaLinkPage", "Lyr/e$a;", "getCtaLinkPage", "()Lyr/e$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManageScreenLightUpThemeSectionRawContent {

    @Nullable
    private final String assetId;

    @Nullable
    private final LightUpThemeCtaLinkScreenRawContent ctaLinkPage;

    @Nullable
    private final String ctaText;

    @Nullable
    private final String ctaTextAccessibility;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String subtitleAccessibility;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    /* JADX INFO: renamed from: yr.e$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u0004R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u0004R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u0004R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u0004¨\u0006+"}, d2 = {"Lyr/e$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "titleAccessibility", "getTitleAccessibility", "subtitle", "getSubtitle", "subtitleAccessibility", "getSubtitleAccessibility", "updatingText", "getUpdatingText", "updatingTextAccessibility", "getUpdatingTextAccessibility", "updateSuccessText", "getUpdateSuccessText", "updateSuccessTextAccessibility", "getUpdateSuccessTextAccessibility", "updateSuccessAssetId", "getUpdateSuccessAssetId", "updateFailTitle", "getUpdateFailTitle", "updateFailTitleAccessibility", "getUpdateFailTitleAccessibility", "updateFailDescription", "getUpdateFailDescription", "updateFailDescriptionAccessibility", "getUpdateFailDescriptionAccessibility", "ctaText", "getCtaText", "ctaTextAccessibility", "getCtaTextAccessibility", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LightUpThemeCtaLinkScreenRawContent {

        @Nullable
        private final String ctaText;

        @Nullable
        private final String ctaTextAccessibility;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        private final String updateFailDescription;

        @Nullable
        private final String updateFailDescriptionAccessibility;

        @Nullable
        private final String updateFailTitle;

        @Nullable
        private final String updateFailTitleAccessibility;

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

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightUpThemeCtaLinkScreenRawContent)) {
                return false;
            }
            LightUpThemeCtaLinkScreenRawContent lightUpThemeCtaLinkScreenRawContent = (LightUpThemeCtaLinkScreenRawContent) other;
            return Intrinsics.areEqual(this.title, lightUpThemeCtaLinkScreenRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, lightUpThemeCtaLinkScreenRawContent.titleAccessibility) && Intrinsics.areEqual(this.subtitle, lightUpThemeCtaLinkScreenRawContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, lightUpThemeCtaLinkScreenRawContent.subtitleAccessibility) && Intrinsics.areEqual(this.updatingText, lightUpThemeCtaLinkScreenRawContent.updatingText) && Intrinsics.areEqual(this.updatingTextAccessibility, lightUpThemeCtaLinkScreenRawContent.updatingTextAccessibility) && Intrinsics.areEqual(this.updateSuccessText, lightUpThemeCtaLinkScreenRawContent.updateSuccessText) && Intrinsics.areEqual(this.updateSuccessTextAccessibility, lightUpThemeCtaLinkScreenRawContent.updateSuccessTextAccessibility) && Intrinsics.areEqual(this.updateSuccessAssetId, lightUpThemeCtaLinkScreenRawContent.updateSuccessAssetId) && Intrinsics.areEqual(this.updateFailTitle, lightUpThemeCtaLinkScreenRawContent.updateFailTitle) && Intrinsics.areEqual(this.updateFailTitleAccessibility, lightUpThemeCtaLinkScreenRawContent.updateFailTitleAccessibility) && Intrinsics.areEqual(this.updateFailDescription, lightUpThemeCtaLinkScreenRawContent.updateFailDescription) && Intrinsics.areEqual(this.updateFailDescriptionAccessibility, lightUpThemeCtaLinkScreenRawContent.updateFailDescriptionAccessibility) && Intrinsics.areEqual(this.ctaText, lightUpThemeCtaLinkScreenRawContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, lightUpThemeCtaLinkScreenRawContent.ctaTextAccessibility);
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
            String str10 = this.updateFailTitle;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.updateFailTitleAccessibility;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.updateFailDescription;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.updateFailDescriptionAccessibility;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.ctaText;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.ctaTextAccessibility;
            return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LightUpThemeCtaLinkScreenRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", updatingText=" + this.updatingText + ", updatingTextAccessibility=" + this.updatingTextAccessibility + ", updateSuccessText=" + this.updateSuccessText + ", updateSuccessTextAccessibility=" + this.updateSuccessTextAccessibility + ", updateSuccessAssetId=" + this.updateSuccessAssetId + ", updateFailTitle=" + this.updateFailTitle + ", updateFailTitleAccessibility=" + this.updateFailTitleAccessibility + ", updateFailDescription=" + this.updateFailDescription + ", updateFailDescriptionAccessibility=" + this.updateFailDescriptionAccessibility + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaTextAccessibility() {
        return this.ctaTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubtitleAccessibility() {
        return this.subtitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeManageScreenLightUpThemeSectionRawContent)) {
            return false;
        }
        HawkeyeManageScreenLightUpThemeSectionRawContent hawkeyeManageScreenLightUpThemeSectionRawContent = (HawkeyeManageScreenLightUpThemeSectionRawContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeManageScreenLightUpThemeSectionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeManageScreenLightUpThemeSectionRawContent.titleAccessibility) && Intrinsics.areEqual(this.subtitle, hawkeyeManageScreenLightUpThemeSectionRawContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, hawkeyeManageScreenLightUpThemeSectionRawContent.subtitleAccessibility) && Intrinsics.areEqual(this.ctaText, hawkeyeManageScreenLightUpThemeSectionRawContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, hawkeyeManageScreenLightUpThemeSectionRawContent.ctaTextAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeManageScreenLightUpThemeSectionRawContent.assetId) && Intrinsics.areEqual(this.ctaLinkPage, hawkeyeManageScreenLightUpThemeSectionRawContent.ctaLinkPage);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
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
        String str5 = this.ctaText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ctaTextAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.assetId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        LightUpThemeCtaLinkScreenRawContent lightUpThemeCtaLinkScreenRawContent = this.ctaLinkPage;
        return iHashCode7 + (lightUpThemeCtaLinkScreenRawContent != null ? lightUpThemeCtaLinkScreenRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeManageScreenLightUpThemeSectionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", assetId=" + this.assetId + ", ctaLinkPage=" + this.ctaLinkPage + ")";
    }
}
