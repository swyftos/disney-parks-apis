package yr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.q, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u00058\u000fX\u001b\"J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b$\u0010\u0004R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0004R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010\u0004R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0012\u001a\u0004\b*\u0010\u0004R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0004R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u0004R\u0019\u00100\u001a\u0004\u0018\u00010/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R%\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000205\u0018\u0001048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R%\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020:\u0018\u0001048\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u0019\u0010>\u001a\u0004\u0018\u00010=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010C\u001a\u0004\u0018\u00010B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010H\u001a\u0004\u0018\u00010G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010M\u001a\u0004\u0018\u00010L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0019\u0010R\u001a\u0004\u0018\u00010Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0019\u0010V\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010\u0012\u001a\u0004\b[\u0010\u0004R\u0019\u0010\\\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010\u0012\u001a\u0004\b]\u0010\u0004R\u0019\u0010^\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b^\u0010\u0012\u001a\u0004\b_\u0010\u0004R\u0019\u0010`\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b`\u0010\u0012\u001a\u0004\ba\u0010\u0004R\u0019\u0010b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010\u0012\u001a\u0004\bc\u0010\u0004R\u0019\u0010d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bd\u0010\u0012\u001a\u0004\be\u0010\u0004R\u0019\u0010g\u001a\u0004\u0018\u00010f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010l\u001a\u0004\u0018\u00010k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR%\u0010q\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020p\u0018\u0001048\u0006¢\u0006\f\n\u0004\bq\u00107\u001a\u0004\br\u00109R\u0019\u0010s\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\bs\u0010W\u001a\u0004\bt\u0010YR\u0019\u0010v\u001a\u0004\u0018\u00010u8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y¨\u0006z"}, d2 = {"Lyr/q;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/q$b;", "assignAdmission", "Lyr/q$b;", "b", "()Lyr/q$b;", "loadingText", "Ljava/lang/String;", "t", "loadingTextAccessibility", "u", "loadingDetailsText", "r", "loadingDetailsTextAccessibility", "s", "bandPositionText", "e", "Lyr/f0;", "linkCtaType", "Lyr/f0;", "o", "()Lyr/f0;", "bandAccessibility", "c", "idAccessibility", "m", "disabledCTAPrefixAccessibilityText", "j", "selectedActivatedBandAccessibility", "C", "unselectedActivatedBandAccessibility", "G", "selectedDeactivatedBandAccessibility", "D", "unselectedDeactivatedBandAccessibility", "H", "Lyr/q$c;", "noItems", "Lyr/q$c;", "w", "()Lyr/q$c;", StringUtils.EMPTY, "Lyr/f;", "activationState", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "Lyr/e0;", "batteryStates", "f", "Lyr/e;", "lightUpThemeSection", "Lyr/e;", "n", "()Lyr/e;", "Lyr/c0;", "settingsSection", "Lyr/c0;", "E", "()Lyr/c0;", "Lyr/c;", "magicBandPlusUpdatesSection", "Lyr/c;", "v", "()Lyr/c;", "Lyr/d;", "bluetoothSection", "Lyr/d;", "g", "()Lyr/d;", "Lyr/b0;", "rePairSection", "Lyr/b0;", "B", "()Lyr/b0;", "bandInPossessionSection", "Lyr/f;", "d", "()Lyr/f;", "pairingUnsuccessfulTitle", "z", "pairingUnsuccessfulTitleAccessibility", "A", "pairingUnsuccessfulMessage", "x", "pairingUnsuccessfulMessageAccessibility", "y", "connectingToBandText", "i", "connectingToBandAccessibility", "h", "Lyr/q$e;", "fetchingProductError", "Lyr/q$e;", "l", "()Lyr/q$e;", "Lyr/q$d;", "errorBanners", "Lyr/q$d;", "k", "()Lyr/q$d;", "Lyr/d0$a;", "loaderMessageForAction", "q", "unlinkBand", "F", "Lyr/q$a;", "linkedStatusState", "Lyr/q$a;", "p", "()Lyr/q$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawMagicBandPlusTabBarContent {

    @Nullable
    private final Map<String, HawkeyeManageScreenSectionRawContent> activationState;

    @Nullable
    private final HawkeyeMBPAssignAdmissionRawContent assignAdmission;

    @Nullable
    private final String bandAccessibility;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent bandInPossessionSection;

    @Nullable
    private final String bandPositionText;

    @Nullable
    private final Map<String, IconWithTextRawContent> batteryStates;

    @Nullable
    private final HawkeyeManageBluetoothSectionRawContent bluetoothSection;

    @Nullable
    private final String connectingToBandAccessibility;

    @Nullable
    private final String connectingToBandText;

    @Nullable
    private final String disabledCTAPrefixAccessibilityText;

    @Nullable
    private final RawMagicBandPlusErrorBanners errorBanners;

    @Nullable
    private final RawProductFetchError fetchingProductError;

    @Nullable
    private final String idAccessibility;

    @Nullable
    private final HawkeyeManageScreenLightUpThemeSectionRawContent lightUpThemeSection;

    @Nullable
    private final LinkCtaTypeRawContent linkCtaType;

    @Nullable
    private final HawkeyeLinkedStatusStateRawContent linkedStatusState;

    @Nullable
    private final Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> loaderMessageForAction;

    @Nullable
    private final String loadingDetailsText;

    @Nullable
    private final String loadingDetailsTextAccessibility;

    @Nullable
    private final String loadingText;

    @Nullable
    private final String loadingTextAccessibility;

    @Nullable
    private final HawkeyeMBPlusUpdateSectionRawContent magicBandPlusUpdatesSection;

    @Nullable
    private final HawkeyeMagicBandPlusNoItemsRawContent noItems;

    @Nullable
    private final String pairingUnsuccessfulMessage;

    @Nullable
    private final String pairingUnsuccessfulMessageAccessibility;

    @Nullable
    private final String pairingUnsuccessfulTitle;

    @Nullable
    private final String pairingUnsuccessfulTitleAccessibility;

    @Nullable
    private final HawkeyeRepairSectionRawContent rePairSection;

    @Nullable
    private final String selectedActivatedBandAccessibility;

    @Nullable
    private final String selectedDeactivatedBandAccessibility;

    @Nullable
    private final HawkeyeSettingsRawContent settingsSection;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent unlinkBand;

    @Nullable
    private final String unselectedActivatedBandAccessibility;

    @Nullable
    private final String unselectedDeactivatedBandAccessibility;

    /* JADX INFO: renamed from: yr.q$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001b"}, d2 = {"Lyr/q$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "f", "titleAccessibility", "g", "subtitle", "d", "subtitleAccessibility", "e", "statusText", "b", "statusTextAccessibility", "c", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeLinkedStatusStateRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String statusText;

        @Nullable
        private final String statusTextAccessibility;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getStatusText() {
            return this.statusText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getStatusTextAccessibility() {
            return this.statusTextAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeLinkedStatusStateRawContent)) {
                return false;
            }
            HawkeyeLinkedStatusStateRawContent hawkeyeLinkedStatusStateRawContent = (HawkeyeLinkedStatusStateRawContent) other;
            return Intrinsics.areEqual(this.title, hawkeyeLinkedStatusStateRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeLinkedStatusStateRawContent.titleAccessibility) && Intrinsics.areEqual(this.subtitle, hawkeyeLinkedStatusStateRawContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, hawkeyeLinkedStatusStateRawContent.subtitleAccessibility) && Intrinsics.areEqual(this.statusText, hawkeyeLinkedStatusStateRawContent.statusText) && Intrinsics.areEqual(this.statusTextAccessibility, hawkeyeLinkedStatusStateRawContent.statusTextAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeLinkedStatusStateRawContent.assetId);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subtitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subtitleAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.statusText;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.statusTextAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.assetId;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeLinkedStatusStateRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", statusText=" + this.statusText + ", statusTextAccessibility=" + this.statusTextAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.q$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0004¨\u0006\u0018"}, d2 = {"Lyr/q$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/q$b$a;", "associatedTicket", "Lyr/q$b$a;", "a", "()Lyr/q$b$a;", "noAssociatedTicket", "b", "title", "Ljava/lang/String;", "c", "titleAccessibility", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMBPAssignAdmissionRawContent {

        @Nullable
        private final TicketStateRawContent associatedTicket;

        @Nullable
        private final TicketStateRawContent noAssociatedTicket;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        /* JADX INFO: renamed from: yr.q$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lyr/q$b$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "ctaText", "Ljava/lang/String;", "a", "ctaTextAccessibility", "b", "subtitle", "d", "subtitleAccessibility", "e", "Lyr/z;", "secondaryCta", "Lyr/z;", "c", "()Lyr/z;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TicketStateRawContent {

            @Nullable
            private final String ctaText;

            @Nullable
            private final String ctaTextAccessibility;

            @Nullable
            private final HawkeyeRawSecondaryCta secondaryCta;

            @Nullable
            private final String subtitle;

            @Nullable
            private final String subtitleAccessibility;

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCtaText() {
                return this.ctaText;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getCtaTextAccessibility() {
                return this.ctaTextAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final HawkeyeRawSecondaryCta getSecondaryCta() {
                return this.secondaryCta;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            @Nullable
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getSubtitleAccessibility() {
                return this.subtitleAccessibility;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TicketStateRawContent)) {
                    return false;
                }
                TicketStateRawContent ticketStateRawContent = (TicketStateRawContent) other;
                return Intrinsics.areEqual(this.ctaText, ticketStateRawContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, ticketStateRawContent.ctaTextAccessibility) && Intrinsics.areEqual(this.subtitle, ticketStateRawContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, ticketStateRawContent.subtitleAccessibility) && Intrinsics.areEqual(this.secondaryCta, ticketStateRawContent.secondaryCta);
            }

            public int hashCode() {
                String str = this.ctaText;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.ctaTextAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.subtitle;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.subtitleAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                HawkeyeRawSecondaryCta hawkeyeRawSecondaryCta = this.secondaryCta;
                return iHashCode4 + (hawkeyeRawSecondaryCta != null ? hawkeyeRawSecondaryCta.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "TicketStateRawContent(ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", secondaryCta=" + this.secondaryCta + ")";
            }
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketStateRawContent getAssociatedTicket() {
            return this.associatedTicket;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TicketStateRawContent getNoAssociatedTicket() {
            return this.noAssociatedTicket;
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
            if (!(other instanceof HawkeyeMBPAssignAdmissionRawContent)) {
                return false;
            }
            HawkeyeMBPAssignAdmissionRawContent hawkeyeMBPAssignAdmissionRawContent = (HawkeyeMBPAssignAdmissionRawContent) other;
            return Intrinsics.areEqual(this.associatedTicket, hawkeyeMBPAssignAdmissionRawContent.associatedTicket) && Intrinsics.areEqual(this.noAssociatedTicket, hawkeyeMBPAssignAdmissionRawContent.noAssociatedTicket) && Intrinsics.areEqual(this.title, hawkeyeMBPAssignAdmissionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeMBPAssignAdmissionRawContent.titleAccessibility);
        }

        public int hashCode() {
            TicketStateRawContent ticketStateRawContent = this.associatedTicket;
            int iHashCode = (ticketStateRawContent == null ? 0 : ticketStateRawContent.hashCode()) * 31;
            TicketStateRawContent ticketStateRawContent2 = this.noAssociatedTicket;
            int iHashCode2 = (iHashCode + (ticketStateRawContent2 == null ? 0 : ticketStateRawContent2.hashCode())) * 31;
            String str = this.title;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.titleAccessibility;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMBPAssignAdmissionRawContent(associatedTicket=" + this.associatedTicket + ", noAssociatedTicket=" + this.noAssociatedTicket + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.q$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/q$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "a", "noMagicBandPlusLinkedAccessibility", "b", "text", "c", "textAccessibility", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMagicBandPlusNoItemsRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String noMagicBandPlusLinkedAccessibility;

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
        public final String getNoMagicBandPlusLinkedAccessibility() {
            return this.noMagicBandPlusLinkedAccessibility;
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
            if (!(other instanceof HawkeyeMagicBandPlusNoItemsRawContent)) {
                return false;
            }
            HawkeyeMagicBandPlusNoItemsRawContent hawkeyeMagicBandPlusNoItemsRawContent = (HawkeyeMagicBandPlusNoItemsRawContent) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeMagicBandPlusNoItemsRawContent.assetId) && Intrinsics.areEqual(this.noMagicBandPlusLinkedAccessibility, hawkeyeMagicBandPlusNoItemsRawContent.noMagicBandPlusLinkedAccessibility) && Intrinsics.areEqual(this.text, hawkeyeMagicBandPlusNoItemsRawContent.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeMagicBandPlusNoItemsRawContent.textAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.noMagicBandPlusLinkedAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.text;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.textAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMagicBandPlusNoItemsRawContent(assetId=" + this.assetId + ", noMagicBandPlusLinkedAccessibility=" + this.noMagicBandPlusLinkedAccessibility + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.q$d, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lyr/q$d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/k;", "reconnectionFailed", "Lyr/k;", "a", "()Lyr/k;", "Lyr/q$d$a;", "unableToLoadDetails", "Lyr/q$d$a;", "b", "()Lyr/q$d$a;", "unlinkBandFailed", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RawMagicBandPlusErrorBanners {

        @Nullable
        private final HawkeyeRawBannerError reconnectionFailed;

        @Nullable
        private final RawUnableToLoadDetailsErrorBanner unableToLoadDetails;

        @Nullable
        private final HawkeyeRawBannerError unlinkBandFailed;

        /* JADX INFO: renamed from: yr.q$d$a, reason: from toString */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001b"}, d2 = {"Lyr/q$d$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "backgroundScreenAssetId", "Ljava/lang/String;", "a", "backgroundScreenMessage", "b", "backgroundScreenMessageAccessibility", "c", "bannerMessage", "d", "bannerMessageAccessibility", "e", "bannerTitle", "f", "bannerTitleAccessibility", "g", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RawUnableToLoadDetailsErrorBanner {

            @Nullable
            private final String backgroundScreenAssetId;

            @Nullable
            private final String backgroundScreenMessage;

            @Nullable
            private final String backgroundScreenMessageAccessibility;

            @Nullable
            private final String bannerMessage;

            @Nullable
            private final String bannerMessageAccessibility;

            @Nullable
            private final String bannerTitle;

            @Nullable
            private final String bannerTitleAccessibility;

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getBackgroundScreenAssetId() {
                return this.backgroundScreenAssetId;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getBackgroundScreenMessage() {
                return this.backgroundScreenMessage;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getBackgroundScreenMessageAccessibility() {
                return this.backgroundScreenMessageAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getBannerMessage() {
                return this.bannerMessage;
            }

            @Nullable
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getBannerMessageAccessibility() {
                return this.bannerMessageAccessibility;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RawUnableToLoadDetailsErrorBanner)) {
                    return false;
                }
                RawUnableToLoadDetailsErrorBanner rawUnableToLoadDetailsErrorBanner = (RawUnableToLoadDetailsErrorBanner) other;
                return Intrinsics.areEqual(this.backgroundScreenAssetId, rawUnableToLoadDetailsErrorBanner.backgroundScreenAssetId) && Intrinsics.areEqual(this.backgroundScreenMessage, rawUnableToLoadDetailsErrorBanner.backgroundScreenMessage) && Intrinsics.areEqual(this.backgroundScreenMessageAccessibility, rawUnableToLoadDetailsErrorBanner.backgroundScreenMessageAccessibility) && Intrinsics.areEqual(this.bannerMessage, rawUnableToLoadDetailsErrorBanner.bannerMessage) && Intrinsics.areEqual(this.bannerMessageAccessibility, rawUnableToLoadDetailsErrorBanner.bannerMessageAccessibility) && Intrinsics.areEqual(this.bannerTitle, rawUnableToLoadDetailsErrorBanner.bannerTitle) && Intrinsics.areEqual(this.bannerTitleAccessibility, rawUnableToLoadDetailsErrorBanner.bannerTitleAccessibility);
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getBannerTitle() {
                return this.bannerTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getBannerTitleAccessibility() {
                return this.bannerTitleAccessibility;
            }

            public int hashCode() {
                String str = this.backgroundScreenAssetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.backgroundScreenMessage;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.backgroundScreenMessageAccessibility;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.bannerMessage;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.bannerMessageAccessibility;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.bannerTitle;
                int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.bannerTitleAccessibility;
                return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "RawUnableToLoadDetailsErrorBanner(backgroundScreenAssetId=" + this.backgroundScreenAssetId + ", backgroundScreenMessage=" + this.backgroundScreenMessage + ", backgroundScreenMessageAccessibility=" + this.backgroundScreenMessageAccessibility + ", bannerMessage=" + this.bannerMessage + ", bannerMessageAccessibility=" + this.bannerMessageAccessibility + ", bannerTitle=" + this.bannerTitle + ", bannerTitleAccessibility=" + this.bannerTitleAccessibility + ")";
            }
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeRawBannerError getReconnectionFailed() {
            return this.reconnectionFailed;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final RawUnableToLoadDetailsErrorBanner getUnableToLoadDetails() {
            return this.unableToLoadDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawBannerError getUnlinkBandFailed() {
            return this.unlinkBandFailed;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RawMagicBandPlusErrorBanners)) {
                return false;
            }
            RawMagicBandPlusErrorBanners rawMagicBandPlusErrorBanners = (RawMagicBandPlusErrorBanners) other;
            return Intrinsics.areEqual(this.reconnectionFailed, rawMagicBandPlusErrorBanners.reconnectionFailed) && Intrinsics.areEqual(this.unableToLoadDetails, rawMagicBandPlusErrorBanners.unableToLoadDetails) && Intrinsics.areEqual(this.unlinkBandFailed, rawMagicBandPlusErrorBanners.unlinkBandFailed);
        }

        public int hashCode() {
            HawkeyeRawBannerError hawkeyeRawBannerError = this.reconnectionFailed;
            int iHashCode = (hawkeyeRawBannerError == null ? 0 : hawkeyeRawBannerError.hashCode()) * 31;
            RawUnableToLoadDetailsErrorBanner rawUnableToLoadDetailsErrorBanner = this.unableToLoadDetails;
            int iHashCode2 = (iHashCode + (rawUnableToLoadDetailsErrorBanner == null ? 0 : rawUnableToLoadDetailsErrorBanner.hashCode())) * 31;
            HawkeyeRawBannerError hawkeyeRawBannerError2 = this.unlinkBandFailed;
            return iHashCode2 + (hawkeyeRawBannerError2 != null ? hawkeyeRawBannerError2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RawMagicBandPlusErrorBanners(reconnectionFailed=" + this.reconnectionFailed + ", unableToLoadDetails=" + this.unableToLoadDetails + ", unlinkBandFailed=" + this.unlinkBandFailed + ")";
        }
    }

    /* JADX INFO: renamed from: yr.q$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001b"}, d2 = {"Lyr/q$e;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "backgroundScreenMessage", "Ljava/lang/String;", "b", "backgroundScreenMessageAccessibility", "c", "backgroundScreenAssetId", "a", "bannerMessage", "d", "bannerMessageAccessibility", "e", "bannerTitle", "f", "bannerTitleAccessibility", "g", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RawProductFetchError {

        @Nullable
        private final String backgroundScreenAssetId;

        @Nullable
        private final String backgroundScreenMessage;

        @Nullable
        private final String backgroundScreenMessageAccessibility;

        @Nullable
        private final String bannerMessage;

        @Nullable
        private final String bannerMessageAccessibility;

        @Nullable
        private final String bannerTitle;

        @Nullable
        private final String bannerTitleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBackgroundScreenAssetId() {
            return this.backgroundScreenAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBackgroundScreenMessage() {
            return this.backgroundScreenMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getBackgroundScreenMessageAccessibility() {
            return this.backgroundScreenMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getBannerMessage() {
            return this.bannerMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getBannerMessageAccessibility() {
            return this.bannerMessageAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RawProductFetchError)) {
                return false;
            }
            RawProductFetchError rawProductFetchError = (RawProductFetchError) other;
            return Intrinsics.areEqual(this.backgroundScreenMessage, rawProductFetchError.backgroundScreenMessage) && Intrinsics.areEqual(this.backgroundScreenMessageAccessibility, rawProductFetchError.backgroundScreenMessageAccessibility) && Intrinsics.areEqual(this.backgroundScreenAssetId, rawProductFetchError.backgroundScreenAssetId) && Intrinsics.areEqual(this.bannerMessage, rawProductFetchError.bannerMessage) && Intrinsics.areEqual(this.bannerMessageAccessibility, rawProductFetchError.bannerMessageAccessibility) && Intrinsics.areEqual(this.bannerTitle, rawProductFetchError.bannerTitle) && Intrinsics.areEqual(this.bannerTitleAccessibility, rawProductFetchError.bannerTitleAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getBannerTitle() {
            return this.bannerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getBannerTitleAccessibility() {
            return this.bannerTitleAccessibility;
        }

        public int hashCode() {
            String str = this.backgroundScreenMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.backgroundScreenMessageAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.backgroundScreenAssetId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.bannerMessage;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.bannerMessageAccessibility;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.bannerTitle;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.bannerTitleAccessibility;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RawProductFetchError(backgroundScreenMessage=" + this.backgroundScreenMessage + ", backgroundScreenMessageAccessibility=" + this.backgroundScreenMessageAccessibility + ", backgroundScreenAssetId=" + this.backgroundScreenAssetId + ", bannerMessage=" + this.bannerMessage + ", bannerMessageAccessibility=" + this.bannerMessageAccessibility + ", bannerTitle=" + this.bannerTitle + ", bannerTitleAccessibility=" + this.bannerTitleAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getPairingUnsuccessfulTitleAccessibility() {
        return this.pairingUnsuccessfulTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: B, reason: from getter */
    public final HawkeyeRepairSectionRawContent getRePairSection() {
        return this.rePairSection;
    }

    @Nullable
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getSelectedActivatedBandAccessibility() {
        return this.selectedActivatedBandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getSelectedDeactivatedBandAccessibility() {
        return this.selectedDeactivatedBandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public final HawkeyeSettingsRawContent getSettingsSection() {
        return this.settingsSection;
    }

    @Nullable
    /* JADX INFO: renamed from: F, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getUnlinkBand() {
        return this.unlinkBand;
    }

    @Nullable
    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getUnselectedActivatedBandAccessibility() {
        return this.unselectedActivatedBandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getUnselectedDeactivatedBandAccessibility() {
        return this.unselectedDeactivatedBandAccessibility;
    }

    @Nullable
    public final Map<String, HawkeyeManageScreenSectionRawContent> a() {
        return this.activationState;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeMBPAssignAdmissionRawContent getAssignAdmission() {
        return this.assignAdmission;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBandAccessibility() {
        return this.bandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getBandInPossessionSection() {
        return this.bandInPossessionSection;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBandPositionText() {
        return this.bandPositionText;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawMagicBandPlusTabBarContent)) {
            return false;
        }
        HawkeyeRawMagicBandPlusTabBarContent hawkeyeRawMagicBandPlusTabBarContent = (HawkeyeRawMagicBandPlusTabBarContent) other;
        return Intrinsics.areEqual(this.assignAdmission, hawkeyeRawMagicBandPlusTabBarContent.assignAdmission) && Intrinsics.areEqual(this.loadingText, hawkeyeRawMagicBandPlusTabBarContent.loadingText) && Intrinsics.areEqual(this.loadingTextAccessibility, hawkeyeRawMagicBandPlusTabBarContent.loadingTextAccessibility) && Intrinsics.areEqual(this.loadingDetailsText, hawkeyeRawMagicBandPlusTabBarContent.loadingDetailsText) && Intrinsics.areEqual(this.loadingDetailsTextAccessibility, hawkeyeRawMagicBandPlusTabBarContent.loadingDetailsTextAccessibility) && Intrinsics.areEqual(this.bandPositionText, hawkeyeRawMagicBandPlusTabBarContent.bandPositionText) && Intrinsics.areEqual(this.linkCtaType, hawkeyeRawMagicBandPlusTabBarContent.linkCtaType) && Intrinsics.areEqual(this.bandAccessibility, hawkeyeRawMagicBandPlusTabBarContent.bandAccessibility) && Intrinsics.areEqual(this.idAccessibility, hawkeyeRawMagicBandPlusTabBarContent.idAccessibility) && Intrinsics.areEqual(this.disabledCTAPrefixAccessibilityText, hawkeyeRawMagicBandPlusTabBarContent.disabledCTAPrefixAccessibilityText) && Intrinsics.areEqual(this.selectedActivatedBandAccessibility, hawkeyeRawMagicBandPlusTabBarContent.selectedActivatedBandAccessibility) && Intrinsics.areEqual(this.unselectedActivatedBandAccessibility, hawkeyeRawMagicBandPlusTabBarContent.unselectedActivatedBandAccessibility) && Intrinsics.areEqual(this.selectedDeactivatedBandAccessibility, hawkeyeRawMagicBandPlusTabBarContent.selectedDeactivatedBandAccessibility) && Intrinsics.areEqual(this.unselectedDeactivatedBandAccessibility, hawkeyeRawMagicBandPlusTabBarContent.unselectedDeactivatedBandAccessibility) && Intrinsics.areEqual(this.noItems, hawkeyeRawMagicBandPlusTabBarContent.noItems) && Intrinsics.areEqual(this.activationState, hawkeyeRawMagicBandPlusTabBarContent.activationState) && Intrinsics.areEqual(this.batteryStates, hawkeyeRawMagicBandPlusTabBarContent.batteryStates) && Intrinsics.areEqual(this.lightUpThemeSection, hawkeyeRawMagicBandPlusTabBarContent.lightUpThemeSection) && Intrinsics.areEqual(this.settingsSection, hawkeyeRawMagicBandPlusTabBarContent.settingsSection) && Intrinsics.areEqual(this.magicBandPlusUpdatesSection, hawkeyeRawMagicBandPlusTabBarContent.magicBandPlusUpdatesSection) && Intrinsics.areEqual(this.bluetoothSection, hawkeyeRawMagicBandPlusTabBarContent.bluetoothSection) && Intrinsics.areEqual(this.rePairSection, hawkeyeRawMagicBandPlusTabBarContent.rePairSection) && Intrinsics.areEqual(this.bandInPossessionSection, hawkeyeRawMagicBandPlusTabBarContent.bandInPossessionSection) && Intrinsics.areEqual(this.pairingUnsuccessfulTitle, hawkeyeRawMagicBandPlusTabBarContent.pairingUnsuccessfulTitle) && Intrinsics.areEqual(this.pairingUnsuccessfulTitleAccessibility, hawkeyeRawMagicBandPlusTabBarContent.pairingUnsuccessfulTitleAccessibility) && Intrinsics.areEqual(this.pairingUnsuccessfulMessage, hawkeyeRawMagicBandPlusTabBarContent.pairingUnsuccessfulMessage) && Intrinsics.areEqual(this.pairingUnsuccessfulMessageAccessibility, hawkeyeRawMagicBandPlusTabBarContent.pairingUnsuccessfulMessageAccessibility) && Intrinsics.areEqual(this.connectingToBandText, hawkeyeRawMagicBandPlusTabBarContent.connectingToBandText) && Intrinsics.areEqual(this.connectingToBandAccessibility, hawkeyeRawMagicBandPlusTabBarContent.connectingToBandAccessibility) && Intrinsics.areEqual(this.fetchingProductError, hawkeyeRawMagicBandPlusTabBarContent.fetchingProductError) && Intrinsics.areEqual(this.errorBanners, hawkeyeRawMagicBandPlusTabBarContent.errorBanners) && Intrinsics.areEqual(this.loaderMessageForAction, hawkeyeRawMagicBandPlusTabBarContent.loaderMessageForAction) && Intrinsics.areEqual(this.unlinkBand, hawkeyeRawMagicBandPlusTabBarContent.unlinkBand) && Intrinsics.areEqual(this.linkedStatusState, hawkeyeRawMagicBandPlusTabBarContent.linkedStatusState);
    }

    @Nullable
    public final Map<String, IconWithTextRawContent> f() {
        return this.batteryStates;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HawkeyeManageBluetoothSectionRawContent getBluetoothSection() {
        return this.bluetoothSection;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getConnectingToBandAccessibility() {
        return this.connectingToBandAccessibility;
    }

    public int hashCode() {
        HawkeyeMBPAssignAdmissionRawContent hawkeyeMBPAssignAdmissionRawContent = this.assignAdmission;
        int iHashCode = (hawkeyeMBPAssignAdmissionRawContent == null ? 0 : hawkeyeMBPAssignAdmissionRawContent.hashCode()) * 31;
        String str = this.loadingText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.loadingTextAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loadingDetailsText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loadingDetailsTextAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bandPositionText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LinkCtaTypeRawContent linkCtaTypeRawContent = this.linkCtaType;
        int iHashCode7 = (iHashCode6 + (linkCtaTypeRawContent == null ? 0 : linkCtaTypeRawContent.hashCode())) * 31;
        String str6 = this.bandAccessibility;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.idAccessibility;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.disabledCTAPrefixAccessibilityText;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedActivatedBandAccessibility;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.unselectedActivatedBandAccessibility;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.selectedDeactivatedBandAccessibility;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.unselectedDeactivatedBandAccessibility;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        HawkeyeMagicBandPlusNoItemsRawContent hawkeyeMagicBandPlusNoItemsRawContent = this.noItems;
        int iHashCode15 = (iHashCode14 + (hawkeyeMagicBandPlusNoItemsRawContent == null ? 0 : hawkeyeMagicBandPlusNoItemsRawContent.hashCode())) * 31;
        Map<String, HawkeyeManageScreenSectionRawContent> map = this.activationState;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, IconWithTextRawContent> map2 = this.batteryStates;
        int iHashCode17 = (iHashCode16 + (map2 == null ? 0 : map2.hashCode())) * 31;
        HawkeyeManageScreenLightUpThemeSectionRawContent hawkeyeManageScreenLightUpThemeSectionRawContent = this.lightUpThemeSection;
        int iHashCode18 = (iHashCode17 + (hawkeyeManageScreenLightUpThemeSectionRawContent == null ? 0 : hawkeyeManageScreenLightUpThemeSectionRawContent.hashCode())) * 31;
        HawkeyeSettingsRawContent hawkeyeSettingsRawContent = this.settingsSection;
        int iHashCode19 = (iHashCode18 + (hawkeyeSettingsRawContent == null ? 0 : hawkeyeSettingsRawContent.hashCode())) * 31;
        HawkeyeMBPlusUpdateSectionRawContent hawkeyeMBPlusUpdateSectionRawContent = this.magicBandPlusUpdatesSection;
        int iHashCode20 = (iHashCode19 + (hawkeyeMBPlusUpdateSectionRawContent == null ? 0 : hawkeyeMBPlusUpdateSectionRawContent.hashCode())) * 31;
        HawkeyeManageBluetoothSectionRawContent hawkeyeManageBluetoothSectionRawContent = this.bluetoothSection;
        int iHashCode21 = (iHashCode20 + (hawkeyeManageBluetoothSectionRawContent == null ? 0 : hawkeyeManageBluetoothSectionRawContent.hashCode())) * 31;
        HawkeyeRepairSectionRawContent hawkeyeRepairSectionRawContent = this.rePairSection;
        int iHashCode22 = (iHashCode21 + (hawkeyeRepairSectionRawContent == null ? 0 : hawkeyeRepairSectionRawContent.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent = this.bandInPossessionSection;
        int iHashCode23 = (iHashCode22 + (hawkeyeManageScreenSectionRawContent == null ? 0 : hawkeyeManageScreenSectionRawContent.hashCode())) * 31;
        String str13 = this.pairingUnsuccessfulTitle;
        int iHashCode24 = (iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.pairingUnsuccessfulTitleAccessibility;
        int iHashCode25 = (iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.pairingUnsuccessfulMessage;
        int iHashCode26 = (iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.pairingUnsuccessfulMessageAccessibility;
        int iHashCode27 = (iHashCode26 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.connectingToBandText;
        int iHashCode28 = (iHashCode27 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.connectingToBandAccessibility;
        int iHashCode29 = (iHashCode28 + (str18 == null ? 0 : str18.hashCode())) * 31;
        RawProductFetchError rawProductFetchError = this.fetchingProductError;
        int iHashCode30 = (iHashCode29 + (rawProductFetchError == null ? 0 : rawProductFetchError.hashCode())) * 31;
        RawMagicBandPlusErrorBanners rawMagicBandPlusErrorBanners = this.errorBanners;
        int iHashCode31 = (iHashCode30 + (rawMagicBandPlusErrorBanners == null ? 0 : rawMagicBandPlusErrorBanners.hashCode())) * 31;
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> map3 = this.loaderMessageForAction;
        int iHashCode32 = (iHashCode31 + (map3 == null ? 0 : map3.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent2 = this.unlinkBand;
        int iHashCode33 = (iHashCode32 + (hawkeyeManageScreenSectionRawContent2 == null ? 0 : hawkeyeManageScreenSectionRawContent2.hashCode())) * 31;
        HawkeyeLinkedStatusStateRawContent hawkeyeLinkedStatusStateRawContent = this.linkedStatusState;
        return iHashCode33 + (hawkeyeLinkedStatusStateRawContent != null ? hawkeyeLinkedStatusStateRawContent.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getConnectingToBandText() {
        return this.connectingToBandText;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getDisabledCTAPrefixAccessibilityText() {
        return this.disabledCTAPrefixAccessibilityText;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final RawMagicBandPlusErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final RawProductFetchError getFetchingProductError() {
        return this.fetchingProductError;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getIdAccessibility() {
        return this.idAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final HawkeyeManageScreenLightUpThemeSectionRawContent getLightUpThemeSection() {
        return this.lightUpThemeSection;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final LinkCtaTypeRawContent getLinkCtaType() {
        return this.linkCtaType;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final HawkeyeLinkedStatusStateRawContent getLinkedStatusState() {
        return this.linkedStatusState;
    }

    @Nullable
    public final Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> q() {
        return this.loaderMessageForAction;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getLoadingDetailsText() {
        return this.loadingDetailsText;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getLoadingDetailsTextAccessibility() {
        return this.loadingDetailsTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawMagicBandPlusTabBarContent(assignAdmission=" + this.assignAdmission + ", loadingText=" + this.loadingText + ", loadingTextAccessibility=" + this.loadingTextAccessibility + ", loadingDetailsText=" + this.loadingDetailsText + ", loadingDetailsTextAccessibility=" + this.loadingDetailsTextAccessibility + ", bandPositionText=" + this.bandPositionText + ", linkCtaType=" + this.linkCtaType + ", bandAccessibility=" + this.bandAccessibility + ", idAccessibility=" + this.idAccessibility + ", disabledCTAPrefixAccessibilityText=" + this.disabledCTAPrefixAccessibilityText + ", selectedActivatedBandAccessibility=" + this.selectedActivatedBandAccessibility + ", unselectedActivatedBandAccessibility=" + this.unselectedActivatedBandAccessibility + ", selectedDeactivatedBandAccessibility=" + this.selectedDeactivatedBandAccessibility + ", unselectedDeactivatedBandAccessibility=" + this.unselectedDeactivatedBandAccessibility + ", noItems=" + this.noItems + ", activationState=" + this.activationState + ", batteryStates=" + this.batteryStates + ", lightUpThemeSection=" + this.lightUpThemeSection + ", settingsSection=" + this.settingsSection + ", magicBandPlusUpdatesSection=" + this.magicBandPlusUpdatesSection + ", bluetoothSection=" + this.bluetoothSection + ", rePairSection=" + this.rePairSection + ", bandInPossessionSection=" + this.bandInPossessionSection + ", pairingUnsuccessfulTitle=" + this.pairingUnsuccessfulTitle + ", pairingUnsuccessfulTitleAccessibility=" + this.pairingUnsuccessfulTitleAccessibility + ", pairingUnsuccessfulMessage=" + this.pairingUnsuccessfulMessage + ", pairingUnsuccessfulMessageAccessibility=" + this.pairingUnsuccessfulMessageAccessibility + ", connectingToBandText=" + this.connectingToBandText + ", connectingToBandAccessibility=" + this.connectingToBandAccessibility + ", fetchingProductError=" + this.fetchingProductError + ", errorBanners=" + this.errorBanners + ", loaderMessageForAction=" + this.loaderMessageForAction + ", unlinkBand=" + this.unlinkBand + ", linkedStatusState=" + this.linkedStatusState + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getLoadingTextAccessibility() {
        return this.loadingTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: from getter */
    public final HawkeyeMBPlusUpdateSectionRawContent getMagicBandPlusUpdatesSection() {
        return this.magicBandPlusUpdatesSection;
    }

    @Nullable
    /* JADX INFO: renamed from: w, reason: from getter */
    public final HawkeyeMagicBandPlusNoItemsRawContent getNoItems() {
        return this.noItems;
    }

    @Nullable
    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getPairingUnsuccessfulMessage() {
        return this.pairingUnsuccessfulMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getPairingUnsuccessfulMessageAccessibility() {
        return this.pairingUnsuccessfulMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getPairingUnsuccessfulTitle() {
        return this.pairingUnsuccessfulTitle;
    }
}
