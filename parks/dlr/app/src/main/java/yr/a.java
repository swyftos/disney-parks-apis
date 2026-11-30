package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0006\u00178%.\b\u001cJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\tR\u0019\u0010 \u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b!\u0010\tR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R%\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R%\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0019\u0010/\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0019\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lyr/a;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "scanLoadingDescription", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "scannableMediaTitleText", "l", "scannableMediaTitleAccessibility", "k", StringUtils.EMPTY, "Lyr/a$f;", "scannableMedia", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lyr/a$b;", "scanDialog", "Lyr/a$b;", "c", "()Lyr/a$b;", "Lyr/a$d;", "scanExplanation", "Lyr/a$d;", "e", "()Lyr/a$d;", "startScanCtaText", "n", "startScanCtaAccessibility", "m", "Lyr/a$c;", "scanDisclaimer", "Lyr/a$c;", "d", "()Lyr/a$c;", StringUtils.EMPTY, "Lyr/a$e;", "scanMediaError", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "notSupportedMediaError", "b", "scanNFCUnavailableError", "Lyr/a$e;", "i", "()Lyr/a$e;", "scanNFCDisabledError", "h", "Lyr/a$a;", "errorBanners", "Lyr/a$a;", "a", "()Lyr/a$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements MagicAccessDocumentValidation {

    @Nullable
    private final HawkeyeRawScanErrorBanners errorBanners;

    @Nullable
    private final Map<String, ScanMediaError> notSupportedMediaError;

    @Nullable
    private final HawkeyeScanDialog scanDialog;

    @Nullable
    private final HawkeyeScanDisclaimer scanDisclaimer;

    @Nullable
    private final HawkeyeScanExplanation scanExplanation;

    @Nullable
    private final String scanLoadingDescription;

    @Nullable
    private final Map<String, ScanMediaError> scanMediaError;

    @Nullable
    private final ScanMediaError scanNFCDisabledError;

    @Nullable
    private final ScanMediaError scanNFCUnavailableError;

    @Nullable
    private final List<ScannableMedia> scannableMedia;

    @Nullable
    private final String scannableMediaTitleAccessibility;

    @Nullable
    private final String scannableMediaTitleText;

    @Nullable
    private final String startScanCtaAccessibility;

    @Nullable
    private final String startScanCtaText;

    /* JADX INFO: renamed from: yr.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lyr/a$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/k;", "scanNFCGenericError", "Lyr/k;", "a", "()Lyr/k;", "scanServiceErrorBanner", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawScanErrorBanners {

        @Nullable
        private final HawkeyeRawBannerError scanNFCGenericError;

        @Nullable
        private final HawkeyeRawBannerError scanServiceErrorBanner;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawBannerError getScanNFCGenericError() {
            return this.scanNFCGenericError;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawBannerError getScanServiceErrorBanner() {
            return this.scanServiceErrorBanner;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawScanErrorBanners)) {
                return false;
            }
            HawkeyeRawScanErrorBanners hawkeyeRawScanErrorBanners = (HawkeyeRawScanErrorBanners) other;
            return Intrinsics.areEqual(this.scanNFCGenericError, hawkeyeRawScanErrorBanners.scanNFCGenericError) && Intrinsics.areEqual(this.scanServiceErrorBanner, hawkeyeRawScanErrorBanners.scanServiceErrorBanner);
        }

        public int hashCode() {
            HawkeyeRawBannerError hawkeyeRawBannerError = this.scanNFCGenericError;
            int iHashCode = (hawkeyeRawBannerError == null ? 0 : hawkeyeRawBannerError.hashCode()) * 31;
            HawkeyeRawBannerError hawkeyeRawBannerError2 = this.scanServiceErrorBanner;
            return iHashCode + (hawkeyeRawBannerError2 != null ? hawkeyeRawBannerError2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawScanErrorBanners(scanNFCGenericError=" + this.scanNFCGenericError + ", scanServiceErrorBanner=" + this.scanServiceErrorBanner + ")";
        }
    }

    /* JADX INFO: renamed from: yr.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lyr/a$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "titleText", "Ljava/lang/String;", "f", "titleAccessibility", "e", "descriptionText", "d", "descriptionAccessibility", "c", "cancelText", "b", "cancelAccessibility", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeScanDialog {

        @Nullable
        private final String cancelAccessibility;

        @Nullable
        private final String cancelText;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String descriptionText;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        private final String titleText;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCancelAccessibility() {
            return this.cancelAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCancelText() {
            return this.cancelText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeScanDialog)) {
                return false;
            }
            HawkeyeScanDialog hawkeyeScanDialog = (HawkeyeScanDialog) other;
            return Intrinsics.areEqual(this.titleText, hawkeyeScanDialog.titleText) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeScanDialog.titleAccessibility) && Intrinsics.areEqual(this.descriptionText, hawkeyeScanDialog.descriptionText) && Intrinsics.areEqual(this.descriptionAccessibility, hawkeyeScanDialog.descriptionAccessibility) && Intrinsics.areEqual(this.cancelText, hawkeyeScanDialog.cancelText) && Intrinsics.areEqual(this.cancelAccessibility, hawkeyeScanDialog.cancelAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        public int hashCode() {
            String str = this.titleText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.descriptionText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cancelText;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.cancelAccessibility;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeScanDialog(titleText=" + this.titleText + ", titleAccessibility=" + this.titleAccessibility + ", descriptionText=" + this.descriptionText + ", descriptionAccessibility=" + this.descriptionAccessibility + ", cancelText=" + this.cancelText + ", cancelAccessibility=" + this.cancelAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/a$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeScanDisclaimer {

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeScanDisclaimer)) {
                return false;
            }
            HawkeyeScanDisclaimer hawkeyeScanDisclaimer = (HawkeyeScanDisclaimer) other;
            return Intrinsics.areEqual(this.text, hawkeyeScanDisclaimer.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeScanDisclaimer.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeScanDisclaimer(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.a$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0017"}, d2 = {"Lyr/a$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "titleText", "Ljava/lang/String;", "e", "titleAccessibility", "d", "descriptionText", "c", "descriptionAccessibility", "b", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeScanExplanation {

        @Nullable
        private final String assetId;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String descriptionText;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        private final String titleText;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeScanExplanation)) {
                return false;
            }
            HawkeyeScanExplanation hawkeyeScanExplanation = (HawkeyeScanExplanation) other;
            return Intrinsics.areEqual(this.titleText, hawkeyeScanExplanation.titleText) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeScanExplanation.titleAccessibility) && Intrinsics.areEqual(this.descriptionText, hawkeyeScanExplanation.descriptionText) && Intrinsics.areEqual(this.descriptionAccessibility, hawkeyeScanExplanation.descriptionAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeScanExplanation.assetId);
        }

        public int hashCode() {
            String str = this.titleText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.descriptionText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeScanExplanation(titleText=" + this.titleText + ", titleAccessibility=" + this.titleAccessibility + ", descriptionText=" + this.descriptionText + ", descriptionAccessibility=" + this.descriptionAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.a$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/a$e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "messageText", "Ljava/lang/String;", "b", "messageTextAccessibility", "c", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScanMediaError {

        @Nullable
        private final String assetId;

        @Nullable
        private final String messageText;

        @Nullable
        private final String messageTextAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessageText() {
            return this.messageText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMessageTextAccessibility() {
            return this.messageTextAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanMediaError)) {
                return false;
            }
            ScanMediaError scanMediaError = (ScanMediaError) other;
            return Intrinsics.areEqual(this.messageText, scanMediaError.messageText) && Intrinsics.areEqual(this.messageTextAccessibility, scanMediaError.messageTextAccessibility) && Intrinsics.areEqual(this.assetId, scanMediaError.assetId);
        }

        public int hashCode() {
            String str = this.messageText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageTextAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.assetId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ScanMediaError(messageText=" + this.messageText + ", messageTextAccessibility=" + this.messageTextAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.a$f, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/a$f;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "mediaNameText", "Ljava/lang/String;", "c", "mediaNameAccessibility", "b", "mediaAssetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScannableMedia {

        @Nullable
        private final String mediaAssetId;

        @Nullable
        private final String mediaNameAccessibility;

        @Nullable
        private final String mediaNameText;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMediaAssetId() {
            return this.mediaAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMediaNameAccessibility() {
            return this.mediaNameAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMediaNameText() {
            return this.mediaNameText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScannableMedia)) {
                return false;
            }
            ScannableMedia scannableMedia = (ScannableMedia) other;
            return Intrinsics.areEqual(this.mediaNameText, scannableMedia.mediaNameText) && Intrinsics.areEqual(this.mediaNameAccessibility, scannableMedia.mediaNameAccessibility) && Intrinsics.areEqual(this.mediaAssetId, scannableMedia.mediaAssetId);
        }

        public int hashCode() {
            String str = this.mediaNameText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.mediaNameAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mediaAssetId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ScannableMedia(mediaNameText=" + this.mediaNameText + ", mediaNameAccessibility=" + this.mediaNameAccessibility + ", mediaAssetId=" + this.mediaAssetId + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawScanErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final Map<String, ScanMediaError> b() {
        return this.notSupportedMediaError;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeScanDialog getScanDialog() {
        return this.scanDialog;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeScanDisclaimer getScanDisclaimer() {
        return this.scanDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeScanExplanation getScanExplanation() {
        return this.scanExplanation;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getScanLoadingDescription() {
        return this.scanLoadingDescription;
    }

    @Nullable
    public final Map<String, ScanMediaError> g() {
        return this.scanMediaError;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final ScanMediaError getScanNFCDisabledError() {
        return this.scanNFCDisabledError;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final ScanMediaError getScanNFCUnavailableError() {
        return this.scanNFCUnavailableError;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @Nullable
    public final List<ScannableMedia> j() {
        return this.scannableMedia;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getScannableMediaTitleAccessibility() {
        return this.scannableMediaTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getScannableMediaTitleText() {
        return this.scannableMediaTitleText;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getStartScanCtaAccessibility() {
        return this.startScanCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getStartScanCtaText() {
        return this.startScanCtaText;
    }
}
