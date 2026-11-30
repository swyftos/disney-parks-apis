package ur;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ur.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b-\u0010\u001f¨\u0006."}, d2 = {"Lur/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "resetPinTitle", "createOrResetPinTitle", "pinRequirements", "newPinFieldHint", "confirmPinFieldHint", "resetPinCta", "updatePinCta", "pinDisclaimer", "Lur/a$a;", "resetSuccess", "resetPinMismatchError", "resetPinFormatError", "serviceError", "pinResetLoader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lur/a$a;Lur/a$a;Lur/a$a;Lur/a$a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getResetPinTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "e", "c", "a", "g", "getUpdatePinCta", "d", "Lur/a$a;", "j", "()Lur/a$a;", "i", "h", "k", "f", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManagePinContent {

    @NotNull
    private final TextWithAccessibility confirmPinFieldHint;

    @NotNull
    private final TextWithAccessibility createOrResetPinTitle;

    @NotNull
    private final TextWithAccessibility newPinFieldHint;

    @NotNull
    private final TextWithAccessibility pinDisclaimer;

    @NotNull
    private final TextWithAccessibility pinRequirements;

    @NotNull
    private final TextWithAccessibility pinResetLoader;

    @NotNull
    private final TextWithAccessibility resetPinCta;

    @NotNull
    private final HawkeyePinChangeMessage resetPinFormatError;

    @NotNull
    private final HawkeyePinChangeMessage resetPinMismatchError;

    @NotNull
    private final TextWithAccessibility resetPinTitle;

    @NotNull
    private final HawkeyePinChangeMessage resetSuccess;

    @NotNull
    private final HawkeyePinChangeMessage serviceError;

    @NotNull
    private final TextWithAccessibility updatePinCta;

    /* JADX INFO: renamed from: ur.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lur/a$a;", StringUtils.EMPTY, StringUtils.EMPTY, "title", Breadcrumb.MESSAGE_KEY, "ctaText", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "a", "getAccessibility", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyePinChangeMessage {

        @NotNull
        private final String accessibility;

        @NotNull
        private final String ctaText;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        public HawkeyePinChangeMessage(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, Breadcrumb.MESSAGE_KEY);
            Intrinsics.checkNotNullParameter(str3, "ctaText");
            Intrinsics.checkNotNullParameter(str4, "accessibility");
            this.title = str;
            this.message = str2;
            this.ctaText = str3;
            this.accessibility = str4;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyePinChangeMessage)) {
                return false;
            }
            HawkeyePinChangeMessage hawkeyePinChangeMessage = (HawkeyePinChangeMessage) other;
            return Intrinsics.areEqual(this.title, hawkeyePinChangeMessage.title) && Intrinsics.areEqual(this.message, hawkeyePinChangeMessage.message) && Intrinsics.areEqual(this.ctaText, hawkeyePinChangeMessage.ctaText) && Intrinsics.areEqual(this.accessibility, hawkeyePinChangeMessage.accessibility);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.ctaText.hashCode()) * 31) + this.accessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyePinChangeMessage(title=" + this.title + ", message=" + this.message + ", ctaText=" + this.ctaText + ", accessibility=" + this.accessibility + ")";
        }
    }

    public HawkeyeManagePinContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull HawkeyePinChangeMessage hawkeyePinChangeMessage, @NotNull HawkeyePinChangeMessage hawkeyePinChangeMessage2, @NotNull HawkeyePinChangeMessage hawkeyePinChangeMessage3, @NotNull HawkeyePinChangeMessage hawkeyePinChangeMessage4, @NotNull TextWithAccessibility textWithAccessibility9) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "resetPinTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "createOrResetPinTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "pinRequirements");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "newPinFieldHint");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "confirmPinFieldHint");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "resetPinCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "updatePinCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "pinDisclaimer");
        Intrinsics.checkNotNullParameter(hawkeyePinChangeMessage, "resetSuccess");
        Intrinsics.checkNotNullParameter(hawkeyePinChangeMessage2, "resetPinMismatchError");
        Intrinsics.checkNotNullParameter(hawkeyePinChangeMessage3, "resetPinFormatError");
        Intrinsics.checkNotNullParameter(hawkeyePinChangeMessage4, "serviceError");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "pinResetLoader");
        this.resetPinTitle = textWithAccessibility;
        this.createOrResetPinTitle = textWithAccessibility2;
        this.pinRequirements = textWithAccessibility3;
        this.newPinFieldHint = textWithAccessibility4;
        this.confirmPinFieldHint = textWithAccessibility5;
        this.resetPinCta = textWithAccessibility6;
        this.updatePinCta = textWithAccessibility7;
        this.pinDisclaimer = textWithAccessibility8;
        this.resetSuccess = hawkeyePinChangeMessage;
        this.resetPinMismatchError = hawkeyePinChangeMessage2;
        this.resetPinFormatError = hawkeyePinChangeMessage3;
        this.serviceError = hawkeyePinChangeMessage4;
        this.pinResetLoader = textWithAccessibility9;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getConfirmPinFieldHint() {
        return this.confirmPinFieldHint;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getCreateOrResetPinTitle() {
        return this.createOrResetPinTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getNewPinFieldHint() {
        return this.newPinFieldHint;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithAccessibility getPinDisclaimer() {
        return this.pinDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextWithAccessibility getPinRequirements() {
        return this.pinRequirements;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeManagePinContent)) {
            return false;
        }
        HawkeyeManagePinContent hawkeyeManagePinContent = (HawkeyeManagePinContent) other;
        return Intrinsics.areEqual(this.resetPinTitle, hawkeyeManagePinContent.resetPinTitle) && Intrinsics.areEqual(this.createOrResetPinTitle, hawkeyeManagePinContent.createOrResetPinTitle) && Intrinsics.areEqual(this.pinRequirements, hawkeyeManagePinContent.pinRequirements) && Intrinsics.areEqual(this.newPinFieldHint, hawkeyeManagePinContent.newPinFieldHint) && Intrinsics.areEqual(this.confirmPinFieldHint, hawkeyeManagePinContent.confirmPinFieldHint) && Intrinsics.areEqual(this.resetPinCta, hawkeyeManagePinContent.resetPinCta) && Intrinsics.areEqual(this.updatePinCta, hawkeyeManagePinContent.updatePinCta) && Intrinsics.areEqual(this.pinDisclaimer, hawkeyeManagePinContent.pinDisclaimer) && Intrinsics.areEqual(this.resetSuccess, hawkeyeManagePinContent.resetSuccess) && Intrinsics.areEqual(this.resetPinMismatchError, hawkeyeManagePinContent.resetPinMismatchError) && Intrinsics.areEqual(this.resetPinFormatError, hawkeyeManagePinContent.resetPinFormatError) && Intrinsics.areEqual(this.serviceError, hawkeyeManagePinContent.serviceError) && Intrinsics.areEqual(this.pinResetLoader, hawkeyeManagePinContent.pinResetLoader);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAccessibility getPinResetLoader() {
        return this.pinResetLoader;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextWithAccessibility getResetPinCta() {
        return this.resetPinCta;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyePinChangeMessage getResetPinFormatError() {
        return this.resetPinFormatError;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.resetPinTitle.hashCode() * 31) + this.createOrResetPinTitle.hashCode()) * 31) + this.pinRequirements.hashCode()) * 31) + this.newPinFieldHint.hashCode()) * 31) + this.confirmPinFieldHint.hashCode()) * 31) + this.resetPinCta.hashCode()) * 31) + this.updatePinCta.hashCode()) * 31) + this.pinDisclaimer.hashCode()) * 31) + this.resetSuccess.hashCode()) * 31) + this.resetPinMismatchError.hashCode()) * 31) + this.resetPinFormatError.hashCode()) * 31) + this.serviceError.hashCode()) * 31) + this.pinResetLoader.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final HawkeyePinChangeMessage getResetPinMismatchError() {
        return this.resetPinMismatchError;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final HawkeyePinChangeMessage getResetSuccess() {
        return this.resetSuccess;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final HawkeyePinChangeMessage getServiceError() {
        return this.serviceError;
    }

    @NotNull
    public String toString() {
        return "HawkeyeManagePinContent(resetPinTitle=" + this.resetPinTitle + ", createOrResetPinTitle=" + this.createOrResetPinTitle + ", pinRequirements=" + this.pinRequirements + ", newPinFieldHint=" + this.newPinFieldHint + ", confirmPinFieldHint=" + this.confirmPinFieldHint + ", resetPinCta=" + this.resetPinCta + ", updatePinCta=" + this.updatePinCta + ", pinDisclaimer=" + this.pinDisclaimer + ", resetSuccess=" + this.resetSuccess + ", resetPinMismatchError=" + this.resetPinMismatchError + ", resetPinFormatError=" + this.resetPinFormatError + ", serviceError=" + this.serviceError + ", pinResetLoader=" + this.pinResetLoader + ")";
    }
}
