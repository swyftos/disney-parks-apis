package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailBannerState;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import j3.g3;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "<init>", "()V", "Lj3/g3;", "getBannerTitleTextStyle", "()Lj3/g3;", "getBannerMessageTextStyle", "input", "getUIStateFor", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "ReviewDetailErrorBannerInput", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewDetailErrorBannerStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewDetailErrorBannerStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,109:1\n113#2:110\n113#2:111\n113#2:112\n113#2:113\n*S KotlinDebug\n*F\n+ 1 ReviewDetailErrorBannerStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory\n*L\n51#1:110\n57#1:111\n69#1:112\n75#1:113\n*E\n"})
public final class ReviewDetailErrorBannerStateFactory implements OrionUIStateFactory<ReviewDetailErrorBannerInput, ReviewDetailBannerState> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput;", "", "<init>", "()V", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "getContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", OrionCommonAnalyticsConstants.VALUE_BANNER, "InteractiveBanner", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput$Banner;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput$InteractiveBanner;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ReviewDetailErrorBannerInput {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput$Banner;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Banner extends ReviewDetailErrorBannerInput {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrorBannerScreenContent content;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Banner(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent, "content");
                this.screenTitle = textWithAccessibility;
                this.content = orionErrorBannerScreenContent;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput
            @NotNull
            public OrionErrorBannerScreenContent getContent() {
                return this.content;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput
            @NotNull
            public TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }
        }

        public /* synthetic */ ReviewDetailErrorBannerInput(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract OrionErrorBannerScreenContent getContent();

        @NotNull
        public abstract TextWithAccessibility getScreenTitle();

        private ReviewDetailErrorBannerInput() {
        }

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput$InteractiveBanner;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory$ReviewDetailErrorBannerInput;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "onClose", "Lkotlin/Function0;", "", "onRetry", "screenContentInteractive", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "getOnRetry", "getScreenContentInteractive", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InteractiveBanner extends ReviewDetailErrorBannerInput {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrorBannerScreenContent content;

            @Nullable
            private final Function0<Unit> onClose;

            @Nullable
            private final Function0<Unit> onRetry;
            private final boolean screenContentInteractive;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InteractiveBanner(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent, "content");
                this.screenTitle = textWithAccessibility;
                this.content = orionErrorBannerScreenContent;
                this.onClose = function0;
                this.onRetry = function1;
                this.screenContentInteractive = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InteractiveBanner copy$default(InteractiveBanner interactiveBanner, TextWithAccessibility textWithAccessibility, OrionErrorBannerScreenContent orionErrorBannerScreenContent, Function0 function0, Function0 function1, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = interactiveBanner.screenTitle;
                }
                if ((i & 2) != 0) {
                    orionErrorBannerScreenContent = interactiveBanner.content;
                }
                if ((i & 4) != 0) {
                    function0 = interactiveBanner.onClose;
                }
                if ((i & 8) != 0) {
                    function1 = interactiveBanner.onRetry;
                }
                if ((i & 16) != 0) {
                    z = interactiveBanner.screenContentInteractive;
                }
                boolean z2 = z;
                Function0 function2 = function0;
                return interactiveBanner.copy(textWithAccessibility, orionErrorBannerScreenContent, function2, function1, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionErrorBannerScreenContent getContent() {
                return this.content;
            }

            @Nullable
            public final Function0<Unit> component3() {
                return this.onClose;
            }

            @Nullable
            public final Function0<Unit> component4() {
                return this.onRetry;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getScreenContentInteractive() {
                return this.screenContentInteractive;
            }

            @NotNull
            public final InteractiveBanner copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionErrorBannerScreenContent content, @Nullable Function0<Unit> onClose, @Nullable Function0<Unit> onRetry, boolean screenContentInteractive) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(content, "content");
                return new InteractiveBanner(screenTitle, content, onClose, onRetry, screenContentInteractive);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InteractiveBanner)) {
                    return false;
                }
                InteractiveBanner interactiveBanner = (InteractiveBanner) other;
                return Intrinsics.areEqual(this.screenTitle, interactiveBanner.screenTitle) && Intrinsics.areEqual(this.content, interactiveBanner.content) && Intrinsics.areEqual(this.onClose, interactiveBanner.onClose) && Intrinsics.areEqual(this.onRetry, interactiveBanner.onRetry) && this.screenContentInteractive == interactiveBanner.screenContentInteractive;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput
            @NotNull
            public OrionErrorBannerScreenContent getContent() {
                return this.content;
            }

            @Nullable
            public final Function0<Unit> getOnClose() {
                return this.onClose;
            }

            @Nullable
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            public final boolean getScreenContentInteractive() {
                return this.screenContentInteractive;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput
            @NotNull
            public TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                int iHashCode = ((this.screenTitle.hashCode() * 31) + this.content.hashCode()) * 31;
                Function0<Unit> function0 = this.onClose;
                int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
                Function0<Unit> function1 = this.onRetry;
                return ((iHashCode2 + (function1 != null ? function1.hashCode() : 0)) * 31) + Boolean.hashCode(this.screenContentInteractive);
            }

            @NotNull
            public String toString() {
                return "InteractiveBanner(screenTitle=" + this.screenTitle + ", content=" + this.content + ", onClose=" + this.onClose + ", onRetry=" + this.onRetry + ", screenContentInteractive=" + this.screenContentInteractive + ")";
            }

            public /* synthetic */ InteractiveBanner(TextWithAccessibility textWithAccessibility, OrionErrorBannerScreenContent orionErrorBannerScreenContent, Function0 function0, Function0 function1, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility, orionErrorBannerScreenContent, function0, function1, (i & 16) != 0 ? false : z);
            }
        }
    }

    @Inject
    public ReviewDetailErrorBannerStateFactory() {
    }

    private final g3 getBannerMessageTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }

    private final g3 getBannerTitleTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory
    @NotNull
    public ReviewDetailBannerState getUIStateFor(@NotNull ReviewDetailErrorBannerInput input) throws NoWhenBranchMatchedException {
        MABannerConfig.BannerMessage bannerMessageWithCloseORRetry;
        Intrinsics.checkNotNullParameter(input, "input");
        if (input instanceof ReviewDetailErrorBannerInput.Banner) {
            ReviewDetailErrorBannerInput.Banner banner = (ReviewDetailErrorBannerInput.Banner) input;
            TextWithAccessibility title = banner.getContent().getTitle();
            g3 bannerTitleTextStyle = getBannerTitleTextStyle();
            j.a aVar = j.b;
            bannerMessageWithCloseORRetry = new MABannerConfig.BannerMessage(new MATextStyleConfig(title, aVar.f(), bannerTitleTextStyle, new MAPadding(0.0f, h.h(4), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new MATextStyleConfig(banner.getContent().getMessage(), aVar.f(), getBannerMessageTextStyle(), new MAPadding(0.0f, h.h(34), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new Visibility(true), false, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, 8, (DefaultConstructorMarker) null);
        } else {
            if (!(input instanceof ReviewDetailErrorBannerInput.InteractiveBanner)) {
                throw new NoWhenBranchMatchedException();
            }
            ReviewDetailErrorBannerInput.InteractiveBanner interactiveBanner = (ReviewDetailErrorBannerInput.InteractiveBanner) input;
            TextWithAccessibility title2 = interactiveBanner.getContent().getTitle();
            g3 bannerTitleTextStyle2 = getBannerTitleTextStyle();
            j.a aVar2 = j.b;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(title2, aVar2.f(), bannerTitleTextStyle2, new MAPadding(0.0f, h.h(4), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(interactiveBanner.getContent().getMessage(), aVar2.f(), getBannerMessageTextStyle(), new MAPadding(0.0f, h.h(34), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            Visibility visibility = new Visibility(true);
            Function0<Unit> onClose = interactiveBanner.getOnClose();
            if (onClose == null) {
                onClose = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            bannerMessageWithCloseORRetry = new MABannerConfig.BannerMessageWithCloseORRetry(mATextStyleConfig, mATextStyleConfig2, visibility, interactiveBanner.getScreenContentInteractive(), onClose, interactiveBanner.getOnRetry(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.c
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
        }
        return new ReviewDetailBannerState.InteractiveBanner(bannerMessageWithCloseORRetry);
    }
}
