package yv;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lyv/e;", "", "<init>", "()V", "d", "e", "c", "a", "f", "b", "Lyv/e$a;", "Lyv/e$b;", "Lyv/e$c;", "Lyv/e$d;", "Lyv/e$e;", "Lyv/e$f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class e {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: yv.e$a, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lyv/e$a;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "loaderText", "Lyv/d;", "mainCtaText", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyv/d;Lyv/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lyv/d;", "b", "()Lyv/d;", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FindingBand extends e {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility loaderText;

        @NotNull
        private final HawkeyeMbpUpdateCta mainCtaText;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @Nullable
        private final HawkeyeMbpUpdateCta skipCta;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindingBand(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta, @Nullable HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.loaderText = textWithAccessibility2;
            this.mainCtaText = hawkeyeMbpUpdateCta;
            this.skipCta = hawkeyeMbpUpdateCta2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getLoaderText() {
            return this.loaderText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeMbpUpdateCta getMainCtaText() {
            return this.mainCtaText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeMbpUpdateCta getSkipCta() {
            return this.skipCta;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FindingBand)) {
                return false;
            }
            FindingBand findingBand = (FindingBand) other;
            return Intrinsics.areEqual(this.screenTitle, findingBand.screenTitle) && Intrinsics.areEqual(this.loaderText, findingBand.loaderText) && Intrinsics.areEqual(this.mainCtaText, findingBand.mainCtaText) && Intrinsics.areEqual(this.skipCta, findingBand.skipCta);
        }

        public int hashCode() {
            int iHashCode = ((((this.screenTitle.hashCode() * 31) + this.loaderText.hashCode()) * 31) + this.mainCtaText.hashCode()) * 31;
            HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta = this.skipCta;
            return iHashCode + (hawkeyeMbpUpdateCta == null ? 0 : hawkeyeMbpUpdateCta.hashCode());
        }

        @NotNull
        public String toString() {
            return "FindingBand(screenTitle=" + this.screenTitle + ", loaderText=" + this.loaderText + ", mainCtaText=" + this.mainCtaText + ", skipCta=" + this.skipCta + ")";
        }
    }

    /* JADX INFO: renamed from: yv.e$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lyv/e$b;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GeneralErrorState extends e {
        public static final int $stable = 8;

        @NotNull
        private final MABannerConfig bannerConfig;

        @NotNull
        private final TextWithAccessibility screenTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeneralErrorState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MABannerConfig mABannerConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
            this.screenTitle = textWithAccessibility;
            this.bannerConfig = mABannerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeneralErrorState)) {
                return false;
            }
            GeneralErrorState generalErrorState = (GeneralErrorState) other;
            return Intrinsics.areEqual(this.screenTitle, generalErrorState.screenTitle) && Intrinsics.areEqual(this.bannerConfig, generalErrorState.bannerConfig);
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.bannerConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "GeneralErrorState(screenTitle=" + this.screenTitle + ", bannerConfig=" + this.bannerConfig + ")";
        }
    }

    /* JADX INFO: renamed from: yv.e$c, reason: from toString */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lyv/e$c;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lwq/e;", "errorMessage", "", "bullets", "Lyv/e$c$a;", "troubleshootingLink", "Lyv/d;", "mainCtaText", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Ljava/util/List;Lyv/e$c$a;Lyv/d;Lyv/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lwq/e;", "b", "()Lwq/e;", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lyv/e$c$a;", "e", "()Lyv/e$c$a;", "Lyv/d;", "c", "()Lyv/d;", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Troubleshoot extends e {
        public static final int $stable = 8;

        @NotNull
        private final List<TextWithAccessibility> bullets;

        @NotNull
        private final wq.e errorMessage;

        @NotNull
        private final HawkeyeMbpUpdateCta mainCtaText;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @Nullable
        private final HawkeyeMbpUpdateCta skipCta;

        @NotNull
        private final TroubleshootingLink troubleshootingLink;

        /* JADX INFO: renamed from: yv.e$c$a, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lyv/e$c$a;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "Lkotlin/Function0;", "", "action", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TroubleshootingLink {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> action;

            @NotNull
            private final TextWithAccessibility textWithAccessibility;

            public TroubleshootingLink(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
                Intrinsics.checkNotNullParameter(function0, "action");
                this.textWithAccessibility = textWithAccessibility;
                this.action = function0;
            }

            @NotNull
            public final Function0<Unit> a() {
                return this.action;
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
                if (!(other instanceof TroubleshootingLink)) {
                    return false;
                }
                TroubleshootingLink troubleshootingLink = (TroubleshootingLink) other;
                return Intrinsics.areEqual(this.textWithAccessibility, troubleshootingLink.textWithAccessibility) && Intrinsics.areEqual(this.action, troubleshootingLink.action);
            }

            public int hashCode() {
                return (this.textWithAccessibility.hashCode() * 31) + this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "TroubleshootingLink(textWithAccessibility=" + this.textWithAccessibility + ", action=" + this.action + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Troubleshoot(@NotNull TextWithAccessibility textWithAccessibility, @NotNull wq.e eVar, @NotNull List<TextWithAccessibility> list, @NotNull TroubleshootingLink troubleshootingLink, @NotNull HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta, @Nullable HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(eVar, "errorMessage");
            Intrinsics.checkNotNullParameter(list, "bullets");
            Intrinsics.checkNotNullParameter(troubleshootingLink, "troubleshootingLink");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.errorMessage = eVar;
            this.bullets = list;
            this.troubleshootingLink = troubleshootingLink;
            this.mainCtaText = hawkeyeMbpUpdateCta;
            this.skipCta = hawkeyeMbpUpdateCta2;
        }

        @NotNull
        public final List<TextWithAccessibility> a() {
            return this.bullets;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final wq.e getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeMbpUpdateCta getMainCtaText() {
            return this.mainCtaText;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeMbpUpdateCta getSkipCta() {
            return this.skipCta;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TroubleshootingLink getTroubleshootingLink() {
            return this.troubleshootingLink;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Troubleshoot)) {
                return false;
            }
            Troubleshoot troubleshoot = (Troubleshoot) other;
            return Intrinsics.areEqual(this.screenTitle, troubleshoot.screenTitle) && Intrinsics.areEqual(this.errorMessage, troubleshoot.errorMessage) && Intrinsics.areEqual(this.bullets, troubleshoot.bullets) && Intrinsics.areEqual(this.troubleshootingLink, troubleshoot.troubleshootingLink) && Intrinsics.areEqual(this.mainCtaText, troubleshoot.mainCtaText) && Intrinsics.areEqual(this.skipCta, troubleshoot.skipCta);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.screenTitle.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.bullets.hashCode()) * 31) + this.troubleshootingLink.hashCode()) * 31) + this.mainCtaText.hashCode()) * 31;
            HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta = this.skipCta;
            return iHashCode + (hawkeyeMbpUpdateCta == null ? 0 : hawkeyeMbpUpdateCta.hashCode());
        }

        @NotNull
        public String toString() {
            return "Troubleshoot(screenTitle=" + this.screenTitle + ", errorMessage=" + this.errorMessage + ", bullets=" + this.bullets + ", troubleshootingLink=" + this.troubleshootingLink + ", mainCtaText=" + this.mainCtaText + ", skipCta=" + this.skipCta + ")";
        }
    }

    /* JADX INFO: renamed from: yv.e$d, reason: from toString */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b,\u0010+¨\u0006-"}, d2 = {"Lyv/e$d;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lyv/e$d$a;", "problemInformation", "updateAvailableHeader", "mbpIdText", "releaseNotes", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "updateInformation", "Lyv/d;", "mainCtaText", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyv/e$d$a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyv/d;Lyv/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "f", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lyv/e$d$a;", "d", "()Lyv/e$d$a;", "h", "c", "e", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "i", "Lyv/d;", "a", "()Lyv/d;", "g", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateAvailable extends e {
        public static final int $stable = 8;

        @NotNull
        private final HawkeyeMbpUpdateCta mainCtaText;

        @NotNull
        private final MAAssetType mbpAsset;

        @NotNull
        private final TextWithAccessibility mbpIdText;

        @Nullable
        private final ProblemInformation problemInformation;

        @NotNull
        private final TextWithAccessibility releaseNotes;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @Nullable
        private final HawkeyeMbpUpdateCta skipCta;

        @NotNull
        private final TextWithAccessibility updateAvailableHeader;

        @NotNull
        private final TextWithAccessibility updateInformation;

        /* JADX INFO: renamed from: yv.e$d$a, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lyv/e$d$a;", "", "", "isError", "Lwq/e;", "content", "<init>", "(ZLwq/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "Lwq/e;", "a", "()Lwq/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProblemInformation {
            public static final int $stable = 8;

            @NotNull
            private final wq.e content;
            private final boolean isError;

            public ProblemInformation(boolean z, @NotNull wq.e eVar) {
                Intrinsics.checkNotNullParameter(eVar, "content");
                this.isError = z;
                this.content = eVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final wq.e getContent() {
                return this.content;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getIsError() {
                return this.isError;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProblemInformation)) {
                    return false;
                }
                ProblemInformation problemInformation = (ProblemInformation) other;
                return this.isError == problemInformation.isError && Intrinsics.areEqual(this.content, problemInformation.content);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.isError) * 31) + this.content.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProblemInformation(isError=" + this.isError + ", content=" + this.content + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateAvailable(@NotNull TextWithAccessibility textWithAccessibility, @Nullable ProblemInformation problemInformation, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta, @Nullable HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mbpIdText");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "releaseNotes");
            Intrinsics.checkNotNullParameter(mAAssetType, "mbpAsset");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "updateInformation");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.problemInformation = problemInformation;
            this.updateAvailableHeader = textWithAccessibility2;
            this.mbpIdText = textWithAccessibility3;
            this.releaseNotes = textWithAccessibility4;
            this.mbpAsset = mAAssetType;
            this.updateInformation = textWithAccessibility5;
            this.mainCtaText = hawkeyeMbpUpdateCta;
            this.skipCta = hawkeyeMbpUpdateCta2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeMbpUpdateCta getMainCtaText() {
            return this.mainCtaText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetType getMbpAsset() {
            return this.mbpAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getMbpIdText() {
            return this.mbpIdText;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final ProblemInformation getProblemInformation() {
            return this.problemInformation;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getReleaseNotes() {
            return this.releaseNotes;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAvailable)) {
                return false;
            }
            UpdateAvailable updateAvailable = (UpdateAvailable) other;
            return Intrinsics.areEqual(this.screenTitle, updateAvailable.screenTitle) && Intrinsics.areEqual(this.problemInformation, updateAvailable.problemInformation) && Intrinsics.areEqual(this.updateAvailableHeader, updateAvailable.updateAvailableHeader) && Intrinsics.areEqual(this.mbpIdText, updateAvailable.mbpIdText) && Intrinsics.areEqual(this.releaseNotes, updateAvailable.releaseNotes) && Intrinsics.areEqual(this.mbpAsset, updateAvailable.mbpAsset) && Intrinsics.areEqual(this.updateInformation, updateAvailable.updateInformation) && Intrinsics.areEqual(this.mainCtaText, updateAvailable.mainCtaText) && Intrinsics.areEqual(this.skipCta, updateAvailable.skipCta);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final HawkeyeMbpUpdateCta getSkipCta() {
            return this.skipCta;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final TextWithAccessibility getUpdateAvailableHeader() {
            return this.updateAvailableHeader;
        }

        public int hashCode() {
            int iHashCode = this.screenTitle.hashCode() * 31;
            ProblemInformation problemInformation = this.problemInformation;
            int iHashCode2 = (((((((((((((iHashCode + (problemInformation == null ? 0 : problemInformation.hashCode())) * 31) + this.updateAvailableHeader.hashCode()) * 31) + this.mbpIdText.hashCode()) * 31) + this.releaseNotes.hashCode()) * 31) + this.mbpAsset.hashCode()) * 31) + this.updateInformation.hashCode()) * 31) + this.mainCtaText.hashCode()) * 31;
            HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta = this.skipCta;
            return iHashCode2 + (hawkeyeMbpUpdateCta != null ? hawkeyeMbpUpdateCta.hashCode() : 0);
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final TextWithAccessibility getUpdateInformation() {
            return this.updateInformation;
        }

        @NotNull
        public String toString() {
            return "UpdateAvailable(screenTitle=" + this.screenTitle + ", problemInformation=" + this.problemInformation + ", updateAvailableHeader=" + this.updateAvailableHeader + ", mbpIdText=" + this.mbpIdText + ", releaseNotes=" + this.releaseNotes + ", mbpAsset=" + this.mbpAsset + ", updateInformation=" + this.updateInformation + ", mainCtaText=" + this.mainCtaText + ", skipCta=" + this.skipCta + ")";
        }
    }

    /* JADX INFO: renamed from: yv.e$e, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b&\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b-\u0010 R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b1\u00100¨\u00062"}, d2 = {"Lyv/e$e;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lwq/e;", "problemInformation", "updateAvailableHeader", "mbpIdText", "releaseNotes", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "Lyv/c;", "loadingStage", "estimatedTimeText", "Lyv/d;", "mainCtaText", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lyv/c;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyv/d;Lyv/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "h", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lwq/e;", "f", "()Lwq/e;", "j", "e", "g", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "d", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lyv/c;", "b", "()Lyv/c;", "a", "Lyv/d;", "c", "()Lyv/d;", "i", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateInProgress extends e {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility estimatedTimeText;

        @NotNull
        private final HawkeyeLoadingStage loadingStage;

        @NotNull
        private final HawkeyeMbpUpdateCta mainCtaText;

        @NotNull
        private final MAAssetType mbpAsset;

        @NotNull
        private final TextWithAccessibility mbpIdText;

        @Nullable
        private final wq.e problemInformation;

        @NotNull
        private final TextWithAccessibility releaseNotes;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @Nullable
        private final HawkeyeMbpUpdateCta skipCta;

        @NotNull
        private final TextWithAccessibility updateAvailableHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateInProgress(@NotNull TextWithAccessibility textWithAccessibility, @Nullable wq.e eVar, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull MAAssetType mAAssetType, @NotNull HawkeyeLoadingStage hawkeyeLoadingStage, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta, @Nullable HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mbpIdText");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "releaseNotes");
            Intrinsics.checkNotNullParameter(mAAssetType, "mbpAsset");
            Intrinsics.checkNotNullParameter(hawkeyeLoadingStage, "loadingStage");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "estimatedTimeText");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.problemInformation = eVar;
            this.updateAvailableHeader = textWithAccessibility2;
            this.mbpIdText = textWithAccessibility3;
            this.releaseNotes = textWithAccessibility4;
            this.mbpAsset = mAAssetType;
            this.loadingStage = hawkeyeLoadingStage;
            this.estimatedTimeText = textWithAccessibility5;
            this.mainCtaText = hawkeyeMbpUpdateCta;
            this.skipCta = hawkeyeMbpUpdateCta2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getEstimatedTimeText() {
            return this.estimatedTimeText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeLoadingStage getLoadingStage() {
            return this.loadingStage;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeMbpUpdateCta getMainCtaText() {
            return this.mainCtaText;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MAAssetType getMbpAsset() {
            return this.mbpAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getMbpIdText() {
            return this.mbpIdText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateInProgress)) {
                return false;
            }
            UpdateInProgress updateInProgress = (UpdateInProgress) other;
            return Intrinsics.areEqual(this.screenTitle, updateInProgress.screenTitle) && Intrinsics.areEqual(this.problemInformation, updateInProgress.problemInformation) && Intrinsics.areEqual(this.updateAvailableHeader, updateInProgress.updateAvailableHeader) && Intrinsics.areEqual(this.mbpIdText, updateInProgress.mbpIdText) && Intrinsics.areEqual(this.releaseNotes, updateInProgress.releaseNotes) && Intrinsics.areEqual(this.mbpAsset, updateInProgress.mbpAsset) && Intrinsics.areEqual(this.loadingStage, updateInProgress.loadingStage) && Intrinsics.areEqual(this.estimatedTimeText, updateInProgress.estimatedTimeText) && Intrinsics.areEqual(this.mainCtaText, updateInProgress.mainCtaText) && Intrinsics.areEqual(this.skipCta, updateInProgress.skipCta);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final wq.e getProblemInformation() {
            return this.problemInformation;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final TextWithAccessibility getReleaseNotes() {
            return this.releaseNotes;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            int iHashCode = this.screenTitle.hashCode() * 31;
            wq.e eVar = this.problemInformation;
            int iHashCode2 = (((((((((((((((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.updateAvailableHeader.hashCode()) * 31) + this.mbpIdText.hashCode()) * 31) + this.releaseNotes.hashCode()) * 31) + this.mbpAsset.hashCode()) * 31) + this.loadingStage.hashCode()) * 31) + this.estimatedTimeText.hashCode()) * 31) + this.mainCtaText.hashCode()) * 31;
            HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta = this.skipCta;
            return iHashCode2 + (hawkeyeMbpUpdateCta != null ? hawkeyeMbpUpdateCta.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final HawkeyeMbpUpdateCta getSkipCta() {
            return this.skipCta;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final TextWithAccessibility getUpdateAvailableHeader() {
            return this.updateAvailableHeader;
        }

        @NotNull
        public String toString() {
            return "UpdateInProgress(screenTitle=" + this.screenTitle + ", problemInformation=" + this.problemInformation + ", updateAvailableHeader=" + this.updateAvailableHeader + ", mbpIdText=" + this.mbpIdText + ", releaseNotes=" + this.releaseNotes + ", mbpAsset=" + this.mbpAsset + ", loadingStage=" + this.loadingStage + ", estimatedTimeText=" + this.estimatedTimeText + ", mainCtaText=" + this.mainCtaText + ", skipCta=" + this.skipCta + ")";
        }
    }

    /* JADX INFO: renamed from: yv.e$f, reason: from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b&\u0010%¨\u0006'"}, d2 = {"Lyv/e$f;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "bandUpToDateHeader", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "updateCompleteAsset", "Lyv/c;", "loadingStage", "Lyv/d;", "mainCtaText", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lyv/c;Lyv/d;Lyv/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "e", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lyv/c;", "b", "()Lyv/c;", "Lyv/d;", "c", "()Lyv/d;", "getSkipCta", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateSucceeded extends e {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility bandUpToDateHeader;

        @NotNull
        private final HawkeyeLoadingStage loadingStage;

        @NotNull
        private final HawkeyeMbpUpdateCta mainCtaText;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @Nullable
        private final HawkeyeMbpUpdateCta skipCta;

        @NotNull
        private final MAAssetType.MALottieAsset updateCompleteAsset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSucceeded(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType.MALottieAsset mALottieAsset, @NotNull HawkeyeLoadingStage hawkeyeLoadingStage, @NotNull HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta, @Nullable HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "bandUpToDateHeader");
            Intrinsics.checkNotNullParameter(mALottieAsset, "updateCompleteAsset");
            Intrinsics.checkNotNullParameter(hawkeyeLoadingStage, "loadingStage");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.bandUpToDateHeader = textWithAccessibility2;
            this.updateCompleteAsset = mALottieAsset;
            this.loadingStage = hawkeyeLoadingStage;
            this.mainCtaText = hawkeyeMbpUpdateCta;
            this.skipCta = hawkeyeMbpUpdateCta2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getBandUpToDateHeader() {
            return this.bandUpToDateHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeLoadingStage getLoadingStage() {
            return this.loadingStage;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeMbpUpdateCta getMainCtaText() {
            return this.mainCtaText;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final MAAssetType.MALottieAsset getUpdateCompleteAsset() {
            return this.updateCompleteAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateSucceeded)) {
                return false;
            }
            UpdateSucceeded updateSucceeded = (UpdateSucceeded) other;
            return Intrinsics.areEqual(this.screenTitle, updateSucceeded.screenTitle) && Intrinsics.areEqual(this.bandUpToDateHeader, updateSucceeded.bandUpToDateHeader) && Intrinsics.areEqual(this.updateCompleteAsset, updateSucceeded.updateCompleteAsset) && Intrinsics.areEqual(this.loadingStage, updateSucceeded.loadingStage) && Intrinsics.areEqual(this.mainCtaText, updateSucceeded.mainCtaText) && Intrinsics.areEqual(this.skipCta, updateSucceeded.skipCta);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.screenTitle.hashCode() * 31) + this.bandUpToDateHeader.hashCode()) * 31) + this.updateCompleteAsset.hashCode()) * 31) + this.loadingStage.hashCode()) * 31) + this.mainCtaText.hashCode()) * 31;
            HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta = this.skipCta;
            return iHashCode + (hawkeyeMbpUpdateCta == null ? 0 : hawkeyeMbpUpdateCta.hashCode());
        }

        @NotNull
        public String toString() {
            return "UpdateSucceeded(screenTitle=" + this.screenTitle + ", bandUpToDateHeader=" + this.bandUpToDateHeader + ", updateCompleteAsset=" + this.updateCompleteAsset + ", loadingStage=" + this.loadingStage + ", mainCtaText=" + this.mainCtaText + ", skipCta=" + this.skipCta + ")";
        }
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private e() {
    }
}
