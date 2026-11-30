package er;

import android.text.SpannableString;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yq.DeepLinkDestination;

/* JADX INFO: renamed from: er.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b%\b\u0086\b\u0018\u0000 E2\u00020\u0001:\u0003951B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\f\u0012\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b3\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b7\u0010)R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b;\u0010)R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0016\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0016\u00104\u001a\u0004\bB\u00106R\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\bC\u00106R\u0017\u0010\u0018\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0018\u00104\u001a\u0004\bD\u00106¨\u0006F"}, d2 = {"Ler/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "guestListTitle", "guestListDescription", "continueButtonText", StringUtils.EMPTY, "continueCtaShouldSkipToCompletionPage", "Ler/a$b;", "addGuestCta", "bandIdText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "backgroundImage", "meSuffixText", "Lwq/c;", "assignError", "loadingMessage", "Lwq/e;", "completionMessage", "Ler/a$c;", "legalDisclaimer", "ticketIconAsset", "passIconAsset", "specialEventIconAsset", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLer/a$b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/c;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Ler/a$c;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", StringUtils.EMPTY, "band", "d", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "l", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "i", "h", "f", "Z", "g", "()Z", "Ler/a$b;", "a", "()Ler/a$b;", "getBandIdText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMeSuffixText", "Lwq/c;", "b", "()Lwq/c;", "k", "Lwq/e;", "e", "()Lwq/e;", "Ler/a$c;", "j", "()Ler/a$c;", "getTicketIconAsset", "getPassIconAsset", "getSpecialEventIconAsset", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeAssignGuestContent {

    @NotNull
    private static final String BAND_ID = "{bandId}";

    @NotNull
    private final HawkeyeAddAGuestCta addGuestCta;

    @NotNull
    private final HawkeyeErrorBannerScreenContent assignError;

    @NotNull
    private final MAAssetType backgroundImage;

    @NotNull
    private final TextWithAccessibility bandIdText;

    @NotNull
    private final HawkeyeTextWithIcon completionMessage;

    @NotNull
    private final TextWithAccessibility continueButtonText;
    private final boolean continueCtaShouldSkipToCompletionPage;

    @NotNull
    private final TextWithAccessibility guestListDescription;

    @NotNull
    private final TextWithAccessibility guestListTitle;

    @NotNull
    private final HawkeyeAddGuestLegalDisclaimer legalDisclaimer;

    @NotNull
    private final TextWithAccessibility loadingMessage;

    @NotNull
    private final TextWithAccessibility meSuffixText;

    @NotNull
    private final MAAssetType passIconAsset;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final MAAssetType specialEventIconAsset;

    @NotNull
    private final MAAssetType ticketIconAsset;

    /* JADX INFO: renamed from: er.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ler/a$b;", StringUtils.EMPTY, "Lwq/e;", "textWithIcon", "Lyq/a;", "deeplink", "<init>", "(Lwq/e;Lyq/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "b", "()Lwq/e;", "Lyq/a;", "a", "()Lyq/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeAddAGuestCta {

        @Nullable
        private final DeepLinkDestination deeplink;

        @NotNull
        private final HawkeyeTextWithIcon textWithIcon;

        public HawkeyeAddAGuestCta(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @Nullable DeepLinkDestination deepLinkDestination) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "textWithIcon");
            this.textWithIcon = hawkeyeTextWithIcon;
            this.deeplink = deepLinkDestination;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeepLinkDestination getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeTextWithIcon getTextWithIcon() {
            return this.textWithIcon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeAddAGuestCta)) {
                return false;
            }
            HawkeyeAddAGuestCta hawkeyeAddAGuestCta = (HawkeyeAddAGuestCta) other;
            return Intrinsics.areEqual(this.textWithIcon, hawkeyeAddAGuestCta.textWithIcon) && Intrinsics.areEqual(this.deeplink, hawkeyeAddAGuestCta.deeplink);
        }

        public int hashCode() {
            int iHashCode = this.textWithIcon.hashCode() * 31;
            DeepLinkDestination deepLinkDestination = this.deeplink;
            return iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode());
        }

        @NotNull
        public String toString() {
            return "HawkeyeAddAGuestCta(textWithIcon=" + this.textWithIcon + ", deeplink=" + this.deeplink + ")";
        }
    }

    /* JADX INFO: renamed from: er.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Ler/a$c;", StringUtils.EMPTY, "Landroid/text/SpannableString;", "spannableText", StringUtils.EMPTY, "url", "accessibilityText", "<init>", "(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Landroid/text/SpannableString;", "a", "()Landroid/text/SpannableString;", "Ljava/lang/String;", "b", "getAccessibilityText", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeAddGuestLegalDisclaimer {

        @NotNull
        private final String accessibilityText;

        @NotNull
        private final SpannableString spannableText;

        @NotNull
        private final String url;

        public HawkeyeAddGuestLegalDisclaimer(@NotNull SpannableString spannableString, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(spannableString, "spannableText");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(str2, "accessibilityText");
            this.spannableText = spannableString;
            this.url = str;
            this.accessibilityText = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final SpannableString getSpannableText() {
            return this.spannableText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeAddGuestLegalDisclaimer)) {
                return false;
            }
            HawkeyeAddGuestLegalDisclaimer hawkeyeAddGuestLegalDisclaimer = (HawkeyeAddGuestLegalDisclaimer) other;
            return Intrinsics.areEqual(this.spannableText, hawkeyeAddGuestLegalDisclaimer.spannableText) && Intrinsics.areEqual(this.url, hawkeyeAddGuestLegalDisclaimer.url) && Intrinsics.areEqual(this.accessibilityText, hawkeyeAddGuestLegalDisclaimer.accessibilityText);
        }

        public int hashCode() {
            return (((this.spannableText.hashCode() * 31) + this.url.hashCode()) * 31) + this.accessibilityText.hashCode();
        }

        @NotNull
        public String toString() {
            SpannableString spannableString = this.spannableText;
            return "HawkeyeAddGuestLegalDisclaimer(spannableText=" + ((Object) spannableString) + ", url=" + this.url + ", accessibilityText=" + this.accessibilityText + ")";
        }
    }

    public HawkeyeAssignGuestContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, boolean z, @NotNull HawkeyeAddAGuestCta hawkeyeAddAGuestCta, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeAddGuestLegalDisclaimer hawkeyeAddGuestLegalDisclaimer, @NotNull MAAssetType mAAssetType2, @NotNull MAAssetType mAAssetType3, @NotNull MAAssetType mAAssetType4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "guestListTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "guestListDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "continueButtonText");
        Intrinsics.checkNotNullParameter(hawkeyeAddAGuestCta, "addGuestCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "bandIdText");
        Intrinsics.checkNotNullParameter(mAAssetType, "backgroundImage");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "meSuffixText");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "assignError");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "loadingMessage");
        Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "completionMessage");
        Intrinsics.checkNotNullParameter(hawkeyeAddGuestLegalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(mAAssetType2, "ticketIconAsset");
        Intrinsics.checkNotNullParameter(mAAssetType3, "passIconAsset");
        Intrinsics.checkNotNullParameter(mAAssetType4, "specialEventIconAsset");
        this.screenTitle = textWithAccessibility;
        this.guestListTitle = textWithAccessibility2;
        this.guestListDescription = textWithAccessibility3;
        this.continueButtonText = textWithAccessibility4;
        this.continueCtaShouldSkipToCompletionPage = z;
        this.addGuestCta = hawkeyeAddAGuestCta;
        this.bandIdText = textWithAccessibility5;
        this.backgroundImage = mAAssetType;
        this.meSuffixText = textWithAccessibility6;
        this.assignError = hawkeyeErrorBannerScreenContent;
        this.loadingMessage = textWithAccessibility7;
        this.completionMessage = hawkeyeTextWithIcon;
        this.legalDisclaimer = hawkeyeAddGuestLegalDisclaimer;
        this.ticketIconAsset = mAAssetType2;
        this.passIconAsset = mAAssetType3;
        this.specialEventIconAsset = mAAssetType4;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeAddAGuestCta getAddGuestCta() {
        return this.addGuestCta;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeErrorBannerScreenContent getAssignError() {
        return this.assignError;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MAAssetType getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final String d(@NotNull String band) {
        Intrinsics.checkNotNullParameter(band, "band");
        return StringsKt.replace$default(this.bandIdText.getText(), BAND_ID, band, false, 4, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeTextWithIcon getCompletionMessage() {
        return this.completionMessage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeAssignGuestContent)) {
            return false;
        }
        HawkeyeAssignGuestContent hawkeyeAssignGuestContent = (HawkeyeAssignGuestContent) other;
        return Intrinsics.areEqual(this.screenTitle, hawkeyeAssignGuestContent.screenTitle) && Intrinsics.areEqual(this.guestListTitle, hawkeyeAssignGuestContent.guestListTitle) && Intrinsics.areEqual(this.guestListDescription, hawkeyeAssignGuestContent.guestListDescription) && Intrinsics.areEqual(this.continueButtonText, hawkeyeAssignGuestContent.continueButtonText) && this.continueCtaShouldSkipToCompletionPage == hawkeyeAssignGuestContent.continueCtaShouldSkipToCompletionPage && Intrinsics.areEqual(this.addGuestCta, hawkeyeAssignGuestContent.addGuestCta) && Intrinsics.areEqual(this.bandIdText, hawkeyeAssignGuestContent.bandIdText) && Intrinsics.areEqual(this.backgroundImage, hawkeyeAssignGuestContent.backgroundImage) && Intrinsics.areEqual(this.meSuffixText, hawkeyeAssignGuestContent.meSuffixText) && Intrinsics.areEqual(this.assignError, hawkeyeAssignGuestContent.assignError) && Intrinsics.areEqual(this.loadingMessage, hawkeyeAssignGuestContent.loadingMessage) && Intrinsics.areEqual(this.completionMessage, hawkeyeAssignGuestContent.completionMessage) && Intrinsics.areEqual(this.legalDisclaimer, hawkeyeAssignGuestContent.legalDisclaimer) && Intrinsics.areEqual(this.ticketIconAsset, hawkeyeAssignGuestContent.ticketIconAsset) && Intrinsics.areEqual(this.passIconAsset, hawkeyeAssignGuestContent.passIconAsset) && Intrinsics.areEqual(this.specialEventIconAsset, hawkeyeAssignGuestContent.specialEventIconAsset);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAccessibility getContinueButtonText() {
        return this.continueButtonText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getContinueCtaShouldSkipToCompletionPage() {
        return this.continueCtaShouldSkipToCompletionPage;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextWithAccessibility getGuestListDescription() {
        return this.guestListDescription;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.guestListTitle.hashCode()) * 31) + this.guestListDescription.hashCode()) * 31) + this.continueButtonText.hashCode()) * 31) + Boolean.hashCode(this.continueCtaShouldSkipToCompletionPage)) * 31) + this.addGuestCta.hashCode()) * 31) + this.bandIdText.hashCode()) * 31) + this.backgroundImage.hashCode()) * 31) + this.meSuffixText.hashCode()) * 31) + this.assignError.hashCode()) * 31) + this.loadingMessage.hashCode()) * 31) + this.completionMessage.hashCode()) * 31) + this.legalDisclaimer.hashCode()) * 31) + this.ticketIconAsset.hashCode()) * 31) + this.passIconAsset.hashCode()) * 31) + this.specialEventIconAsset.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextWithAccessibility getGuestListTitle() {
        return this.guestListTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final HawkeyeAddGuestLegalDisclaimer getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final TextWithAccessibility getLoadingMessage() {
        return this.loadingMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public String toString() {
        return "HawkeyeAssignGuestContent(screenTitle=" + this.screenTitle + ", guestListTitle=" + this.guestListTitle + ", guestListDescription=" + this.guestListDescription + ", continueButtonText=" + this.continueButtonText + ", continueCtaShouldSkipToCompletionPage=" + this.continueCtaShouldSkipToCompletionPage + ", addGuestCta=" + this.addGuestCta + ", bandIdText=" + this.bandIdText + ", backgroundImage=" + this.backgroundImage + ", meSuffixText=" + this.meSuffixText + ", assignError=" + this.assignError + ", loadingMessage=" + this.loadingMessage + ", completionMessage=" + this.completionMessage + ", legalDisclaimer=" + this.legalDisclaimer + ", ticketIconAsset=" + this.ticketIconAsset + ", passIconAsset=" + this.passIconAsset + ", specialEventIconAsset=" + this.specialEventIconAsset + ")";
    }
}
