package fr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import fp.Breadcrumb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yq.DeepLinkDestination;

/* JADX INFO: renamed from: fr.c, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u00022+B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b&\u0010#R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b0\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b3\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u00104\u001a\u0004\b7\u00106R\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u00104\u001a\u0004\b8\u00106R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b9\u00106¨\u0006:"}, d2 = {"Lfr/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", Breadcrumb.ERROR_DESCRIPTION_KEY, "ctaFindExperiences", "ctaAddAnother", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "fireworksAssetIds", "backgroundAssetId", "Lyq/a;", "addAnotherDeeplinkId", "findExperiencesDeeplinkId", StringUtils.EMPTY, "fireworksAccessibility", "fireworksGestureAccessibility", "Lfr/c$b;", "pairedState", "unpairedState", "updatedState", "pairingNotRequiredState", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lyq/a;Lyq/a;Ljava/lang/String;Ljava/lang/String;Lfr/c$b;Lfr/c$b;Lfr/c$b;Lfr/c$b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getCtaFindExperiences", "getCtaAddAnother", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lyq/a;", "getAddAnotherDeeplinkId", "()Lyq/a;", "getFindExperiencesDeeplinkId", "Ljava/lang/String;", "b", "d", "Lfr/c$b;", "e", "()Lfr/c$b;", "g", "h", "f", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeLinkingConfirmationScreenContent {

    @Nullable
    private final DeepLinkDestination addAnotherDeeplinkId;

    @Nullable
    private final MAAssetType backgroundAssetId;

    @NotNull
    private final TextWithAccessibility ctaAddAnother;

    @NotNull
    private final TextWithAccessibility ctaFindExperiences;

    @NotNull
    private final TextWithAccessibility description;

    @Nullable
    private final DeepLinkDestination findExperiencesDeeplinkId;

    @NotNull
    private final String fireworksAccessibility;

    @NotNull
    private final List<MAAssetType> fireworksAssetIds;

    @NotNull
    private final String fireworksGestureAccessibility;

    @NotNull
    private final HawkeyeLinkedPairedStatusState pairedState;

    @NotNull
    private final HawkeyeLinkedPairedStatusState pairingNotRequiredState;

    @NotNull
    private final TextWithAccessibility title;

    @NotNull
    private final HawkeyeLinkedPairedStatusState unpairedState;

    @NotNull
    private final HawkeyeLinkedPairedStatusState updatedState;

    /* JADX INFO: renamed from: fr.c$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lfr/c$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lyq/a;", "deeplinkDestination", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyq/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lyq/a;", "a", "()Lyq/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeCtaTextWithDeeplinkDestination {

        @Nullable
        private final DeepLinkDestination deeplinkDestination;

        @NotNull
        private final TextWithAccessibility text;

        public HawkeyeCtaTextWithDeeplinkDestination(@NotNull TextWithAccessibility textWithAccessibility, @Nullable DeepLinkDestination deepLinkDestination) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            this.text = textWithAccessibility;
            this.deeplinkDestination = deepLinkDestination;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeepLinkDestination getDeeplinkDestination() {
            return this.deeplinkDestination;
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
            if (!(other instanceof HawkeyeCtaTextWithDeeplinkDestination)) {
                return false;
            }
            HawkeyeCtaTextWithDeeplinkDestination hawkeyeCtaTextWithDeeplinkDestination = (HawkeyeCtaTextWithDeeplinkDestination) other;
            return Intrinsics.areEqual(this.text, hawkeyeCtaTextWithDeeplinkDestination.text) && Intrinsics.areEqual(this.deeplinkDestination, hawkeyeCtaTextWithDeeplinkDestination.deeplinkDestination);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            DeepLinkDestination deepLinkDestination = this.deeplinkDestination;
            return iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode());
        }

        @NotNull
        public String toString() {
            return "HawkeyeCtaTextWithDeeplinkDestination(text=" + this.text + ", deeplinkDestination=" + this.deeplinkDestination + ")";
        }
    }

    /* JADX INFO: renamed from: fr.c$b, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lfr/c$b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", Breadcrumb.ERROR_DESCRIPTION_KEY, "Lfr/c$a;", "primaryCta", "secondaryCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lfr/c$a;Lfr/c$a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lfr/c$a;", "b", "()Lfr/c$a;", "c", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeLinkedPairedStatusState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final HawkeyeCtaTextWithDeeplinkDestination primaryCta;

        @NotNull
        private final HawkeyeCtaTextWithDeeplinkDestination secondaryCta;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX INFO: renamed from: fr.c$b$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lfr/c$b$a;", StringUtils.EMPTY, "<init>", "()V", "Lfr/c$b;", "a", "()Lfr/c$b;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final HawkeyeLinkedPairedStatusState a() {
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                return new HawkeyeLinkedPairedStatusState(companion.empty(), companion.empty(), new HawkeyeCtaTextWithDeeplinkDestination(companion.empty(), null), new HawkeyeCtaTextWithDeeplinkDestination(companion.empty(), null));
            }

            private Companion() {
            }
        }

        public HawkeyeLinkedPairedStatusState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull HawkeyeCtaTextWithDeeplinkDestination hawkeyeCtaTextWithDeeplinkDestination, @NotNull HawkeyeCtaTextWithDeeplinkDestination hawkeyeCtaTextWithDeeplinkDestination2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, Breadcrumb.ERROR_DESCRIPTION_KEY);
            Intrinsics.checkNotNullParameter(hawkeyeCtaTextWithDeeplinkDestination, "primaryCta");
            Intrinsics.checkNotNullParameter(hawkeyeCtaTextWithDeeplinkDestination2, "secondaryCta");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.primaryCta = hawkeyeCtaTextWithDeeplinkDestination;
            this.secondaryCta = hawkeyeCtaTextWithDeeplinkDestination2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeCtaTextWithDeeplinkDestination getPrimaryCta() {
            return this.primaryCta;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeCtaTextWithDeeplinkDestination getSecondaryCta() {
            return this.secondaryCta;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeLinkedPairedStatusState)) {
                return false;
            }
            HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState = (HawkeyeLinkedPairedStatusState) other;
            return Intrinsics.areEqual(this.title, hawkeyeLinkedPairedStatusState.title) && Intrinsics.areEqual(this.description, hawkeyeLinkedPairedStatusState.description) && Intrinsics.areEqual(this.primaryCta, hawkeyeLinkedPairedStatusState.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hawkeyeLinkedPairedStatusState.secondaryCta);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.primaryCta.hashCode()) * 31) + this.secondaryCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeLinkedPairedStatusState(title=" + this.title + ", description=" + this.description + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ")";
        }
    }

    public HawkeyeLinkingConfirmationScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull List<? extends MAAssetType> list, @Nullable MAAssetType mAAssetType, @Nullable DeepLinkDestination deepLinkDestination, @Nullable DeepLinkDestination deepLinkDestination2, @NotNull String str, @NotNull String str2, @NotNull HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState, @NotNull HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState2, @NotNull HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState3, @NotNull HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, Breadcrumb.ERROR_DESCRIPTION_KEY);
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaFindExperiences");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "ctaAddAnother");
        Intrinsics.checkNotNullParameter(list, "fireworksAssetIds");
        Intrinsics.checkNotNullParameter(str, "fireworksAccessibility");
        Intrinsics.checkNotNullParameter(str2, "fireworksGestureAccessibility");
        Intrinsics.checkNotNullParameter(hawkeyeLinkedPairedStatusState, "pairedState");
        Intrinsics.checkNotNullParameter(hawkeyeLinkedPairedStatusState2, "unpairedState");
        Intrinsics.checkNotNullParameter(hawkeyeLinkedPairedStatusState3, "updatedState");
        Intrinsics.checkNotNullParameter(hawkeyeLinkedPairedStatusState4, "pairingNotRequiredState");
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.ctaFindExperiences = textWithAccessibility3;
        this.ctaAddAnother = textWithAccessibility4;
        this.fireworksAssetIds = list;
        this.backgroundAssetId = mAAssetType;
        this.addAnotherDeeplinkId = deepLinkDestination;
        this.findExperiencesDeeplinkId = deepLinkDestination2;
        this.fireworksAccessibility = str;
        this.fireworksGestureAccessibility = str2;
        this.pairedState = hawkeyeLinkedPairedStatusState;
        this.unpairedState = hawkeyeLinkedPairedStatusState2;
        this.updatedState = hawkeyeLinkedPairedStatusState3;
        this.pairingNotRequiredState = hawkeyeLinkedPairedStatusState4;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType getBackgroundAssetId() {
        return this.backgroundAssetId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFireworksAccessibility() {
        return this.fireworksAccessibility;
    }

    @NotNull
    public final List<MAAssetType> c() {
        return this.fireworksAssetIds;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFireworksGestureAccessibility() {
        return this.fireworksGestureAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeLinkedPairedStatusState getPairedState() {
        return this.pairedState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeLinkingConfirmationScreenContent)) {
            return false;
        }
        HawkeyeLinkingConfirmationScreenContent hawkeyeLinkingConfirmationScreenContent = (HawkeyeLinkingConfirmationScreenContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeLinkingConfirmationScreenContent.title) && Intrinsics.areEqual(this.description, hawkeyeLinkingConfirmationScreenContent.description) && Intrinsics.areEqual(this.ctaFindExperiences, hawkeyeLinkingConfirmationScreenContent.ctaFindExperiences) && Intrinsics.areEqual(this.ctaAddAnother, hawkeyeLinkingConfirmationScreenContent.ctaAddAnother) && Intrinsics.areEqual(this.fireworksAssetIds, hawkeyeLinkingConfirmationScreenContent.fireworksAssetIds) && Intrinsics.areEqual(this.backgroundAssetId, hawkeyeLinkingConfirmationScreenContent.backgroundAssetId) && Intrinsics.areEqual(this.addAnotherDeeplinkId, hawkeyeLinkingConfirmationScreenContent.addAnotherDeeplinkId) && Intrinsics.areEqual(this.findExperiencesDeeplinkId, hawkeyeLinkingConfirmationScreenContent.findExperiencesDeeplinkId) && Intrinsics.areEqual(this.fireworksAccessibility, hawkeyeLinkingConfirmationScreenContent.fireworksAccessibility) && Intrinsics.areEqual(this.fireworksGestureAccessibility, hawkeyeLinkingConfirmationScreenContent.fireworksGestureAccessibility) && Intrinsics.areEqual(this.pairedState, hawkeyeLinkingConfirmationScreenContent.pairedState) && Intrinsics.areEqual(this.unpairedState, hawkeyeLinkingConfirmationScreenContent.unpairedState) && Intrinsics.areEqual(this.updatedState, hawkeyeLinkingConfirmationScreenContent.updatedState) && Intrinsics.areEqual(this.pairingNotRequiredState, hawkeyeLinkingConfirmationScreenContent.pairingNotRequiredState);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeLinkedPairedStatusState getPairingNotRequiredState() {
        return this.pairingNotRequiredState;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HawkeyeLinkedPairedStatusState getUnpairedState() {
        return this.unpairedState;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeLinkedPairedStatusState getUpdatedState() {
        return this.updatedState;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.ctaFindExperiences.hashCode()) * 31) + this.ctaAddAnother.hashCode()) * 31) + this.fireworksAssetIds.hashCode()) * 31;
        MAAssetType mAAssetType = this.backgroundAssetId;
        int iHashCode2 = (iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31;
        DeepLinkDestination deepLinkDestination = this.addAnotherDeeplinkId;
        int iHashCode3 = (iHashCode2 + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode())) * 31;
        DeepLinkDestination deepLinkDestination2 = this.findExperiencesDeeplinkId;
        return ((((((((((((iHashCode3 + (deepLinkDestination2 != null ? deepLinkDestination2.hashCode() : 0)) * 31) + this.fireworksAccessibility.hashCode()) * 31) + this.fireworksGestureAccessibility.hashCode()) * 31) + this.pairedState.hashCode()) * 31) + this.unpairedState.hashCode()) * 31) + this.updatedState.hashCode()) * 31) + this.pairingNotRequiredState.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeLinkingConfirmationScreenContent(title=" + this.title + ", description=" + this.description + ", ctaFindExperiences=" + this.ctaFindExperiences + ", ctaAddAnother=" + this.ctaAddAnother + ", fireworksAssetIds=" + this.fireworksAssetIds + ", backgroundAssetId=" + this.backgroundAssetId + ", addAnotherDeeplinkId=" + this.addAnotherDeeplinkId + ", findExperiencesDeeplinkId=" + this.findExperiencesDeeplinkId + ", fireworksAccessibility=" + this.fireworksAccessibility + ", fireworksGestureAccessibility=" + this.fireworksGestureAccessibility + ", pairedState=" + this.pairedState + ", unpairedState=" + this.unpairedState + ", updatedState=" + this.updatedState + ", pairingNotRequiredState=" + this.pairingNotRequiredState + ")";
    }
}
