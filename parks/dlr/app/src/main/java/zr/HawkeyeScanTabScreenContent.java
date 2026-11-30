package zr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import fp.Breadcrumb;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;

/* JADX INFO: renamed from: zr.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u00034#.B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b%\u0010$R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b,\u0010$R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b-\u0010$R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b.\u0010$R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b2\u0010$R#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\b4\u00105R#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u00103\u001a\u0004\b6\u00105R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00108\u0006¢\u0006\f\n\u0004\b\u0014\u00103\u001a\u0004\b7\u00105R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lzr/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "scannableMediaTitle", StringUtils.EMPTY, "Lwq/e;", "scannableMedia", "Lzr/a$b;", "scanDialog", "scanExplanationTitle", "scanExplanationDescription", "disclaimer", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "scanSampleAsset", "scanCtaText", StringUtils.EMPTY, StringUtils.EMPTY, "claimedErrors", "notSupportedMediaError", "nfcNotAvailableError", "Lzr/a$c;", "scanErrors", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lzr/a$b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lzr/a$c;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "m", "Ljava/util/List;", "l", "()Ljava/util/List;", "Lzr/a$b;", "g", "()Lzr/a$b;", "j", "i", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "k", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "f", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "e", "d", "Lzr/a$c;", "h", "()Lzr/a$c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeScanTabScreenContent {

    @NotNull
    private final Map<String, HawkeyeTextWithIcon> claimedErrors;

    @NotNull
    private final TextWithAccessibility disclaimer;

    @NotNull
    private final TextWithAccessibility loadingDescription;

    @NotNull
    private final Map<String, HawkeyeTextWithIcon> nfcNotAvailableError;

    @NotNull
    private final Map<String, HawkeyeTextWithIcon> notSupportedMediaError;

    @NotNull
    private final TextWithAccessibility scanCtaText;

    @NotNull
    private final HawkeyeScanDialog scanDialog;

    @NotNull
    private final HawkeyeScanErrors scanErrors;

    @NotNull
    private final TextWithAccessibility scanExplanationDescription;

    @NotNull
    private final TextWithAccessibility scanExplanationTitle;

    @NotNull
    private final MAAssetType scanSampleAsset;

    @NotNull
    private final List<HawkeyeTextWithIcon> scannableMedia;

    @NotNull
    private final TextWithAccessibility scannableMediaTitle;

    /* JADX INFO: renamed from: zr.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lzr/a$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "DISABLED", "NO_NFC", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0137a {
        DISABLED,
        NO_NFC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0137a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: zr.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lzr/a$b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", Breadcrumb.ERROR_DESCRIPTION_KEY, "cancelText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeScanDialog {

        @NotNull
        private final TextWithAccessibility cancelText;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility title;

        public HawkeyeScanDialog(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, Breadcrumb.ERROR_DESCRIPTION_KEY);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "cancelText");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.cancelText = textWithAccessibility3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getCancelText() {
            return this.cancelText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeScanDialog)) {
                return false;
            }
            HawkeyeScanDialog hawkeyeScanDialog = (HawkeyeScanDialog) other;
            return Intrinsics.areEqual(this.title, hawkeyeScanDialog.title) && Intrinsics.areEqual(this.description, hawkeyeScanDialog.description) && Intrinsics.areEqual(this.cancelText, hawkeyeScanDialog.cancelText);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.cancelText.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeScanDialog(title=" + this.title + ", description=" + this.description + ", cancelText=" + this.cancelText + ")";
        }
    }

    /* JADX INFO: renamed from: zr.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lzr/a$c;", StringUtils.EMPTY, "Lwq/c;", "nfcGenericError", "lookupServiceError", "<init>", "(Lwq/c;Lwq/c;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/c;", "b", "()Lwq/c;", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeScanErrors {

        @NotNull
        private final HawkeyeErrorBannerScreenContent lookupServiceError;

        @NotNull
        private final HawkeyeErrorBannerScreenContent nfcGenericError;

        public HawkeyeScanErrors(@NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent2) {
            Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "nfcGenericError");
            Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent2, "lookupServiceError");
            this.nfcGenericError = hawkeyeErrorBannerScreenContent;
            this.lookupServiceError = hawkeyeErrorBannerScreenContent2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeErrorBannerScreenContent getLookupServiceError() {
            return this.lookupServiceError;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeErrorBannerScreenContent getNfcGenericError() {
            return this.nfcGenericError;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeScanErrors)) {
                return false;
            }
            HawkeyeScanErrors hawkeyeScanErrors = (HawkeyeScanErrors) other;
            return Intrinsics.areEqual(this.nfcGenericError, hawkeyeScanErrors.nfcGenericError) && Intrinsics.areEqual(this.lookupServiceError, hawkeyeScanErrors.lookupServiceError);
        }

        public int hashCode() {
            return (this.nfcGenericError.hashCode() * 31) + this.lookupServiceError.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeScanErrors(nfcGenericError=" + this.nfcGenericError + ", lookupServiceError=" + this.lookupServiceError + ")";
        }
    }

    public HawkeyeScanTabScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<HawkeyeTextWithIcon> list, @NotNull HawkeyeScanDialog hawkeyeScanDialog, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull Map<String, HawkeyeTextWithIcon> map, @NotNull Map<String, HawkeyeTextWithIcon> map2, @NotNull Map<String, HawkeyeTextWithIcon> map3, @NotNull HawkeyeScanErrors hawkeyeScanErrors) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "scannableMediaTitle");
        Intrinsics.checkNotNullParameter(list, "scannableMedia");
        Intrinsics.checkNotNullParameter(hawkeyeScanDialog, "scanDialog");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "scanExplanationTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "scanExplanationDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "disclaimer");
        Intrinsics.checkNotNullParameter(mAAssetType, "scanSampleAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "scanCtaText");
        Intrinsics.checkNotNullParameter(map, "claimedErrors");
        Intrinsics.checkNotNullParameter(map2, "notSupportedMediaError");
        Intrinsics.checkNotNullParameter(map3, "nfcNotAvailableError");
        Intrinsics.checkNotNullParameter(hawkeyeScanErrors, "scanErrors");
        this.loadingDescription = textWithAccessibility;
        this.scannableMediaTitle = textWithAccessibility2;
        this.scannableMedia = list;
        this.scanDialog = hawkeyeScanDialog;
        this.scanExplanationTitle = textWithAccessibility3;
        this.scanExplanationDescription = textWithAccessibility4;
        this.disclaimer = textWithAccessibility5;
        this.scanSampleAsset = mAAssetType;
        this.scanCtaText = textWithAccessibility6;
        this.claimedErrors = map;
        this.notSupportedMediaError = map2;
        this.nfcNotAvailableError = map3;
        this.scanErrors = hawkeyeScanErrors;
    }

    @NotNull
    public final Map<String, HawkeyeTextWithIcon> a() {
        return this.claimedErrors;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getLoadingDescription() {
        return this.loadingDescription;
    }

    @NotNull
    public final Map<String, HawkeyeTextWithIcon> d() {
        return this.nfcNotAvailableError;
    }

    @NotNull
    public final Map<String, HawkeyeTextWithIcon> e() {
        return this.notSupportedMediaError;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeScanTabScreenContent)) {
            return false;
        }
        HawkeyeScanTabScreenContent hawkeyeScanTabScreenContent = (HawkeyeScanTabScreenContent) other;
        return Intrinsics.areEqual(this.loadingDescription, hawkeyeScanTabScreenContent.loadingDescription) && Intrinsics.areEqual(this.scannableMediaTitle, hawkeyeScanTabScreenContent.scannableMediaTitle) && Intrinsics.areEqual(this.scannableMedia, hawkeyeScanTabScreenContent.scannableMedia) && Intrinsics.areEqual(this.scanDialog, hawkeyeScanTabScreenContent.scanDialog) && Intrinsics.areEqual(this.scanExplanationTitle, hawkeyeScanTabScreenContent.scanExplanationTitle) && Intrinsics.areEqual(this.scanExplanationDescription, hawkeyeScanTabScreenContent.scanExplanationDescription) && Intrinsics.areEqual(this.disclaimer, hawkeyeScanTabScreenContent.disclaimer) && Intrinsics.areEqual(this.scanSampleAsset, hawkeyeScanTabScreenContent.scanSampleAsset) && Intrinsics.areEqual(this.scanCtaText, hawkeyeScanTabScreenContent.scanCtaText) && Intrinsics.areEqual(this.claimedErrors, hawkeyeScanTabScreenContent.claimedErrors) && Intrinsics.areEqual(this.notSupportedMediaError, hawkeyeScanTabScreenContent.notSupportedMediaError) && Intrinsics.areEqual(this.nfcNotAvailableError, hawkeyeScanTabScreenContent.nfcNotAvailableError) && Intrinsics.areEqual(this.scanErrors, hawkeyeScanTabScreenContent.scanErrors);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAccessibility getScanCtaText() {
        return this.scanCtaText;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HawkeyeScanDialog getScanDialog() {
        return this.scanDialog;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeScanErrors getScanErrors() {
        return this.scanErrors;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.loadingDescription.hashCode() * 31) + this.scannableMediaTitle.hashCode()) * 31) + this.scannableMedia.hashCode()) * 31) + this.scanDialog.hashCode()) * 31) + this.scanExplanationTitle.hashCode()) * 31) + this.scanExplanationDescription.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.scanSampleAsset.hashCode()) * 31) + this.scanCtaText.hashCode()) * 31) + this.claimedErrors.hashCode()) * 31) + this.notSupportedMediaError.hashCode()) * 31) + this.nfcNotAvailableError.hashCode()) * 31) + this.scanErrors.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextWithAccessibility getScanExplanationDescription() {
        return this.scanExplanationDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextWithAccessibility getScanExplanationTitle() {
        return this.scanExplanationTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final MAAssetType getScanSampleAsset() {
        return this.scanSampleAsset;
    }

    @NotNull
    public final List<HawkeyeTextWithIcon> l() {
        return this.scannableMedia;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextWithAccessibility getScannableMediaTitle() {
        return this.scannableMediaTitle;
    }

    @NotNull
    public String toString() {
        return "HawkeyeScanTabScreenContent(loadingDescription=" + this.loadingDescription + ", scannableMediaTitle=" + this.scannableMediaTitle + ", scannableMedia=" + this.scannableMedia + ", scanDialog=" + this.scanDialog + ", scanExplanationTitle=" + this.scanExplanationTitle + ", scanExplanationDescription=" + this.scanExplanationDescription + ", disclaimer=" + this.disclaimer + ", scanSampleAsset=" + this.scanSampleAsset + ", scanCtaText=" + this.scanCtaText + ", claimedErrors=" + this.claimedErrors + ", notSupportedMediaError=" + this.notSupportedMediaError + ", nfcNotAvailableError=" + this.nfcNotAvailableError + ", scanErrors=" + this.scanErrors + ")";
    }
}
