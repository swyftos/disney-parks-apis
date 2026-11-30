package com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerState;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerStateKt;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterViewModel;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import j3.g3;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\u001b\b\u0007\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0018\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory$ChangePartyErrorBannerInput;", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "cmsDynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getUIStateFor", "input", "ChangePartyErrorBannerInput", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionConfirmPartyBannerStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyBannerStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,58:1\n113#2:59\n113#2:60\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyBannerStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory\n*L\n41#1:59\n47#1:60\n*E\n"})
public final class OrionConfirmPartyBannerStateFactory implements OrionUIStateFactory<ChangePartyErrorBannerInput, BannerState> {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @Inject
    public OrionConfirmPartyBannerStateFactory(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        this.cmsDynamicData = magicAccessDynamicData;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory$ChangePartyErrorBannerInput;", "", "InteractiveBannerInput", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory$ChangePartyErrorBannerInput$InteractiveBannerInput;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ChangePartyErrorBannerInput {

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory$ChangePartyErrorBannerInput$InteractiveBannerInput;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyBannerStateFactory$ChangePartyErrorBannerInput;", "onClose", "Lkotlin/Function0;", "", "onRetry", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "getOnRetry", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InteractiveBannerInput implements ChangePartyErrorBannerInput {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> onClose;

            @Nullable
            private final Function0<Unit> onRetry;

            public InteractiveBannerInput(@NotNull Function0<Unit> function0, @Nullable Function0<Unit> function1) {
                Intrinsics.checkNotNullParameter(function0, "onClose");
                this.onClose = function0;
                this.onRetry = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InteractiveBannerInput copy$default(InteractiveBannerInput interactiveBannerInput, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = interactiveBannerInput.onClose;
                }
                if ((i & 2) != 0) {
                    function1 = interactiveBannerInput.onRetry;
                }
                return interactiveBannerInput.copy(function0, function1);
            }

            @NotNull
            public final Function0<Unit> component1() {
                return this.onClose;
            }

            @Nullable
            public final Function0<Unit> component2() {
                return this.onRetry;
            }

            @NotNull
            public final InteractiveBannerInput copy(@NotNull Function0<Unit> onClose, @Nullable Function0<Unit> onRetry) {
                Intrinsics.checkNotNullParameter(onClose, "onClose");
                return new InteractiveBannerInput(onClose, onRetry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InteractiveBannerInput)) {
                    return false;
                }
                InteractiveBannerInput interactiveBannerInput = (InteractiveBannerInput) other;
                return Intrinsics.areEqual(this.onClose, interactiveBannerInput.onClose) && Intrinsics.areEqual(this.onRetry, interactiveBannerInput.onRetry);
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
                int iHashCode = this.onClose.hashCode() * 31;
                Function0<Unit> function0 = this.onRetry;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            @NotNull
            public String toString() {
                return "InteractiveBannerInput(onClose=" + this.onClose + ", onRetry=" + this.onRetry + ")";
            }

            public /* synthetic */ InteractiveBannerInput(Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(function0, (i & 2) != 0 ? null : function1);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory
    @NotNull
    public BannerState getUIStateFor(@NotNull ChangePartyErrorBannerInput input) throws NoWhenBranchMatchedException {
        String loadingScreenErrorTitle;
        String loadingScreenErrorMessage;
        CommonContent.CommonErrorBanners errorBanners;
        CommonContent.CommonErrorBanners errorBanners2;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        CommonContent common = orionCMSDocument != null ? orionCMSDocument.getCommon() : null;
        if (common == null || (errorBanners2 = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners2.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = OrionPamBWGSRouterViewModel.FALLBACK_ERROR_MESSAGE;
        }
        if (common == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorMessage = errorBanners.getLoadingScreenErrorMessage()) == null) {
            loadingScreenErrorMessage = "We’re unable to process your selections. Please try again.";
        }
        if (!(input instanceof ChangePartyErrorBannerInput.InteractiveBannerInput)) {
            throw new NoWhenBranchMatchedException();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(loadingScreenErrorTitle, loadingScreenErrorTitle);
        g3 bannerTitleTextStyle = BannerStateKt.getBannerTitleTextStyle();
        j.a aVar = j.b;
        ChangePartyErrorBannerInput.InteractiveBannerInput interactiveBannerInput = (ChangePartyErrorBannerInput.InteractiveBannerInput) input;
        return new BannerState.InteractiveBanner(new MABannerConfig.BannerMessageWithCloseORRetry(new MATextStyleConfig(accessibilityText, aVar.f(), bannerTitleTextStyle, new MAPadding(0.0f, h.h(4), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText(loadingScreenErrorMessage, loadingScreenErrorMessage), aVar.f(), BannerStateKt.getBannerMessageTextStyle(), new MAPadding(0.0f, h.h(34), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new Visibility(true), false, interactiveBannerInput.getOnClose(), interactiveBannerInput.getOnRetry(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, 8, (DefaultConstructorMarker) null));
    }
}
