package yr;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.c0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u000eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lyr/c0;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "ctaText", "Ljava/lang/String;", "b", "ctaTextAccessibility", "c", "subtitle", "d", "subtitleAccessibility", "e", "title", "f", "titleAccessibility", "g", "assetId", "getAssetId", "Lyr/c0$a;", "ctaLinkPage", "Lyr/c0$a;", "a", "()Lyr/c0$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeSettingsRawContent {

    @Nullable
    private final String assetId;

    @Nullable
    private final SettingsCtaLinkScreenRawContent ctaLinkPage;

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

    /* JADX INFO: renamed from: yr.c0$a, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0019\u0010 \u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u0004¨\u0006&"}, d2 = {"Lyr/c0$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "closeCtaText", "Ljava/lang/String;", "b", "closeCtaTextAccessibility", "c", Breadcrumb.ERROR_DESCRIPTION_KEY, "d", "descriptionAccessibility", "e", "Lyr/c0$b;", "bandLightOption", "Lyr/c0$b;", "a", "()Lyr/c0$b;", "increasedGestureRecognitionOption", "f", "parkExperiencesOption", "g", "reduceBrightnessOption", "h", "vibrationOption", "k", "title", "i", "titleAccessibility", "j", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SettingsCtaLinkScreenRawContent {

        @Nullable
        private final SettingsOptionRawContent bandLightOption;

        @Nullable
        private final String closeCtaText;

        @Nullable
        private final String closeCtaTextAccessibility;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final SettingsOptionRawContent increasedGestureRecognitionOption;

        @Nullable
        private final SettingsOptionRawContent parkExperiencesOption;

        @Nullable
        private final SettingsOptionRawContent reduceBrightnessOption;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        private final SettingsOptionRawContent vibrationOption;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final SettingsOptionRawContent getBandLightOption() {
            return this.bandLightOption;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCloseCtaText() {
            return this.closeCtaText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCloseCtaTextAccessibility() {
            return this.closeCtaTextAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SettingsCtaLinkScreenRawContent)) {
                return false;
            }
            SettingsCtaLinkScreenRawContent settingsCtaLinkScreenRawContent = (SettingsCtaLinkScreenRawContent) other;
            return Intrinsics.areEqual(this.closeCtaText, settingsCtaLinkScreenRawContent.closeCtaText) && Intrinsics.areEqual(this.closeCtaTextAccessibility, settingsCtaLinkScreenRawContent.closeCtaTextAccessibility) && Intrinsics.areEqual(this.description, settingsCtaLinkScreenRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, settingsCtaLinkScreenRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.bandLightOption, settingsCtaLinkScreenRawContent.bandLightOption) && Intrinsics.areEqual(this.increasedGestureRecognitionOption, settingsCtaLinkScreenRawContent.increasedGestureRecognitionOption) && Intrinsics.areEqual(this.parkExperiencesOption, settingsCtaLinkScreenRawContent.parkExperiencesOption) && Intrinsics.areEqual(this.reduceBrightnessOption, settingsCtaLinkScreenRawContent.reduceBrightnessOption) && Intrinsics.areEqual(this.vibrationOption, settingsCtaLinkScreenRawContent.vibrationOption) && Intrinsics.areEqual(this.title, settingsCtaLinkScreenRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, settingsCtaLinkScreenRawContent.titleAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final SettingsOptionRawContent getIncreasedGestureRecognitionOption() {
            return this.increasedGestureRecognitionOption;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final SettingsOptionRawContent getParkExperiencesOption() {
            return this.parkExperiencesOption;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final SettingsOptionRawContent getReduceBrightnessOption() {
            return this.reduceBrightnessOption;
        }

        public int hashCode() {
            String str = this.closeCtaText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.closeCtaTextAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            SettingsOptionRawContent settingsOptionRawContent = this.bandLightOption;
            int iHashCode5 = (iHashCode4 + (settingsOptionRawContent == null ? 0 : settingsOptionRawContent.hashCode())) * 31;
            SettingsOptionRawContent settingsOptionRawContent2 = this.increasedGestureRecognitionOption;
            int iHashCode6 = (iHashCode5 + (settingsOptionRawContent2 == null ? 0 : settingsOptionRawContent2.hashCode())) * 31;
            SettingsOptionRawContent settingsOptionRawContent3 = this.parkExperiencesOption;
            int iHashCode7 = (iHashCode6 + (settingsOptionRawContent3 == null ? 0 : settingsOptionRawContent3.hashCode())) * 31;
            SettingsOptionRawContent settingsOptionRawContent4 = this.reduceBrightnessOption;
            int iHashCode8 = (iHashCode7 + (settingsOptionRawContent4 == null ? 0 : settingsOptionRawContent4.hashCode())) * 31;
            SettingsOptionRawContent settingsOptionRawContent5 = this.vibrationOption;
            int iHashCode9 = (iHashCode8 + (settingsOptionRawContent5 == null ? 0 : settingsOptionRawContent5.hashCode())) * 31;
            String str5 = this.title;
            int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.titleAccessibility;
            return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final SettingsOptionRawContent getVibrationOption() {
            return this.vibrationOption;
        }

        @NotNull
        public String toString() {
            return "SettingsCtaLinkScreenRawContent(closeCtaText=" + this.closeCtaText + ", closeCtaTextAccessibility=" + this.closeCtaTextAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", bandLightOption=" + this.bandLightOption + ", increasedGestureRecognitionOption=" + this.increasedGestureRecognitionOption + ", parkExperiencesOption=" + this.parkExperiencesOption + ", reduceBrightnessOption=" + this.reduceBrightnessOption + ", vibrationOption=" + this.vibrationOption + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.c0$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/c0$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "c", "titleAccessibility", "d", "subTitle", "a", "subTitleAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SettingsOptionRawContent {

        @Nullable
        private final String subTitle;

        @Nullable
        private final String subTitleAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubTitleAccessibility() {
            return this.subTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SettingsOptionRawContent)) {
                return false;
            }
            SettingsOptionRawContent settingsOptionRawContent = (SettingsOptionRawContent) other;
            return Intrinsics.areEqual(this.title, settingsOptionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, settingsOptionRawContent.titleAccessibility) && Intrinsics.areEqual(this.subTitle, settingsOptionRawContent.subTitle) && Intrinsics.areEqual(this.subTitleAccessibility, settingsOptionRawContent.subTitleAccessibility);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subTitleAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SettingsOptionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subTitle=" + this.subTitle + ", subTitleAccessibility=" + this.subTitleAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final SettingsCtaLinkScreenRawContent getCtaLinkPage() {
        return this.ctaLinkPage;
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
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubtitleAccessibility() {
        return this.subtitleAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeSettingsRawContent)) {
            return false;
        }
        HawkeyeSettingsRawContent hawkeyeSettingsRawContent = (HawkeyeSettingsRawContent) other;
        return Intrinsics.areEqual(this.ctaText, hawkeyeSettingsRawContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, hawkeyeSettingsRawContent.ctaTextAccessibility) && Intrinsics.areEqual(this.subtitle, hawkeyeSettingsRawContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, hawkeyeSettingsRawContent.subtitleAccessibility) && Intrinsics.areEqual(this.title, hawkeyeSettingsRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeSettingsRawContent.titleAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeSettingsRawContent.assetId) && Intrinsics.areEqual(this.ctaLinkPage, hawkeyeSettingsRawContent.ctaLinkPage);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        String str = this.ctaText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaTextAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.titleAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.assetId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        SettingsCtaLinkScreenRawContent settingsCtaLinkScreenRawContent = this.ctaLinkPage;
        return iHashCode7 + (settingsCtaLinkScreenRawContent != null ? settingsCtaLinkScreenRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeSettingsRawContent(ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", assetId=" + this.assetId + ", ctaLinkPage=" + this.ctaLinkPage + ")";
    }
}
