package wr;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import ir.HawkeyeManageScreenSectionContent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yq.DeepLinkDestination;
import yr.HawkeyeManageScreenSectionRawContent;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 M2\u00020\u0001:\u0006E'<5N B\u008d\u0001\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b'\u0010%JE\u00100\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u001a¢\u0006\u0004\b0\u00101R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b5\u00104R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u00108R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b<\u0010;R\u001a\u0010\u000b\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b=\u0010;R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b>\u0010;R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u000f\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\bB\u0010AR\u001a\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\bC\u0010AR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\bD\u0010AR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bE\u0010AR\u001a\u0010\u0013\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bF\u0010AR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010J\u001a\u0004\bK\u0010L\u0082\u0001\u0002OP¨\u0006Q"}, d2 = {"Lwr/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMediaMessage", "addedDate", StringUtils.EMPTY, "Lis/a;", "loaderMessage", "Lir/c;", "activatedState", "deactivatedState", "mediaInPosession", "mediaLost", StringUtils.EMPTY, "selectedActivatedMediaAccessibility", "unselectedActivatedMediaAccessibility", "selectedDeactivatedMediaAccessibility", "unselectedDeactivatedMediaAccessibility", "idAccessibility", "nameAccessibility", "Lwr/b$f;", "mediaPositionText", "Lwr/b$d;", "productFetchError", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lir/c;Lir/c;Lir/c;Lir/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwr/b$f;Lwr/b$d;)V", StringUtils.EMPTY, "currentPosition", "totalBands", "n", "(II)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dateAdded", "b", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mediaName", "placeholder", "l", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "id", "e", "Lwr/a;", "mediaType", "mediaNameAccessibility", "skuName", StringUtils.EMPTY, "isSelected", "isActivated", "mediaCount", "i", "(Lwr/a;Ljava/lang/String;Ljava/lang/String;ZZII)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "h", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "Lir/c;", "getActivatedState", "()Lir/c;", "c", "j", "k", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "t", "s", "u", "d", "p", "Lwr/b$f;", "o", "()Lwr/b$f;", "Lwr/b$d;", "q", "()Lwr/b$d;", "Companion", "f", "Lwr/b$a;", "Lwr/b$e;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {

    @NotNull
    private static final String COPY_PLACEHOLDER = "{copy}";

    @NotNull
    private static final String CURRENT_BAND_PLACEHOLDER = "{currentBandPosition}";

    @NotNull
    private static final String CURRENT_CARD_PLACEHOLDER = "{currentCardPosition}";

    @NotNull
    private static final String CURRENT_PASS_PLACEHOLDER = "{currentPassPosition}";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String ID_PLACEHOLDER = "{id}";

    @NotNull
    private static final String MEDIA_TOTAL_ITEMS_PLACEHOLDER = "{total}";

    @NotNull
    private static final String PRODUCT_PLACEHOLDER = "{product}";

    @NotNull
    public static final String SKU_NAME_PLACEHOLDER = "{skuName}";

    @NotNull
    private final HawkeyeManageScreenSectionContent activatedState;

    @NotNull
    private final TextWithAccessibility addedDate;

    @NotNull
    private final HawkeyeManageScreenSectionContent deactivatedState;

    @NotNull
    private final String idAccessibility;

    @NotNull
    private final Map<is.a, TextWithAccessibility> loaderMessage;

    @NotNull
    private final TextWithAccessibility loadingMediaMessage;

    @NotNull
    private final HawkeyeManageScreenSectionContent mediaInPosession;

    @NotNull
    private final HawkeyeManageScreenSectionContent mediaLost;

    @NotNull
    private final TextWithPositionReplacementPlaceholder mediaPositionText;

    @NotNull
    private final String nameAccessibility;

    @NotNull
    private final HawkeyeProductError productFetchError;

    @NotNull
    private final String selectedActivatedMediaAccessibility;

    @NotNull
    private final String selectedDeactivatedMediaAccessibility;

    @NotNull
    private final String unselectedActivatedMediaAccessibility;

    @NotNull
    private final String unselectedDeactivatedMediaAccessibility;

    /* JADX INFO: renamed from: wr.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b'\u0010&R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b.\u0010-R\u001a\u0010\u000b\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b/\u0010-R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b0\u0010-R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b3\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b4\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b5\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b6\u0010\u001bR\u001a\u0010\u0013\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lwr/b$a;", "Lwr/b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMediaMessage", "addedDate", StringUtils.EMPTY, "Lis/a;", "loaderMessage", "Lir/c;", "activatedState", "deactivatedState", "mediaInPosession", "mediaLost", StringUtils.EMPTY, "selectedActivatedMediaAccessibility", "unselectedActivatedMediaAccessibility", "selectedDeactivatedMediaAccessibility", "unselectedDeactivatedMediaAccessibility", "idAccessibility", "nameAccessibility", "Lwr/b$f;", "mediaPositionText", "Lwr/b$d;", "productFetchError", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lir/c;Lir/c;Lir/c;Lir/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwr/b$f;Lwr/b$d;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "h", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "Lir/c;", "getActivatedState", "()Lir/c;", "c", "j", "k", "Ljava/lang/String;", "r", "t", "s", "u", "d", "p", "Lwr/b$f;", "o", "()Lwr/b$f;", "Lwr/b$d;", "q", "()Lwr/b$d;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BaseSimpleMediaContent extends b {

        @NotNull
        private final HawkeyeManageScreenSectionContent activatedState;

        @NotNull
        private final TextWithAccessibility addedDate;

        @NotNull
        private final HawkeyeManageScreenSectionContent deactivatedState;

        @NotNull
        private final String idAccessibility;

        @NotNull
        private final Map<is.a, TextWithAccessibility> loaderMessage;

        @NotNull
        private final TextWithAccessibility loadingMediaMessage;

        @NotNull
        private final HawkeyeManageScreenSectionContent mediaInPosession;

        @NotNull
        private final HawkeyeManageScreenSectionContent mediaLost;

        @NotNull
        private final TextWithPositionReplacementPlaceholder mediaPositionText;

        @NotNull
        private final String nameAccessibility;

        @NotNull
        private final HawkeyeProductError productFetchError;

        @NotNull
        private final String selectedActivatedMediaAccessibility;

        @NotNull
        private final String selectedDeactivatedMediaAccessibility;

        @NotNull
        private final String unselectedActivatedMediaAccessibility;

        @NotNull
        private final String unselectedDeactivatedMediaAccessibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseSimpleMediaContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Map<is.a, TextWithAccessibility> map, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent2, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent3, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent4, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder, @NotNull HawkeyeProductError hawkeyeProductError) {
            super(textWithAccessibility, textWithAccessibility2, map, hawkeyeManageScreenSectionContent, hawkeyeManageScreenSectionContent2, hawkeyeManageScreenSectionContent3, hawkeyeManageScreenSectionContent4, str, str2, str3, str4, str5, str6, textWithPositionReplacementPlaceholder, hawkeyeProductError, null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMediaMessage");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "addedDate");
            Intrinsics.checkNotNullParameter(map, "loaderMessage");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent, "activatedState");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent2, "deactivatedState");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent3, "mediaInPosession");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent4, "mediaLost");
            Intrinsics.checkNotNullParameter(str, "selectedActivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str2, "unselectedActivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str3, "selectedDeactivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str4, "unselectedDeactivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str5, "idAccessibility");
            Intrinsics.checkNotNullParameter(str6, "nameAccessibility");
            Intrinsics.checkNotNullParameter(textWithPositionReplacementPlaceholder, "mediaPositionText");
            Intrinsics.checkNotNullParameter(hawkeyeProductError, "productFetchError");
            this.loadingMediaMessage = textWithAccessibility;
            this.addedDate = textWithAccessibility2;
            this.loaderMessage = map;
            this.activatedState = hawkeyeManageScreenSectionContent;
            this.deactivatedState = hawkeyeManageScreenSectionContent2;
            this.mediaInPosession = hawkeyeManageScreenSectionContent3;
            this.mediaLost = hawkeyeManageScreenSectionContent4;
            this.selectedActivatedMediaAccessibility = str;
            this.unselectedActivatedMediaAccessibility = str2;
            this.selectedDeactivatedMediaAccessibility = str3;
            this.unselectedDeactivatedMediaAccessibility = str4;
            this.idAccessibility = str5;
            this.nameAccessibility = str6;
            this.mediaPositionText = textWithPositionReplacementPlaceholder;
            this.productFetchError = hawkeyeProductError;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public TextWithAccessibility getAddedDate() {
            return this.addedDate;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public HawkeyeManageScreenSectionContent getDeactivatedState() {
            return this.deactivatedState;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getIdAccessibility() {
            return this.idAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaseSimpleMediaContent)) {
                return false;
            }
            BaseSimpleMediaContent baseSimpleMediaContent = (BaseSimpleMediaContent) other;
            return Intrinsics.areEqual(this.loadingMediaMessage, baseSimpleMediaContent.loadingMediaMessage) && Intrinsics.areEqual(this.addedDate, baseSimpleMediaContent.addedDate) && Intrinsics.areEqual(this.loaderMessage, baseSimpleMediaContent.loaderMessage) && Intrinsics.areEqual(this.activatedState, baseSimpleMediaContent.activatedState) && Intrinsics.areEqual(this.deactivatedState, baseSimpleMediaContent.deactivatedState) && Intrinsics.areEqual(this.mediaInPosession, baseSimpleMediaContent.mediaInPosession) && Intrinsics.areEqual(this.mediaLost, baseSimpleMediaContent.mediaLost) && Intrinsics.areEqual(this.selectedActivatedMediaAccessibility, baseSimpleMediaContent.selectedActivatedMediaAccessibility) && Intrinsics.areEqual(this.unselectedActivatedMediaAccessibility, baseSimpleMediaContent.unselectedActivatedMediaAccessibility) && Intrinsics.areEqual(this.selectedDeactivatedMediaAccessibility, baseSimpleMediaContent.selectedDeactivatedMediaAccessibility) && Intrinsics.areEqual(this.unselectedDeactivatedMediaAccessibility, baseSimpleMediaContent.unselectedDeactivatedMediaAccessibility) && Intrinsics.areEqual(this.idAccessibility, baseSimpleMediaContent.idAccessibility) && Intrinsics.areEqual(this.nameAccessibility, baseSimpleMediaContent.nameAccessibility) && Intrinsics.areEqual(this.mediaPositionText, baseSimpleMediaContent.mediaPositionText) && Intrinsics.areEqual(this.productFetchError, baseSimpleMediaContent.productFetchError);
        }

        @Override // wr.b
        @NotNull
        public Map<is.a, TextWithAccessibility> g() {
            return this.loaderMessage;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public TextWithAccessibility getLoadingMediaMessage() {
            return this.loadingMediaMessage;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((this.loadingMediaMessage.hashCode() * 31) + this.addedDate.hashCode()) * 31) + this.loaderMessage.hashCode()) * 31) + this.activatedState.hashCode()) * 31) + this.deactivatedState.hashCode()) * 31) + this.mediaInPosession.hashCode()) * 31) + this.mediaLost.hashCode()) * 31) + this.selectedActivatedMediaAccessibility.hashCode()) * 31) + this.unselectedActivatedMediaAccessibility.hashCode()) * 31) + this.selectedDeactivatedMediaAccessibility.hashCode()) * 31) + this.unselectedDeactivatedMediaAccessibility.hashCode()) * 31) + this.idAccessibility.hashCode()) * 31) + this.nameAccessibility.hashCode()) * 31) + this.mediaPositionText.hashCode()) * 31) + this.productFetchError.hashCode();
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public HawkeyeManageScreenSectionContent getMediaInPosession() {
            return this.mediaInPosession;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public HawkeyeManageScreenSectionContent getMediaLost() {
            return this.mediaLost;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public TextWithPositionReplacementPlaceholder getMediaPositionText() {
            return this.mediaPositionText;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public String getNameAccessibility() {
            return this.nameAccessibility;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: q, reason: from getter */
        public HawkeyeProductError getProductFetchError() {
            return this.productFetchError;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: r, reason: from getter */
        public String getSelectedActivatedMediaAccessibility() {
            return this.selectedActivatedMediaAccessibility;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: s, reason: from getter */
        public String getSelectedDeactivatedMediaAccessibility() {
            return this.selectedDeactivatedMediaAccessibility;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: t, reason: from getter */
        public String getUnselectedActivatedMediaAccessibility() {
            return this.unselectedActivatedMediaAccessibility;
        }

        @NotNull
        public String toString() {
            return "BaseSimpleMediaContent(loadingMediaMessage=" + this.loadingMediaMessage + ", addedDate=" + this.addedDate + ", loaderMessage=" + this.loaderMessage + ", activatedState=" + this.activatedState + ", deactivatedState=" + this.deactivatedState + ", mediaInPosession=" + this.mediaInPosession + ", mediaLost=" + this.mediaLost + ", selectedActivatedMediaAccessibility=" + this.selectedActivatedMediaAccessibility + ", unselectedActivatedMediaAccessibility=" + this.unselectedActivatedMediaAccessibility + ", selectedDeactivatedMediaAccessibility=" + this.selectedDeactivatedMediaAccessibility + ", unselectedDeactivatedMediaAccessibility=" + this.unselectedDeactivatedMediaAccessibility + ", idAccessibility=" + this.idAccessibility + ", nameAccessibility=" + this.nameAccessibility + ", mediaPositionText=" + this.mediaPositionText + ", productFetchError=" + this.productFetchError + ")";
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: u, reason: from getter */
        public String getUnselectedDeactivatedMediaAccessibility() {
            return this.unselectedDeactivatedMediaAccessibility;
        }
    }

    /* JADX INFO: renamed from: wr.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lwr/b$b;", StringUtils.EMPTY, "<init>", "()V", "Lyr/f;", "content", "Lir/c;", "a", "(Lyr/f;)Lir/c;", StringUtils.EMPTY, "MEDIA_TOTAL_ITEMS_PLACEHOLDER", "Ljava/lang/String;", "COPY_PLACEHOLDER", "PRODUCT_PLACEHOLDER", "CURRENT_CARD_PLACEHOLDER", "CURRENT_BAND_PLACEHOLDER", "CURRENT_PASS_PLACEHOLDER", "SKU_NAME_PLACEHOLDER", "ID_PLACEHOLDER", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HawkeyeManageScreenSectionContent a(@Nullable HawkeyeManageScreenSectionRawContent content) {
            if (content != null) {
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                return new HawkeyeManageScreenSectionContent(companion.toAccessibilityText(content.getTitle(), content.getTitleAccessibility()), companion.toAccessibilityText(content.getSubtitle(), content.getSubtitleAccessibility()), companion.toAccessibilityText(content.getCtaText(), content.getCtaTextAccessibility()), null, null, 16, null);
            }
            TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
            return new HawkeyeManageScreenSectionContent(companion2.empty(), companion2.empty(), companion2.empty(), null, null, 16, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: wr.b$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lwr/b$c;", StringUtils.EMPTY, "Lyq/a;", "deeplinkCta", "Lwq/e;", "content", "<init>", "(Lyq/a;Lwq/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyq/a;", "b", "()Lyq/a;", "Lwq/e;", "a", "()Lwq/e;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeLinkMoreCta {

        @NotNull
        private final HawkeyeTextWithIcon content;

        @Nullable
        private final DeepLinkDestination deeplinkCta;

        public HawkeyeLinkMoreCta(@Nullable DeepLinkDestination deepLinkDestination, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "content");
            this.deeplinkCta = deepLinkDestination;
            this.content = hawkeyeTextWithIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeTextWithIcon getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final DeepLinkDestination getDeeplinkCta() {
            return this.deeplinkCta;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeLinkMoreCta)) {
                return false;
            }
            HawkeyeLinkMoreCta hawkeyeLinkMoreCta = (HawkeyeLinkMoreCta) other;
            return Intrinsics.areEqual(this.deeplinkCta, hawkeyeLinkMoreCta.deeplinkCta) && Intrinsics.areEqual(this.content, hawkeyeLinkMoreCta.content);
        }

        public int hashCode() {
            DeepLinkDestination deepLinkDestination = this.deeplinkCta;
            return ((deepLinkDestination == null ? 0 : deepLinkDestination.hashCode()) * 31) + this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeLinkMoreCta(deeplinkCta=" + this.deeplinkCta + ", content=" + this.content + ")";
        }
    }

    /* JADX INFO: renamed from: wr.b$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lwr/b$d;", StringUtils.EMPTY, "Lwq/e;", "backgroundTextWithIcon", "Lwq/c;", "errorBanner", "<init>", "(Lwq/e;Lwq/c;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "a", "()Lwq/e;", "Lwq/c;", "b", "()Lwq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeProductError {

        @NotNull
        private final HawkeyeTextWithIcon backgroundTextWithIcon;

        @NotNull
        private final HawkeyeErrorBannerScreenContent errorBanner;

        public HawkeyeProductError(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "backgroundTextWithIcon");
            Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "errorBanner");
            this.backgroundTextWithIcon = hawkeyeTextWithIcon;
            this.errorBanner = hawkeyeErrorBannerScreenContent;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeTextWithIcon getBackgroundTextWithIcon() {
            return this.backgroundTextWithIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeErrorBannerScreenContent getErrorBanner() {
            return this.errorBanner;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeProductError)) {
                return false;
            }
            HawkeyeProductError hawkeyeProductError = (HawkeyeProductError) other;
            return Intrinsics.areEqual(this.backgroundTextWithIcon, hawkeyeProductError.backgroundTextWithIcon) && Intrinsics.areEqual(this.errorBanner, hawkeyeProductError.errorBanner);
        }

        public int hashCode() {
            return (this.backgroundTextWithIcon.hashCode() * 31) + this.errorBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeProductError(backgroundTextWithIcon=" + this.backgroundTextWithIcon + ", errorBanner=" + this.errorBanner + ")";
        }
    }

    /* JADX INFO: renamed from: wr.b$e, reason: from toString */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\r\u0012\u0006\u0010\u0019\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b,\u0010+R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u00102R\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b3\u00102R\u001a\u0010\u000b\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b4\u00102R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b5\u00102R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010 R\u001a\u0010\u000f\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b8\u0010 R\u001a\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b9\u0010 R\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u00106\u001a\u0004\b:\u0010 R\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u00106\u001a\u0004\b;\u0010 R\u001a\u0010\u0013\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\b<\u0010 R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0018\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0018\u00106\u001a\u0004\bC\u0010 R\u0017\u0010\u0019\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\bD\u0010 R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\bH\u0010+¨\u0006I"}, d2 = {"Lwr/b$e;", "Lwr/b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingMediaMessage", "addedDate", StringUtils.EMPTY, "Lis/a;", "loaderMessage", "Lir/c;", "activatedState", "deactivatedState", "mediaInPosession", "mediaLost", StringUtils.EMPTY, "selectedActivatedMediaAccessibility", "unselectedActivatedMediaAccessibility", "selectedDeactivatedMediaAccessibility", "unselectedDeactivatedMediaAccessibility", "idAccessibility", "nameAccessibility", "Lwr/b$f;", "mediaPositionText", "Lwr/b$d;", "productFetchError", "noMediaFoundIconAccessibility", "noMediaLinkedAccessibility", "Lwr/b$c;", "linkCta", "linkMediaMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lir/c;Lir/c;Lir/c;Lir/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwr/b$f;Lwr/b$d;Ljava/lang/String;Ljava/lang/String;Lwr/b$c;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "h", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "Lir/c;", "getActivatedState", "()Lir/c;", "c", "j", "k", "Ljava/lang/String;", "r", "t", "s", "u", "d", "p", "Lwr/b$f;", "o", "()Lwr/b$f;", "Lwr/b$d;", "q", "()Lwr/b$d;", "x", "getNoMediaLinkedAccessibility", "Lwr/b$c;", "v", "()Lwr/b$c;", "w", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SimpleMediaWithLinkAndNoMediaContent extends b {

        @NotNull
        private final HawkeyeManageScreenSectionContent activatedState;

        @NotNull
        private final TextWithAccessibility addedDate;

        @NotNull
        private final HawkeyeManageScreenSectionContent deactivatedState;

        @NotNull
        private final String idAccessibility;

        @NotNull
        private final HawkeyeLinkMoreCta linkCta;

        @NotNull
        private final TextWithAccessibility linkMediaMessage;

        @NotNull
        private final Map<is.a, TextWithAccessibility> loaderMessage;

        @NotNull
        private final TextWithAccessibility loadingMediaMessage;

        @NotNull
        private final HawkeyeManageScreenSectionContent mediaInPosession;

        @NotNull
        private final HawkeyeManageScreenSectionContent mediaLost;

        @NotNull
        private final TextWithPositionReplacementPlaceholder mediaPositionText;

        @NotNull
        private final String nameAccessibility;

        @NotNull
        private final String noMediaFoundIconAccessibility;

        @NotNull
        private final String noMediaLinkedAccessibility;

        @NotNull
        private final HawkeyeProductError productFetchError;

        @NotNull
        private final String selectedActivatedMediaAccessibility;

        @NotNull
        private final String selectedDeactivatedMediaAccessibility;

        @NotNull
        private final String unselectedActivatedMediaAccessibility;

        @NotNull
        private final String unselectedDeactivatedMediaAccessibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleMediaWithLinkAndNoMediaContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Map<is.a, TextWithAccessibility> map, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent2, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent3, @NotNull HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent4, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder, @NotNull HawkeyeProductError hawkeyeProductError, @NotNull String str7, @NotNull String str8, @NotNull HawkeyeLinkMoreCta hawkeyeLinkMoreCta, @NotNull TextWithAccessibility textWithAccessibility3) {
            super(textWithAccessibility, textWithAccessibility2, map, hawkeyeManageScreenSectionContent, hawkeyeManageScreenSectionContent2, hawkeyeManageScreenSectionContent3, hawkeyeManageScreenSectionContent4, str, str2, str3, str4, str5, str6, textWithPositionReplacementPlaceholder, hawkeyeProductError, null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingMediaMessage");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "addedDate");
            Intrinsics.checkNotNullParameter(map, "loaderMessage");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent, "activatedState");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent2, "deactivatedState");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent3, "mediaInPosession");
            Intrinsics.checkNotNullParameter(hawkeyeManageScreenSectionContent4, "mediaLost");
            Intrinsics.checkNotNullParameter(str, "selectedActivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str2, "unselectedActivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str3, "selectedDeactivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str4, "unselectedDeactivatedMediaAccessibility");
            Intrinsics.checkNotNullParameter(str5, "idAccessibility");
            Intrinsics.checkNotNullParameter(str6, "nameAccessibility");
            Intrinsics.checkNotNullParameter(textWithPositionReplacementPlaceholder, "mediaPositionText");
            Intrinsics.checkNotNullParameter(hawkeyeProductError, "productFetchError");
            Intrinsics.checkNotNullParameter(str7, "noMediaFoundIconAccessibility");
            Intrinsics.checkNotNullParameter(str8, "noMediaLinkedAccessibility");
            Intrinsics.checkNotNullParameter(hawkeyeLinkMoreCta, "linkCta");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "linkMediaMessage");
            this.loadingMediaMessage = textWithAccessibility;
            this.addedDate = textWithAccessibility2;
            this.loaderMessage = map;
            this.activatedState = hawkeyeManageScreenSectionContent;
            this.deactivatedState = hawkeyeManageScreenSectionContent2;
            this.mediaInPosession = hawkeyeManageScreenSectionContent3;
            this.mediaLost = hawkeyeManageScreenSectionContent4;
            this.selectedActivatedMediaAccessibility = str;
            this.unselectedActivatedMediaAccessibility = str2;
            this.selectedDeactivatedMediaAccessibility = str3;
            this.unselectedDeactivatedMediaAccessibility = str4;
            this.idAccessibility = str5;
            this.nameAccessibility = str6;
            this.mediaPositionText = textWithPositionReplacementPlaceholder;
            this.productFetchError = hawkeyeProductError;
            this.noMediaFoundIconAccessibility = str7;
            this.noMediaLinkedAccessibility = str8;
            this.linkCta = hawkeyeLinkMoreCta;
            this.linkMediaMessage = textWithAccessibility3;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public TextWithAccessibility getAddedDate() {
            return this.addedDate;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public HawkeyeManageScreenSectionContent getDeactivatedState() {
            return this.deactivatedState;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getIdAccessibility() {
            return this.idAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleMediaWithLinkAndNoMediaContent)) {
                return false;
            }
            SimpleMediaWithLinkAndNoMediaContent simpleMediaWithLinkAndNoMediaContent = (SimpleMediaWithLinkAndNoMediaContent) other;
            return Intrinsics.areEqual(this.loadingMediaMessage, simpleMediaWithLinkAndNoMediaContent.loadingMediaMessage) && Intrinsics.areEqual(this.addedDate, simpleMediaWithLinkAndNoMediaContent.addedDate) && Intrinsics.areEqual(this.loaderMessage, simpleMediaWithLinkAndNoMediaContent.loaderMessage) && Intrinsics.areEqual(this.activatedState, simpleMediaWithLinkAndNoMediaContent.activatedState) && Intrinsics.areEqual(this.deactivatedState, simpleMediaWithLinkAndNoMediaContent.deactivatedState) && Intrinsics.areEqual(this.mediaInPosession, simpleMediaWithLinkAndNoMediaContent.mediaInPosession) && Intrinsics.areEqual(this.mediaLost, simpleMediaWithLinkAndNoMediaContent.mediaLost) && Intrinsics.areEqual(this.selectedActivatedMediaAccessibility, simpleMediaWithLinkAndNoMediaContent.selectedActivatedMediaAccessibility) && Intrinsics.areEqual(this.unselectedActivatedMediaAccessibility, simpleMediaWithLinkAndNoMediaContent.unselectedActivatedMediaAccessibility) && Intrinsics.areEqual(this.selectedDeactivatedMediaAccessibility, simpleMediaWithLinkAndNoMediaContent.selectedDeactivatedMediaAccessibility) && Intrinsics.areEqual(this.unselectedDeactivatedMediaAccessibility, simpleMediaWithLinkAndNoMediaContent.unselectedDeactivatedMediaAccessibility) && Intrinsics.areEqual(this.idAccessibility, simpleMediaWithLinkAndNoMediaContent.idAccessibility) && Intrinsics.areEqual(this.nameAccessibility, simpleMediaWithLinkAndNoMediaContent.nameAccessibility) && Intrinsics.areEqual(this.mediaPositionText, simpleMediaWithLinkAndNoMediaContent.mediaPositionText) && Intrinsics.areEqual(this.productFetchError, simpleMediaWithLinkAndNoMediaContent.productFetchError) && Intrinsics.areEqual(this.noMediaFoundIconAccessibility, simpleMediaWithLinkAndNoMediaContent.noMediaFoundIconAccessibility) && Intrinsics.areEqual(this.noMediaLinkedAccessibility, simpleMediaWithLinkAndNoMediaContent.noMediaLinkedAccessibility) && Intrinsics.areEqual(this.linkCta, simpleMediaWithLinkAndNoMediaContent.linkCta) && Intrinsics.areEqual(this.linkMediaMessage, simpleMediaWithLinkAndNoMediaContent.linkMediaMessage);
        }

        @Override // wr.b
        @NotNull
        public Map<is.a, TextWithAccessibility> g() {
            return this.loaderMessage;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public TextWithAccessibility getLoadingMediaMessage() {
            return this.loadingMediaMessage;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((this.loadingMediaMessage.hashCode() * 31) + this.addedDate.hashCode()) * 31) + this.loaderMessage.hashCode()) * 31) + this.activatedState.hashCode()) * 31) + this.deactivatedState.hashCode()) * 31) + this.mediaInPosession.hashCode()) * 31) + this.mediaLost.hashCode()) * 31) + this.selectedActivatedMediaAccessibility.hashCode()) * 31) + this.unselectedActivatedMediaAccessibility.hashCode()) * 31) + this.selectedDeactivatedMediaAccessibility.hashCode()) * 31) + this.unselectedDeactivatedMediaAccessibility.hashCode()) * 31) + this.idAccessibility.hashCode()) * 31) + this.nameAccessibility.hashCode()) * 31) + this.mediaPositionText.hashCode()) * 31) + this.productFetchError.hashCode()) * 31) + this.noMediaFoundIconAccessibility.hashCode()) * 31) + this.noMediaLinkedAccessibility.hashCode()) * 31) + this.linkCta.hashCode()) * 31) + this.linkMediaMessage.hashCode();
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public HawkeyeManageScreenSectionContent getMediaInPosession() {
            return this.mediaInPosession;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public HawkeyeManageScreenSectionContent getMediaLost() {
            return this.mediaLost;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public TextWithPositionReplacementPlaceholder getMediaPositionText() {
            return this.mediaPositionText;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public String getNameAccessibility() {
            return this.nameAccessibility;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: q, reason: from getter */
        public HawkeyeProductError getProductFetchError() {
            return this.productFetchError;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: r, reason: from getter */
        public String getSelectedActivatedMediaAccessibility() {
            return this.selectedActivatedMediaAccessibility;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: s, reason: from getter */
        public String getSelectedDeactivatedMediaAccessibility() {
            return this.selectedDeactivatedMediaAccessibility;
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: t, reason: from getter */
        public String getUnselectedActivatedMediaAccessibility() {
            return this.unselectedActivatedMediaAccessibility;
        }

        @NotNull
        public String toString() {
            return "SimpleMediaWithLinkAndNoMediaContent(loadingMediaMessage=" + this.loadingMediaMessage + ", addedDate=" + this.addedDate + ", loaderMessage=" + this.loaderMessage + ", activatedState=" + this.activatedState + ", deactivatedState=" + this.deactivatedState + ", mediaInPosession=" + this.mediaInPosession + ", mediaLost=" + this.mediaLost + ", selectedActivatedMediaAccessibility=" + this.selectedActivatedMediaAccessibility + ", unselectedActivatedMediaAccessibility=" + this.unselectedActivatedMediaAccessibility + ", selectedDeactivatedMediaAccessibility=" + this.selectedDeactivatedMediaAccessibility + ", unselectedDeactivatedMediaAccessibility=" + this.unselectedDeactivatedMediaAccessibility + ", idAccessibility=" + this.idAccessibility + ", nameAccessibility=" + this.nameAccessibility + ", mediaPositionText=" + this.mediaPositionText + ", productFetchError=" + this.productFetchError + ", noMediaFoundIconAccessibility=" + this.noMediaFoundIconAccessibility + ", noMediaLinkedAccessibility=" + this.noMediaLinkedAccessibility + ", linkCta=" + this.linkCta + ", linkMediaMessage=" + this.linkMediaMessage + ")";
        }

        @Override // wr.b
        @NotNull
        /* JADX INFO: renamed from: u, reason: from getter */
        public String getUnselectedDeactivatedMediaAccessibility() {
            return this.unselectedDeactivatedMediaAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: v, reason: from getter */
        public final HawkeyeLinkMoreCta getLinkCta() {
            return this.linkCta;
        }

        @NotNull
        /* JADX INFO: renamed from: w, reason: from getter */
        public final TextWithAccessibility getLinkMediaMessage() {
            return this.linkMediaMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: x, reason: from getter */
        public final String getNoMediaFoundIconAccessibility() {
            return this.noMediaFoundIconAccessibility;
        }
    }

    /* JADX INFO: renamed from: wr.b$f, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lwr/b$f;", StringUtils.EMPTY, StringUtils.EMPTY, "text", "positionReplacementText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextWithPositionReplacementPlaceholder {

        @NotNull
        private final String positionReplacementText;

        @NotNull
        private final String text;

        public TextWithPositionReplacementPlaceholder(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, "positionReplacementText");
            this.text = str;
            this.positionReplacementText = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPositionReplacementText() {
            return this.positionReplacementText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextWithPositionReplacementPlaceholder)) {
                return false;
            }
            TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder = (TextWithPositionReplacementPlaceholder) other;
            return Intrinsics.areEqual(this.text, textWithPositionReplacementPlaceholder.text) && Intrinsics.areEqual(this.positionReplacementText, textWithPositionReplacementPlaceholder.positionReplacementText);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.positionReplacementText.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextWithPositionReplacementPlaceholder(text=" + this.text + ", positionReplacementText=" + this.positionReplacementText + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class g {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.MAIN_ENTRANCE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ b(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Map map, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent2, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent3, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent4, String str, String str2, String str3, String str4, String str5, String str6, TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder, HawkeyeProductError hawkeyeProductError, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, map, hawkeyeManageScreenSectionContent, hawkeyeManageScreenSectionContent2, hawkeyeManageScreenSectionContent3, hawkeyeManageScreenSectionContent4, str, str2, str3, str4, str5, str6, textWithPositionReplacementPlaceholder, hawkeyeProductError);
    }

    public static /* synthetic */ TextWithAccessibility f(b bVar, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getIdTextWithAccessibility");
        }
        if ((i & 2) != 0) {
            str2 = "{copy}";
        }
        return bVar.e(str, str2);
    }

    public static /* synthetic */ TextWithAccessibility m(b bVar, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMediaNameTextWithAccessibility");
        }
        if ((i & 2) != 0) {
            str2 = "{copy}";
        }
        return bVar.l(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public TextWithAccessibility getAddedDate() {
        return this.addedDate;
    }

    @NotNull
    public final TextWithAccessibility b(@NotNull String dateAdded) {
        Intrinsics.checkNotNullParameter(dateAdded, "dateAdded");
        return new TextWithAccessibility(getAddedDate().getText() + StringUtils.SPACE + dateAdded, getAddedDate().getAccessibilityText() + StringUtils.SPACE + dateAdded);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public HawkeyeManageScreenSectionContent getDeactivatedState() {
        return this.deactivatedState;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getIdAccessibility() {
        return this.idAccessibility;
    }

    @NotNull
    public final TextWithAccessibility e(@NotNull String id, @NotNull String placeholder) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        return TextWithAccessibility.Companion.toAccessibilityText(id, StringsKt.replace$default(getIdAccessibility(), placeholder, id, false, 4, (Object) null));
    }

    @NotNull
    public Map<is.a, TextWithAccessibility> g() {
        return this.loaderMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public TextWithAccessibility getLoadingMediaMessage() {
        return this.loadingMediaMessage;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String i(@NotNull a mediaType, @NotNull String mediaNameAccessibility, @NotNull String skuName, boolean isSelected, boolean isActivated, int currentPosition, int mediaCount) throws NoWhenBranchMatchedException {
        String unselectedDeactivatedMediaAccessibility;
        String str;
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaNameAccessibility, "mediaNameAccessibility");
        Intrinsics.checkNotNullParameter(skuName, "skuName");
        if (isActivated && isSelected) {
            unselectedDeactivatedMediaAccessibility = getSelectedActivatedMediaAccessibility();
        } else if (isActivated && !isSelected) {
            unselectedDeactivatedMediaAccessibility = getUnselectedActivatedMediaAccessibility();
        } else if (isActivated || !isSelected) {
            unselectedDeactivatedMediaAccessibility = (isActivated || isSelected) ? null : getUnselectedDeactivatedMediaAccessibility();
        } else {
            unselectedDeactivatedMediaAccessibility = getSelectedDeactivatedMediaAccessibility();
        }
        int i = g.$EnumSwitchMapping$0[mediaType.ordinal()];
        if (i == 1) {
            str = CURRENT_BAND_PLACEHOLDER;
        } else if (i == 2) {
            str = CURRENT_CARD_PLACEHOLDER;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = CURRENT_PASS_PLACEHOLDER;
        }
        return (unselectedDeactivatedMediaAccessibility == null || (strReplace$default = StringsKt.replace$default(unselectedDeactivatedMediaAccessibility, PRODUCT_PLACEHOLDER, mediaNameAccessibility, false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, SKU_NAME_PLACEHOLDER, skuName, false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, str, String.valueOf(currentPosition), false, 4, (Object) null)) == null || (strReplace$default4 = StringsKt.replace$default(strReplace$default3, MEDIA_TOTAL_ITEMS_PLACEHOLDER, String.valueOf(mediaCount), false, 4, (Object) null)) == null) ? StringUtils.EMPTY : strReplace$default4;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public HawkeyeManageScreenSectionContent getMediaInPosession() {
        return this.mediaInPosession;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public HawkeyeManageScreenSectionContent getMediaLost() {
        return this.mediaLost;
    }

    @NotNull
    public final TextWithAccessibility l(@NotNull String mediaName, @NotNull String placeholder) {
        Intrinsics.checkNotNullParameter(mediaName, "mediaName");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        return TextWithAccessibility.Companion.toAccessibilityText(mediaName, StringsKt.replace$default(getNameAccessibility(), placeholder, mediaName, false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility n(int currentPosition, int totalBands) {
        return new TextWithAccessibility(StringsKt.replace$default(StringsKt.replace$default(getMediaPositionText().getText(), getMediaPositionText().getPositionReplacementText(), String.valueOf(currentPosition), false, 4, (Object) null), MEDIA_TOTAL_ITEMS_PLACEHOLDER, String.valueOf(totalBands), false, 4, (Object) null), (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public TextWithPositionReplacementPlaceholder getMediaPositionText() {
        return this.mediaPositionText;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public String getNameAccessibility() {
        return this.nameAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public HawkeyeProductError getProductFetchError() {
        return this.productFetchError;
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public String getSelectedActivatedMediaAccessibility() {
        return this.selectedActivatedMediaAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public String getSelectedDeactivatedMediaAccessibility() {
        return this.selectedDeactivatedMediaAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public String getUnselectedActivatedMediaAccessibility() {
        return this.unselectedActivatedMediaAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public String getUnselectedDeactivatedMediaAccessibility() {
        return this.unselectedDeactivatedMediaAccessibility;
    }

    private b(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Map<is.a, TextWithAccessibility> map, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent2, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent3, HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent4, String str, String str2, String str3, String str4, String str5, String str6, TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder, HawkeyeProductError hawkeyeProductError) {
        this.loadingMediaMessage = textWithAccessibility;
        this.addedDate = textWithAccessibility2;
        this.loaderMessage = map;
        this.activatedState = hawkeyeManageScreenSectionContent;
        this.deactivatedState = hawkeyeManageScreenSectionContent2;
        this.mediaInPosession = hawkeyeManageScreenSectionContent3;
        this.mediaLost = hawkeyeManageScreenSectionContent4;
        this.selectedActivatedMediaAccessibility = str;
        this.unselectedActivatedMediaAccessibility = str2;
        this.selectedDeactivatedMediaAccessibility = str3;
        this.unselectedDeactivatedMediaAccessibility = str4;
        this.idAccessibility = str5;
        this.nameAccessibility = str6;
        this.mediaPositionText = textWithPositionReplacementPlaceholder;
        this.productFetchError = hawkeyeProductError;
    }
}
