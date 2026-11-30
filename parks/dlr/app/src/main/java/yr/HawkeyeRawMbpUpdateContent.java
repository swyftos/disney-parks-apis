package yr;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.t, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\b\u001c5$C)\u001a?,J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010+\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R#\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000208078\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R%\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020=\u0018\u0001078\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<R%\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0006¢\u0006\f\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<R%\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u0001078\u0006¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\bC\u0010<R\u0019\u0010E\u001a\u0004\u0018\u00010D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR#\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005078\u0006¢\u0006\f\n\u0004\bI\u0010:\u001a\u0004\bJ\u0010<¨\u0006K"}, d2 = {"Lyr/t;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "i", "titleAccessibility", "j", "updateAvailableText", "m", "updateAvailableTextAccessibility", "n", "updateSucceedText", "s", "updateSucceedTextAccessibility", "t", "bandWithIDText", "a", "bandWithIDTextAccessibility", "b", "updateNotesText", "q", "updateNotesTextAccessibility", "r", "Lyr/t$b;", "mbpUpdateAssets", "Lyr/t$b;", "f", "()Lyr/t$b;", "Lyr/t$h;", "threeStepUpdate", "Lyr/t$h;", "h", "()Lyr/t$h;", "fourStepUpdate", "d", "Lyr/t$f;", "troubleshootingGuide", "Lyr/t$f;", "l", "()Lyr/t$f;", "Lyr/t$a;", "findBandLoader", "Lyr/t$a;", "c", "()Lyr/t$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "updateInformation", "Ljava/util/Map;", "p", "()Ljava/util/Map;", "Lyr/t$c;", "mainCtaStates", "e", "updateEstimatedTimes", "o", "takingLongerThanExpectedInSeconds", "g", "Lyr/t$e;", "troubleMessages", "Lyr/t$e;", "k", "()Lyr/t$e;", "wholeProcessTimeoutInSeconds", "u", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawMbpUpdateContent {

    @Nullable
    private final String bandWithIDText;

    @Nullable
    private final String bandWithIDTextAccessibility;

    @Nullable
    private final HawkeyeMbpUpdateTextAndIcon findBandLoader;

    @Nullable
    private final HawkeyeRawUpdateStepsConfig fourStepUpdate;

    @Nullable
    private final Map<String, HawkeyeRawMainCtaConfig> mainCtaStates;

    @Nullable
    private final HawkeyeRawMagicBandPlusUpdateAssets mbpUpdateAssets;

    @Nullable
    private final Map<String, Integer> takingLongerThanExpectedInSeconds;

    @Nullable
    private final HawkeyeRawUpdateStepsConfig threeStepUpdate;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    private final HawkeyeRawTroubleMessages troubleMessages;

    @Nullable
    private final HawkeyeRawTroubleshootingGuide troubleshootingGuide;

    @Nullable
    private final String updateAvailableText;

    @Nullable
    private final String updateAvailableTextAccessibility;

    @Nullable
    private final Map<String, String> updateEstimatedTimes;

    @NotNull
    private final Map<String, TextWithAccessibility> updateInformation;

    @Nullable
    private final String updateNotesText;

    @Nullable
    private final String updateNotesTextAccessibility;

    @Nullable
    private final String updateSucceedText;

    @Nullable
    private final String updateSucceedTextAccessibility;

    @NotNull
    private final Map<String, Integer> wholeProcessTimeoutInSeconds;

    /* JADX INFO: renamed from: yr.t$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/t$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "getAssetId", "text", "b", "accessibilityText", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpUpdateTextAndIcon {

        @Nullable
        private final String accessibilityText;

        @Nullable
        private final String assetId;

        @Nullable
        private final String text;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateTextAndIcon)) {
                return false;
            }
            HawkeyeMbpUpdateTextAndIcon hawkeyeMbpUpdateTextAndIcon = (HawkeyeMbpUpdateTextAndIcon) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeMbpUpdateTextAndIcon.assetId) && Intrinsics.areEqual(this.text, hawkeyeMbpUpdateTextAndIcon.text) && Intrinsics.areEqual(this.accessibilityText, hawkeyeMbpUpdateTextAndIcon.accessibilityText);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibilityText;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpUpdateTextAndIcon(assetId=" + this.assetId + ", text=" + this.text + ", accessibilityText=" + this.accessibilityText + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/t$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "inProgressAssetId", "Ljava/lang/String;", "b", "updateFinishedAssetId", "c", "errorAssetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawMagicBandPlusUpdateAssets {

        @Nullable
        private final String errorAssetId;

        @Nullable
        private final String inProgressAssetId;

        @Nullable
        private final String updateFinishedAssetId;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getErrorAssetId() {
            return this.errorAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getInProgressAssetId() {
            return this.inProgressAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUpdateFinishedAssetId() {
            return this.updateFinishedAssetId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawMagicBandPlusUpdateAssets)) {
                return false;
            }
            HawkeyeRawMagicBandPlusUpdateAssets hawkeyeRawMagicBandPlusUpdateAssets = (HawkeyeRawMagicBandPlusUpdateAssets) other;
            return Intrinsics.areEqual(this.inProgressAssetId, hawkeyeRawMagicBandPlusUpdateAssets.inProgressAssetId) && Intrinsics.areEqual(this.updateFinishedAssetId, hawkeyeRawMagicBandPlusUpdateAssets.updateFinishedAssetId) && Intrinsics.areEqual(this.errorAssetId, hawkeyeRawMagicBandPlusUpdateAssets.errorAssetId);
        }

        public int hashCode() {
            String str = this.inProgressAssetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.updateFinishedAssetId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorAssetId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawMagicBandPlusUpdateAssets(inProgressAssetId=" + this.inProgressAssetId + ", updateFinishedAssetId=" + this.updateFinishedAssetId + ", errorAssetId=" + this.errorAssetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/t$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "c", "accessibilityText", "a", "accessibilityTextWhileDisabled", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawMainCtaConfig {

        @Nullable
        private final String accessibilityText;

        @Nullable
        private final String accessibilityTextWhileDisabled;

        @Nullable
        private final String text;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAccessibilityTextWhileDisabled() {
            return this.accessibilityTextWhileDisabled;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawMainCtaConfig)) {
                return false;
            }
            HawkeyeRawMainCtaConfig hawkeyeRawMainCtaConfig = (HawkeyeRawMainCtaConfig) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawMainCtaConfig.text) && Intrinsics.areEqual(this.accessibilityText, hawkeyeRawMainCtaConfig.accessibilityText) && Intrinsics.areEqual(this.accessibilityTextWhileDisabled, hawkeyeRawMainCtaConfig.accessibilityTextWhileDisabled);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibilityText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibilityTextWhileDisabled;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawMainCtaConfig(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", accessibilityTextWhileDisabled=" + this.accessibilityTextWhileDisabled + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/t$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "b", "text", "c", "accessibilityText", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawTextAndIcon {

        @Nullable
        private final String accessibilityText;

        @Nullable
        private final String assetId;

        @Nullable
        private final String text;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawTextAndIcon)) {
                return false;
            }
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon = (HawkeyeRawTextAndIcon) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawTextAndIcon.assetId) && Intrinsics.areEqual(this.text, hawkeyeRawTextAndIcon.text) && Intrinsics.areEqual(this.accessibilityText, hawkeyeRawTextAndIcon.accessibilityText);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibilityText;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawTextAndIcon(assetId=" + this.assetId + ", text=" + this.text + ", accessibilityText=" + this.accessibilityText + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$e, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Lyr/t$e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/t$d;", "lowBatteryWarning", "Lyr/t$d;", "d", "()Lyr/t$d;", "takingLongerWarning", "e", "disconnectedError", "a", "downloadFailedError", "b", "errorWhileUpdating", "c", "unableToReconnectError", "f", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawTroubleMessages {

        @Nullable
        private final HawkeyeRawTextAndIcon disconnectedError;

        @Nullable
        private final HawkeyeRawTextAndIcon downloadFailedError;

        @Nullable
        private final HawkeyeRawTextAndIcon errorWhileUpdating;

        @Nullable
        private final HawkeyeRawTextAndIcon lowBatteryWarning;

        @Nullable
        private final HawkeyeRawTextAndIcon takingLongerWarning;

        @Nullable
        private final HawkeyeRawTextAndIcon unableToReconnectError;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawTextAndIcon getDisconnectedError() {
            return this.disconnectedError;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeRawTextAndIcon getDownloadFailedError() {
            return this.downloadFailedError;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawTextAndIcon getErrorWhileUpdating() {
            return this.errorWhileUpdating;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeRawTextAndIcon getLowBatteryWarning() {
            return this.lowBatteryWarning;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeRawTextAndIcon getTakingLongerWarning() {
            return this.takingLongerWarning;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawTroubleMessages)) {
                return false;
            }
            HawkeyeRawTroubleMessages hawkeyeRawTroubleMessages = (HawkeyeRawTroubleMessages) other;
            return Intrinsics.areEqual(this.lowBatteryWarning, hawkeyeRawTroubleMessages.lowBatteryWarning) && Intrinsics.areEqual(this.takingLongerWarning, hawkeyeRawTroubleMessages.takingLongerWarning) && Intrinsics.areEqual(this.disconnectedError, hawkeyeRawTroubleMessages.disconnectedError) && Intrinsics.areEqual(this.downloadFailedError, hawkeyeRawTroubleMessages.downloadFailedError) && Intrinsics.areEqual(this.errorWhileUpdating, hawkeyeRawTroubleMessages.errorWhileUpdating) && Intrinsics.areEqual(this.unableToReconnectError, hawkeyeRawTroubleMessages.unableToReconnectError);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final HawkeyeRawTextAndIcon getUnableToReconnectError() {
            return this.unableToReconnectError;
        }

        public int hashCode() {
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon = this.lowBatteryWarning;
            int iHashCode = (hawkeyeRawTextAndIcon == null ? 0 : hawkeyeRawTextAndIcon.hashCode()) * 31;
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon2 = this.takingLongerWarning;
            int iHashCode2 = (iHashCode + (hawkeyeRawTextAndIcon2 == null ? 0 : hawkeyeRawTextAndIcon2.hashCode())) * 31;
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon3 = this.disconnectedError;
            int iHashCode3 = (iHashCode2 + (hawkeyeRawTextAndIcon3 == null ? 0 : hawkeyeRawTextAndIcon3.hashCode())) * 31;
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon4 = this.downloadFailedError;
            int iHashCode4 = (iHashCode3 + (hawkeyeRawTextAndIcon4 == null ? 0 : hawkeyeRawTextAndIcon4.hashCode())) * 31;
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon5 = this.errorWhileUpdating;
            int iHashCode5 = (iHashCode4 + (hawkeyeRawTextAndIcon5 == null ? 0 : hawkeyeRawTextAndIcon5.hashCode())) * 31;
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon6 = this.unableToReconnectError;
            return iHashCode5 + (hawkeyeRawTextAndIcon6 != null ? hawkeyeRawTextAndIcon6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawTroubleMessages(lowBatteryWarning=" + this.lowBatteryWarning + ", takingLongerWarning=" + this.takingLongerWarning + ", disconnectedError=" + this.disconnectedError + ", downloadFailedError=" + this.downloadFailedError + ", errorWhileUpdating=" + this.errorWhileUpdating + ", unableToReconnectError=" + this.unableToReconnectError + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$f, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lyr/t$f;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", StringUtils.EMPTY, "Lyr/t$g;", "troubleshootingSteps", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lyr/t$f$a;", "linkCtaType", "Lyr/t$f$a;", "a", "()Lyr/t$f$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawTroubleshootingGuide {

        @Nullable
        private final HawkeyeLinkCtaType linkCtaType;

        @Nullable
        private final List<HawkeyeRawTroubleshootingStep> troubleshootingSteps;

        /* JADX INFO: renamed from: yr.t$f$a, reason: from toString */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/t$f$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "b", "titleAccessibility", "c", "deeplinkId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HawkeyeLinkCtaType {

            @Nullable
            private final String deeplinkId;

            @Nullable
            private final String title;

            @Nullable
            private final String titleAccessibility;

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDeeplinkId() {
                return this.deeplinkId;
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
                if (!(other instanceof HawkeyeLinkCtaType)) {
                    return false;
                }
                HawkeyeLinkCtaType hawkeyeLinkCtaType = (HawkeyeLinkCtaType) other;
                return Intrinsics.areEqual(this.title, hawkeyeLinkCtaType.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeLinkCtaType.titleAccessibility) && Intrinsics.areEqual(this.deeplinkId, hawkeyeLinkCtaType.deeplinkId);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.titleAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.deeplinkId;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "HawkeyeLinkCtaType(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", deeplinkId=" + this.deeplinkId + ")";
            }
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeLinkCtaType getLinkCtaType() {
            return this.linkCtaType;
        }

        @Nullable
        public final List<HawkeyeRawTroubleshootingStep> b() {
            return this.troubleshootingSteps;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawTroubleshootingGuide)) {
                return false;
            }
            HawkeyeRawTroubleshootingGuide hawkeyeRawTroubleshootingGuide = (HawkeyeRawTroubleshootingGuide) other;
            return Intrinsics.areEqual(this.troubleshootingSteps, hawkeyeRawTroubleshootingGuide.troubleshootingSteps) && Intrinsics.areEqual(this.linkCtaType, hawkeyeRawTroubleshootingGuide.linkCtaType);
        }

        public int hashCode() {
            List<HawkeyeRawTroubleshootingStep> list = this.troubleshootingSteps;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            HawkeyeLinkCtaType hawkeyeLinkCtaType = this.linkCtaType;
            return iHashCode + (hawkeyeLinkCtaType != null ? hawkeyeLinkCtaType.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawTroubleshootingGuide(troubleshootingSteps=" + this.troubleshootingSteps + ", linkCtaType=" + this.linkCtaType + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$g, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/t$g;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawTroubleshootingStep {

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
            if (!(other instanceof HawkeyeRawTroubleshootingStep)) {
                return false;
            }
            HawkeyeRawTroubleshootingStep hawkeyeRawTroubleshootingStep = (HawkeyeRawTroubleshootingStep) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawTroubleshootingStep.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawTroubleshootingStep.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawTroubleshootingStep(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.t$h, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lyr/t$h;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", StringUtils.EMPTY, "Lyr/t$h$a;", "stepList", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawUpdateStepsConfig {

        @Nullable
        private final String assetId;

        @Nullable
        private final Map<String, HawkeyeRawProgressStep> stepList;

        /* JADX INFO: renamed from: yr.t$h$a, reason: from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lyr/t$h$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "c", "accessibilityText", "a", StringUtils.EMPTY, "animationProgress", "F", "b", "()F", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HawkeyeRawProgressStep {

            @Nullable
            private final String accessibilityText;
            private final float animationProgress;

            @Nullable
            private final String text;

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final float getAnimationProgress() {
                return this.animationProgress;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HawkeyeRawProgressStep)) {
                    return false;
                }
                HawkeyeRawProgressStep hawkeyeRawProgressStep = (HawkeyeRawProgressStep) other;
                return Intrinsics.areEqual(this.text, hawkeyeRawProgressStep.text) && Intrinsics.areEqual(this.accessibilityText, hawkeyeRawProgressStep.accessibilityText) && Float.compare(this.animationProgress, hawkeyeRawProgressStep.animationProgress) == 0;
            }

            public int hashCode() {
                String str = this.text;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.accessibilityText;
                return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.hashCode(this.animationProgress);
            }

            @NotNull
            public String toString() {
                return "HawkeyeRawProgressStep(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", animationProgress=" + this.animationProgress + ")";
            }
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final Map<String, HawkeyeRawProgressStep> b() {
            return this.stepList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawUpdateStepsConfig)) {
                return false;
            }
            HawkeyeRawUpdateStepsConfig hawkeyeRawUpdateStepsConfig = (HawkeyeRawUpdateStepsConfig) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawUpdateStepsConfig.assetId) && Intrinsics.areEqual(this.stepList, hawkeyeRawUpdateStepsConfig.stepList);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Map<String, HawkeyeRawProgressStep> map = this.stepList;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawUpdateStepsConfig(assetId=" + this.assetId + ", stepList=" + this.stepList + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBandWithIDText() {
        return this.bandWithIDText;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBandWithIDTextAccessibility() {
        return this.bandWithIDTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeMbpUpdateTextAndIcon getFindBandLoader() {
        return this.findBandLoader;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawUpdateStepsConfig getFourStepUpdate() {
        return this.fourStepUpdate;
    }

    @Nullable
    public final Map<String, HawkeyeRawMainCtaConfig> e() {
        return this.mainCtaStates;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawMbpUpdateContent)) {
            return false;
        }
        HawkeyeRawMbpUpdateContent hawkeyeRawMbpUpdateContent = (HawkeyeRawMbpUpdateContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeRawMbpUpdateContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawMbpUpdateContent.titleAccessibility) && Intrinsics.areEqual(this.updateAvailableText, hawkeyeRawMbpUpdateContent.updateAvailableText) && Intrinsics.areEqual(this.updateAvailableTextAccessibility, hawkeyeRawMbpUpdateContent.updateAvailableTextAccessibility) && Intrinsics.areEqual(this.updateSucceedText, hawkeyeRawMbpUpdateContent.updateSucceedText) && Intrinsics.areEqual(this.updateSucceedTextAccessibility, hawkeyeRawMbpUpdateContent.updateSucceedTextAccessibility) && Intrinsics.areEqual(this.bandWithIDText, hawkeyeRawMbpUpdateContent.bandWithIDText) && Intrinsics.areEqual(this.bandWithIDTextAccessibility, hawkeyeRawMbpUpdateContent.bandWithIDTextAccessibility) && Intrinsics.areEqual(this.updateNotesText, hawkeyeRawMbpUpdateContent.updateNotesText) && Intrinsics.areEqual(this.updateNotesTextAccessibility, hawkeyeRawMbpUpdateContent.updateNotesTextAccessibility) && Intrinsics.areEqual(this.mbpUpdateAssets, hawkeyeRawMbpUpdateContent.mbpUpdateAssets) && Intrinsics.areEqual(this.threeStepUpdate, hawkeyeRawMbpUpdateContent.threeStepUpdate) && Intrinsics.areEqual(this.fourStepUpdate, hawkeyeRawMbpUpdateContent.fourStepUpdate) && Intrinsics.areEqual(this.troubleshootingGuide, hawkeyeRawMbpUpdateContent.troubleshootingGuide) && Intrinsics.areEqual(this.findBandLoader, hawkeyeRawMbpUpdateContent.findBandLoader) && Intrinsics.areEqual(this.updateInformation, hawkeyeRawMbpUpdateContent.updateInformation) && Intrinsics.areEqual(this.mainCtaStates, hawkeyeRawMbpUpdateContent.mainCtaStates) && Intrinsics.areEqual(this.updateEstimatedTimes, hawkeyeRawMbpUpdateContent.updateEstimatedTimes) && Intrinsics.areEqual(this.takingLongerThanExpectedInSeconds, hawkeyeRawMbpUpdateContent.takingLongerThanExpectedInSeconds) && Intrinsics.areEqual(this.troubleMessages, hawkeyeRawMbpUpdateContent.troubleMessages) && Intrinsics.areEqual(this.wholeProcessTimeoutInSeconds, hawkeyeRawMbpUpdateContent.wholeProcessTimeoutInSeconds);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeRawMagicBandPlusUpdateAssets getMbpUpdateAssets() {
        return this.mbpUpdateAssets;
    }

    @Nullable
    public final Map<String, Integer> g() {
        return this.takingLongerThanExpectedInSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeRawUpdateStepsConfig getThreeStepUpdate() {
        return this.threeStepUpdate;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.updateAvailableText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.updateAvailableTextAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.updateSucceedText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.updateSucceedTextAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bandWithIDText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bandWithIDTextAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.updateNotesText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.updateNotesTextAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        HawkeyeRawMagicBandPlusUpdateAssets hawkeyeRawMagicBandPlusUpdateAssets = this.mbpUpdateAssets;
        int iHashCode11 = (iHashCode10 + (hawkeyeRawMagicBandPlusUpdateAssets == null ? 0 : hawkeyeRawMagicBandPlusUpdateAssets.hashCode())) * 31;
        HawkeyeRawUpdateStepsConfig hawkeyeRawUpdateStepsConfig = this.threeStepUpdate;
        int iHashCode12 = (iHashCode11 + (hawkeyeRawUpdateStepsConfig == null ? 0 : hawkeyeRawUpdateStepsConfig.hashCode())) * 31;
        HawkeyeRawUpdateStepsConfig hawkeyeRawUpdateStepsConfig2 = this.fourStepUpdate;
        int iHashCode13 = (iHashCode12 + (hawkeyeRawUpdateStepsConfig2 == null ? 0 : hawkeyeRawUpdateStepsConfig2.hashCode())) * 31;
        HawkeyeRawTroubleshootingGuide hawkeyeRawTroubleshootingGuide = this.troubleshootingGuide;
        int iHashCode14 = (iHashCode13 + (hawkeyeRawTroubleshootingGuide == null ? 0 : hawkeyeRawTroubleshootingGuide.hashCode())) * 31;
        HawkeyeMbpUpdateTextAndIcon hawkeyeMbpUpdateTextAndIcon = this.findBandLoader;
        int iHashCode15 = (((iHashCode14 + (hawkeyeMbpUpdateTextAndIcon == null ? 0 : hawkeyeMbpUpdateTextAndIcon.hashCode())) * 31) + this.updateInformation.hashCode()) * 31;
        Map<String, HawkeyeRawMainCtaConfig> map = this.mainCtaStates;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.updateEstimatedTimes;
        int iHashCode17 = (iHashCode16 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Integer> map3 = this.takingLongerThanExpectedInSeconds;
        int iHashCode18 = (iHashCode17 + (map3 == null ? 0 : map3.hashCode())) * 31;
        HawkeyeRawTroubleMessages hawkeyeRawTroubleMessages = this.troubleMessages;
        return ((iHashCode18 + (hawkeyeRawTroubleMessages != null ? hawkeyeRawTroubleMessages.hashCode() : 0)) * 31) + this.wholeProcessTimeoutInSeconds.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final HawkeyeRawTroubleMessages getTroubleMessages() {
        return this.troubleMessages;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final HawkeyeRawTroubleshootingGuide getTroubleshootingGuide() {
        return this.troubleshootingGuide;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getUpdateAvailableText() {
        return this.updateAvailableText;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getUpdateAvailableTextAccessibility() {
        return this.updateAvailableTextAccessibility;
    }

    @Nullable
    public final Map<String, String> o() {
        return this.updateEstimatedTimes;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> p() {
        return this.updateInformation;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getUpdateNotesText() {
        return this.updateNotesText;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getUpdateNotesTextAccessibility() {
        return this.updateNotesTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getUpdateSucceedText() {
        return this.updateSucceedText;
    }

    @Nullable
    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getUpdateSucceedTextAccessibility() {
        return this.updateSucceedTextAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawMbpUpdateContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", updateAvailableText=" + this.updateAvailableText + ", updateAvailableTextAccessibility=" + this.updateAvailableTextAccessibility + ", updateSucceedText=" + this.updateSucceedText + ", updateSucceedTextAccessibility=" + this.updateSucceedTextAccessibility + ", bandWithIDText=" + this.bandWithIDText + ", bandWithIDTextAccessibility=" + this.bandWithIDTextAccessibility + ", updateNotesText=" + this.updateNotesText + ", updateNotesTextAccessibility=" + this.updateNotesTextAccessibility + ", mbpUpdateAssets=" + this.mbpUpdateAssets + ", threeStepUpdate=" + this.threeStepUpdate + ", fourStepUpdate=" + this.fourStepUpdate + ", troubleshootingGuide=" + this.troubleshootingGuide + ", findBandLoader=" + this.findBandLoader + ", updateInformation=" + this.updateInformation + ", mainCtaStates=" + this.mainCtaStates + ", updateEstimatedTimes=" + this.updateEstimatedTimes + ", takingLongerThanExpectedInSeconds=" + this.takingLongerThanExpectedInSeconds + ", troubleMessages=" + this.troubleMessages + ", wholeProcessTimeoutInSeconds=" + this.wholeProcessTimeoutInSeconds + ")";
    }

    @NotNull
    public final Map<String, Integer> u() {
        return this.wholeProcessTimeoutInSeconds;
    }
}
