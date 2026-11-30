package yr;

import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002$&J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010\tR\u0019\u0010!\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010\tR\u0019\u0010#\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010\tR\u0019\u0010%\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010\tR\u0019\u0010'\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010\tR\u0019\u0010)\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010\tR\u0019\u0010+\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\tR\u0019\u0010-\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010\u0007\u001a\u0004\b.\u0010\tR\u0019\u0010/\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u0010\tR\u0019\u00101\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u0010\tR\u0019\u00103\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b3\u0010\u0007\u001a\u0004\b4\u0010\tR\u0019\u00105\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u0010\tR\u0019\u00107\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u0010\tR\u0019\u00109\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b9\u0010\u0007\u001a\u0004\b:\u0010\tR\u0019\u0010<\u001a\u0004\u0018\u00010;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010A\u001a\u0004\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lyr/j;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "screenTitle", "Ljava/lang/String;", "w", "()Ljava/lang/String;", "screenTitleAccessibility", "x", "backgroundAssetId", "i", "header", "p", "headerAccessibility", "q", "subHeader", "y", "subHeaderAccessibility", "z", "continueCta", "m", "continueCtaAccessibility", "n", StringUtils.EMPTY, "continueCtaShouldSkipToCompletionPage", "Ljava/lang/Boolean;", "o", "()Ljava/lang/Boolean;", "meSuffix", "u", "meSuffixAccessibility", "v", "addGuest", "a", "addGuestAccessibility", "b", "addGuestDeeplinkId", "c", "assetID", "d", "bandIdTitle", "j", "bandIdTitleAccessibility", "k", "assignFailedErrorTitle", "g", "assignFailedErrorTitleAccessibility", "h", "assignFailedErrorMessage", "e", "assignFailedErrorMessageAccessibility", "f", "loadingMessage", "s", "loadingMessageAccessibility", "t", "Lyr/j$a;", "completionMessage", "Lyr/j$a;", "l", "()Lyr/j$a;", "Lyr/j$b;", "legalDisclaimer", "Lyr/j$b;", "r", "()Lyr/j$b;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements MagicAccessDocumentValidation {

    @Nullable
    private final String addGuest;

    @Nullable
    private final String addGuestAccessibility;

    @Nullable
    private final String addGuestDeeplinkId;

    @Nullable
    private final String assetID;

    @Nullable
    private final String assignFailedErrorMessage;

    @Nullable
    private final String assignFailedErrorMessageAccessibility;

    @Nullable
    private final String assignFailedErrorTitle;

    @Nullable
    private final String assignFailedErrorTitleAccessibility;

    @Nullable
    private final String backgroundAssetId;

    @Nullable
    private final String bandIdTitle;

    @Nullable
    private final String bandIdTitleAccessibility;

    @Nullable
    private final CompletionMessageRawContent completionMessage;

    @Nullable
    private final String continueCta;

    @Nullable
    private final String continueCtaAccessibility;

    @Nullable
    private final Boolean continueCtaShouldSkipToCompletionPage;

    @Nullable
    private final String header;

    @Nullable
    private final String headerAccessibility;

    @Nullable
    private final LegalDisclaimerRawContent legalDisclaimer;

    @Nullable
    private final String loadingMessage;

    @Nullable
    private final String loadingMessageAccessibility;

    @Nullable
    private final String meSuffix;

    @Nullable
    private final String meSuffixAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final String subHeader;

    @Nullable
    private final String subHeaderAccessibility;

    /* JADX INFO: renamed from: yr.j$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/j$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "b", "textAccessibility", "c", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CompletionMessageRawContent {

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
            if (!(other instanceof CompletionMessageRawContent)) {
                return false;
            }
            CompletionMessageRawContent completionMessageRawContent = (CompletionMessageRawContent) other;
            return Intrinsics.areEqual(this.text, completionMessageRawContent.text) && Intrinsics.areEqual(this.textAccessibility, completionMessageRawContent.textAccessibility) && Intrinsics.areEqual(this.assetId, completionMessageRawContent.assetId);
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
            return "CompletionMessageRawContent(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.j$b, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0007R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lyr/j$b;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "paragraph", "Ljava/lang/String;", "b", "paragraphAccessibility", "c", "Lyr/j$b$a;", Constants.INVITATION_TYPE_LINK, "Lyr/j$b$a;", "a", "()Lyr/j$b$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalDisclaimerRawContent implements MagicAccessDocumentValidation {

        @Nullable
        private final LinkRawContent link;

        @Nullable
        private final String paragraph;

        @Nullable
        private final String paragraphAccessibility;

        /* JADX INFO: renamed from: yr.j$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lyr/j$b$a;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "url", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LinkRawContent implements MagicAccessDocumentValidation {

            @Nullable
            private final String text;

            @Nullable
            private final String url;

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LinkRawContent)) {
                    return false;
                }
                LinkRawContent linkRawContent = (LinkRawContent) other;
                return Intrinsics.areEqual(this.text, linkRawContent.text) && Intrinsics.areEqual(this.url, linkRawContent.url);
            }

            public int hashCode() {
                String str = this.text;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.url;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public MagicAccessDocumentValidation.ValidationResult isValid() {
                String str = this.text;
                if (str == null || str.length() == 0) {
                    return new MagicAccessDocumentValidation.ValidationResult.Failed("text");
                }
                String str2 = this.url;
                return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("url") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
            }

            @NotNull
            public String toString() {
                return "LinkRawContent(text=" + this.text + ", url=" + this.url + ")";
            }
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final LinkRawContent getLink() {
            return this.link;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getParagraphAccessibility() {
            return this.paragraphAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalDisclaimerRawContent)) {
                return false;
            }
            LegalDisclaimerRawContent legalDisclaimerRawContent = (LegalDisclaimerRawContent) other;
            return Intrinsics.areEqual(this.paragraph, legalDisclaimerRawContent.paragraph) && Intrinsics.areEqual(this.paragraphAccessibility, legalDisclaimerRawContent.paragraphAccessibility) && Intrinsics.areEqual(this.link, legalDisclaimerRawContent.link);
        }

        public int hashCode() {
            String str = this.paragraph;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.paragraphAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            LinkRawContent linkRawContent = this.link;
            return iHashCode2 + (linkRawContent != null ? linkRawContent.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            String str = this.paragraph;
            if (str == null || str.length() == 0) {
                return new MagicAccessDocumentValidation.ValidationResult.Failed("paragraph");
            }
            String str2 = this.paragraphAccessibility;
            if (str2 == null || str2.length() == 0) {
                return new MagicAccessDocumentValidation.ValidationResult.Failed("paragraphAccessibility");
            }
            LinkRawContent linkRawContent = this.link;
            return linkRawContent == null ? new MagicAccessDocumentValidation.ValidationResult.Failed(Constants.INVITATION_TYPE_LINK) : linkRawContent.isValid();
        }

        @NotNull
        public String toString() {
            return "LegalDisclaimerRawContent(paragraph=" + this.paragraph + ", paragraphAccessibility=" + this.paragraphAccessibility + ", link=" + this.link + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddGuest() {
        return this.addGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAddGuestAccessibility() {
        return this.addGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAddGuestDeeplinkId() {
        return this.addGuestDeeplinkId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAssetID() {
        return this.assetID;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAssignFailedErrorMessage() {
        return this.assignFailedErrorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getAssignFailedErrorMessageAccessibility() {
        return this.assignFailedErrorMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getAssignFailedErrorTitle() {
        return this.assignFailedErrorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getAssignFailedErrorTitleAccessibility() {
        return this.assignFailedErrorTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getBackgroundAssetId() {
        return this.backgroundAssetId;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        MagicAccessDocumentValidation.ValidationResult failed;
        MagicAccessDocumentValidation.ValidationResult.Failed failed2 = this.screenTitle == null ? new MagicAccessDocumentValidation.ValidationResult.Failed("screenTitle") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        LegalDisclaimerRawContent legalDisclaimerRawContent = this.legalDisclaimer;
        if (legalDisclaimerRawContent == null || (failed = legalDisclaimerRawContent.isValid()) == null) {
            failed = new MagicAccessDocumentValidation.ValidationResult.Failed("legalDisclaimer");
        }
        return failed2.plus(failed);
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getBandIdTitle() {
        return this.bandIdTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getBandIdTitleAccessibility() {
        return this.bandIdTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final CompletionMessageRawContent getCompletionMessage() {
        return this.completionMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getContinueCta() {
        return this.continueCta;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getContinueCtaAccessibility() {
        return this.continueCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getContinueCtaShouldSkipToCompletionPage() {
        return this.continueCtaShouldSkipToCompletionPage;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getHeaderAccessibility() {
        return this.headerAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final LegalDisclaimerRawContent getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getLoadingMessageAccessibility() {
        return this.loadingMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getMeSuffix() {
        return this.meSuffix;
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getMeSuffixAccessibility() {
        return this.meSuffixAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getSubHeaderAccessibility() {
        return this.subHeaderAccessibility;
    }
}
