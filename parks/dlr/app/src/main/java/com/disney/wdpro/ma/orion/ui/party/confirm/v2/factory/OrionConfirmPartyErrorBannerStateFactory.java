package com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerStateKt;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyBannerState;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterViewModel;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput;", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyBannerState;", "<init>", "()V", "Lj3/g3;", "getBannerMessageTextStyle", "()Lj3/g3;", "input", "getUIStateFor", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput;)Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyBannerState;", "ChangePartyErrorBannerInput", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionConfirmPartyErrorBannerStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyErrorBannerStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,98:1\n113#2:99\n113#2:100\n113#2:101\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyErrorBannerStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory\n*L\n50#1:99\n66#1:100\n75#1:101\n*E\n"})
public final class OrionConfirmPartyErrorBannerStateFactory implements OrionUIStateFactory<ChangePartyErrorBannerInput, MAModifyYourPartyBannerState> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput;", "", "<init>", "()V", "BannerWithCloseCta", "ChangePartyServiceErrorBannerInput", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput$BannerWithCloseCta;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput$ChangePartyServiceErrorBannerInput;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChangePartyErrorBannerInput {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput$BannerWithCloseCta;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "onClose", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BannerWithCloseCta extends ChangePartyErrorBannerInput {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility message;

            @Nullable
            private final Function0<Unit> onClose;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BannerWithCloseCta(@NotNull TextWithAccessibility textWithAccessibility, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.message = textWithAccessibility;
                this.onClose = function0;
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @Nullable
            public final Function0<Unit> getOnClose() {
                return this.onClose;
            }
        }

        public /* synthetic */ ChangePartyErrorBannerInput(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ChangePartyErrorBannerInput() {
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput$ChangePartyServiceErrorBannerInput;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory$ChangePartyErrorBannerInput;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "onClose", "Lkotlin/Function0;", "", "onRetry", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "getOnRetry", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ChangePartyServiceErrorBannerInput extends ChangePartyErrorBannerInput {
            public static final int $stable = 8;

            @Nullable
            private final OrionGeniePlusV2PartySelectionScreenContent content;

            @NotNull
            private final Function0<Unit> onClose;

            @Nullable
            private final Function0<Unit> onRetry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangePartyServiceErrorBannerInput(@Nullable OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, @NotNull Function0<Unit> function0, @Nullable Function0<Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(function0, "onClose");
                this.content = orionGeniePlusV2PartySelectionScreenContent;
                this.onClose = function0;
                this.onRetry = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ChangePartyServiceErrorBannerInput copy$default(ChangePartyServiceErrorBannerInput changePartyServiceErrorBannerInput, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGeniePlusV2PartySelectionScreenContent = changePartyServiceErrorBannerInput.content;
                }
                if ((i & 2) != 0) {
                    function0 = changePartyServiceErrorBannerInput.onClose;
                }
                if ((i & 4) != 0) {
                    function1 = changePartyServiceErrorBannerInput.onRetry;
                }
                return changePartyServiceErrorBannerInput.copy(orionGeniePlusV2PartySelectionScreenContent, function0, function1);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGeniePlusV2PartySelectionScreenContent getContent() {
                return this.content;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.onClose;
            }

            @Nullable
            public final Function0<Unit> component3() {
                return this.onRetry;
            }

            @NotNull
            public final ChangePartyServiceErrorBannerInput copy(@Nullable OrionGeniePlusV2PartySelectionScreenContent content, @NotNull Function0<Unit> onClose, @Nullable Function0<Unit> onRetry) {
                Intrinsics.checkNotNullParameter(onClose, "onClose");
                return new ChangePartyServiceErrorBannerInput(content, onClose, onRetry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ChangePartyServiceErrorBannerInput)) {
                    return false;
                }
                ChangePartyServiceErrorBannerInput changePartyServiceErrorBannerInput = (ChangePartyServiceErrorBannerInput) other;
                return Intrinsics.areEqual(this.content, changePartyServiceErrorBannerInput.content) && Intrinsics.areEqual(this.onClose, changePartyServiceErrorBannerInput.onClose) && Intrinsics.areEqual(this.onRetry, changePartyServiceErrorBannerInput.onRetry);
            }

            @Nullable
            public final OrionGeniePlusV2PartySelectionScreenContent getContent() {
                return this.content;
            }

            @NotNull
            public final Function0<Unit> getOnClose() {
                return this.onClose;
            }

            @Nullable
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            public int hashCode() {
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = this.content;
                int iHashCode = (((orionGeniePlusV2PartySelectionScreenContent == null ? 0 : orionGeniePlusV2PartySelectionScreenContent.hashCode()) * 31) + this.onClose.hashCode()) * 31;
                Function0<Unit> function0 = this.onRetry;
                return iHashCode + (function0 != null ? function0.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ChangePartyServiceErrorBannerInput(content=" + this.content + ", onClose=" + this.onClose + ", onRetry=" + this.onRetry + ")";
            }

            public /* synthetic */ ChangePartyServiceErrorBannerInput(OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionGeniePlusV2PartySelectionScreenContent, function0, (i & 4) != 0 ? null : function1);
            }
        }
    }

    @Inject
    public OrionConfirmPartyErrorBannerStateFactory() {
    }

    private final g3 getBannerMessageTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory
    @NotNull
    public MAModifyYourPartyBannerState getUIStateFor(@NotNull ChangePartyErrorBannerInput input) throws NoWhenBranchMatchedException {
        MABannerConfig.BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry;
        TextWithAccessibility accessibilityText;
        TextWithAccessibility accessibilityText2;
        OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent errorBanners;
        OrionErrorBannerScreenContent serviceError;
        OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent errorBanners2;
        OrionErrorBannerScreenContent serviceError2;
        Intrinsics.checkNotNullParameter(input, "input");
        if (input instanceof ChangePartyErrorBannerInput.BannerWithCloseCta) {
            ChangePartyErrorBannerInput.BannerWithCloseCta bannerWithCloseCta = (ChangePartyErrorBannerInput.BannerWithCloseCta) input;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(bannerWithCloseCta.getMessage(), j.b.f(), getBannerMessageTextStyle(), new MAPadding(0.0f, h.h(16), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            Visibility visibility = new Visibility(true);
            Function0<Unit> onClose = bannerWithCloseCta.getOnClose();
            if (onClose == null) {
                onClose = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            bannerMessageWithCloseORRetry = new MABannerConfig.BannerMessageWithCloseORRetry((MATextStyleConfig) null, mATextStyleConfig, visibility, false, onClose, (Function0) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.c
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, 41, (DefaultConstructorMarker) null);
        } else {
            if (!(input instanceof ChangePartyErrorBannerInput.ChangePartyServiceErrorBannerInput)) {
                throw new NoWhenBranchMatchedException();
            }
            ChangePartyErrorBannerInput.ChangePartyServiceErrorBannerInput changePartyServiceErrorBannerInput = (ChangePartyErrorBannerInput.ChangePartyServiceErrorBannerInput) input;
            OrionGeniePlusV2PartySelectionScreenContent content = changePartyServiceErrorBannerInput.getContent();
            if (content == null || (errorBanners2 = content.getErrorBanners()) == null || (serviceError2 = errorBanners2.getServiceError()) == null || (accessibilityText = serviceError2.getTitle()) == null) {
                accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(OrionPamBWGSRouterViewModel.FALLBACK_ERROR_MESSAGE, OrionPamBWGSRouterViewModel.FALLBACK_ERROR_MESSAGE);
            }
            TextWithAccessibility textWithAccessibility = accessibilityText;
            g3 bannerTitleTextStyle = BannerStateKt.getBannerTitleTextStyle();
            j.a aVar = j.b;
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(textWithAccessibility, aVar.f(), bannerTitleTextStyle, new MAPadding(0.0f, h.h(4), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            OrionGeniePlusV2PartySelectionScreenContent content2 = changePartyServiceErrorBannerInput.getContent();
            if (content2 == null || (errorBanners = content2.getErrorBanners()) == null || (serviceError = errorBanners.getServiceError()) == null || (accessibilityText2 = serviceError.getMessage()) == null) {
                accessibilityText2 = TextWithAccessibility.Companion.toAccessibilityText("We’re unable to process your selections. Please try again.", "We’re unable to process your selections. Please try again.");
            }
            bannerMessageWithCloseORRetry = new MABannerConfig.BannerMessageWithCloseORRetry(mATextStyleConfig2, new MATextStyleConfig(accessibilityText2, aVar.f(), BannerStateKt.getBannerMessageTextStyle(), new MAPadding(0.0f, h.h(34), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new Visibility(true), false, changePartyServiceErrorBannerInput.getOnClose(), changePartyServiceErrorBannerInput.getOnRetry(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, 8, (DefaultConstructorMarker) null);
        }
        return new MAModifyYourPartyBannerState.BannerWithDismiss(bannerMessageWithCloseORRetry);
    }
}
