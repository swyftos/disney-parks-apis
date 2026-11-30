package lr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import fp.Breadcrumb;
import ir.HawkeyeManageScreenSectionContent;
import ir.HawkeyeManageScreenSectionWithCtaStateContent;
import ir.HawkeyeSecondaryCta;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kr.HawkeyeProductError;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bM\u0018\u0000 \u0087\u00012\u00020\u0001:\u0007kD~GdAiB¹\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\r\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0005\u0012\u0006\u0010#\u001a\u00020\u0005\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010(\u001a\u00020&\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010+\u001a\u00020&\u0012\b\u0010,\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u00102\u001a\u000201\u0012\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J5\u0010>\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u0005¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\u0006\u0010C\u001a\u00020;¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u0005¢\u0006\u0004\bG\u0010BJ\u0015\u0010I\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u0005¢\u0006\u0004\bI\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010J\u001a\u0004\bM\u0010LR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010NR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010N\u001a\u0004\bR\u0010SR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bT\u0010LR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010U\u001a\u0004\bV\u0010WR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010J\u001a\u0004\b[\u0010LR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0014\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\\\u001a\u0004\b_\u0010^R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010c\u001a\u0004\bd\u0010eR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010f\u001a\u0004\bg\u0010hR#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010X\u001a\u0004\bi\u0010ZR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010j\u001a\u0004\bk\u0010lR\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010N\u001a\u0004\bm\u0010SR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010NR\u0017\u0010 \u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010N\u001a\u0004\bn\u0010SR\u0017\u0010!\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010N\u001a\u0004\bo\u0010SR\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010N\u001a\u0004\bp\u0010SR\u0017\u0010#\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010N\u001a\u0004\bq\u0010SR\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010J\u001a\u0004\br\u0010LR\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010J\u001a\u0004\bs\u0010LR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010(\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b(\u0010t\u001a\u0004\bw\u0010vR\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010x\u001a\u0004\by\u0010zR\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b+\u0010t\u001a\u0004\b{\u0010vR\u0019\u0010,\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b,\u0010j\u001a\u0004\b|\u0010lR\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010}\u001a\u0004\b~\u0010\u007fR$\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\r\n\u0004\b0\u0010X\u001a\u0005\b\u0080\u0001\u0010ZR\u001a\u00102\u001a\u0002018\u0006¢\u0006\u000f\n\u0005\b2\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u00104\u001a\u0004\u0018\u0001038\u0006¢\u0006\u000f\n\u0005\b4\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0088\u0001"}, d2 = {"Llr/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMagicBandsMessage", "loadingDetails", StringUtils.EMPTY, "bandPositionText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "noMagicBandPlusFoundIcon", "noMagicBandPlusFoundIconAccessibility", "noMagicBandPlusFoundMessage", "Lwr/b$c;", "linkCta", StringUtils.EMPTY, "Llr/a;", "Lwq/e;", "mbBatteryLevel", "connectingToBandLoader", "Lir/d;", "lightUpTheme", "settings", "Llr/b$g;", "updates", "Llr/b$e;", "bluetooth", "Llr/b$f$a;", "repairSection", "Lir/c;", "activationStates", "bandLost", "bandAccessibility", "idAccessibility", "selectedActivatedBandAccessibility", "unselectedActivatedBandAccessibility", "selectedDeactivatedBandAccessibility", "unselectedDeactivatedBandAccessibility", "pairingUnsuccessfulTitle", "pairingUnsuccessfulMessage", "Lwq/c;", "reconnectionFailedErrorBanner", "unlinkBandFailedErrorBanner", "Llr/b$c;", "unableToLoadDetailsError", "unableToChangeTheme", "unlinkBand", "Llr/b$b;", "assignAdmission", "Lis/a;", "loaderMessage", "Lkr/a;", "productFetchError", "Llr/b$d;", "linkedStatusState", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwr/b$c;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lir/d;Lir/d;Llr/b$g;Llr/b$e;Llr/b$f$a;Ljava/util/Map;Lir/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/c;Lwq/c;Llr/b$c;Lwq/c;Lir/c;Llr/b$b;Ljava/util/Map;Lkr/a;Llr/b$d;)V", "skuName", StringUtils.EMPTY, "isSelected", "isActivated", StringUtils.EMPTY, "currentPosition", "bandCount", "p", "(Ljava/lang/String;ZZII)Ljava/lang/String;", "bandName", "e", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "totalBands", "f", "(II)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "id", "c", "guestName", "B", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "n", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "m", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "q", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "r", "()Ljava/lang/String;", "s", "Lwr/b$c;", "j", "()Lwr/b$c;", "Ljava/util/Map;", "o", "()Ljava/util/Map;", "h", "Lir/d;", "i", "()Lir/d;", "w", "Llr/b$g;", "C", "()Llr/b$g;", "Llr/b$e;", "g", "()Llr/b$e;", "Llr/b$f$a;", "v", "()Llr/b$f$a;", "a", "Lir/c;", "d", "()Lir/c;", "getBandAccessibility", "getSelectedActivatedBandAccessibility", "getUnselectedActivatedBandAccessibility", "getSelectedDeactivatedBandAccessibility", "getUnselectedDeactivatedBandAccessibility", "getPairingUnsuccessfulTitle", "getPairingUnsuccessfulMessage", "Lwq/c;", "u", "()Lwq/c;", "A", "Llr/b$c;", "y", "()Llr/b$c;", "x", "z", "Llr/b$b;", "b", "()Llr/b$b;", "l", "Lkr/a;", "t", "()Lkr/a;", "Llr/b$d;", "k", "()Llr/b$d;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    private static final String BAND_CURRENT_POSITION_PLACEHOLDER = "{currentBandPosition}";

    @NotNull
    private static final String BAND_TOTAL_ITEMS_PLACEHOLDER = "{total}";

    @NotNull
    private static final String COPY_PLACEHOLDER = "{copy}";

    @NotNull
    private static final String CURRENT_BAND_PLACEHOLDER = "{currentBandPosition}";

    @NotNull
    public static final String MAGIC_BAND_PLUS_PRODUCT_NAME = "Magic Band Plus";

    @NotNull
    public static final String PRODUCT_NAME_PLACEHOLDER = "{productName}";

    @NotNull
    private static final String PRODUCT_PLACEHOLDER = "{product}";

    @NotNull
    private static final String SKU_NAME_PLACEHOLDER = "{skuName}";

    @NotNull
    private static final String UNLINK_BAND_GUEST_NAME_PLACEHOLDER = "{guestName}";

    @NotNull
    private final Map<String, HawkeyeManageScreenSectionContent> activationStates;

    @Nullable
    private final HawkeyeMBPAssignAdmissionSectionContent assignAdmission;

    @NotNull
    private final String bandAccessibility;

    @NotNull
    private final HawkeyeManageScreenSectionContent bandLost;

    @NotNull
    private final String bandPositionText;

    @NotNull
    private final MagicBandPlusBluetoothContent bluetooth;

    @NotNull
    private final TextWithAccessibility connectingToBandLoader;

    @NotNull
    private final String idAccessibility;

    @NotNull
    private final HawkeyeManageScreenSectionWithCtaStateContent lightUpTheme;

    @NotNull
    private final wr.b.HawkeyeLinkMoreCta linkCta;

    @Nullable
    private final LinkedStatusStateContent linkedStatusState;

    @NotNull
    private final Map<is.a, TextWithAccessibility> loaderMessage;

    @NotNull
    private final TextWithAccessibility loadingDetails;

    @NotNull
    private final TextWithAccessibility loadingMagicBandsMessage;

    @NotNull
    private final Map<a, HawkeyeTextWithIcon> mbBatteryLevel;

    @NotNull
    private final MAAssetType noMagicBandPlusFoundIcon;

    @NotNull
    private final String noMagicBandPlusFoundIconAccessibility;

    @NotNull
    private final TextWithAccessibility noMagicBandPlusFoundMessage;

    @NotNull
    private final TextWithAccessibility pairingUnsuccessfulMessage;

    @NotNull
    private final TextWithAccessibility pairingUnsuccessfulTitle;

    @NotNull
    private final HawkeyeProductError productFetchError;

    @NotNull
    private final HawkeyeErrorBannerScreenContent reconnectionFailedErrorBanner;

    @NotNull
    private final f.SectionWithCta repairSection;

    @NotNull
    private final String selectedActivatedBandAccessibility;

    @NotNull
    private final String selectedDeactivatedBandAccessibility;

    @NotNull
    private final HawkeyeManageScreenSectionWithCtaStateContent settings;

    @NotNull
    private final HawkeyeErrorBannerScreenContent unableToChangeTheme;

    @NotNull
    private final HawkeyeMagicBandPlusUnableToLoadDetailsError unableToLoadDetailsError;

    @Nullable
    private final HawkeyeManageScreenSectionContent unlinkBand;

    @NotNull
    private final HawkeyeErrorBannerScreenContent unlinkBandFailedErrorBanner;

    @NotNull
    private final String unselectedActivatedBandAccessibility;

    @NotNull
    private final String unselectedDeactivatedBandAccessibility;

    @NotNull
    private final MagicBandPlusUpdatesContent updates;

    /* JADX INFO: renamed from: lr.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Llr/b$b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Llr/b$b$a;", "associatedTicketState", "noAssociatedTicketState", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Llr/b$b$a;Llr/b$b$a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Llr/b$b$a;", "a", "()Llr/b$b$a;", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMBPAssignAdmissionSectionContent {

        @NotNull
        private final HawkeyeMBPTicketStateContent associatedTicketState;

        @NotNull
        private final HawkeyeMBPTicketStateContent noAssociatedTicketState;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX INFO: renamed from: lr.b$b$a, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Llr/b$b$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "ctaText", "Lir/e;", "secondaryCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lir/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lir/e;", "b", "()Lir/e;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HawkeyeMBPTicketStateContent {

            @NotNull
            private final TextWithAccessibility ctaText;

            @Nullable
            private final HawkeyeSecondaryCta secondaryCta;

            @NotNull
            private final TextWithAccessibility subtitle;

            public HawkeyeMBPTicketStateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeSecondaryCta hawkeyeSecondaryCta) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "subtitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "ctaText");
                this.subtitle = textWithAccessibility;
                this.ctaText = textWithAccessibility2;
                this.secondaryCta = hawkeyeSecondaryCta;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getCtaText() {
                return this.ctaText;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final HawkeyeSecondaryCta getSecondaryCta() {
                return this.secondaryCta;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getSubtitle() {
                return this.subtitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HawkeyeMBPTicketStateContent)) {
                    return false;
                }
                HawkeyeMBPTicketStateContent hawkeyeMBPTicketStateContent = (HawkeyeMBPTicketStateContent) other;
                return Intrinsics.areEqual(this.subtitle, hawkeyeMBPTicketStateContent.subtitle) && Intrinsics.areEqual(this.ctaText, hawkeyeMBPTicketStateContent.ctaText) && Intrinsics.areEqual(this.secondaryCta, hawkeyeMBPTicketStateContent.secondaryCta);
            }

            public int hashCode() {
                int iHashCode = ((this.subtitle.hashCode() * 31) + this.ctaText.hashCode()) * 31;
                HawkeyeSecondaryCta hawkeyeSecondaryCta = this.secondaryCta;
                return iHashCode + (hawkeyeSecondaryCta == null ? 0 : hawkeyeSecondaryCta.hashCode());
            }

            @NotNull
            public String toString() {
                return "HawkeyeMBPTicketStateContent(subtitle=" + this.subtitle + ", ctaText=" + this.ctaText + ", secondaryCta=" + this.secondaryCta + ")";
            }
        }

        public HawkeyeMBPAssignAdmissionSectionContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull HawkeyeMBPTicketStateContent hawkeyeMBPTicketStateContent, @NotNull HawkeyeMBPTicketStateContent hawkeyeMBPTicketStateContent2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(hawkeyeMBPTicketStateContent, "associatedTicketState");
            Intrinsics.checkNotNullParameter(hawkeyeMBPTicketStateContent2, "noAssociatedTicketState");
            this.title = textWithAccessibility;
            this.associatedTicketState = hawkeyeMBPTicketStateContent;
            this.noAssociatedTicketState = hawkeyeMBPTicketStateContent2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeMBPTicketStateContent getAssociatedTicketState() {
            return this.associatedTicketState;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeMBPTicketStateContent getNoAssociatedTicketState() {
            return this.noAssociatedTicketState;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMBPAssignAdmissionSectionContent)) {
                return false;
            }
            HawkeyeMBPAssignAdmissionSectionContent hawkeyeMBPAssignAdmissionSectionContent = (HawkeyeMBPAssignAdmissionSectionContent) other;
            return Intrinsics.areEqual(this.title, hawkeyeMBPAssignAdmissionSectionContent.title) && Intrinsics.areEqual(this.associatedTicketState, hawkeyeMBPAssignAdmissionSectionContent.associatedTicketState) && Intrinsics.areEqual(this.noAssociatedTicketState, hawkeyeMBPAssignAdmissionSectionContent.noAssociatedTicketState);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.associatedTicketState.hashCode()) * 31) + this.noAssociatedTicketState.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMBPAssignAdmissionSectionContent(title=" + this.title + ", associatedTicketState=" + this.associatedTicketState + ", noAssociatedTicketState=" + this.noAssociatedTicketState + ")";
        }
    }

    /* JADX INFO: renamed from: lr.b$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Llr/b$c;", StringUtils.EMPTY, "Lwq/e;", "textWithIcon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bannerMessage", "bannerTitle", "<init>", "(Lwq/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "c", "()Lwq/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMagicBandPlusUnableToLoadDetailsError {

        @NotNull
        private final TextWithAccessibility bannerMessage;

        @NotNull
        private final TextWithAccessibility bannerTitle;

        @NotNull
        private final HawkeyeTextWithIcon textWithIcon;

        public HawkeyeMagicBandPlusUnableToLoadDetailsError(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "textWithIcon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "bannerMessage");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "bannerTitle");
            this.textWithIcon = hawkeyeTextWithIcon;
            this.bannerMessage = textWithAccessibility;
            this.bannerTitle = textWithAccessibility2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getBannerMessage() {
            return this.bannerMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getBannerTitle() {
            return this.bannerTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeTextWithIcon getTextWithIcon() {
            return this.textWithIcon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMagicBandPlusUnableToLoadDetailsError)) {
                return false;
            }
            HawkeyeMagicBandPlusUnableToLoadDetailsError hawkeyeMagicBandPlusUnableToLoadDetailsError = (HawkeyeMagicBandPlusUnableToLoadDetailsError) other;
            return Intrinsics.areEqual(this.textWithIcon, hawkeyeMagicBandPlusUnableToLoadDetailsError.textWithIcon) && Intrinsics.areEqual(this.bannerMessage, hawkeyeMagicBandPlusUnableToLoadDetailsError.bannerMessage) && Intrinsics.areEqual(this.bannerTitle, hawkeyeMagicBandPlusUnableToLoadDetailsError.bannerTitle);
        }

        public int hashCode() {
            return (((this.textWithIcon.hashCode() * 31) + this.bannerMessage.hashCode()) * 31) + this.bannerTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMagicBandPlusUnableToLoadDetailsError(textWithIcon=" + this.textWithIcon + ", bannerMessage=" + this.bannerMessage + ", bannerTitle=" + this.bannerTitle + ")";
        }
    }

    /* JADX INFO: renamed from: lr.b$d, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Llr/b$d;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subtitle", "Lwq/e;", "statusTextAndIcon", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lwq/e;", "a", "()Lwq/e;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LinkedStatusStateContent {

        @NotNull
        private final HawkeyeTextWithIcon statusTextAndIcon;

        @NotNull
        private final TextWithAccessibility subtitle;

        @NotNull
        private final TextWithAccessibility title;

        public LinkedStatusStateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "subtitle");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "statusTextAndIcon");
            this.title = textWithAccessibility;
            this.subtitle = textWithAccessibility2;
            this.statusTextAndIcon = hawkeyeTextWithIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeTextWithIcon getStatusTextAndIcon() {
            return this.statusTextAndIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkedStatusStateContent)) {
                return false;
            }
            LinkedStatusStateContent linkedStatusStateContent = (LinkedStatusStateContent) other;
            return Intrinsics.areEqual(this.title, linkedStatusStateContent.title) && Intrinsics.areEqual(this.subtitle, linkedStatusStateContent.subtitle) && Intrinsics.areEqual(this.statusTextAndIcon, linkedStatusStateContent.statusTextAndIcon);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.statusTextAndIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkedStatusStateContent(title=" + this.title + ", subtitle=" + this.subtitle + ", statusTextAndIcon=" + this.statusTextAndIcon + ")";
        }
    }

    /* JADX INFO: renamed from: lr.b$e, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Llr/b$e;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Llr/b$e$b;", "pairedState", "Llr/b$e$a;", "notPairedState", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Llr/b$e$b;Llr/b$e$a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Llr/b$e$b;", "b", "()Llr/b$e$b;", "Llr/b$e$a;", "a", "()Llr/b$e$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusBluetoothContent {

        @NotNull
        private final NotPairedState notPairedState;

        @NotNull
        private final PairedState pairedState;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX INFO: renamed from: lr.b$e$a, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, d2 = {"Llr/b$e$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "pairCta", "Lir/e;", "secondaryCta", "valuePropText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lir/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lir/e;", "b", "()Lir/e;", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NotPairedState {

            @NotNull
            private final TextWithAccessibility pairCta;

            @Nullable
            private final HawkeyeSecondaryCta secondaryCta;

            @NotNull
            private final TextWithAccessibility subtitle;

            @Nullable
            private final TextWithAccessibility valuePropText;

            public NotPairedState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeSecondaryCta hawkeyeSecondaryCta, @Nullable TextWithAccessibility textWithAccessibility3) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "subtitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "pairCta");
                this.subtitle = textWithAccessibility;
                this.pairCta = textWithAccessibility2;
                this.secondaryCta = hawkeyeSecondaryCta;
                this.valuePropText = textWithAccessibility3;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getPairCta() {
                return this.pairCta;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final HawkeyeSecondaryCta getSecondaryCta() {
                return this.secondaryCta;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getSubtitle() {
                return this.subtitle;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextWithAccessibility getValuePropText() {
                return this.valuePropText;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotPairedState)) {
                    return false;
                }
                NotPairedState notPairedState = (NotPairedState) other;
                return Intrinsics.areEqual(this.subtitle, notPairedState.subtitle) && Intrinsics.areEqual(this.pairCta, notPairedState.pairCta) && Intrinsics.areEqual(this.secondaryCta, notPairedState.secondaryCta) && Intrinsics.areEqual(this.valuePropText, notPairedState.valuePropText);
            }

            public int hashCode() {
                int iHashCode = ((this.subtitle.hashCode() * 31) + this.pairCta.hashCode()) * 31;
                HawkeyeSecondaryCta hawkeyeSecondaryCta = this.secondaryCta;
                int iHashCode2 = (iHashCode + (hawkeyeSecondaryCta == null ? 0 : hawkeyeSecondaryCta.hashCode())) * 31;
                TextWithAccessibility textWithAccessibility = this.valuePropText;
                return iHashCode2 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NotPairedState(subtitle=" + this.subtitle + ", pairCta=" + this.pairCta + ", secondaryCta=" + this.secondaryCta + ", valuePropText=" + this.valuePropText + ")";
            }
        }

        /* JADX INFO: renamed from: lr.b$e$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Llr/b$e$b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "Lwq/e;", "connectedTextAndIcon", "disconnectedCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lwq/e;", "a", "()Lwq/e;", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairedState {

            @NotNull
            private final HawkeyeTextWithIcon connectedTextAndIcon;

            @NotNull
            private final TextWithAccessibility disconnectedCta;

            @NotNull
            private final TextWithAccessibility subtitle;

            public PairedState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull TextWithAccessibility textWithAccessibility2) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "subtitle");
                Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "connectedTextAndIcon");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "disconnectedCta");
                this.subtitle = textWithAccessibility;
                this.connectedTextAndIcon = hawkeyeTextWithIcon;
                this.disconnectedCta = textWithAccessibility2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeTextWithIcon getConnectedTextAndIcon() {
                return this.connectedTextAndIcon;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getDisconnectedCta() {
                return this.disconnectedCta;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getSubtitle() {
                return this.subtitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PairedState)) {
                    return false;
                }
                PairedState pairedState = (PairedState) other;
                return Intrinsics.areEqual(this.subtitle, pairedState.subtitle) && Intrinsics.areEqual(this.connectedTextAndIcon, pairedState.connectedTextAndIcon) && Intrinsics.areEqual(this.disconnectedCta, pairedState.disconnectedCta);
            }

            public int hashCode() {
                return (((this.subtitle.hashCode() * 31) + this.connectedTextAndIcon.hashCode()) * 31) + this.disconnectedCta.hashCode();
            }

            @NotNull
            public String toString() {
                return "PairedState(subtitle=" + this.subtitle + ", connectedTextAndIcon=" + this.connectedTextAndIcon + ", disconnectedCta=" + this.disconnectedCta + ")";
            }
        }

        public MagicBandPlusBluetoothContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull PairedState pairedState, @NotNull NotPairedState notPairedState) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(pairedState, "pairedState");
            Intrinsics.checkNotNullParameter(notPairedState, "notPairedState");
            this.title = textWithAccessibility;
            this.pairedState = pairedState;
            this.notPairedState = notPairedState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final NotPairedState getNotPairedState() {
            return this.notPairedState;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final PairedState getPairedState() {
            return this.pairedState;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusBluetoothContent)) {
                return false;
            }
            MagicBandPlusBluetoothContent magicBandPlusBluetoothContent = (MagicBandPlusBluetoothContent) other;
            return Intrinsics.areEqual(this.title, magicBandPlusBluetoothContent.title) && Intrinsics.areEqual(this.pairedState, magicBandPlusBluetoothContent.pairedState) && Intrinsics.areEqual(this.notPairedState, magicBandPlusBluetoothContent.notPairedState);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.pairedState.hashCode()) * 31) + this.notPairedState.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusBluetoothContent(title=" + this.title + ", pairedState=" + this.pairedState + ", notPairedState=" + this.notPairedState + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Llr/b$f;", StringUtils.EMPTY, "<init>", "()V", "a", "Llr/b$f$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class f {

        /* JADX INFO: renamed from: lr.b$f$a, reason: from toString */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Llr/b$f$a;", "Llr/b$f;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heading", Breadcrumb.ERROR_DESCRIPTION_KEY, "Llr/b$f$a$a;", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Llr/b$f$a$a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Llr/b$f$a$a;", "a", "()Llr/b$f$a$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SectionWithCta extends f {

            @NotNull
            private final SectionCta cta;

            @NotNull
            private final TextWithAccessibility description;

            @NotNull
            private final TextWithAccessibility heading;

            /* JADX INFO: renamed from: lr.b$f$a$a, reason: collision with other inner class name and from toString */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Llr/b$f$a$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class SectionCta {

                @NotNull
                private final TextWithAccessibility textWithAccessibility;

                public SectionCta(@NotNull TextWithAccessibility textWithAccessibility) {
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
                    this.textWithAccessibility = textWithAccessibility;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final TextWithAccessibility getTextWithAccessibility() {
                    return this.textWithAccessibility;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof SectionCta) && Intrinsics.areEqual(this.textWithAccessibility, ((SectionCta) other).textWithAccessibility);
                }

                public int hashCode() {
                    return this.textWithAccessibility.hashCode();
                }

                @NotNull
                public String toString() {
                    return "SectionCta(textWithAccessibility=" + this.textWithAccessibility + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithCta(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull SectionCta sectionCta) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, Breadcrumb.ERROR_DESCRIPTION_KEY);
                Intrinsics.checkNotNullParameter(sectionCta, "cta");
                this.heading = textWithAccessibility;
                this.description = textWithAccessibility2;
                this.cta = sectionCta;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final SectionCta getCta() {
                return this.cta;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public TextWithAccessibility getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public TextWithAccessibility getHeading() {
                return this.heading;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithCta)) {
                    return false;
                }
                SectionWithCta sectionWithCta = (SectionWithCta) other;
                return Intrinsics.areEqual(this.heading, sectionWithCta.heading) && Intrinsics.areEqual(this.description, sectionWithCta.description) && Intrinsics.areEqual(this.cta, sectionWithCta.cta);
            }

            public int hashCode() {
                return (((this.heading.hashCode() * 31) + this.description.hashCode()) * 31) + this.cta.hashCode();
            }

            @NotNull
            public String toString() {
                return "SectionWithCta(heading=" + this.heading + ", description=" + this.description + ", cta=" + this.cta + ")";
            }
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private f() {
        }
    }

    /* JADX INFO: renamed from: lr.b$g, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, d2 = {"Llr/b$g;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lwq/e;", "upToDateState", "updateAvailableStateSubTitle", "updateAvailableStateCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Lwq/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lwq/e;", "b", "()Lwq/e;", "d", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusUpdatesContent {

        @NotNull
        private final TextWithAccessibility title;

        @NotNull
        private final HawkeyeTextWithIcon upToDateState;

        @NotNull
        private final TextWithAccessibility updateAvailableStateCta;

        @NotNull
        private final HawkeyeTextWithIcon updateAvailableStateSubTitle;

        public MagicBandPlusUpdatesContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon2, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "upToDateState");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon2, "updateAvailableStateSubTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableStateCta");
            this.title = textWithAccessibility;
            this.upToDateState = hawkeyeTextWithIcon;
            this.updateAvailableStateSubTitle = hawkeyeTextWithIcon2;
            this.updateAvailableStateCta = textWithAccessibility2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeTextWithIcon getUpToDateState() {
            return this.upToDateState;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getUpdateAvailableStateCta() {
            return this.updateAvailableStateCta;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeTextWithIcon getUpdateAvailableStateSubTitle() {
            return this.updateAvailableStateSubTitle;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusUpdatesContent)) {
                return false;
            }
            MagicBandPlusUpdatesContent magicBandPlusUpdatesContent = (MagicBandPlusUpdatesContent) other;
            return Intrinsics.areEqual(this.title, magicBandPlusUpdatesContent.title) && Intrinsics.areEqual(this.upToDateState, magicBandPlusUpdatesContent.upToDateState) && Intrinsics.areEqual(this.updateAvailableStateSubTitle, magicBandPlusUpdatesContent.updateAvailableStateSubTitle) && Intrinsics.areEqual(this.updateAvailableStateCta, magicBandPlusUpdatesContent.updateAvailableStateCta);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.upToDateState.hashCode()) * 31) + this.updateAvailableStateSubTitle.hashCode()) * 31) + this.updateAvailableStateCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusUpdatesContent(title=" + this.title + ", upToDateState=" + this.upToDateState + ", updateAvailableStateSubTitle=" + this.updateAvailableStateSubTitle + ", updateAvailableStateCta=" + this.updateAvailableStateCta + ")";
        }
    }

    public b(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull wr.b.HawkeyeLinkMoreCta hawkeyeLinkMoreCta, @NotNull Map<a, HawkeyeTextWithIcon> map, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull HawkeyeManageScreenSectionWithCtaStateContent hawkeyeManageScreenSectionWithCtaStateContent, @NotNull HawkeyeManageScreenSectionWithCtaStateContent hawkeyeManageScreenSectionWithCtaStateContent2, @NotNull MagicBandPlusUpdatesContent magicBandPlusUpdatesContent, @NotNull MagicBandPlusBluetoothContent magicBandPlusBluetoothContent, @NotNull f.SectionWithCta sectionWithCta, @NotNull Map<String, HawkeyeManageScreenSectionContent> map2, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent2, @NotNull HawkeyeMagicBandPlusUnableToLoadDetailsError hawkeyeMagicBandPlusUnableToLoadDetailsError, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent3, @Nullable HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent2, @Nullable HawkeyeMBPAssignAdmissionSectionContent hawkeyeMBPAssignAdmissionSectionContent, @NotNull Map<is.a, TextWithAccessibility> map3, @NotNull HawkeyeProductError hawkeyeProductError, @Nullable LinkedStatusStateContent linkedStatusStateContent) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMagicBandsMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loadingDetails");
        Intrinsics.checkNotNullParameter(str, "bandPositionText");
        Intrinsics.checkNotNullParameter(mAAssetType, "noMagicBandPlusFoundIcon");
        Intrinsics.checkNotNullParameter(str2, "noMagicBandPlusFoundIconAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "noMagicBandPlusFoundMessage");
        Intrinsics.checkNotNullParameter(hawkeyeLinkMoreCta, "linkCta");
        Intrinsics.checkNotNullParameter(map, "mbBatteryLevel");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "connectingToBandLoader");
        Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionWithCtaStateContent, "lightUpTheme");
        Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionWithCtaStateContent2, "settings");
        Intrinsics.checkNotNullParameter(magicBandPlusUpdatesContent, "updates");
        Intrinsics.checkNotNullParameter(magicBandPlusBluetoothContent, "bluetooth");
        Intrinsics.checkNotNullParameter(sectionWithCta, "repairSection");
        Intrinsics.checkNotNullParameter(map2, "activationStates");
        Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent, "bandLost");
        Intrinsics.checkNotNullParameter(str3, "bandAccessibility");
        Intrinsics.checkNotNullParameter(str4, "idAccessibility");
        Intrinsics.checkNotNullParameter(str5, "selectedActivatedBandAccessibility");
        Intrinsics.checkNotNullParameter(str6, "unselectedActivatedBandAccessibility");
        Intrinsics.checkNotNullParameter(str7, "selectedDeactivatedBandAccessibility");
        Intrinsics.checkNotNullParameter(str8, "unselectedDeactivatedBandAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "pairingUnsuccessfulTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "pairingUnsuccessfulMessage");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "reconnectionFailedErrorBanner");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent2, "unlinkBandFailedErrorBanner");
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUnableToLoadDetailsError, "unableToLoadDetailsError");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent3, "unableToChangeTheme");
        Intrinsics.checkNotNullParameter(map3, "loaderMessage");
        Intrinsics.checkNotNullParameter(hawkeyeProductError, "productFetchError");
        this.loadingMagicBandsMessage = textWithAccessibility;
        this.loadingDetails = textWithAccessibility2;
        this.bandPositionText = str;
        this.noMagicBandPlusFoundIcon = mAAssetType;
        this.noMagicBandPlusFoundIconAccessibility = str2;
        this.noMagicBandPlusFoundMessage = textWithAccessibility3;
        this.linkCta = hawkeyeLinkMoreCta;
        this.mbBatteryLevel = map;
        this.connectingToBandLoader = textWithAccessibility4;
        this.lightUpTheme = hawkeyeManageScreenSectionWithCtaStateContent;
        this.settings = hawkeyeManageScreenSectionWithCtaStateContent2;
        this.updates = magicBandPlusUpdatesContent;
        this.bluetooth = magicBandPlusBluetoothContent;
        this.repairSection = sectionWithCta;
        this.activationStates = map2;
        this.bandLost = hawkeyeManageScreenSectionContent;
        this.bandAccessibility = str3;
        this.idAccessibility = str4;
        this.selectedActivatedBandAccessibility = str5;
        this.unselectedActivatedBandAccessibility = str6;
        this.selectedDeactivatedBandAccessibility = str7;
        this.unselectedDeactivatedBandAccessibility = str8;
        this.pairingUnsuccessfulTitle = textWithAccessibility5;
        this.pairingUnsuccessfulMessage = textWithAccessibility6;
        this.reconnectionFailedErrorBanner = hawkeyeErrorBannerScreenContent;
        this.unlinkBandFailedErrorBanner = hawkeyeErrorBannerScreenContent2;
        this.unableToLoadDetailsError = hawkeyeMagicBandPlusUnableToLoadDetailsError;
        this.unableToChangeTheme = hawkeyeErrorBannerScreenContent3;
        this.unlinkBand = hawkeyeManageScreenSectionContent2;
        this.assignAdmission = hawkeyeMBPAssignAdmissionSectionContent;
        this.loaderMessage = map3;
        this.productFetchError = hawkeyeProductError;
        this.linkedStatusState = linkedStatusStateContent;
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final HawkeyeErrorBannerScreenContent getUnlinkBandFailedErrorBanner() {
        return this.unlinkBandFailedErrorBanner;
    }

    @NotNull
    public final TextWithAccessibility B(@NotNull String guestName) {
        String str;
        String strReplace$default;
        TextWithAccessibility subTitle;
        String accessibilityText;
        TextWithAccessibility subTitle2;
        String text;
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent = this.unlinkBand;
        String strReplace$default2 = null;
        if (hawkeyeManageScreenSectionContent == null || (subTitle2 = hawkeyeManageScreenSectionContent.getSubTitle()) == null || (text = subTitle2.getText()) == null) {
            str = guestName;
            strReplace$default = null;
        } else {
            str = guestName;
            strReplace$default = StringsKt.replace$default(text, UNLINK_BAND_GUEST_NAME_PLACEHOLDER, str, false, 4, (Object) null);
        }
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent2 = this.unlinkBand;
        if (hawkeyeManageScreenSectionContent2 != null && (subTitle = hawkeyeManageScreenSectionContent2.getSubTitle()) != null && (accessibilityText = subTitle.getAccessibilityText()) != null) {
            strReplace$default2 = StringsKt.replace$default(accessibilityText, UNLINK_BAND_GUEST_NAME_PLACEHOLDER, str, false, 4, (Object) null);
        }
        return companion.toAccessibilityText(strReplace$default, strReplace$default2);
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final MagicBandPlusUpdatesContent getUpdates() {
        return this.updates;
    }

    @NotNull
    public final Map<String, HawkeyeManageScreenSectionContent> a() {
        return this.activationStates;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeMBPAssignAdmissionSectionContent getAssignAdmission() {
        return this.assignAdmission;
    }

    @NotNull
    public final TextWithAccessibility c(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new TextWithAccessibility(id, StringsKt.replace$default(this.idAccessibility, "{copy}", id, false, 4, (Object) null));
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeManageScreenSectionContent getBandLost() {
        return this.bandLost;
    }

    @NotNull
    public final TextWithAccessibility e(@NotNull String bandName) {
        Intrinsics.checkNotNullParameter(bandName, "bandName");
        return TextWithAccessibility.Companion.toAccessibilityText(bandName, StringsKt.replace$default(this.bandAccessibility, "{copy}", bandName, false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility f(int currentPosition, int totalBands) {
        return new TextWithAccessibility(StringsKt.replace$default(StringsKt.replace$default(this.bandPositionText, "{currentBandPosition}", String.valueOf(currentPosition), false, 4, (Object) null), BAND_TOTAL_ITEMS_PLACEHOLDER, String.valueOf(totalBands), false, 4, (Object) null), (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final MagicBandPlusBluetoothContent getBluetooth() {
        return this.bluetooth;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextWithAccessibility getConnectingToBandLoader() {
        return this.connectingToBandLoader;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final HawkeyeManageScreenSectionWithCtaStateContent getLightUpTheme() {
        return this.lightUpTheme;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final wr.b.HawkeyeLinkMoreCta getLinkCta() {
        return this.linkCta;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final LinkedStatusStateContent getLinkedStatusState() {
        return this.linkedStatusState;
    }

    @NotNull
    public final Map<is.a, TextWithAccessibility> l() {
        return this.loaderMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextWithAccessibility getLoadingDetails() {
        return this.loadingDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final TextWithAccessibility getLoadingMagicBandsMessage() {
        return this.loadingMagicBandsMessage;
    }

    @NotNull
    public final Map<a, HawkeyeTextWithIcon> o() {
        return this.mbBatteryLevel;
    }

    @NotNull
    public final String p(@NotNull String skuName, boolean isSelected, boolean isActivated, int currentPosition, int bandCount) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        Intrinsics.checkNotNullParameter(skuName, "skuName");
        if (isActivated && isSelected) {
            str = this.selectedActivatedBandAccessibility;
        } else if (isActivated && !isSelected) {
            str = this.unselectedActivatedBandAccessibility;
        } else if (isActivated || !isSelected) {
            str = (isActivated || isSelected) ? null : this.unselectedDeactivatedBandAccessibility;
        } else {
            str = this.selectedDeactivatedBandAccessibility;
        }
        String str2 = str;
        return (str2 == null || (strReplace$default = StringsKt.replace$default(str2, PRODUCT_PLACEHOLDER, MAGIC_BAND_PLUS_PRODUCT_NAME, false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{skuName}", skuName, false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{currentBandPosition}", String.valueOf(currentPosition), false, 4, (Object) null)) == null || (strReplace$default4 = StringsKt.replace$default(strReplace$default3, BAND_TOTAL_ITEMS_PLACEHOLDER, String.valueOf(bandCount), false, 4, (Object) null)) == null) ? StringUtils.EMPTY : strReplace$default4;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final MAAssetType getNoMagicBandPlusFoundIcon() {
        return this.noMagicBandPlusFoundIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getNoMagicBandPlusFoundIconAccessibility() {
        return this.noMagicBandPlusFoundIconAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public final TextWithAccessibility getNoMagicBandPlusFoundMessage() {
        return this.noMagicBandPlusFoundMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final HawkeyeProductError getProductFetchError() {
        return this.productFetchError;
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final HawkeyeErrorBannerScreenContent getReconnectionFailedErrorBanner() {
        return this.reconnectionFailedErrorBanner;
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final f.SectionWithCta getRepairSection() {
        return this.repairSection;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final HawkeyeManageScreenSectionWithCtaStateContent getSettings() {
        return this.settings;
    }

    @NotNull
    /* JADX INFO: renamed from: x, reason: from getter */
    public final HawkeyeErrorBannerScreenContent getUnableToChangeTheme() {
        return this.unableToChangeTheme;
    }

    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter */
    public final HawkeyeMagicBandPlusUnableToLoadDetailsError getUnableToLoadDetailsError() {
        return this.unableToLoadDetailsError;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final HawkeyeManageScreenSectionContent getUnlinkBand() {
        return this.unlinkBand;
    }
}
