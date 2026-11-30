package yr;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.x, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002-+J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u0004R\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u0004R\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\r\u001a\u0004\b)\u0010\u0004R\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\r\u001a\u0004\b+\u0010\u0004R\u0019\u0010,\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u0004R\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0019\u00105\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R\u0019\u00107\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u00102¨\u00069"}, d2 = {"Lyr/x;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "updateLoading", "Ljava/lang/String;", "r", "updateLoadingAccessibility", "s", "resetTitle", "l", "resetTitleAccessibility", "m", "createOrResetTitle", "c", "createOrResetTitleAccessibility", "d", "pinRequirements", "e", "pinRequirementsAccessibility", "f", "Lyr/x$b;", "textFields", "Lyr/x$b;", "o", "()Lyr/x$b;", "updateCta", "p", "updateCtaAccessibility", "q", "resetCta", "j", "resetCtaAccessibility", "k", "bottomText", "a", "bottomTextAccessibility", "b", "Lyr/x$a;", "resetAlertSuccess", "Lyr/x$a;", "i", "()Lyr/x$a;", "resetAlertPinMismatchError", "h", "resetAlertPinFormatError", "g", "serviceError", "n", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawPinTabBarContent {

    @Nullable
    private final String bottomText;

    @Nullable
    private final String bottomTextAccessibility;

    @Nullable
    private final String createOrResetTitle;

    @Nullable
    private final String createOrResetTitleAccessibility;

    @Nullable
    private final String pinRequirements;

    @Nullable
    private final String pinRequirementsAccessibility;

    @Nullable
    private final PinResetAlertRawContent resetAlertPinFormatError;

    @Nullable
    private final PinResetAlertRawContent resetAlertPinMismatchError;

    @Nullable
    private final PinResetAlertRawContent resetAlertSuccess;

    @Nullable
    private final String resetCta;

    @Nullable
    private final String resetCtaAccessibility;

    @Nullable
    private final String resetTitle;

    @Nullable
    private final String resetTitleAccessibility;

    @Nullable
    private final PinResetAlertRawContent serviceError;

    @Nullable
    private final PinTabBarTextFieldsContent textFields;

    @Nullable
    private final String updateCta;

    @Nullable
    private final String updateCtaAccessibility;

    @Nullable
    private final String updateLoading;

    @Nullable
    private final String updateLoadingAccessibility;

    /* JADX INFO: renamed from: yr.x$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lyr/x$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "d", "titleAccessibility", "getTitleAccessibility", Breadcrumb.MESSAGE_KEY, "b", "messageAccessibility", "c", "buttonTitle", "a", "buttonTitleAccessibility", "getButtonTitleAccessibility", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PinResetAlertRawContent {

        @Nullable
        private final String buttonTitle;

        @Nullable
        private final String buttonTitleAccessibility;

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
        public final String getButtonTitle() {
            return this.buttonTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinResetAlertRawContent)) {
                return false;
            }
            PinResetAlertRawContent pinResetAlertRawContent = (PinResetAlertRawContent) other;
            return Intrinsics.areEqual(this.title, pinResetAlertRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, pinResetAlertRawContent.titleAccessibility) && Intrinsics.areEqual(this.message, pinResetAlertRawContent.message) && Intrinsics.areEqual(this.messageAccessibility, pinResetAlertRawContent.messageAccessibility) && Intrinsics.areEqual(this.buttonTitle, pinResetAlertRawContent.buttonTitle) && Intrinsics.areEqual(this.buttonTitleAccessibility, pinResetAlertRawContent.buttonTitleAccessibility);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.message;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.messageAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.buttonTitle;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.buttonTitleAccessibility;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PinResetAlertRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ", buttonTitle=" + this.buttonTitle + ", buttonTitleAccessibility=" + this.buttonTitleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.x$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/x$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "placeholder", "Ljava/lang/String;", "c", "placeholderAccessibility", "d", "confirmPlaceholder", "a", "confirmPlaceholderAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PinTabBarTextFieldsContent {

        @Nullable
        private final String confirmPlaceholder;

        @Nullable
        private final String confirmPlaceholderAccessibility;

        @Nullable
        private final String placeholder;

        @Nullable
        private final String placeholderAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getConfirmPlaceholder() {
            return this.confirmPlaceholder;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getConfirmPlaceholderAccessibility() {
            return this.confirmPlaceholderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPlaceholderAccessibility() {
            return this.placeholderAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinTabBarTextFieldsContent)) {
                return false;
            }
            PinTabBarTextFieldsContent pinTabBarTextFieldsContent = (PinTabBarTextFieldsContent) other;
            return Intrinsics.areEqual(this.placeholder, pinTabBarTextFieldsContent.placeholder) && Intrinsics.areEqual(this.placeholderAccessibility, pinTabBarTextFieldsContent.placeholderAccessibility) && Intrinsics.areEqual(this.confirmPlaceholder, pinTabBarTextFieldsContent.confirmPlaceholder) && Intrinsics.areEqual(this.confirmPlaceholderAccessibility, pinTabBarTextFieldsContent.confirmPlaceholderAccessibility);
        }

        public int hashCode() {
            String str = this.placeholder;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.placeholderAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.confirmPlaceholder;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.confirmPlaceholderAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PinTabBarTextFieldsContent(placeholder=" + this.placeholder + ", placeholderAccessibility=" + this.placeholderAccessibility + ", confirmPlaceholder=" + this.confirmPlaceholder + ", confirmPlaceholderAccessibility=" + this.confirmPlaceholderAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBottomText() {
        return this.bottomText;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBottomTextAccessibility() {
        return this.bottomTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCreateOrResetTitle() {
        return this.createOrResetTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCreateOrResetTitleAccessibility() {
        return this.createOrResetTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPinRequirements() {
        return this.pinRequirements;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawPinTabBarContent)) {
            return false;
        }
        HawkeyeRawPinTabBarContent hawkeyeRawPinTabBarContent = (HawkeyeRawPinTabBarContent) other;
        return Intrinsics.areEqual(this.updateLoading, hawkeyeRawPinTabBarContent.updateLoading) && Intrinsics.areEqual(this.updateLoadingAccessibility, hawkeyeRawPinTabBarContent.updateLoadingAccessibility) && Intrinsics.areEqual(this.resetTitle, hawkeyeRawPinTabBarContent.resetTitle) && Intrinsics.areEqual(this.resetTitleAccessibility, hawkeyeRawPinTabBarContent.resetTitleAccessibility) && Intrinsics.areEqual(this.createOrResetTitle, hawkeyeRawPinTabBarContent.createOrResetTitle) && Intrinsics.areEqual(this.createOrResetTitleAccessibility, hawkeyeRawPinTabBarContent.createOrResetTitleAccessibility) && Intrinsics.areEqual(this.pinRequirements, hawkeyeRawPinTabBarContent.pinRequirements) && Intrinsics.areEqual(this.pinRequirementsAccessibility, hawkeyeRawPinTabBarContent.pinRequirementsAccessibility) && Intrinsics.areEqual(this.textFields, hawkeyeRawPinTabBarContent.textFields) && Intrinsics.areEqual(this.updateCta, hawkeyeRawPinTabBarContent.updateCta) && Intrinsics.areEqual(this.updateCtaAccessibility, hawkeyeRawPinTabBarContent.updateCtaAccessibility) && Intrinsics.areEqual(this.resetCta, hawkeyeRawPinTabBarContent.resetCta) && Intrinsics.areEqual(this.resetCtaAccessibility, hawkeyeRawPinTabBarContent.resetCtaAccessibility) && Intrinsics.areEqual(this.bottomText, hawkeyeRawPinTabBarContent.bottomText) && Intrinsics.areEqual(this.bottomTextAccessibility, hawkeyeRawPinTabBarContent.bottomTextAccessibility) && Intrinsics.areEqual(this.resetAlertSuccess, hawkeyeRawPinTabBarContent.resetAlertSuccess) && Intrinsics.areEqual(this.resetAlertPinMismatchError, hawkeyeRawPinTabBarContent.resetAlertPinMismatchError) && Intrinsics.areEqual(this.resetAlertPinFormatError, hawkeyeRawPinTabBarContent.resetAlertPinFormatError) && Intrinsics.areEqual(this.serviceError, hawkeyeRawPinTabBarContent.serviceError);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPinRequirementsAccessibility() {
        return this.pinRequirementsAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final PinResetAlertRawContent getResetAlertPinFormatError() {
        return this.resetAlertPinFormatError;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final PinResetAlertRawContent getResetAlertPinMismatchError() {
        return this.resetAlertPinMismatchError;
    }

    public int hashCode() {
        String str = this.updateLoading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.updateLoadingAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resetTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.resetTitleAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.createOrResetTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.createOrResetTitleAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pinRequirements;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pinRequirementsAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PinTabBarTextFieldsContent pinTabBarTextFieldsContent = this.textFields;
        int iHashCode9 = (iHashCode8 + (pinTabBarTextFieldsContent == null ? 0 : pinTabBarTextFieldsContent.hashCode())) * 31;
        String str9 = this.updateCta;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.updateCtaAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.resetCta;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.resetCtaAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.bottomText;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.bottomTextAccessibility;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        PinResetAlertRawContent pinResetAlertRawContent = this.resetAlertSuccess;
        int iHashCode16 = (iHashCode15 + (pinResetAlertRawContent == null ? 0 : pinResetAlertRawContent.hashCode())) * 31;
        PinResetAlertRawContent pinResetAlertRawContent2 = this.resetAlertPinMismatchError;
        int iHashCode17 = (iHashCode16 + (pinResetAlertRawContent2 == null ? 0 : pinResetAlertRawContent2.hashCode())) * 31;
        PinResetAlertRawContent pinResetAlertRawContent3 = this.resetAlertPinFormatError;
        int iHashCode18 = (iHashCode17 + (pinResetAlertRawContent3 == null ? 0 : pinResetAlertRawContent3.hashCode())) * 31;
        PinResetAlertRawContent pinResetAlertRawContent4 = this.serviceError;
        return iHashCode18 + (pinResetAlertRawContent4 != null ? pinResetAlertRawContent4.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final PinResetAlertRawContent getResetAlertSuccess() {
        return this.resetAlertSuccess;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getResetCta() {
        return this.resetCta;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getResetCtaAccessibility() {
        return this.resetCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getResetTitle() {
        return this.resetTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getResetTitleAccessibility() {
        return this.resetTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final PinResetAlertRawContent getServiceError() {
        return this.serviceError;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final PinTabBarTextFieldsContent getTextFields() {
        return this.textFields;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getUpdateCta() {
        return this.updateCta;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getUpdateCtaAccessibility() {
        return this.updateCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getUpdateLoading() {
        return this.updateLoading;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getUpdateLoadingAccessibility() {
        return this.updateLoadingAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawPinTabBarContent(updateLoading=" + this.updateLoading + ", updateLoadingAccessibility=" + this.updateLoadingAccessibility + ", resetTitle=" + this.resetTitle + ", resetTitleAccessibility=" + this.resetTitleAccessibility + ", createOrResetTitle=" + this.createOrResetTitle + ", createOrResetTitleAccessibility=" + this.createOrResetTitleAccessibility + ", pinRequirements=" + this.pinRequirements + ", pinRequirementsAccessibility=" + this.pinRequirementsAccessibility + ", textFields=" + this.textFields + ", updateCta=" + this.updateCta + ", updateCtaAccessibility=" + this.updateCtaAccessibility + ", resetCta=" + this.resetCta + ", resetCtaAccessibility=" + this.resetCtaAccessibility + ", bottomText=" + this.bottomText + ", bottomTextAccessibility=" + this.bottomTextAccessibility + ", resetAlertSuccess=" + this.resetAlertSuccess + ", resetAlertPinMismatchError=" + this.resetAlertPinMismatchError + ", resetAlertPinFormatError=" + this.resetAlertPinFormatError + ", serviceError=" + this.serviceError + ")";
    }
}
