package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\r\u001a\u000b\bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010&\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010\u0016R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001c8\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 R\u0019\u0010+\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\tR\u0019\u0010-\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010\u0007\u001a\u0004\b.\u0010\tR%\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000200\u0018\u00010/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lyr/v;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "bandPairingHeroAssetId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "bandPairingBackgroundAssetId", "b", "bandPairingAnimationAccessibility", "a", "pairingStepsTitle", "j", "pairingStepsTitleAccessibility", "k", "Lyr/v$d;", "scanningForBand", "Lyr/v$d;", "l", "()Lyr/v$d;", "Lyr/v$b;", "pairBenefits", "Lyr/v$b;", "d", "()Lyr/v$b;", StringUtils.EMPTY, "pairingSteps", "Ljava/util/List;", "i", "()Ljava/util/List;", "Lyr/v$c;", "pairingInProgress", "Lyr/v$c;", "g", "()Lyr/v$c;", "pairingComplete", "e", "Lyr/v$a;", "pairingInfoList", "h", "skipButtonTitle", "n", "skipButtonAccessibility", "m", StringUtils.EMPTY, "Lyr/h;", "pairingFailedAlerts", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v implements MagicAccessDocumentValidation {

    @Nullable
    private final String bandPairingAnimationAccessibility;

    @Nullable
    private final String bandPairingBackgroundAssetId;

    @Nullable
    private final String bandPairingHeroAssetId;

    @Nullable
    private final HawkeyeRawPairingBenefits pairBenefits;

    @Nullable
    private final HawkeyeRawTextAndIcon pairingComplete;

    @Nullable
    private final Map<String, HawkeyeRawAlertContent> pairingFailedAlerts;

    @Nullable
    private final HawkeyeRawText pairingInProgress;

    @NotNull
    private final List<HawkeyeRawPairBenefitsInfoList> pairingInfoList;

    @Nullable
    private final List<HawkeyeRawTextAndIcon> pairingSteps;

    @Nullable
    private final String pairingStepsTitle;

    @Nullable
    private final String pairingStepsTitleAccessibility;

    @Nullable
    private final HawkeyeRawTextAndIcon scanningForBand;

    @Nullable
    private final String skipButtonAccessibility;

    @Nullable
    private final String skipButtonTitle;

    /* JADX INFO: renamed from: yr.v$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/v$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", "text", "b", "textAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPairBenefitsInfoList {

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
            if (!(other instanceof HawkeyeRawPairBenefitsInfoList)) {
                return false;
            }
            HawkeyeRawPairBenefitsInfoList hawkeyeRawPairBenefitsInfoList = (HawkeyeRawPairBenefitsInfoList) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawPairBenefitsInfoList.assetId) && Intrinsics.areEqual(this.text, hawkeyeRawPairBenefitsInfoList.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawPairBenefitsInfoList.textAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPairBenefitsInfoList(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.v$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0017"}, d2 = {"Lyr/v$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", "heading", "b", "headingAccessibility", "c", "pairingInfo", "d", "pairingInfoAccessibility", "e", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPairingBenefits {

        @Nullable
        private final String assetId;

        @Nullable
        private final String heading;

        @Nullable
        private final String headingAccessibility;

        @Nullable
        private final String pairingInfo;

        @Nullable
        private final String pairingInfoAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPairingInfo() {
            return this.pairingInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPairingInfoAccessibility() {
            return this.pairingInfoAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawPairingBenefits)) {
                return false;
            }
            HawkeyeRawPairingBenefits hawkeyeRawPairingBenefits = (HawkeyeRawPairingBenefits) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawPairingBenefits.assetId) && Intrinsics.areEqual(this.heading, hawkeyeRawPairingBenefits.heading) && Intrinsics.areEqual(this.headingAccessibility, hawkeyeRawPairingBenefits.headingAccessibility) && Intrinsics.areEqual(this.pairingInfo, hawkeyeRawPairingBenefits.pairingInfo) && Intrinsics.areEqual(this.pairingInfoAccessibility, hawkeyeRawPairingBenefits.pairingInfoAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.heading;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.headingAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.pairingInfo;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.pairingInfoAccessibility;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPairingBenefits(assetId=" + this.assetId + ", heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", pairingInfo=" + this.pairingInfo + ", pairingInfoAccessibility=" + this.pairingInfoAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.v$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/v$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "a", "textAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawText {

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
            if (!(other instanceof HawkeyeRawText)) {
                return false;
            }
            HawkeyeRawText hawkeyeRawText = (HawkeyeRawText) other;
            return Intrinsics.areEqual(this.text, hawkeyeRawText.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawText.textAccessibility);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawText(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.v$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/v$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", "text", "b", "textAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawTextAndIcon {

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
            if (!(other instanceof HawkeyeRawTextAndIcon)) {
                return false;
            }
            HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon = (HawkeyeRawTextAndIcon) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeRawTextAndIcon.assetId) && Intrinsics.areEqual(this.text, hawkeyeRawTextAndIcon.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeRawTextAndIcon.textAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawTextAndIcon(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBandPairingAnimationAccessibility() {
        return this.bandPairingAnimationAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBandPairingBackgroundAssetId() {
        return this.bandPairingBackgroundAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBandPairingHeroAssetId() {
        return this.bandPairingHeroAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawPairingBenefits getPairBenefits() {
        return this.pairBenefits;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeRawTextAndIcon getPairingComplete() {
        return this.pairingComplete;
    }

    @Nullable
    public final Map<String, HawkeyeRawAlertContent> f() {
        return this.pairingFailedAlerts;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HawkeyeRawText getPairingInProgress() {
        return this.pairingInProgress;
    }

    @NotNull
    public final List<HawkeyeRawPairBenefitsInfoList> h() {
        return this.pairingInfoList;
    }

    @Nullable
    public final List<HawkeyeRawTextAndIcon> i() {
        return this.pairingSteps;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPairingStepsTitle() {
        return this.pairingStepsTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPairingStepsTitleAccessibility() {
        return this.pairingStepsTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final HawkeyeRawTextAndIcon getScanningForBand() {
        return this.scanningForBand;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSkipButtonAccessibility() {
        return this.skipButtonAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSkipButtonTitle() {
        return this.skipButtonTitle;
    }
}
