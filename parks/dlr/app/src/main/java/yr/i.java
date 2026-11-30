package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0014!\u001c\b&4\u001756789:;\r<=>2?@J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010-\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0019\u00100\u001a\u0004\u0018\u00010/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u0006A"}, d2 = {"Lyr/i;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "Lyr/i$a;", "assign", "Lyr/i$a;", "a", "()Lyr/i$a;", "Lyr/i$e;", "callToActions", "Lyr/i$e;", "b", "()Lyr/i$e;", "Lyr/i$h;", "currentHeaderTitle", "Lyr/i$h;", "getCurrentHeaderTitle", "()Lyr/i$h;", "Lyr/i$k;", "errorStates", "Lyr/i$k;", "d", "()Lyr/i$k;", "Lyr/i$o;", "loaders", "Lyr/i$o;", "f", "()Lyr/i$o;", "Lyr/i$p;", "reassign", "Lyr/i$p;", "g", "()Lyr/i$p;", "Lyr/i$i;", "legalDisclaimer", "Lyr/i$i;", "e", "()Lyr/i$i;", StringUtils.EMPTY, "ticketRowAccessibilitySelected", "Ljava/lang/String;", "getTicketRowAccessibilitySelected", "()Ljava/lang/String;", "ticketRowAccessibilityUnselected", "getTicketRowAccessibilityUnselected", "Lyr/i$g;", "completionMessage", "Lyr/i$g;", "c", "()Lyr/i$g;", "i", "h", "k", "o", "p", "m", "n", "t", "l", "s", "j", "q", "r", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements MagicAccessDocumentValidation {

    @Nullable
    private final HawkeyeRawAssign assign;

    @Nullable
    private final HawkeyeRawCallToActions callToActions;

    @Nullable
    private final HawkeyeRawCompletionMessages completionMessage;

    @Nullable
    private final HawkeyeRawCurrentHeaderTitle currentHeaderTitle;

    @Nullable
    private final HawkeyeRawErrorStates errorStates;

    @Nullable
    private final HawkeyeRawDisclaimer legalDisclaimer;

    @Nullable
    private final HawkeyeRawLoaders loaders;

    @Nullable
    private final HawkeyeRawReassign reassign;

    @Nullable
    private final String ticketRowAccessibilitySelected;

    @Nullable
    private final String ticketRowAccessibilityUnselected;

    /* JADX INFO: renamed from: yr.i$a, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lyr/i$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/i$m;", "headerSubtitle", "Lyr/i$m;", "a", "()Lyr/i$m;", "Lyr/i$n;", "headerTitle", "Lyr/i$n;", "b", "()Lyr/i$n;", "Lyr/i$t;", "screenTitle", "Lyr/i$t;", "c", "()Lyr/i$t;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawAssign {

        @Nullable
        private final HawkeyeRawHeaderSubtitle headerSubtitle;

        @Nullable
        private final HawkeyeRawHeaderTitle headerTitle;

        @Nullable
        private final HawkeyeRawScreenTitle screenTitle;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawHeaderSubtitle getHeaderSubtitle() {
            return this.headerSubtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawHeaderTitle getHeaderTitle() {
            return this.headerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawScreenTitle getScreenTitle() {
            return this.screenTitle;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawAssign)) {
                return false;
            }
            HawkeyeRawAssign hawkeyeRawAssign = (HawkeyeRawAssign) other;
            return Intrinsics.areEqual(this.headerSubtitle, hawkeyeRawAssign.headerSubtitle) && Intrinsics.areEqual(this.headerTitle, hawkeyeRawAssign.headerTitle) && Intrinsics.areEqual(this.screenTitle, hawkeyeRawAssign.screenTitle);
        }

        public int hashCode() {
            HawkeyeRawHeaderSubtitle hawkeyeRawHeaderSubtitle = this.headerSubtitle;
            int iHashCode = (hawkeyeRawHeaderSubtitle == null ? 0 : hawkeyeRawHeaderSubtitle.hashCode()) * 31;
            HawkeyeRawHeaderTitle hawkeyeRawHeaderTitle = this.headerTitle;
            int iHashCode2 = (iHashCode + (hawkeyeRawHeaderTitle == null ? 0 : hawkeyeRawHeaderTitle.hashCode())) * 31;
            HawkeyeRawScreenTitle hawkeyeRawScreenTitle = this.screenTitle;
            return iHashCode2 + (hawkeyeRawScreenTitle != null ? hawkeyeRawScreenTitle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawAssign(headerSubtitle=" + this.headerSubtitle + ", headerTitle=" + this.headerTitle + ", screenTitle=" + this.screenTitle + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/i$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", Breadcrumb.MESSAGE_KEY, "Ljava/lang/String;", "a", "messageAccessibility", "b", "title", "c", "titleAccessibility", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawAssignErrorBanner {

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
            if (!(other instanceof HawkeyeRawAssignErrorBanner)) {
                return false;
            }
            HawkeyeRawAssignErrorBanner hawkeyeRawAssignErrorBanner = (HawkeyeRawAssignErrorBanner) other;
            return Intrinsics.areEqual(this.message, hawkeyeRawAssignErrorBanner.message) && Intrinsics.areEqual(this.messageAccessibility, hawkeyeRawAssignErrorBanner.messageAccessibility) && Intrinsics.areEqual(this.title, hawkeyeRawAssignErrorBanner.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawAssignErrorBanner.titleAccessibility);
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.titleAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawAssignErrorBanner(message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawAssignX {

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
            if (!(other instanceof HawkeyeRawAssignX)) {
                return false;
            }
            HawkeyeRawAssignX hawkeyeRawAssignX = (HawkeyeRawAssignX) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawAssignX.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawAssignX.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawAssignX(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/i$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "c", "textAccessibility", "d", "assetId", "a", "deeplinkId", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCTA {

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
            if (!(other instanceof HawkeyeRawCTA)) {
                return false;
            }
            HawkeyeRawCTA hawkeyeRawCTA = (HawkeyeRawCTA) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawCTA.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawCTA.textAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeRawCTA.assetId) && Intrinsics.areEqual(this.deeplinkId, hawkeyeRawCTA.deeplinkId);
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
            return "HawkeyeRawCTA(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", assetId=" + this.assetId + ", deeplinkId=" + this.deeplinkId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$e, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lyr/i$e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/i$d;", "headerIconLabelCTA", "Lyr/i$d;", "a", "()Lyr/i$d;", "primaryCTA", "b", "reassignCTA", "c", "removeIconLabelCTA", "d", "secondaryCTA", "e", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCallToActions {

        @Nullable
        private final HawkeyeRawCTA headerIconLabelCTA;

        @Nullable
        private final HawkeyeRawCTA primaryCTA;

        @Nullable
        private final HawkeyeRawCTA reassignCTA;

        @Nullable
        private final HawkeyeRawCTA removeIconLabelCTA;

        @Nullable
        private final HawkeyeRawCTA secondaryCTA;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawCTA getHeaderIconLabelCTA() {
            return this.headerIconLabelCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawCTA getPrimaryCTA() {
            return this.primaryCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawCTA getReassignCTA() {
            return this.reassignCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeRawCTA getRemoveIconLabelCTA() {
            return this.removeIconLabelCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeRawCTA getSecondaryCTA() {
            return this.secondaryCTA;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawCallToActions)) {
                return false;
            }
            HawkeyeRawCallToActions hawkeyeRawCallToActions = (HawkeyeRawCallToActions) other;
            return Intrinsics.areEqual(this.headerIconLabelCTA, hawkeyeRawCallToActions.headerIconLabelCTA) && Intrinsics.areEqual(this.primaryCTA, hawkeyeRawCallToActions.primaryCTA) && Intrinsics.areEqual(this.reassignCTA, hawkeyeRawCallToActions.reassignCTA) && Intrinsics.areEqual(this.removeIconLabelCTA, hawkeyeRawCallToActions.removeIconLabelCTA) && Intrinsics.areEqual(this.secondaryCTA, hawkeyeRawCallToActions.secondaryCTA);
        }

        public int hashCode() {
            HawkeyeRawCTA hawkeyeRawCTA = this.headerIconLabelCTA;
            int iHashCode = (hawkeyeRawCTA == null ? 0 : hawkeyeRawCTA.hashCode()) * 31;
            HawkeyeRawCTA hawkeyeRawCTA2 = this.primaryCTA;
            int iHashCode2 = (iHashCode + (hawkeyeRawCTA2 == null ? 0 : hawkeyeRawCTA2.hashCode())) * 31;
            HawkeyeRawCTA hawkeyeRawCTA3 = this.reassignCTA;
            int iHashCode3 = (iHashCode2 + (hawkeyeRawCTA3 == null ? 0 : hawkeyeRawCTA3.hashCode())) * 31;
            HawkeyeRawCTA hawkeyeRawCTA4 = this.removeIconLabelCTA;
            int iHashCode4 = (iHashCode3 + (hawkeyeRawCTA4 == null ? 0 : hawkeyeRawCTA4.hashCode())) * 31;
            HawkeyeRawCTA hawkeyeRawCTA5 = this.secondaryCTA;
            return iHashCode4 + (hawkeyeRawCTA5 != null ? hawkeyeRawCTA5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawCallToActions(headerIconLabelCTA=" + this.headerIconLabelCTA + ", primaryCTA=" + this.primaryCTA + ", reassignCTA=" + this.reassignCTA + ", removeIconLabelCTA=" + this.removeIconLabelCTA + ", secondaryCTA=" + this.secondaryCTA + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$f, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/i$f;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "b", "textAccessibility", "c", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCompletionMessage {

        @Nullable
        private final String assetId;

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
            if (!(other instanceof HawkeyeRawCompletionMessage)) {
                return false;
            }
            HawkeyeRawCompletionMessage hawkeyeRawCompletionMessage = (HawkeyeRawCompletionMessage) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawCompletionMessage.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawCompletionMessage.textAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeRawCompletionMessage.assetId);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.assetId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawCompletionMessage(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$g, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lyr/i$g;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/i$f;", "remove", "Lyr/i$f;", "c", "()Lyr/i$f;", "assign", "a", "reassign", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCompletionMessages {

        @Nullable
        private final HawkeyeRawCompletionMessage assign;

        @Nullable
        private final HawkeyeRawCompletionMessage reassign;

        @Nullable
        private final HawkeyeRawCompletionMessage remove;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawCompletionMessage getAssign() {
            return this.assign;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawCompletionMessage getReassign() {
            return this.reassign;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawCompletionMessage getRemove() {
            return this.remove;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawCompletionMessages)) {
                return false;
            }
            HawkeyeRawCompletionMessages hawkeyeRawCompletionMessages = (HawkeyeRawCompletionMessages) other;
            return Intrinsics.areEqual(this.remove, hawkeyeRawCompletionMessages.remove) && Intrinsics.areEqual(this.assign, hawkeyeRawCompletionMessages.assign) && Intrinsics.areEqual(this.reassign, hawkeyeRawCompletionMessages.reassign);
        }

        public int hashCode() {
            HawkeyeRawCompletionMessage hawkeyeRawCompletionMessage = this.remove;
            int iHashCode = (hawkeyeRawCompletionMessage == null ? 0 : hawkeyeRawCompletionMessage.hashCode()) * 31;
            HawkeyeRawCompletionMessage hawkeyeRawCompletionMessage2 = this.assign;
            int iHashCode2 = (iHashCode + (hawkeyeRawCompletionMessage2 == null ? 0 : hawkeyeRawCompletionMessage2.hashCode())) * 31;
            HawkeyeRawCompletionMessage hawkeyeRawCompletionMessage3 = this.reassign;
            return iHashCode2 + (hawkeyeRawCompletionMessage3 != null ? hawkeyeRawCompletionMessage3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawCompletionMessages(remove=" + this.remove + ", assign=" + this.assign + ", reassign=" + this.reassign + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$h, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$h;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "getText", "textAccessibility", "getTextAccessibility", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCurrentHeaderTitle {

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawCurrentHeaderTitle)) {
                return false;
            }
            HawkeyeRawCurrentHeaderTitle hawkeyeRawCurrentHeaderTitle = (HawkeyeRawCurrentHeaderTitle) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawCurrentHeaderTitle.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawCurrentHeaderTitle.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawCurrentHeaderTitle(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$i, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/i$i;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "paragraph", "Ljava/lang/String;", "c", "paragraphAccessibility", "d", "deeplinkId", "a", "deeplinkText", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawDisclaimer {

        @Nullable
        private final String deeplinkId;

        @Nullable
        private final String deeplinkText;

        @Nullable
        private final String paragraph;

        @Nullable
        private final String paragraphAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeeplinkText() {
            return this.deeplinkText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getParagraphAccessibility() {
            return this.paragraphAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawDisclaimer)) {
                return false;
            }
            HawkeyeRawDisclaimer hawkeyeRawDisclaimer = (HawkeyeRawDisclaimer) other;
            return Intrinsics.areEqual(this.paragraph, hawkeyeRawDisclaimer.paragraph) && Intrinsics.areEqual(this.paragraphAccessibility, hawkeyeRawDisclaimer.paragraphAccessibility) && Intrinsics.areEqual(this.deeplinkId, hawkeyeRawDisclaimer.deeplinkId) && Intrinsics.areEqual(this.deeplinkText, hawkeyeRawDisclaimer.deeplinkText);
        }

        public int hashCode() {
            String str = this.paragraph;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.paragraphAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deeplinkId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.deeplinkText;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawDisclaimer(paragraph=" + this.paragraph + ", paragraphAccessibility=" + this.paragraphAccessibility + ", deeplinkId=" + this.deeplinkId + ", deeplinkText=" + this.deeplinkText + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$j, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/i$j;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", Breadcrumb.MESSAGE_KEY, "Ljava/lang/String;", "a", "messageAccessibility", "b", "title", "c", "titleAccessibility", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawErrorBanner {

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
            if (!(other instanceof HawkeyeRawErrorBanner)) {
                return false;
            }
            HawkeyeRawErrorBanner hawkeyeRawErrorBanner = (HawkeyeRawErrorBanner) other;
            return Intrinsics.areEqual(this.message, hawkeyeRawErrorBanner.message) && Intrinsics.areEqual(this.messageAccessibility, hawkeyeRawErrorBanner.messageAccessibility) && Intrinsics.areEqual(this.title, hawkeyeRawErrorBanner.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawErrorBanner.titleAccessibility);
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.titleAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawErrorBanner(message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$k, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lyr/i$k;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/i$b;", "assignErrorBanner", "Lyr/i$b;", "a", "()Lyr/i$b;", "Lyr/i$l;", "fullScreenError", "Lyr/i$l;", "b", "()Lyr/i$l;", "Lyr/i$s;", "removeErrorBanner", "Lyr/i$s;", "c", "()Lyr/i$s;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawErrorStates {

        @Nullable
        private final HawkeyeRawAssignErrorBanner assignErrorBanner;

        @Nullable
        private final HawkeyeRawFullScreenError fullScreenError;

        @Nullable
        private final HawkeyeRawRemoveErrorBanner removeErrorBanner;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawAssignErrorBanner getAssignErrorBanner() {
            return this.assignErrorBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawFullScreenError getFullScreenError() {
            return this.fullScreenError;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawRemoveErrorBanner getRemoveErrorBanner() {
            return this.removeErrorBanner;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawErrorStates)) {
                return false;
            }
            HawkeyeRawErrorStates hawkeyeRawErrorStates = (HawkeyeRawErrorStates) other;
            return Intrinsics.areEqual(this.assignErrorBanner, hawkeyeRawErrorStates.assignErrorBanner) && Intrinsics.areEqual(this.fullScreenError, hawkeyeRawErrorStates.fullScreenError) && Intrinsics.areEqual(this.removeErrorBanner, hawkeyeRawErrorStates.removeErrorBanner);
        }

        public int hashCode() {
            HawkeyeRawAssignErrorBanner hawkeyeRawAssignErrorBanner = this.assignErrorBanner;
            int iHashCode = (hawkeyeRawAssignErrorBanner == null ? 0 : hawkeyeRawAssignErrorBanner.hashCode()) * 31;
            HawkeyeRawFullScreenError hawkeyeRawFullScreenError = this.fullScreenError;
            int iHashCode2 = (iHashCode + (hawkeyeRawFullScreenError == null ? 0 : hawkeyeRawFullScreenError.hashCode())) * 31;
            HawkeyeRawRemoveErrorBanner hawkeyeRawRemoveErrorBanner = this.removeErrorBanner;
            return iHashCode2 + (hawkeyeRawRemoveErrorBanner != null ? hawkeyeRawRemoveErrorBanner.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawErrorStates(assignErrorBanner=" + this.assignErrorBanner + ", fullScreenError=" + this.fullScreenError + ", removeErrorBanner=" + this.removeErrorBanner + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$l, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004¨\u0006\u0018"}, d2 = {"Lyr/i$l;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", "Lyr/i$j;", "errorBanner", "Lyr/i$j;", "b", "()Lyr/i$j;", Breadcrumb.MESSAGE_KEY, "c", "messageAccessibility", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawFullScreenError {

        @Nullable
        private final String assetId;

        @Nullable
        private final HawkeyeRawErrorBanner errorBanner;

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
        public final HawkeyeRawErrorBanner getErrorBanner() {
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
            if (!(other instanceof HawkeyeRawFullScreenError)) {
                return false;
            }
            HawkeyeRawFullScreenError hawkeyeRawFullScreenError = (HawkeyeRawFullScreenError) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawFullScreenError.assetId) && Intrinsics.areEqual(this.errorBanner, hawkeyeRawFullScreenError.errorBanner) && Intrinsics.areEqual(this.message, hawkeyeRawFullScreenError.message) && Intrinsics.areEqual(this.messageAccessibility, hawkeyeRawFullScreenError.messageAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            HawkeyeRawErrorBanner hawkeyeRawErrorBanner = this.errorBanner;
            int iHashCode2 = (iHashCode + (hawkeyeRawErrorBanner == null ? 0 : hawkeyeRawErrorBanner.hashCode())) * 31;
            String str2 = this.message;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.messageAccessibility;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawFullScreenError(assetId=" + this.assetId + ", errorBanner=" + this.errorBanner + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$m, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$m;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawHeaderSubtitle {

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
            if (!(other instanceof HawkeyeRawHeaderSubtitle)) {
                return false;
            }
            HawkeyeRawHeaderSubtitle hawkeyeRawHeaderSubtitle = (HawkeyeRawHeaderSubtitle) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawHeaderSubtitle.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawHeaderSubtitle.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawHeaderSubtitle(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$n, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$n;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawHeaderTitle {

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
            if (!(other instanceof HawkeyeRawHeaderTitle)) {
                return false;
            }
            HawkeyeRawHeaderTitle hawkeyeRawHeaderTitle = (HawkeyeRawHeaderTitle) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawHeaderTitle.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawHeaderTitle.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawHeaderTitle(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$o, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lyr/i$o;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/i$c;", "assign", "Lyr/i$c;", "a", "()Lyr/i$c;", "Lyr/i$q;", "refresh", "Lyr/i$q;", "b", "()Lyr/i$q;", "Lyr/i$r;", "remove", "Lyr/i$r;", "c", "()Lyr/i$r;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawLoaders {

        @Nullable
        private final HawkeyeRawAssignX assign;

        @Nullable
        private final HawkeyeRawRefresh refresh;

        @Nullable
        private final HawkeyeRawRemove remove;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawAssignX getAssign() {
            return this.assign;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawRefresh getRefresh() {
            return this.refresh;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawRemove getRemove() {
            return this.remove;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawLoaders)) {
                return false;
            }
            HawkeyeRawLoaders hawkeyeRawLoaders = (HawkeyeRawLoaders) other;
            return Intrinsics.areEqual(this.assign, hawkeyeRawLoaders.assign) && Intrinsics.areEqual(this.refresh, hawkeyeRawLoaders.refresh) && Intrinsics.areEqual(this.remove, hawkeyeRawLoaders.remove);
        }

        public int hashCode() {
            HawkeyeRawAssignX hawkeyeRawAssignX = this.assign;
            int iHashCode = (hawkeyeRawAssignX == null ? 0 : hawkeyeRawAssignX.hashCode()) * 31;
            HawkeyeRawRefresh hawkeyeRawRefresh = this.refresh;
            int iHashCode2 = (iHashCode + (hawkeyeRawRefresh == null ? 0 : hawkeyeRawRefresh.hashCode())) * 31;
            HawkeyeRawRemove hawkeyeRawRemove = this.remove;
            return iHashCode2 + (hawkeyeRawRemove != null ? hawkeyeRawRemove.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawLoaders(assign=" + this.assign + ", refresh=" + this.refresh + ", remove=" + this.remove + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$p, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lyr/i$p;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/i$m;", "headerSubtitle", "Lyr/i$m;", "b", "()Lyr/i$m;", "Lyr/i$n;", "headerTitle", "Lyr/i$n;", "c", "()Lyr/i$n;", "currentHeaderTitle", "a", "Lyr/i$t;", "screenTitle", "Lyr/i$t;", "d", "()Lyr/i$t;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawReassign {

        @Nullable
        private final HawkeyeRawHeaderTitle currentHeaderTitle;

        @Nullable
        private final HawkeyeRawHeaderSubtitle headerSubtitle;

        @Nullable
        private final HawkeyeRawHeaderTitle headerTitle;

        @Nullable
        private final HawkeyeRawScreenTitle screenTitle;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawHeaderTitle getCurrentHeaderTitle() {
            return this.currentHeaderTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawHeaderSubtitle getHeaderSubtitle() {
            return this.headerSubtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawHeaderTitle getHeaderTitle() {
            return this.headerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeRawScreenTitle getScreenTitle() {
            return this.screenTitle;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawReassign)) {
                return false;
            }
            HawkeyeRawReassign hawkeyeRawReassign = (HawkeyeRawReassign) other;
            return Intrinsics.areEqual(this.headerSubtitle, hawkeyeRawReassign.headerSubtitle) && Intrinsics.areEqual(this.headerTitle, hawkeyeRawReassign.headerTitle) && Intrinsics.areEqual(this.currentHeaderTitle, hawkeyeRawReassign.currentHeaderTitle) && Intrinsics.areEqual(this.screenTitle, hawkeyeRawReassign.screenTitle);
        }

        public int hashCode() {
            HawkeyeRawHeaderSubtitle hawkeyeRawHeaderSubtitle = this.headerSubtitle;
            int iHashCode = (hawkeyeRawHeaderSubtitle == null ? 0 : hawkeyeRawHeaderSubtitle.hashCode()) * 31;
            HawkeyeRawHeaderTitle hawkeyeRawHeaderTitle = this.headerTitle;
            int iHashCode2 = (iHashCode + (hawkeyeRawHeaderTitle == null ? 0 : hawkeyeRawHeaderTitle.hashCode())) * 31;
            HawkeyeRawHeaderTitle hawkeyeRawHeaderTitle2 = this.currentHeaderTitle;
            int iHashCode3 = (iHashCode2 + (hawkeyeRawHeaderTitle2 == null ? 0 : hawkeyeRawHeaderTitle2.hashCode())) * 31;
            HawkeyeRawScreenTitle hawkeyeRawScreenTitle = this.screenTitle;
            return iHashCode3 + (hawkeyeRawScreenTitle != null ? hawkeyeRawScreenTitle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawReassign(headerSubtitle=" + this.headerSubtitle + ", headerTitle=" + this.headerTitle + ", currentHeaderTitle=" + this.currentHeaderTitle + ", screenTitle=" + this.screenTitle + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$q, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$q;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawRefresh {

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
            if (!(other instanceof HawkeyeRawRefresh)) {
                return false;
            }
            HawkeyeRawRefresh hawkeyeRawRefresh = (HawkeyeRawRefresh) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawRefresh.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawRefresh.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawRefresh(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$r, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$r;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawRemove {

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
            if (!(other instanceof HawkeyeRawRemove)) {
                return false;
            }
            HawkeyeRawRemove hawkeyeRawRemove = (HawkeyeRawRemove) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawRemove.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawRemove.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawRemove(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$s, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/i$s;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", Breadcrumb.MESSAGE_KEY, "Ljava/lang/String;", "a", "messageAccessibility", "b", "title", "c", "titleAccessibility", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawRemoveErrorBanner {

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
            if (!(other instanceof HawkeyeRawRemoveErrorBanner)) {
                return false;
            }
            HawkeyeRawRemoveErrorBanner hawkeyeRawRemoveErrorBanner = (HawkeyeRawRemoveErrorBanner) other;
            return Intrinsics.areEqual(this.message, hawkeyeRawRemoveErrorBanner.message) && Intrinsics.areEqual(this.messageAccessibility, hawkeyeRawRemoveErrorBanner.messageAccessibility) && Intrinsics.areEqual(this.title, hawkeyeRawRemoveErrorBanner.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawRemoveErrorBanner.titleAccessibility);
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.titleAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawRemoveErrorBanner(message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.i$t, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/i$t;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawScreenTitle {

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
            if (!(other instanceof HawkeyeRawScreenTitle)) {
                return false;
            }
            HawkeyeRawScreenTitle hawkeyeRawScreenTitle = (HawkeyeRawScreenTitle) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawScreenTitle.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawScreenTitle.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawScreenTitle(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawAssign getAssign() {
        return this.assign;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeRawCallToActions getCallToActions() {
        return this.callToActions;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeRawCompletionMessages getCompletionMessage() {
        return this.completionMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawErrorStates getErrorStates() {
        return this.errorStates;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeRawDisclaimer getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeRawLoaders getLoaders() {
        return this.loaders;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HawkeyeRawReassign getReassign() {
        return this.reassign;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return this.legalDisclaimer == null ? new MagicAccessDocumentValidation.ValidationResult.Failed("legalDisclaimer") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
