package gr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeAlertDialogScreenContent;
import wq.HawkeyeTextWithIcon;

/* JADX INFO: renamed from: gr.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001*B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b.\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b2\u0010-R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b4\u00105R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u00103\u001a\u0004\b6\u00105R\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010+\u001a\u0004\b7\u0010-R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b8\u00101R\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b9\u0010-R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0016\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b=\u0010<¨\u0006?"}, d2 = {"Lgr/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bandPairingAsset", "bandPairingBackgroundAsset", StringUtils.EMPTY, "bandPairingAnimationAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "pairingStepsTitle", "bandIdPlaceHolder", "scanningForBandIcon", "Lwq/e;", "benefitsHeading", "benefitsInfo", StringUtils.EMPTY, "pairingSteps", "pairingBenefits", "pairingInProgressLoaderText", "pairingComplete", "skipCta", "Lwq/a;", "pairingConnectionError", "pairingScanError", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lwq/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/a;Lwq/a;)V", "bandId", "d", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "m", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "n", "Lwq/e;", "e", "()Lwq/e;", "f", "Ljava/util/List;", "l", "()Ljava/util/List;", "g", "j", "h", "o", "Lwq/a;", "i", "()Lwq/a;", "k", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyePairingScreenContent {

    @NotNull
    private static final String BAND_ID_PLACEHOLDER = "{band}";

    @NotNull
    private final TextWithAccessibility bandIdPlaceHolder;

    @NotNull
    private final String bandPairingAnimationAccessibility;

    @NotNull
    private final MAAssetType bandPairingAsset;

    @NotNull
    private final MAAssetType bandPairingBackgroundAsset;

    @NotNull
    private final HawkeyeTextWithIcon benefitsHeading;

    @NotNull
    private final TextWithAccessibility benefitsInfo;

    @NotNull
    private final List<HawkeyeTextWithIcon> pairingBenefits;

    @NotNull
    private final HawkeyeTextWithIcon pairingComplete;

    @NotNull
    private final HawkeyeAlertDialogScreenContent pairingConnectionError;

    @NotNull
    private final TextWithAccessibility pairingInProgressLoaderText;

    @NotNull
    private final HawkeyeAlertDialogScreenContent pairingScanError;

    @NotNull
    private final List<HawkeyeTextWithIcon> pairingSteps;

    @NotNull
    private final TextWithAccessibility pairingStepsTitle;

    @NotNull
    private final MAAssetType scanningForBandIcon;

    @NotNull
    private final TextWithAccessibility skipCta;

    public HawkeyePairingScreenContent(@NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType3, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull List<HawkeyeTextWithIcon> list, @NotNull List<HawkeyeTextWithIcon> list2, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon2, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull HawkeyeAlertDialogScreenContent hawkeyeAlertDialogScreenContent, @NotNull HawkeyeAlertDialogScreenContent hawkeyeAlertDialogScreenContent2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "bandPairingAsset");
        Intrinsics.checkNotNullParameter(mAAssetType2, "bandPairingBackgroundAsset");
        Intrinsics.checkNotNullParameter(str, "bandPairingAnimationAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pairingStepsTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "bandIdPlaceHolder");
        Intrinsics.checkNotNullParameter(mAAssetType3, "scanningForBandIcon");
        Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "benefitsHeading");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "benefitsInfo");
        Intrinsics.checkNotNullParameter(list, "pairingSteps");
        Intrinsics.checkNotNullParameter(list2, "pairingBenefits");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "pairingInProgressLoaderText");
        Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon2, "pairingComplete");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "skipCta");
        Intrinsics.checkNotNullParameter(hawkeyeAlertDialogScreenContent, "pairingConnectionError");
        Intrinsics.checkNotNullParameter(hawkeyeAlertDialogScreenContent2, "pairingScanError");
        this.bandPairingAsset = mAAssetType;
        this.bandPairingBackgroundAsset = mAAssetType2;
        this.bandPairingAnimationAccessibility = str;
        this.pairingStepsTitle = textWithAccessibility;
        this.bandIdPlaceHolder = textWithAccessibility2;
        this.scanningForBandIcon = mAAssetType3;
        this.benefitsHeading = hawkeyeTextWithIcon;
        this.benefitsInfo = textWithAccessibility3;
        this.pairingSteps = list;
        this.pairingBenefits = list2;
        this.pairingInProgressLoaderText = textWithAccessibility4;
        this.pairingComplete = hawkeyeTextWithIcon2;
        this.skipCta = textWithAccessibility5;
        this.pairingConnectionError = hawkeyeAlertDialogScreenContent;
        this.pairingScanError = hawkeyeAlertDialogScreenContent2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBandPairingAnimationAccessibility() {
        return this.bandPairingAnimationAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MAAssetType getBandPairingAsset() {
        return this.bandPairingAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MAAssetType getBandPairingBackgroundAsset() {
        return this.bandPairingBackgroundAsset;
    }

    @NotNull
    public final TextWithAccessibility d(@NotNull String bandId) {
        Intrinsics.checkNotNullParameter(bandId, "bandId");
        return new TextWithAccessibility(StringsKt.replace$default(this.bandIdPlaceHolder.getText(), BAND_ID_PLACEHOLDER, bandId, false, 4, (Object) null), StringsKt.replace$default(this.bandIdPlaceHolder.getAccessibilityText(), BAND_ID_PLACEHOLDER, bandId, false, 4, (Object) null));
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeTextWithIcon getBenefitsHeading() {
        return this.benefitsHeading;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePairingScreenContent)) {
            return false;
        }
        HawkeyePairingScreenContent hawkeyePairingScreenContent = (HawkeyePairingScreenContent) other;
        return Intrinsics.areEqual(this.bandPairingAsset, hawkeyePairingScreenContent.bandPairingAsset) && Intrinsics.areEqual(this.bandPairingBackgroundAsset, hawkeyePairingScreenContent.bandPairingBackgroundAsset) && Intrinsics.areEqual(this.bandPairingAnimationAccessibility, hawkeyePairingScreenContent.bandPairingAnimationAccessibility) && Intrinsics.areEqual(this.pairingStepsTitle, hawkeyePairingScreenContent.pairingStepsTitle) && Intrinsics.areEqual(this.bandIdPlaceHolder, hawkeyePairingScreenContent.bandIdPlaceHolder) && Intrinsics.areEqual(this.scanningForBandIcon, hawkeyePairingScreenContent.scanningForBandIcon) && Intrinsics.areEqual(this.benefitsHeading, hawkeyePairingScreenContent.benefitsHeading) && Intrinsics.areEqual(this.benefitsInfo, hawkeyePairingScreenContent.benefitsInfo) && Intrinsics.areEqual(this.pairingSteps, hawkeyePairingScreenContent.pairingSteps) && Intrinsics.areEqual(this.pairingBenefits, hawkeyePairingScreenContent.pairingBenefits) && Intrinsics.areEqual(this.pairingInProgressLoaderText, hawkeyePairingScreenContent.pairingInProgressLoaderText) && Intrinsics.areEqual(this.pairingComplete, hawkeyePairingScreenContent.pairingComplete) && Intrinsics.areEqual(this.skipCta, hawkeyePairingScreenContent.skipCta) && Intrinsics.areEqual(this.pairingConnectionError, hawkeyePairingScreenContent.pairingConnectionError) && Intrinsics.areEqual(this.pairingScanError, hawkeyePairingScreenContent.pairingScanError);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAccessibility getBenefitsInfo() {
        return this.benefitsInfo;
    }

    @NotNull
    public final List<HawkeyeTextWithIcon> g() {
        return this.pairingBenefits;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeTextWithIcon getPairingComplete() {
        return this.pairingComplete;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.bandPairingAsset.hashCode() * 31) + this.bandPairingBackgroundAsset.hashCode()) * 31) + this.bandPairingAnimationAccessibility.hashCode()) * 31) + this.pairingStepsTitle.hashCode()) * 31) + this.bandIdPlaceHolder.hashCode()) * 31) + this.scanningForBandIcon.hashCode()) * 31) + this.benefitsHeading.hashCode()) * 31) + this.benefitsInfo.hashCode()) * 31) + this.pairingSteps.hashCode()) * 31) + this.pairingBenefits.hashCode()) * 31) + this.pairingInProgressLoaderText.hashCode()) * 31) + this.pairingComplete.hashCode()) * 31) + this.skipCta.hashCode()) * 31) + this.pairingConnectionError.hashCode()) * 31) + this.pairingScanError.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final HawkeyeAlertDialogScreenContent getPairingConnectionError() {
        return this.pairingConnectionError;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextWithAccessibility getPairingInProgressLoaderText() {
        return this.pairingInProgressLoaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final HawkeyeAlertDialogScreenContent getPairingScanError() {
        return this.pairingScanError;
    }

    @NotNull
    public final List<HawkeyeTextWithIcon> l() {
        return this.pairingSteps;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextWithAccessibility getPairingStepsTitle() {
        return this.pairingStepsTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final MAAssetType getScanningForBandIcon() {
        return this.scanningForBandIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final TextWithAccessibility getSkipCta() {
        return this.skipCta;
    }

    @NotNull
    public String toString() {
        return "HawkeyePairingScreenContent(bandPairingAsset=" + this.bandPairingAsset + ", bandPairingBackgroundAsset=" + this.bandPairingBackgroundAsset + ", bandPairingAnimationAccessibility=" + this.bandPairingAnimationAccessibility + ", pairingStepsTitle=" + this.pairingStepsTitle + ", bandIdPlaceHolder=" + this.bandIdPlaceHolder + ", scanningForBandIcon=" + this.scanningForBandIcon + ", benefitsHeading=" + this.benefitsHeading + ", benefitsInfo=" + this.benefitsInfo + ", pairingSteps=" + this.pairingSteps + ", pairingBenefits=" + this.pairingBenefits + ", pairingInProgressLoaderText=" + this.pairingInProgressLoaderText + ", pairingComplete=" + this.pairingComplete + ", skipCta=" + this.skipCta + ", pairingConnectionError=" + this.pairingConnectionError + ", pairingScanError=" + this.pairingScanError + ")";
    }
}
