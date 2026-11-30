package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001$J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0019\u0010!\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0019\u0010#\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010*\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b*\u0010\u0007\u001a\u0004\b+\u0010\t¨\u0006,"}, d2 = {"Lyr/m;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "screenTitle", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "moreButtonAccessibility", "n", "loadingTitle", "j", "loadingTitleAccessibility", "k", "managedGuestsHeader", "l", "managedGuestsHeaderAccessibility", "m", "guestTrailingIconAssetId", "h", "Lyr/m$a;", "actionSuggestionContentNothingLinked", "Lyr/m$a;", "e", "()Lyr/m$a;", "actionSuggestionContentMagicBandPlusLinked", "d", "actionSuggestionContentMagicBandPLusLinkedNotPaired", "b", "actionSuggestionContentMagicBandPlusFirmwareUpdate", "c", "actionSuggestionContentStandardMagicBand", "f", "actionSuggestionContentAdmissionCard", "a", "Lyr/n;", "learnMoreContent", "Lyr/n;", "i", "()Lyr/n;", "guestTitleAccessibility", "g", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m implements MagicAccessDocumentValidation {

    @Nullable
    private final HawkeyeRawGuestActionSuggestion actionSuggestionContentAdmissionCard;

    @Nullable
    private final HawkeyeRawGuestActionSuggestion actionSuggestionContentMagicBandPLusLinkedNotPaired;

    @Nullable
    private final HawkeyeRawGuestActionSuggestion actionSuggestionContentMagicBandPlusFirmwareUpdate;

    @Nullable
    private final HawkeyeRawGuestActionSuggestion actionSuggestionContentMagicBandPlusLinked;

    @Nullable
    private final HawkeyeRawGuestActionSuggestion actionSuggestionContentNothingLinked;

    @Nullable
    private final HawkeyeRawGuestActionSuggestion actionSuggestionContentStandardMagicBand;

    @Nullable
    private final String guestTitleAccessibility;

    @Nullable
    private final String guestTrailingIconAssetId;

    @Nullable
    private final HawkeyeRawLearnMoreContent learnMoreContent;

    @Nullable
    private final String loadingTitle;

    @Nullable
    private final String loadingTitleAccessibility;

    @Nullable
    private final String managedGuestsHeader;

    @Nullable
    private final String managedGuestsHeaderAccessibility;

    @Nullable
    private final String moreButtonAccessibility;

    @Nullable
    private final String screenTitle;

    /* JADX INFO: renamed from: yr.m$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/m$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", "title", "b", "titleAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawGuestActionSuggestion {

        @Nullable
        private final String assetId;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawGuestActionSuggestion)) {
                return false;
            }
            HawkeyeRawGuestActionSuggestion hawkeyeRawGuestActionSuggestion = (HawkeyeRawGuestActionSuggestion) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawGuestActionSuggestion.assetId) && Intrinsics.areEqual(this.title, hawkeyeRawGuestActionSuggestion.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawGuestActionSuggestion.titleAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.titleAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawGuestActionSuggestion(assetId=" + this.assetId + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawGuestActionSuggestion getActionSuggestionContentAdmissionCard() {
        return this.actionSuggestionContentAdmissionCard;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeRawGuestActionSuggestion getActionSuggestionContentMagicBandPLusLinkedNotPaired() {
        return this.actionSuggestionContentMagicBandPLusLinkedNotPaired;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeRawGuestActionSuggestion getActionSuggestionContentMagicBandPlusFirmwareUpdate() {
        return this.actionSuggestionContentMagicBandPlusFirmwareUpdate;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawGuestActionSuggestion getActionSuggestionContentMagicBandPlusLinked() {
        return this.actionSuggestionContentMagicBandPlusLinked;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeRawGuestActionSuggestion getActionSuggestionContentNothingLinked() {
        return this.actionSuggestionContentNothingLinked;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeRawGuestActionSuggestion getActionSuggestionContentStandardMagicBand() {
        return this.actionSuggestionContentStandardMagicBand;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGuestTitleAccessibility() {
        return this.guestTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getGuestTrailingIconAssetId() {
        return this.guestTrailingIconAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final HawkeyeRawLearnMoreContent getLearnMoreContent() {
        return this.learnMoreContent;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLoadingTitle() {
        return this.loadingTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLoadingTitleAccessibility() {
        return this.loadingTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getManagedGuestsHeader() {
        return this.managedGuestsHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getManagedGuestsHeaderAccessibility() {
        return this.managedGuestsHeaderAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getMoreButtonAccessibility() {
        return this.moreButtonAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }
}
