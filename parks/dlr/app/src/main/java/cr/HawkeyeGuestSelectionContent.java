package cr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import fp.Breadcrumb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeTextWithIcon;
import yq.DeepLinkDestination;

/* JADX INFO: renamed from: cr.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00033\u0017/BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b)\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b1\u0010(R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u00104R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u00066"}, d2 = {"Lcr/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "loadingDescription", StringUtils.EMPTY, "moreMediaOptionsCtaAccessibility", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "moreMediaOptionsAssetType", "Lcr/a$b;", "actionSuggestions", "learnMoreSectionItemTitle", StringUtils.EMPTY, "Lcr/a$c;", "learnMoreItems", "guestCardAccessibility", "managedGuestsHeading", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcr/a$b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "guestName", StringUtils.EMPTY, "guestPosition", "guestsCount", "b", "(Ljava/lang/String;II)Ljava/lang/String;", "managedCount", "f", "(I)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "g", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "i", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "h", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcr/a$b;", "a", "()Lcr/a$b;", "d", "Ljava/util/List;", "c", "()Ljava/util/List;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGuestSelectionContent {

    @NotNull
    private static final String GUEST_NAME_PLACEHOLDER = "{title}";

    @NotNull
    private static final String GUEST_NAME_PLACEHOLDER_PRODUCT_MENU = "{guestName}";

    @NotNull
    private static final String GUEST_POSITION_PLACEHOLDER = "{index}";

    @NotNull
    private static final String GUEST_TOTAL_PLACEHOLDER = "{total}";

    @NotNull
    private static final String MANAGED_GUEST_COUNT_PLACEHOLDER = "{count}";

    @NotNull
    private final HawkeyeActionSuggestions actionSuggestions;

    @NotNull
    private final String guestCardAccessibility;

    @NotNull
    private final List<HawkeyeLearnMoreItem> learnMoreItems;

    @NotNull
    private final TextWithAccessibility learnMoreSectionItemTitle;

    @NotNull
    private final TextWithAccessibility loadingDescription;

    @NotNull
    private final TextWithAccessibility managedGuestsHeading;

    @NotNull
    private final MAAssetType moreMediaOptionsAssetType;

    @NotNull
    private final String moreMediaOptionsCtaAccessibility;

    @NotNull
    private final TextWithAccessibility screenTitle;

    /* JADX INFO: renamed from: cr.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcr/a$b;", StringUtils.EMPTY, "Lwq/e;", "noMediaTypesLinked", "magicBandPlusLinked", "magicBandPlusLinkedNotPaired", "magicBandPlusFirmwareUpdate", "standardMagicBand", "admissionCard", "<init>", "(Lwq/e;Lwq/e;Lwq/e;Lwq/e;Lwq/e;Lwq/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "d", "()Lwq/e;", "b", "c", "getMagicBandPlusFirmwareUpdate", "e", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeActionSuggestions {

        @NotNull
        private final HawkeyeTextWithIcon admissionCard;

        @NotNull
        private final HawkeyeTextWithIcon magicBandPlusFirmwareUpdate;

        @NotNull
        private final HawkeyeTextWithIcon magicBandPlusLinked;

        @NotNull
        private final HawkeyeTextWithIcon magicBandPlusLinkedNotPaired;

        @NotNull
        private final HawkeyeTextWithIcon noMediaTypesLinked;

        @NotNull
        private final HawkeyeTextWithIcon standardMagicBand;

        public HawkeyeActionSuggestions(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon2, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon3, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon4, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon5, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon6) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "noMediaTypesLinked");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon2, "magicBandPlusLinked");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon3, "magicBandPlusLinkedNotPaired");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon4, "magicBandPlusFirmwareUpdate");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon5, "standardMagicBand");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon6, "admissionCard");
            this.noMediaTypesLinked = hawkeyeTextWithIcon;
            this.magicBandPlusLinked = hawkeyeTextWithIcon2;
            this.magicBandPlusLinkedNotPaired = hawkeyeTextWithIcon3;
            this.magicBandPlusFirmwareUpdate = hawkeyeTextWithIcon4;
            this.standardMagicBand = hawkeyeTextWithIcon5;
            this.admissionCard = hawkeyeTextWithIcon6;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeTextWithIcon getAdmissionCard() {
            return this.admissionCard;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeTextWithIcon getMagicBandPlusLinked() {
            return this.magicBandPlusLinked;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeTextWithIcon getMagicBandPlusLinkedNotPaired() {
            return this.magicBandPlusLinkedNotPaired;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeTextWithIcon getNoMediaTypesLinked() {
            return this.noMediaTypesLinked;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeTextWithIcon getStandardMagicBand() {
            return this.standardMagicBand;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeActionSuggestions)) {
                return false;
            }
            HawkeyeActionSuggestions hawkeyeActionSuggestions = (HawkeyeActionSuggestions) other;
            return Intrinsics.areEqual(this.noMediaTypesLinked, hawkeyeActionSuggestions.noMediaTypesLinked) && Intrinsics.areEqual(this.magicBandPlusLinked, hawkeyeActionSuggestions.magicBandPlusLinked) && Intrinsics.areEqual(this.magicBandPlusLinkedNotPaired, hawkeyeActionSuggestions.magicBandPlusLinkedNotPaired) && Intrinsics.areEqual(this.magicBandPlusFirmwareUpdate, hawkeyeActionSuggestions.magicBandPlusFirmwareUpdate) && Intrinsics.areEqual(this.standardMagicBand, hawkeyeActionSuggestions.standardMagicBand) && Intrinsics.areEqual(this.admissionCard, hawkeyeActionSuggestions.admissionCard);
        }

        public int hashCode() {
            return (((((((((this.noMediaTypesLinked.hashCode() * 31) + this.magicBandPlusLinked.hashCode()) * 31) + this.magicBandPlusLinkedNotPaired.hashCode()) * 31) + this.magicBandPlusFirmwareUpdate.hashCode()) * 31) + this.standardMagicBand.hashCode()) * 31) + this.admissionCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeActionSuggestions(noMediaTypesLinked=" + this.noMediaTypesLinked + ", magicBandPlusLinked=" + this.magicBandPlusLinked + ", magicBandPlusLinkedNotPaired=" + this.magicBandPlusLinkedNotPaired + ", magicBandPlusFirmwareUpdate=" + this.magicBandPlusFirmwareUpdate + ", standardMagicBand=" + this.standardMagicBand + ", admissionCard=" + this.admissionCard + ")";
        }
    }

    /* JADX INFO: renamed from: cr.a$c, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Lcr/a$c;", StringUtils.EMPTY, StringUtils.EMPTY, "id", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "Lyq/a;", "deeplinkUrl", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", Breadcrumb.ERROR_DESCRIPTION_KEY, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lyq/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lyq/a;", "a", "()Lyq/a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeLearnMoreItem {

        @Nullable
        private final DeepLinkDestination deeplinkUrl;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final String id;

        @NotNull
        private final TextWithAccessibility title;

        public HawkeyeLearnMoreItem(@NotNull String str, @NotNull MAAssetType mAAssetType, @Nullable DeepLinkDestination deepLinkDestination, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, Breadcrumb.ERROR_DESCRIPTION_KEY);
            this.id = str;
            this.icon = mAAssetType;
            this.deeplinkUrl = deepLinkDestination;
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeepLinkDestination getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeLearnMoreItem)) {
                return false;
            }
            HawkeyeLearnMoreItem hawkeyeLearnMoreItem = (HawkeyeLearnMoreItem) other;
            return Intrinsics.areEqual(this.id, hawkeyeLearnMoreItem.id) && Intrinsics.areEqual(this.icon, hawkeyeLearnMoreItem.icon) && Intrinsics.areEqual(this.deeplinkUrl, hawkeyeLearnMoreItem.deeplinkUrl) && Intrinsics.areEqual(this.title, hawkeyeLearnMoreItem.title) && Intrinsics.areEqual(this.description, hawkeyeLearnMoreItem.description);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.icon.hashCode()) * 31;
            DeepLinkDestination deepLinkDestination = this.deeplinkUrl;
            return ((((iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode())) * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeLearnMoreItem(id=" + this.id + ", icon=" + this.icon + ", deeplinkUrl=" + this.deeplinkUrl + ", title=" + this.title + ", description=" + this.description + ")";
        }
    }

    public HawkeyeGuestSelectionContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull HawkeyeActionSuggestions hawkeyeActionSuggestions, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull List<HawkeyeLearnMoreItem> list, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loadingDescription");
        Intrinsics.checkNotNullParameter(str, "moreMediaOptionsCtaAccessibility");
        Intrinsics.checkNotNullParameter(mAAssetType, "moreMediaOptionsAssetType");
        Intrinsics.checkNotNullParameter(hawkeyeActionSuggestions, "actionSuggestions");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "learnMoreSectionItemTitle");
        Intrinsics.checkNotNullParameter(list, "learnMoreItems");
        Intrinsics.checkNotNullParameter(str2, "guestCardAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "managedGuestsHeading");
        this.screenTitle = textWithAccessibility;
        this.loadingDescription = textWithAccessibility2;
        this.moreMediaOptionsCtaAccessibility = str;
        this.moreMediaOptionsAssetType = mAAssetType;
        this.actionSuggestions = hawkeyeActionSuggestions;
        this.learnMoreSectionItemTitle = textWithAccessibility3;
        this.learnMoreItems = list;
        this.guestCardAccessibility = str2;
        this.managedGuestsHeading = textWithAccessibility4;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeActionSuggestions getActionSuggestions() {
        return this.actionSuggestions;
    }

    @NotNull
    public final String b(@NotNull String guestName, int guestPosition, int guestsCount) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.guestCardAccessibility, GUEST_NAME_PLACEHOLDER, guestName, false, 4, (Object) null), GUEST_POSITION_PLACEHOLDER, String.valueOf(guestPosition), false, 4, (Object) null), GUEST_TOTAL_PLACEHOLDER, String.valueOf(guestsCount), false, 4, (Object) null);
    }

    @NotNull
    public final List<HawkeyeLearnMoreItem> c() {
        return this.learnMoreItems;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithAccessibility getLearnMoreSectionItemTitle() {
        return this.learnMoreSectionItemTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextWithAccessibility getLoadingDescription() {
        return this.loadingDescription;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGuestSelectionContent)) {
            return false;
        }
        HawkeyeGuestSelectionContent hawkeyeGuestSelectionContent = (HawkeyeGuestSelectionContent) other;
        return Intrinsics.areEqual(this.screenTitle, hawkeyeGuestSelectionContent.screenTitle) && Intrinsics.areEqual(this.loadingDescription, hawkeyeGuestSelectionContent.loadingDescription) && Intrinsics.areEqual(this.moreMediaOptionsCtaAccessibility, hawkeyeGuestSelectionContent.moreMediaOptionsCtaAccessibility) && Intrinsics.areEqual(this.moreMediaOptionsAssetType, hawkeyeGuestSelectionContent.moreMediaOptionsAssetType) && Intrinsics.areEqual(this.actionSuggestions, hawkeyeGuestSelectionContent.actionSuggestions) && Intrinsics.areEqual(this.learnMoreSectionItemTitle, hawkeyeGuestSelectionContent.learnMoreSectionItemTitle) && Intrinsics.areEqual(this.learnMoreItems, hawkeyeGuestSelectionContent.learnMoreItems) && Intrinsics.areEqual(this.guestCardAccessibility, hawkeyeGuestSelectionContent.guestCardAccessibility) && Intrinsics.areEqual(this.managedGuestsHeading, hawkeyeGuestSelectionContent.managedGuestsHeading);
    }

    @NotNull
    public final TextWithAccessibility f(int managedCount) {
        return new TextWithAccessibility(StringsKt.replace$default(this.managedGuestsHeading.getText(), "{count}", String.valueOf(managedCount), false, 4, (Object) null), StringsKt.replace$default(this.managedGuestsHeading.getAccessibilityText(), "{count}", String.valueOf(managedCount), false, 4, (Object) null));
    }

    @NotNull
    public final String g(@NotNull String guestName) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        return StringsKt.replace$default(this.moreMediaOptionsCtaAccessibility, GUEST_NAME_PLACEHOLDER_PRODUCT_MENU, guestName, false, 4, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final MAAssetType getMoreMediaOptionsAssetType() {
        return this.moreMediaOptionsAssetType;
    }

    public int hashCode() {
        return (((((((((((((((this.screenTitle.hashCode() * 31) + this.loadingDescription.hashCode()) * 31) + this.moreMediaOptionsCtaAccessibility.hashCode()) * 31) + this.moreMediaOptionsAssetType.hashCode()) * 31) + this.actionSuggestions.hashCode()) * 31) + this.learnMoreSectionItemTitle.hashCode()) * 31) + this.learnMoreItems.hashCode()) * 31) + this.guestCardAccessibility.hashCode()) * 31) + this.managedGuestsHeading.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public String toString() {
        return "HawkeyeGuestSelectionContent(screenTitle=" + this.screenTitle + ", loadingDescription=" + this.loadingDescription + ", moreMediaOptionsCtaAccessibility=" + this.moreMediaOptionsCtaAccessibility + ", moreMediaOptionsAssetType=" + this.moreMediaOptionsAssetType + ", actionSuggestions=" + this.actionSuggestions + ", learnMoreSectionItemTitle=" + this.learnMoreSectionItemTitle + ", learnMoreItems=" + this.learnMoreItems + ", guestCardAccessibility=" + this.guestCardAccessibility + ", managedGuestsHeading=" + this.managedGuestsHeading + ")";
    }
}
