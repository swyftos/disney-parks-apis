package yr;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.w, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0007*\u0014 %\u001b\u0017\u0012J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lyr/w;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/w$f;", "screenTitle", "Lyr/w$f;", "h", "()Lyr/w$f;", "headerTitle", "e", "headerSubtitle", "d", "headerAssetId", "Ljava/lang/String;", "c", "Lyr/w$d;", "loaders", "Lyr/w$d;", "g", "()Lyr/w$d;", "Lyr/w$a;", "callToActions", "Lyr/w$a;", "a", "()Lyr/w$a;", "Lyr/w$b;", "errorStates", "Lyr/w$b;", "b", "()Lyr/w$b;", "Lyr/w$c;", "listOptions", "Lyr/w$c;", "f", "()Lyr/w$c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawPhotoPassPopupContent {

    @Nullable
    private final HawkeyeRawPhotoPassPopupCallToActions callToActions;

    @Nullable
    private final HawkeyeRawPhotoPassPopupErrorStates errorStates;

    @Nullable
    private final String headerAssetId;

    @Nullable
    private final HawkeyeRawPhotoPassPopupText headerSubtitle;

    @Nullable
    private final HawkeyeRawPhotoPassPopupText headerTitle;

    @Nullable
    private final HawkeyeRawPhotoPassPopupListOptions listOptions;

    @Nullable
    private final HawkeyeRawPhotoPassPopupLoaders loaders;

    @Nullable
    private final HawkeyeRawPhotoPassPopupText screenTitle;

    /* JADX INFO: renamed from: yr.w$a, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lyr/w$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/w$f;", "primaryCTA", "Lyr/w$f;", "a", "()Lyr/w$f;", "secondaryCTA", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupCallToActions {

        @Nullable
        private final HawkeyeRawPhotoPassPopupText primaryCTA;

        @Nullable
        private final HawkeyeRawPhotoPassPopupText secondaryCTA;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawPhotoPassPopupText getPrimaryCTA() {
            return this.primaryCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawPhotoPassPopupText getSecondaryCTA() {
            return this.secondaryCTA;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawPhotoPassPopupCallToActions)) {
                return false;
            }
            HawkeyeRawPhotoPassPopupCallToActions hawkeyeRawPhotoPassPopupCallToActions = (HawkeyeRawPhotoPassPopupCallToActions) other;
            return Intrinsics.areEqual(this.primaryCTA, hawkeyeRawPhotoPassPopupCallToActions.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, hawkeyeRawPhotoPassPopupCallToActions.secondaryCTA);
        }

        public int hashCode() {
            HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText = this.primaryCTA;
            int iHashCode = (hawkeyeRawPhotoPassPopupText == null ? 0 : hawkeyeRawPhotoPassPopupText.hashCode()) * 31;
            HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText2 = this.secondaryCTA;
            return iHashCode + (hawkeyeRawPhotoPassPopupText2 != null ? hawkeyeRawPhotoPassPopupText2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPhotoPassPopupCallToActions(primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ")";
        }
    }

    /* JADX INFO: renamed from: yr.w$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lyr/w$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/w$g;", "unlinkErrorBanner", "Lyr/w$g;", "a", "()Lyr/w$g;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupErrorStates {

        @Nullable
        private final HawkeyeRawPhotoPassPopupUnlinkErrorBanner unlinkErrorBanner;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawPhotoPassPopupUnlinkErrorBanner getUnlinkErrorBanner() {
            return this.unlinkErrorBanner;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HawkeyeRawPhotoPassPopupErrorStates) && Intrinsics.areEqual(this.unlinkErrorBanner, ((HawkeyeRawPhotoPassPopupErrorStates) other).unlinkErrorBanner);
        }

        public int hashCode() {
            HawkeyeRawPhotoPassPopupUnlinkErrorBanner hawkeyeRawPhotoPassPopupUnlinkErrorBanner = this.unlinkErrorBanner;
            if (hawkeyeRawPhotoPassPopupUnlinkErrorBanner == null) {
                return 0;
            }
            return hawkeyeRawPhotoPassPopupUnlinkErrorBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPhotoPassPopupErrorStates(unlinkErrorBanner=" + this.unlinkErrorBanner + ")";
        }
    }

    /* JADX INFO: renamed from: yr.w$c, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lyr/w$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/w$e;", "reject", "Lyr/w$e;", "b", "()Lyr/w$e;", "accept", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupListOptions {

        @Nullable
        private final HawkeyeRawPhotoPassPopupOption accept;

        @Nullable
        private final HawkeyeRawPhotoPassPopupOption reject;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawPhotoPassPopupOption getAccept() {
            return this.accept;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawPhotoPassPopupOption getReject() {
            return this.reject;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawPhotoPassPopupListOptions)) {
                return false;
            }
            HawkeyeRawPhotoPassPopupListOptions hawkeyeRawPhotoPassPopupListOptions = (HawkeyeRawPhotoPassPopupListOptions) other;
            return Intrinsics.areEqual(this.reject, hawkeyeRawPhotoPassPopupListOptions.reject) && Intrinsics.areEqual(this.accept, hawkeyeRawPhotoPassPopupListOptions.accept);
        }

        public int hashCode() {
            HawkeyeRawPhotoPassPopupOption hawkeyeRawPhotoPassPopupOption = this.reject;
            int iHashCode = (hawkeyeRawPhotoPassPopupOption == null ? 0 : hawkeyeRawPhotoPassPopupOption.hashCode()) * 31;
            HawkeyeRawPhotoPassPopupOption hawkeyeRawPhotoPassPopupOption2 = this.accept;
            return iHashCode + (hawkeyeRawPhotoPassPopupOption2 != null ? hawkeyeRawPhotoPassPopupOption2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPhotoPassPopupListOptions(reject=" + this.reject + ", accept=" + this.accept + ")";
        }
    }

    /* JADX INFO: renamed from: yr.w$d, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lyr/w$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/w$f;", "unlink", "Lyr/w$f;", "a", "()Lyr/w$f;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupLoaders {

        @Nullable
        private final HawkeyeRawPhotoPassPopupText unlink;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawPhotoPassPopupText getUnlink() {
            return this.unlink;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HawkeyeRawPhotoPassPopupLoaders) && Intrinsics.areEqual(this.unlink, ((HawkeyeRawPhotoPassPopupLoaders) other).unlink);
        }

        public int hashCode() {
            HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText = this.unlink;
            if (hawkeyeRawPhotoPassPopupText == null) {
                return 0;
            }
            return hawkeyeRawPhotoPassPopupText.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPhotoPassPopupLoaders(unlink=" + this.unlink + ")";
        }
    }

    /* JADX INFO: renamed from: yr.w$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/w$e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "b", "textAccessibility", "c", "boldText", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupOption {

        @Nullable
        private final String boldText;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBoldText() {
            return this.boldText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawPhotoPassPopupOption)) {
                return false;
            }
            HawkeyeRawPhotoPassPopupOption hawkeyeRawPhotoPassPopupOption = (HawkeyeRawPhotoPassPopupOption) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawPhotoPassPopupOption.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawPhotoPassPopupOption.textAccessibility) && Intrinsics.areEqual(this.boldText, hawkeyeRawPhotoPassPopupOption.boldText);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.boldText;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPhotoPassPopupOption(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", boldText=" + this.boldText + ")";
        }
    }

    /* JADX INFO: renamed from: yr.w$f, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/w$f;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupText {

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
            if (!(other instanceof HawkeyeRawPhotoPassPopupText)) {
                return false;
            }
            HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText = (HawkeyeRawPhotoPassPopupText) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawPhotoPassPopupText.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawPhotoPassPopupText.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPhotoPassPopupText(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.w$g, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/w$g;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "c", "titleAccessibility", "d", Breadcrumb.MESSAGE_KEY, "a", "messageAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPhotoPassPopupUnlinkErrorBanner {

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
            if (!(other instanceof HawkeyeRawPhotoPassPopupUnlinkErrorBanner)) {
                return false;
            }
            HawkeyeRawPhotoPassPopupUnlinkErrorBanner hawkeyeRawPhotoPassPopupUnlinkErrorBanner = (HawkeyeRawPhotoPassPopupUnlinkErrorBanner) other;
            return Intrinsics.areEqual(this.title, hawkeyeRawPhotoPassPopupUnlinkErrorBanner.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawPhotoPassPopupUnlinkErrorBanner.titleAccessibility) && Intrinsics.areEqual(this.message, hawkeyeRawPhotoPassPopupUnlinkErrorBanner.message) && Intrinsics.areEqual(this.messageAccessibility, hawkeyeRawPhotoPassPopupUnlinkErrorBanner.messageAccessibility);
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
            return "HawkeyeRawPhotoPassPopupUnlinkErrorBanner(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawPhotoPassPopupCallToActions getCallToActions() {
        return this.callToActions;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeRawPhotoPassPopupErrorStates getErrorStates() {
        return this.errorStates;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getHeaderAssetId() {
        return this.headerAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawPhotoPassPopupText getHeaderSubtitle() {
        return this.headerSubtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeRawPhotoPassPopupText getHeaderTitle() {
        return this.headerTitle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawPhotoPassPopupContent)) {
            return false;
        }
        HawkeyeRawPhotoPassPopupContent hawkeyeRawPhotoPassPopupContent = (HawkeyeRawPhotoPassPopupContent) other;
        return Intrinsics.areEqual(this.screenTitle, hawkeyeRawPhotoPassPopupContent.screenTitle) && Intrinsics.areEqual(this.headerTitle, hawkeyeRawPhotoPassPopupContent.headerTitle) && Intrinsics.areEqual(this.headerSubtitle, hawkeyeRawPhotoPassPopupContent.headerSubtitle) && Intrinsics.areEqual(this.headerAssetId, hawkeyeRawPhotoPassPopupContent.headerAssetId) && Intrinsics.areEqual(this.loaders, hawkeyeRawPhotoPassPopupContent.loaders) && Intrinsics.areEqual(this.callToActions, hawkeyeRawPhotoPassPopupContent.callToActions) && Intrinsics.areEqual(this.errorStates, hawkeyeRawPhotoPassPopupContent.errorStates) && Intrinsics.areEqual(this.listOptions, hawkeyeRawPhotoPassPopupContent.listOptions);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeRawPhotoPassPopupListOptions getListOptions() {
        return this.listOptions;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HawkeyeRawPhotoPassPopupLoaders getLoaders() {
        return this.loaders;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeRawPhotoPassPopupText getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText = this.screenTitle;
        int iHashCode = (hawkeyeRawPhotoPassPopupText == null ? 0 : hawkeyeRawPhotoPassPopupText.hashCode()) * 31;
        HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText2 = this.headerTitle;
        int iHashCode2 = (iHashCode + (hawkeyeRawPhotoPassPopupText2 == null ? 0 : hawkeyeRawPhotoPassPopupText2.hashCode())) * 31;
        HawkeyeRawPhotoPassPopupText hawkeyeRawPhotoPassPopupText3 = this.headerSubtitle;
        int iHashCode3 = (iHashCode2 + (hawkeyeRawPhotoPassPopupText3 == null ? 0 : hawkeyeRawPhotoPassPopupText3.hashCode())) * 31;
        String str = this.headerAssetId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        HawkeyeRawPhotoPassPopupLoaders hawkeyeRawPhotoPassPopupLoaders = this.loaders;
        int iHashCode5 = (iHashCode4 + (hawkeyeRawPhotoPassPopupLoaders == null ? 0 : hawkeyeRawPhotoPassPopupLoaders.hashCode())) * 31;
        HawkeyeRawPhotoPassPopupCallToActions hawkeyeRawPhotoPassPopupCallToActions = this.callToActions;
        int iHashCode6 = (iHashCode5 + (hawkeyeRawPhotoPassPopupCallToActions == null ? 0 : hawkeyeRawPhotoPassPopupCallToActions.hashCode())) * 31;
        HawkeyeRawPhotoPassPopupErrorStates hawkeyeRawPhotoPassPopupErrorStates = this.errorStates;
        int iHashCode7 = (iHashCode6 + (hawkeyeRawPhotoPassPopupErrorStates == null ? 0 : hawkeyeRawPhotoPassPopupErrorStates.hashCode())) * 31;
        HawkeyeRawPhotoPassPopupListOptions hawkeyeRawPhotoPassPopupListOptions = this.listOptions;
        return iHashCode7 + (hawkeyeRawPhotoPassPopupListOptions != null ? hawkeyeRawPhotoPassPopupListOptions.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawPhotoPassPopupContent(screenTitle=" + this.screenTitle + ", headerTitle=" + this.headerTitle + ", headerSubtitle=" + this.headerSubtitle + ", headerAssetId=" + this.headerAssetId + ", loaders=" + this.loaders + ", callToActions=" + this.callToActions + ", errorStates=" + this.errorStates + ", listOptions=" + this.listOptions + ")";
    }
}
