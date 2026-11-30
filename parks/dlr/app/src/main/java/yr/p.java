package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0007\u001e \u000f\b\u0019\u0014\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lyr/p;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "Lyr/p$g;", "screenTitle", "Lyr/p$g;", "f", "()Lyr/p$g;", "emptyStateMessage", "c", "Lyr/p$b;", "callToActions", "Lyr/p$b;", "b", "()Lyr/p$b;", "Lyr/p$f;", "loaders", "Lyr/p$f;", "e", "()Lyr/p$f;", "Lyr/p$d;", "errorStates", "Lyr/p$d;", "d", "()Lyr/p$d;", "Lyr/p$a;", "bandRow", "Lyr/p$a;", "a", "()Lyr/p$a;", "g", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p implements MagicAccessDocumentValidation {

    @Nullable
    private final BandRowContent bandRow;

    @Nullable
    private final CallToActions callToActions;

    @Nullable
    private final TextWithAsset emptyStateMessage;

    @Nullable
    private final ErrorStates errorStates;

    @Nullable
    private final Loaders loaders;

    @Nullable
    private final TextWithAsset screenTitle;

    /* JADX INFO: renamed from: yr.p$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/p$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "bandTitleAccessibility", "Ljava/lang/String;", "a", "deactivatedBandTitleAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BandRowContent {

        @Nullable
        private final String bandTitleAccessibility;

        @Nullable
        private final String deactivatedBandTitleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBandTitleAccessibility() {
            return this.bandTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeactivatedBandTitleAccessibility() {
            return this.deactivatedBandTitleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BandRowContent)) {
                return false;
            }
            BandRowContent bandRowContent = (BandRowContent) other;
            return Intrinsics.areEqual(this.bandTitleAccessibility, bandRowContent.bandTitleAccessibility) && Intrinsics.areEqual(this.deactivatedBandTitleAccessibility, bandRowContent.deactivatedBandTitleAccessibility);
        }

        public int hashCode() {
            String str = this.bandTitleAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.deactivatedBandTitleAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BandRowContent(bandTitleAccessibility=" + this.bandTitleAccessibility + ", deactivatedBandTitleAccessibility=" + this.deactivatedBandTitleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.p$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lyr/p$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/p$g;", "emptyStateCta", "Lyr/p$g;", "c", "()Lyr/p$g;", "activateCta", "a", "assignCta", "b", "navBarAddButtonCta", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CallToActions {

        @Nullable
        private final TextWithAsset activateCta;

        @Nullable
        private final TextWithAsset assignCta;

        @Nullable
        private final TextWithAsset emptyStateCta;

        @Nullable
        private final TextWithAsset navBarAddButtonCta;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAsset getActivateCta() {
            return this.activateCta;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAsset getAssignCta() {
            return this.assignCta;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAsset getEmptyStateCta() {
            return this.emptyStateCta;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextWithAsset getNavBarAddButtonCta() {
            return this.navBarAddButtonCta;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallToActions)) {
                return false;
            }
            CallToActions callToActions = (CallToActions) other;
            return Intrinsics.areEqual(this.emptyStateCta, callToActions.emptyStateCta) && Intrinsics.areEqual(this.activateCta, callToActions.activateCta) && Intrinsics.areEqual(this.assignCta, callToActions.assignCta) && Intrinsics.areEqual(this.navBarAddButtonCta, callToActions.navBarAddButtonCta);
        }

        public int hashCode() {
            TextWithAsset textWithAsset = this.emptyStateCta;
            int iHashCode = (textWithAsset == null ? 0 : textWithAsset.hashCode()) * 31;
            TextWithAsset textWithAsset2 = this.activateCta;
            int iHashCode2 = (iHashCode + (textWithAsset2 == null ? 0 : textWithAsset2.hashCode())) * 31;
            TextWithAsset textWithAsset3 = this.assignCta;
            int iHashCode3 = (iHashCode2 + (textWithAsset3 == null ? 0 : textWithAsset3.hashCode())) * 31;
            TextWithAsset textWithAsset4 = this.navBarAddButtonCta;
            return iHashCode3 + (textWithAsset4 != null ? textWithAsset4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CallToActions(emptyStateCta=" + this.emptyStateCta + ", activateCta=" + this.activateCta + ", assignCta=" + this.assignCta + ", navBarAddButtonCta=" + this.navBarAddButtonCta + ")";
        }
    }

    /* JADX INFO: renamed from: yr.p$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/p$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "c", "titleAccessibility", "d", Breadcrumb.MESSAGE_KEY, "a", "messageAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanner {

        @Nullable
        private final String message;

        @Nullable
        private final String messageAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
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
            if (!(other instanceof ErrorBanner)) {
                return false;
            }
            ErrorBanner errorBanner = (ErrorBanner) other;
            return Intrinsics.areEqual(this.title, errorBanner.title) && Intrinsics.areEqual(this.titleAccessibility, errorBanner.titleAccessibility) && Intrinsics.areEqual(this.message, errorBanner.message) && Intrinsics.areEqual(this.messageAccessibility, errorBanner.messageAccessibility);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.message;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.messageAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanner(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.p$d, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lyr/p$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/p$e;", "fullScreenError", "Lyr/p$e;", "a", "()Lyr/p$e;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorStates {

        @NotNull
        private final FullScreenError fullScreenError;

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final FullScreenError getFullScreenError() {
            return this.fullScreenError;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorStates) && Intrinsics.areEqual(this.fullScreenError, ((ErrorStates) other).fullScreenError);
        }

        public int hashCode() {
            return this.fullScreenError.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorStates(fullScreenError=" + this.fullScreenError + ")";
        }
    }

    /* JADX INFO: renamed from: yr.p$e, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lyr/p$e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", Breadcrumb.MESSAGE_KEY, "c", "messageAccessibility", "d", "Lyr/p$c;", "errorBanner", "Lyr/p$c;", "b", "()Lyr/p$c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FullScreenError {

        @Nullable
        private final String assetId;

        @Nullable
        private final ErrorBanner errorBanner;

        @Nullable
        private final String message;

        @Nullable
        private final String messageAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ErrorBanner getErrorBanner() {
            return this.errorBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FullScreenError)) {
                return false;
            }
            FullScreenError fullScreenError = (FullScreenError) other;
            return Intrinsics.areEqual(this.assetId, fullScreenError.assetId) && Intrinsics.areEqual(this.message, fullScreenError.message) && Intrinsics.areEqual(this.messageAccessibility, fullScreenError.messageAccessibility) && Intrinsics.areEqual(this.errorBanner, fullScreenError.errorBanner);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.messageAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            ErrorBanner errorBanner = this.errorBanner;
            return iHashCode3 + (errorBanner != null ? errorBanner.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FullScreenError(assetId=" + this.assetId + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ", errorBanner=" + this.errorBanner + ")";
        }
    }

    /* JADX INFO: renamed from: yr.p$f, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lyr/p$f;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/p$g;", "refresh", "Lyr/p$g;", "a", "()Lyr/p$g;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Loaders {

        @Nullable
        private final TextWithAsset refresh;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAsset getRefresh() {
            return this.refresh;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loaders) && Intrinsics.areEqual(this.refresh, ((Loaders) other).refresh);
        }

        public int hashCode() {
            TextWithAsset textWithAsset = this.refresh;
            if (textWithAsset == null) {
                return 0;
            }
            return textWithAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loaders(refresh=" + this.refresh + ")";
        }
    }

    /* JADX INFO: renamed from: yr.p$g, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/p$g;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "c", "textAccessibility", "d", "assetId", "a", "deeplinkId", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextWithAsset {

        @Nullable
        private final String assetId;

        @Nullable
        private final String deeplinkId;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextWithAsset)) {
                return false;
            }
            TextWithAsset textWithAsset = (TextWithAsset) other;
            return Intrinsics.areEqual(this.text, textWithAsset.text) && Intrinsics.areEqual(this.textAccessibility, textWithAsset.textAccessibility) && Intrinsics.areEqual(this.assetId, textWithAsset.assetId) && Intrinsics.areEqual(this.deeplinkId, textWithAsset.deeplinkId);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.assetId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.deeplinkId;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TextWithAsset(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", assetId=" + this.assetId + ", deeplinkId=" + this.deeplinkId + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final BandRowContent getBandRow() {
        return this.bandRow;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CallToActions getCallToActions() {
        return this.callToActions;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAsset getEmptyStateMessage() {
        return this.emptyStateMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ErrorStates getErrorStates() {
        return this.errorStates;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Loaders getLoaders() {
        return this.loaders;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAsset getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
