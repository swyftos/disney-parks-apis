package pr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeTextWithIcon;
import yq.DeepLinkDestination;

/* JADX INFO: renamed from: pr.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0007EB1=<+\u001fB\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b-\u0010,R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b.\u0010,R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u00102R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u00105R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b<\u0010,R#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r8\u0006¢\u0006\f\n\u0004\b\u0015\u00106\u001a\u0004\b=\u00108R\u0017\u0010\u0016\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010D\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lpr/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "updateAvailableHeader", "updateSucceeded", "bandIdPlaceHolder", "updateNotes", "Lpr/b$b;", "mbpUpdateAssets", StringUtils.EMPTY, "Lpr/b$c;", "updateTypeConfigs", StringUtils.EMPTY, "Lpr/a;", "updateInformation", "Lpr/b$f;", "troubleshootingGuide", "findBandLoaderText", "Lpr/e;", "Lpr/b$g;", "mainCtaStates", "skipCta", "Lpr/b$e;", "possibleProblems", "Lpr/b$d;", "configurations", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lpr/b$b;Ljava/util/List;Ljava/util/Map;Lpr/b$f;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lpr/b$g;Lpr/b$e;Lpr/b$d;)V", StringUtils.EMPTY, "bandId", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "g", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "j", "m", "l", "Lpr/b$b;", "e", "()Lpr/b$b;", "Ljava/util/List;", "n", "()Ljava/util/List;", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "Lpr/b$f;", "i", "()Lpr/b$f;", "c", "d", "Lpr/b$g;", "h", "()Lpr/b$g;", "Lpr/b$e;", "f", "()Lpr/b$e;", "Lpr/b$d;", "b", "()Lpr/b$d;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpUpdateContent {

    @NotNull
    private static final String BAND_ID_PLACEHOLDER = "{bandID}";

    @NotNull
    public static final String UPDATE_TIME_PLACEHOLDER = "{time}";

    @NotNull
    private final TextWithAccessibility bandIdPlaceHolder;

    @NotNull
    private final HawkeyeMbpUpdateConfigurations configurations;

    @NotNull
    private final TextWithAccessibility findBandLoaderText;

    @NotNull
    private final Map<e, HawkeyeUpdateCtaConfig> mainCtaStates;

    @NotNull
    private final HawkeyeMagicBandPlusUpdateAssets mbpUpdateAssets;

    @NotNull
    private final HawkeyeMbpUpdateProblems possibleProblems;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final HawkeyeUpdateCtaConfig skipCta;

    @NotNull
    private final HawkeyeTroubleshootingGuide troubleshootingGuide;

    @NotNull
    private final TextWithAccessibility updateAvailableHeader;

    @NotNull
    private final Map<a, TextWithAccessibility> updateInformation;

    @NotNull
    private final TextWithAccessibility updateNotes;

    @NotNull
    private final TextWithAccessibility updateSucceeded;

    @NotNull
    private final List<HawkeyeMbpUpdateConfig> updateTypeConfigs;

    /* JADX INFO: renamed from: pr.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lpr/b$b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "inProgressAsset", "updateFinishedAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "updateErrorAsset", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "c", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMagicBandPlusUpdateAssets {

        @NotNull
        private final MAAssetType.MALottieAsset inProgressAsset;

        @NotNull
        private final MAAssetType updateErrorAsset;

        @NotNull
        private final MAAssetType.MALottieAsset updateFinishedAsset;

        public HawkeyeMagicBandPlusUpdateAssets(@NotNull MAAssetType.MALottieAsset mALottieAsset, @NotNull MAAssetType.MALottieAsset mALottieAsset2, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mALottieAsset, "inProgressAsset");
            Intrinsics.checkNotNullParameter(mALottieAsset2, "updateFinishedAsset");
            Intrinsics.checkNotNullParameter(mAAssetType, "updateErrorAsset");
            this.inProgressAsset = mALottieAsset;
            this.updateFinishedAsset = mALottieAsset2;
            this.updateErrorAsset = mAAssetType;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType.MALottieAsset getInProgressAsset() {
            return this.inProgressAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetType getUpdateErrorAsset() {
            return this.updateErrorAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MAAssetType.MALottieAsset getUpdateFinishedAsset() {
            return this.updateFinishedAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMagicBandPlusUpdateAssets)) {
                return false;
            }
            HawkeyeMagicBandPlusUpdateAssets hawkeyeMagicBandPlusUpdateAssets = (HawkeyeMagicBandPlusUpdateAssets) other;
            return Intrinsics.areEqual(this.inProgressAsset, hawkeyeMagicBandPlusUpdateAssets.inProgressAsset) && Intrinsics.areEqual(this.updateFinishedAsset, hawkeyeMagicBandPlusUpdateAssets.updateFinishedAsset) && Intrinsics.areEqual(this.updateErrorAsset, hawkeyeMagicBandPlusUpdateAssets.updateErrorAsset);
        }

        public int hashCode() {
            return (((this.inProgressAsset.hashCode() * 31) + this.updateFinishedAsset.hashCode()) * 31) + this.updateErrorAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMagicBandPlusUpdateAssets(inProgressAsset=" + this.inProgressAsset + ", updateFinishedAsset=" + this.updateFinishedAsset + ", updateErrorAsset=" + this.updateErrorAsset + ")";
        }
    }

    /* JADX INFO: renamed from: pr.b$c, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lpr/b$c;", StringUtils.EMPTY, "Lpr/f;", "updateType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "asset", StringUtils.EMPTY, StringUtils.EMPTY, "Lpr/b$c$a;", "steps", "<init>", "(Lpr/f;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lpr/f;", "c", "()Lpr/f;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpUpdateConfig {

        @NotNull
        private final MAAssetType.MALottieAsset asset;

        @NotNull
        private final Map<String, ProgressStep> steps;

        @NotNull
        private final f updateType;

        /* JADX INFO: renamed from: pr.b$c$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lpr/b$c$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", StringUtils.EMPTY, "animationProgress", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;F)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "F", "a", "()F", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProgressStep {
            private final float animationProgress;

            @NotNull
            private final TextWithAccessibility textWithAccessibility;

            public ProgressStep(@NotNull TextWithAccessibility textWithAccessibility, float f) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
                this.textWithAccessibility = textWithAccessibility;
                this.animationProgress = f;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final float getAnimationProgress() {
                return this.animationProgress;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getTextWithAccessibility() {
                return this.textWithAccessibility;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProgressStep)) {
                    return false;
                }
                ProgressStep progressStep = (ProgressStep) other;
                return Intrinsics.areEqual(this.textWithAccessibility, progressStep.textWithAccessibility) && Float.compare(this.animationProgress, progressStep.animationProgress) == 0;
            }

            public int hashCode() {
                return (this.textWithAccessibility.hashCode() * 31) + Float.hashCode(this.animationProgress);
            }

            @NotNull
            public String toString() {
                return "ProgressStep(textWithAccessibility=" + this.textWithAccessibility + ", animationProgress=" + this.animationProgress + ")";
            }
        }

        public HawkeyeMbpUpdateConfig(@NotNull f fVar, @NotNull MAAssetType.MALottieAsset mALottieAsset, @NotNull Map<String, ProgressStep> map) {
            Intrinsics.checkNotNullParameter(fVar, "updateType");
            Intrinsics.checkNotNullParameter(mALottieAsset, "asset");
            Intrinsics.checkNotNullParameter(map, "steps");
            this.updateType = fVar;
            this.asset = mALottieAsset;
            this.steps = map;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType.MALottieAsset getAsset() {
            return this.asset;
        }

        @NotNull
        public final Map<String, ProgressStep> b() {
            return this.steps;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final f getUpdateType() {
            return this.updateType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateConfig)) {
                return false;
            }
            HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig = (HawkeyeMbpUpdateConfig) other;
            return this.updateType == hawkeyeMbpUpdateConfig.updateType && Intrinsics.areEqual(this.asset, hawkeyeMbpUpdateConfig.asset) && Intrinsics.areEqual(this.steps, hawkeyeMbpUpdateConfig.steps);
        }

        public int hashCode() {
            return (((this.updateType.hashCode() * 31) + this.asset.hashCode()) * 31) + this.steps.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpUpdateConfig(updateType=" + this.updateType + ", asset=" + this.asset + ", steps=" + this.steps + ")";
        }
    }

    /* JADX INFO: renamed from: pr.b$d, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lpr/b$d;", StringUtils.EMPTY, StringUtils.EMPTY, "Lpr/f;", StringUtils.EMPTY, "updateEstimatedTimes", StringUtils.EMPTY, "takingLongerWarningTimeInSeconds", "wholeProcessTimeoutSeconds", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "a", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpUpdateConfigurations {

        @NotNull
        private final Map<f, Integer> takingLongerWarningTimeInSeconds;

        @NotNull
        private final Map<f, String> updateEstimatedTimes;

        @NotNull
        private final Map<f, Integer> wholeProcessTimeoutSeconds;

        public HawkeyeMbpUpdateConfigurations(@NotNull Map<f, String> map, @NotNull Map<f, Integer> map2, @NotNull Map<f, Integer> map3) {
            Intrinsics.checkNotNullParameter(map, "updateEstimatedTimes");
            Intrinsics.checkNotNullParameter(map2, "takingLongerWarningTimeInSeconds");
            Intrinsics.checkNotNullParameter(map3, "wholeProcessTimeoutSeconds");
            this.updateEstimatedTimes = map;
            this.takingLongerWarningTimeInSeconds = map2;
            this.wholeProcessTimeoutSeconds = map3;
        }

        @NotNull
        public final Map<f, Integer> a() {
            return this.takingLongerWarningTimeInSeconds;
        }

        @NotNull
        public final Map<f, String> b() {
            return this.updateEstimatedTimes;
        }

        @NotNull
        public final Map<f, Integer> c() {
            return this.wholeProcessTimeoutSeconds;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateConfigurations)) {
                return false;
            }
            HawkeyeMbpUpdateConfigurations hawkeyeMbpUpdateConfigurations = (HawkeyeMbpUpdateConfigurations) other;
            return Intrinsics.areEqual(this.updateEstimatedTimes, hawkeyeMbpUpdateConfigurations.updateEstimatedTimes) && Intrinsics.areEqual(this.takingLongerWarningTimeInSeconds, hawkeyeMbpUpdateConfigurations.takingLongerWarningTimeInSeconds) && Intrinsics.areEqual(this.wholeProcessTimeoutSeconds, hawkeyeMbpUpdateConfigurations.wholeProcessTimeoutSeconds);
        }

        public int hashCode() {
            return (((this.updateEstimatedTimes.hashCode() * 31) + this.takingLongerWarningTimeInSeconds.hashCode()) * 31) + this.wholeProcessTimeoutSeconds.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpUpdateConfigurations(updateEstimatedTimes=" + this.updateEstimatedTimes + ", takingLongerWarningTimeInSeconds=" + this.takingLongerWarningTimeInSeconds + ", wholeProcessTimeoutSeconds=" + this.wholeProcessTimeoutSeconds + ")";
        }
    }

    /* JADX INFO: renamed from: pr.b$e, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Lpr/b$e;", StringUtils.EMPTY, "Lwq/e;", "lowBatteryWarning", "takingLongerWarning", "disconnectedError", "downloadFailedError", "errorWhileUpdating", "unableToReconnectError", "<init>", "(Lwq/e;Lwq/e;Lwq/e;Lwq/e;Lwq/e;Lwq/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "d", "()Lwq/e;", "e", "a", "b", "c", "f", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpUpdateProblems {

        @NotNull
        private final HawkeyeTextWithIcon disconnectedError;

        @NotNull
        private final HawkeyeTextWithIcon downloadFailedError;

        @NotNull
        private final HawkeyeTextWithIcon errorWhileUpdating;

        @NotNull
        private final HawkeyeTextWithIcon lowBatteryWarning;

        @NotNull
        private final HawkeyeTextWithIcon takingLongerWarning;

        @NotNull
        private final HawkeyeTextWithIcon unableToReconnectError;

        public HawkeyeMbpUpdateProblems(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon2, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon3, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon4, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon5, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon6) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "lowBatteryWarning");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon2, "takingLongerWarning");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon3, "disconnectedError");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon4, "downloadFailedError");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon5, "errorWhileUpdating");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon6, "unableToReconnectError");
            this.lowBatteryWarning = hawkeyeTextWithIcon;
            this.takingLongerWarning = hawkeyeTextWithIcon2;
            this.disconnectedError = hawkeyeTextWithIcon3;
            this.downloadFailedError = hawkeyeTextWithIcon4;
            this.errorWhileUpdating = hawkeyeTextWithIcon5;
            this.unableToReconnectError = hawkeyeTextWithIcon6;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeTextWithIcon getDisconnectedError() {
            return this.disconnectedError;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeTextWithIcon getDownloadFailedError() {
            return this.downloadFailedError;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeTextWithIcon getErrorWhileUpdating() {
            return this.errorWhileUpdating;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeTextWithIcon getLowBatteryWarning() {
            return this.lowBatteryWarning;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeTextWithIcon getTakingLongerWarning() {
            return this.takingLongerWarning;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateProblems)) {
                return false;
            }
            HawkeyeMbpUpdateProblems hawkeyeMbpUpdateProblems = (HawkeyeMbpUpdateProblems) other;
            return Intrinsics.areEqual(this.lowBatteryWarning, hawkeyeMbpUpdateProblems.lowBatteryWarning) && Intrinsics.areEqual(this.takingLongerWarning, hawkeyeMbpUpdateProblems.takingLongerWarning) && Intrinsics.areEqual(this.disconnectedError, hawkeyeMbpUpdateProblems.disconnectedError) && Intrinsics.areEqual(this.downloadFailedError, hawkeyeMbpUpdateProblems.downloadFailedError) && Intrinsics.areEqual(this.errorWhileUpdating, hawkeyeMbpUpdateProblems.errorWhileUpdating) && Intrinsics.areEqual(this.unableToReconnectError, hawkeyeMbpUpdateProblems.unableToReconnectError);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final HawkeyeTextWithIcon getUnableToReconnectError() {
            return this.unableToReconnectError;
        }

        public int hashCode() {
            return (((((((((this.lowBatteryWarning.hashCode() * 31) + this.takingLongerWarning.hashCode()) * 31) + this.disconnectedError.hashCode()) * 31) + this.downloadFailedError.hashCode()) * 31) + this.errorWhileUpdating.hashCode()) * 31) + this.unableToReconnectError.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpUpdateProblems(lowBatteryWarning=" + this.lowBatteryWarning + ", takingLongerWarning=" + this.takingLongerWarning + ", disconnectedError=" + this.disconnectedError + ", downloadFailedError=" + this.downloadFailedError + ", errorWhileUpdating=" + this.errorWhileUpdating + ", unableToReconnectError=" + this.unableToReconnectError + ")";
        }
    }

    /* JADX INFO: renamed from: pr.b$f, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lpr/b$f;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "steps", "Lpr/b$f$a;", "linkToHelp", "<init>", "(Ljava/util/List;Lpr/b$f$a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lpr/b$f$a;", "a", "()Lpr/b$f$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeTroubleshootingGuide {

        @NotNull
        private final LinkToHelp linkToHelp;

        @NotNull
        private final List<TextWithAccessibility> steps;

        /* JADX INFO: renamed from: pr.b$f$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lpr/b$f$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lyq/a;", "deepLinkDestination", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyq/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lyq/a;", "a", "()Lyq/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LinkToHelp {

            @Nullable
            private final DeepLinkDestination deepLinkDestination;

            @NotNull
            private final TextWithAccessibility text;

            public LinkToHelp(@NotNull TextWithAccessibility textWithAccessibility, @Nullable DeepLinkDestination deepLinkDestination) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                this.text = textWithAccessibility;
                this.deepLinkDestination = deepLinkDestination;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final DeepLinkDestination getDeepLinkDestination() {
                return this.deepLinkDestination;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getText() {
                return this.text;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LinkToHelp)) {
                    return false;
                }
                LinkToHelp linkToHelp = (LinkToHelp) other;
                return Intrinsics.areEqual(this.text, linkToHelp.text) && Intrinsics.areEqual(this.deepLinkDestination, linkToHelp.deepLinkDestination);
            }

            public int hashCode() {
                int iHashCode = this.text.hashCode() * 31;
                DeepLinkDestination deepLinkDestination = this.deepLinkDestination;
                return iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode());
            }

            @NotNull
            public String toString() {
                return "LinkToHelp(text=" + this.text + ", deepLinkDestination=" + this.deepLinkDestination + ")";
            }
        }

        public HawkeyeTroubleshootingGuide(@NotNull List<TextWithAccessibility> list, @NotNull LinkToHelp linkToHelp) {
            Intrinsics.checkNotNullParameter(list, "steps");
            Intrinsics.checkNotNullParameter(linkToHelp, "linkToHelp");
            this.steps = list;
            this.linkToHelp = linkToHelp;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final LinkToHelp getLinkToHelp() {
            return this.linkToHelp;
        }

        @NotNull
        public final List<TextWithAccessibility> b() {
            return this.steps;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeTroubleshootingGuide)) {
                return false;
            }
            HawkeyeTroubleshootingGuide hawkeyeTroubleshootingGuide = (HawkeyeTroubleshootingGuide) other;
            return Intrinsics.areEqual(this.steps, hawkeyeTroubleshootingGuide.steps) && Intrinsics.areEqual(this.linkToHelp, hawkeyeTroubleshootingGuide.linkToHelp);
        }

        public int hashCode() {
            return (this.steps.hashCode() * 31) + this.linkToHelp.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeTroubleshootingGuide(steps=" + this.steps + ", linkToHelp=" + this.linkToHelp + ")";
        }
    }

    /* JADX INFO: renamed from: pr.b$g, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lpr/b$g;", StringUtils.EMPTY, StringUtils.EMPTY, "text", "enabledAccessibility", "disabledAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", StringUtils.EMPTY, "isEnabled", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "(Z)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeUpdateCtaConfig {

        @NotNull
        private final String disabledAccessibility;

        @NotNull
        private final String enabledAccessibility;

        @NotNull
        private final String text;

        public HawkeyeUpdateCtaConfig(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, "enabledAccessibility");
            Intrinsics.checkNotNullParameter(str3, "disabledAccessibility");
            this.text = str;
            this.enabledAccessibility = str2;
            this.disabledAccessibility = str3;
        }

        @NotNull
        public final TextWithAccessibility a(boolean isEnabled) {
            return TextWithAccessibility.Companion.toAccessibilityText(this.text, isEnabled ? this.enabledAccessibility : this.disabledAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeUpdateCtaConfig)) {
                return false;
            }
            HawkeyeUpdateCtaConfig hawkeyeUpdateCtaConfig = (HawkeyeUpdateCtaConfig) other;
            return Intrinsics.areEqual(this.text, hawkeyeUpdateCtaConfig.text) && Intrinsics.areEqual(this.enabledAccessibility, hawkeyeUpdateCtaConfig.enabledAccessibility) && Intrinsics.areEqual(this.disabledAccessibility, hawkeyeUpdateCtaConfig.disabledAccessibility);
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.enabledAccessibility.hashCode()) * 31) + this.disabledAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeUpdateCtaConfig(text=" + this.text + ", enabledAccessibility=" + this.enabledAccessibility + ", disabledAccessibility=" + this.disabledAccessibility + ")";
        }
    }

    public HawkeyeMbpUpdateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull HawkeyeMagicBandPlusUpdateAssets hawkeyeMagicBandPlusUpdateAssets, @NotNull List<HawkeyeMbpUpdateConfig> list, @NotNull Map<a, TextWithAccessibility> map, @NotNull HawkeyeTroubleshootingGuide hawkeyeTroubleshootingGuide, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull Map<e, HawkeyeUpdateCtaConfig> map2, @NotNull HawkeyeUpdateCtaConfig hawkeyeUpdateCtaConfig, @NotNull HawkeyeMbpUpdateProblems hawkeyeMbpUpdateProblems, @NotNull HawkeyeMbpUpdateConfigurations hawkeyeMbpUpdateConfigurations) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "updateSucceeded");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "bandIdPlaceHolder");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "updateNotes");
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUpdateAssets, "mbpUpdateAssets");
        Intrinsics.checkNotNullParameter(list, "updateTypeConfigs");
        Intrinsics.checkNotNullParameter(map, "updateInformation");
        Intrinsics.checkNotNullParameter(hawkeyeTroubleshootingGuide, "troubleshootingGuide");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "findBandLoaderText");
        Intrinsics.checkNotNullParameter(map2, "mainCtaStates");
        Intrinsics.checkNotNullParameter(hawkeyeUpdateCtaConfig, "skipCta");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateProblems, "possibleProblems");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateConfigurations, "configurations");
        this.screenTitle = textWithAccessibility;
        this.updateAvailableHeader = textWithAccessibility2;
        this.updateSucceeded = textWithAccessibility3;
        this.bandIdPlaceHolder = textWithAccessibility4;
        this.updateNotes = textWithAccessibility5;
        this.mbpUpdateAssets = hawkeyeMagicBandPlusUpdateAssets;
        this.updateTypeConfigs = list;
        this.updateInformation = map;
        this.troubleshootingGuide = hawkeyeTroubleshootingGuide;
        this.findBandLoaderText = textWithAccessibility6;
        this.mainCtaStates = map2;
        this.skipCta = hawkeyeUpdateCtaConfig;
        this.possibleProblems = hawkeyeMbpUpdateProblems;
        this.configurations = hawkeyeMbpUpdateConfigurations;
    }

    @NotNull
    public final TextWithAccessibility a(@NotNull String bandId) {
        Intrinsics.checkNotNullParameter(bandId, "bandId");
        return new TextWithAccessibility(StringsKt.replace$default(this.bandIdPlaceHolder.getText(), BAND_ID_PLACEHOLDER, bandId, false, 4, (Object) null), StringsKt.replace$default(this.bandIdPlaceHolder.getAccessibilityText(), BAND_ID_PLACEHOLDER, bandId, false, 4, (Object) null));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeMbpUpdateConfigurations getConfigurations() {
        return this.configurations;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getFindBandLoaderText() {
        return this.findBandLoaderText;
    }

    @NotNull
    public final Map<e, HawkeyeUpdateCtaConfig> d() {
        return this.mainCtaStates;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeMagicBandPlusUpdateAssets getMbpUpdateAssets() {
        return this.mbpUpdateAssets;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpUpdateContent)) {
            return false;
        }
        HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent = (HawkeyeMbpUpdateContent) other;
        return Intrinsics.areEqual(this.screenTitle, hawkeyeMbpUpdateContent.screenTitle) && Intrinsics.areEqual(this.updateAvailableHeader, hawkeyeMbpUpdateContent.updateAvailableHeader) && Intrinsics.areEqual(this.updateSucceeded, hawkeyeMbpUpdateContent.updateSucceeded) && Intrinsics.areEqual(this.bandIdPlaceHolder, hawkeyeMbpUpdateContent.bandIdPlaceHolder) && Intrinsics.areEqual(this.updateNotes, hawkeyeMbpUpdateContent.updateNotes) && Intrinsics.areEqual(this.mbpUpdateAssets, hawkeyeMbpUpdateContent.mbpUpdateAssets) && Intrinsics.areEqual(this.updateTypeConfigs, hawkeyeMbpUpdateContent.updateTypeConfigs) && Intrinsics.areEqual(this.updateInformation, hawkeyeMbpUpdateContent.updateInformation) && Intrinsics.areEqual(this.troubleshootingGuide, hawkeyeMbpUpdateContent.troubleshootingGuide) && Intrinsics.areEqual(this.findBandLoaderText, hawkeyeMbpUpdateContent.findBandLoaderText) && Intrinsics.areEqual(this.mainCtaStates, hawkeyeMbpUpdateContent.mainCtaStates) && Intrinsics.areEqual(this.skipCta, hawkeyeMbpUpdateContent.skipCta) && Intrinsics.areEqual(this.possibleProblems, hawkeyeMbpUpdateContent.possibleProblems) && Intrinsics.areEqual(this.configurations, hawkeyeMbpUpdateContent.configurations);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeMbpUpdateProblems getPossibleProblems() {
        return this.possibleProblems;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeUpdateCtaConfig getSkipCta() {
        return this.skipCta;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.updateAvailableHeader.hashCode()) * 31) + this.updateSucceeded.hashCode()) * 31) + this.bandIdPlaceHolder.hashCode()) * 31) + this.updateNotes.hashCode()) * 31) + this.mbpUpdateAssets.hashCode()) * 31) + this.updateTypeConfigs.hashCode()) * 31) + this.updateInformation.hashCode()) * 31) + this.troubleshootingGuide.hashCode()) * 31) + this.findBandLoaderText.hashCode()) * 31) + this.mainCtaStates.hashCode()) * 31) + this.skipCta.hashCode()) * 31) + this.possibleProblems.hashCode()) * 31) + this.configurations.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final HawkeyeTroubleshootingGuide getTroubleshootingGuide() {
        return this.troubleshootingGuide;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextWithAccessibility getUpdateAvailableHeader() {
        return this.updateAvailableHeader;
    }

    @NotNull
    public final Map<a, TextWithAccessibility> k() {
        return this.updateInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextWithAccessibility getUpdateNotes() {
        return this.updateNotes;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextWithAccessibility getUpdateSucceeded() {
        return this.updateSucceeded;
    }

    @NotNull
    public final List<HawkeyeMbpUpdateConfig> n() {
        return this.updateTypeConfigs;
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpUpdateContent(screenTitle=" + this.screenTitle + ", updateAvailableHeader=" + this.updateAvailableHeader + ", updateSucceeded=" + this.updateSucceeded + ", bandIdPlaceHolder=" + this.bandIdPlaceHolder + ", updateNotes=" + this.updateNotes + ", mbpUpdateAssets=" + this.mbpUpdateAssets + ", updateTypeConfigs=" + this.updateTypeConfigs + ", updateInformation=" + this.updateInformation + ", troubleshootingGuide=" + this.troubleshootingGuide + ", findBandLoaderText=" + this.findBandLoaderText + ", mainCtaStates=" + this.mainCtaStates + ", skipCta=" + this.skipCta + ", possibleProblems=" + this.possibleProblems + ", configurations=" + this.configurations + ")";
    }
}
