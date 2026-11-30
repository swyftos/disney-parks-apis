package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import fp.Breadcrumb;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.o, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e'J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0007R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0007R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0007R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0007R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0007R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0007R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0007R\u001f\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010&\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\u0011\u001a\u0004\b'\u0010\u0007R\u0019\u0010(\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b(\u0010\u0011\u001a\u0004\b)\u0010\u0007R\u0019\u0010*\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b*\u0010\u0011\u001a\u0004\b+\u0010\u0007R\u0019\u0010,\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b,\u0010\u0011\u001a\u0004\b-\u0010\u0007R\u0019\u0010.\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010\u0011\u001a\u0004\b/\u0010\u0007R%\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000201\u0018\u0001008\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lyr/o;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "m", "titleAccessibility", "n", Breadcrumb.ERROR_DESCRIPTION_KEY, "g", "descriptionAccessibility", "h", "ctaFindExperiences", "d", "ctaFindExperiencesAccessibility", "e", "ctaAddAnother", "b", "ctaAddAnotherAccessibility", "getCtaAddAnotherAccessibility", StringUtils.EMPTY, "fireworksAssetIds", "Ljava/util/List;", "j", "()Ljava/util/List;", "backgroundAssetId", "a", "ctaFindExperiencesDeeplinkId", "f", "ctaAddAnotherDeeplinkId", "c", "fireworksAccessibility", "i", "fireworksGestureAccessibility", "k", StringUtils.EMPTY, "Lyr/o$b;", "states", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawLinkingConfirmationScreenContent implements MagicAccessDocumentValidation {

    @Nullable
    private final String backgroundAssetId;

    @Nullable
    private final String ctaAddAnother;

    @Nullable
    private final String ctaAddAnotherAccessibility;

    @Nullable
    private final String ctaAddAnotherDeeplinkId;

    @Nullable
    private final String ctaFindExperiences;

    @Nullable
    private final String ctaFindExperiencesAccessibility;

    @Nullable
    private final String ctaFindExperiencesDeeplinkId;

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionAccessibility;

    @Nullable
    private final String fireworksAccessibility;

    @Nullable
    private final List<String> fireworksAssetIds;

    @Nullable
    private final String fireworksGestureAccessibility;

    @Nullable
    private final Map<String, HawkeyeRawPairingState> states;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    /* JADX INFO: renamed from: yr.o$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0017"}, d2 = {"Lyr/o$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "c", "accessibilityText", "a", "deeplinkId", "getDeeplinkId", "getDeeplinkId$annotations", "()V", "deeplinkReferenceId", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCtaWithDeeplink {

        @Nullable
        private final String accessibilityText;

        @Nullable
        private final String deeplinkId;

        @Nullable
        private final String deeplinkReferenceId;

        @Nullable
        private final String text;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeeplinkReferenceId() {
            return this.deeplinkReferenceId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawCtaWithDeeplink)) {
                return false;
            }
            HawkeyeRawCtaWithDeeplink hawkeyeRawCtaWithDeeplink = (HawkeyeRawCtaWithDeeplink) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawCtaWithDeeplink.text) && Intrinsics.areEqual(this.accessibilityText, hawkeyeRawCtaWithDeeplink.accessibilityText) && Intrinsics.areEqual(this.deeplinkId, hawkeyeRawCtaWithDeeplink.deeplinkId) && Intrinsics.areEqual(this.deeplinkReferenceId, hawkeyeRawCtaWithDeeplink.deeplinkReferenceId);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibilityText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deeplinkId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.deeplinkReferenceId;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawCtaWithDeeplink(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", deeplinkId=" + this.deeplinkId + ", deeplinkReferenceId=" + this.deeplinkReferenceId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.o$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lyr/o$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "e", "titleAccessibility", "f", Breadcrumb.ERROR_DESCRIPTION_KEY, "a", "descriptionAccessibility", "b", "Lyr/o$a;", "primaryCta", "Lyr/o$a;", "c", "()Lyr/o$a;", "secondaryCta", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPairingState {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final HawkeyeRawCtaWithDeeplink primaryCta;

        @Nullable
        private final HawkeyeRawCtaWithDeeplink secondaryCta;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawCtaWithDeeplink getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeRawCtaWithDeeplink getSecondaryCta() {
            return this.secondaryCta;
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
            if (!(other instanceof HawkeyeRawPairingState)) {
                return false;
            }
            HawkeyeRawPairingState hawkeyeRawPairingState = (HawkeyeRawPairingState) other;
            return Intrinsics.areEqual(this.title, hawkeyeRawPairingState.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawPairingState.titleAccessibility) && Intrinsics.areEqual(this.description, hawkeyeRawPairingState.description) && Intrinsics.areEqual(this.descriptionAccessibility, hawkeyeRawPairingState.descriptionAccessibility) && Intrinsics.areEqual(this.primaryCta, hawkeyeRawPairingState.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hawkeyeRawPairingState.secondaryCta);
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
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            HawkeyeRawCtaWithDeeplink hawkeyeRawCtaWithDeeplink = this.primaryCta;
            int iHashCode5 = (iHashCode4 + (hawkeyeRawCtaWithDeeplink == null ? 0 : hawkeyeRawCtaWithDeeplink.hashCode())) * 31;
            HawkeyeRawCtaWithDeeplink hawkeyeRawCtaWithDeeplink2 = this.secondaryCta;
            return iHashCode5 + (hawkeyeRawCtaWithDeeplink2 != null ? hawkeyeRawCtaWithDeeplink2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPairingState(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundAssetId() {
        return this.backgroundAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaAddAnother() {
        return this.ctaAddAnother;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCtaAddAnotherDeeplinkId() {
        return this.ctaAddAnotherDeeplinkId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCtaFindExperiences() {
        return this.ctaFindExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCtaFindExperiencesAccessibility() {
        return this.ctaFindExperiencesAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawLinkingConfirmationScreenContent)) {
            return false;
        }
        HawkeyeRawLinkingConfirmationScreenContent hawkeyeRawLinkingConfirmationScreenContent = (HawkeyeRawLinkingConfirmationScreenContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeRawLinkingConfirmationScreenContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawLinkingConfirmationScreenContent.titleAccessibility) && Intrinsics.areEqual(this.description, hawkeyeRawLinkingConfirmationScreenContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, hawkeyeRawLinkingConfirmationScreenContent.descriptionAccessibility) && Intrinsics.areEqual(this.ctaFindExperiences, hawkeyeRawLinkingConfirmationScreenContent.ctaFindExperiences) && Intrinsics.areEqual(this.ctaFindExperiencesAccessibility, hawkeyeRawLinkingConfirmationScreenContent.ctaFindExperiencesAccessibility) && Intrinsics.areEqual(this.ctaAddAnother, hawkeyeRawLinkingConfirmationScreenContent.ctaAddAnother) && Intrinsics.areEqual(this.ctaAddAnotherAccessibility, hawkeyeRawLinkingConfirmationScreenContent.ctaAddAnotherAccessibility) && Intrinsics.areEqual(this.fireworksAssetIds, hawkeyeRawLinkingConfirmationScreenContent.fireworksAssetIds) && Intrinsics.areEqual(this.backgroundAssetId, hawkeyeRawLinkingConfirmationScreenContent.backgroundAssetId) && Intrinsics.areEqual(this.ctaFindExperiencesDeeplinkId, hawkeyeRawLinkingConfirmationScreenContent.ctaFindExperiencesDeeplinkId) && Intrinsics.areEqual(this.ctaAddAnotherDeeplinkId, hawkeyeRawLinkingConfirmationScreenContent.ctaAddAnotherDeeplinkId) && Intrinsics.areEqual(this.fireworksAccessibility, hawkeyeRawLinkingConfirmationScreenContent.fireworksAccessibility) && Intrinsics.areEqual(this.fireworksGestureAccessibility, hawkeyeRawLinkingConfirmationScreenContent.fireworksGestureAccessibility) && Intrinsics.areEqual(this.states, hawkeyeRawLinkingConfirmationScreenContent.states);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCtaFindExperiencesDeeplinkId() {
        return this.ctaFindExperiencesDeeplinkId;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descriptionAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaFindExperiences;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ctaFindExperiencesAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ctaAddAnother;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ctaAddAnotherAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<String> list = this.fireworksAssetIds;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.backgroundAssetId;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ctaFindExperiencesDeeplinkId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.ctaAddAnotherDeeplinkId;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.fireworksAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.fireworksGestureAccessibility;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Map<String, HawkeyeRawPairingState> map = this.states;
        return iHashCode14 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getFireworksAccessibility() {
        return this.fireworksAccessibility;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @Nullable
    public final List<String> j() {
        return this.fireworksAssetIds;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getFireworksGestureAccessibility() {
        return this.fireworksGestureAccessibility;
    }

    @Nullable
    public final Map<String, HawkeyeRawPairingState> l() {
        return this.states;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawLinkingConfirmationScreenContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", ctaFindExperiences=" + this.ctaFindExperiences + ", ctaFindExperiencesAccessibility=" + this.ctaFindExperiencesAccessibility + ", ctaAddAnother=" + this.ctaAddAnother + ", ctaAddAnotherAccessibility=" + this.ctaAddAnotherAccessibility + ", fireworksAssetIds=" + this.fireworksAssetIds + ", backgroundAssetId=" + this.backgroundAssetId + ", ctaFindExperiencesDeeplinkId=" + this.ctaFindExperiencesDeeplinkId + ", ctaAddAnotherDeeplinkId=" + this.ctaAddAnotherDeeplinkId + ", fireworksAccessibility=" + this.fireworksAccessibility + ", fireworksGestureAccessibility=" + this.fireworksGestureAccessibility + ", states=" + this.states + ")";
    }
}
