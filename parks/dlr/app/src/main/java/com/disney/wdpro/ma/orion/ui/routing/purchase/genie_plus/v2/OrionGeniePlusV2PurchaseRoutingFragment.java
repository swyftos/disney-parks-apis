package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.MALoaderTextStyleConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.common.OrionLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.screen.BlankScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenConfig;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.OrionGenieIntroAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseRoutingModule;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusV2PurchaseRoutingFragmentNavData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001b\u0010S\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006V²\u0006\u000e\u0010U\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;", "state", "", "HandleStates", "(Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;Ln1/m;I)V", "startFlow", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "snowballHeader", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeader", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeader", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getPixelDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setPixelDimensionTransformer", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetRendererFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRendererFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "somethingWentWrongDebugHelper", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "getSomethingWentWrongDebugHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "setSomethingWentWrongDebugHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "getAnalyticsHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "setAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel;", "viewModel", "Companion", "uiStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2PurchaseRoutingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PurchaseRoutingFragment.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingFragment\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 7 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,163:1\n113#2:164\n1282#3,6:165\n1282#3,6:171\n9#4,4:177\n1#5:181\n10#6,3:182\n13#6:186\n10#7:185\n85#8:187\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2PurchaseRoutingFragment.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingFragment\n*L\n107#1:164\n131#1:165,6\n136#1:171,6\n149#1:177,4\n72#1:182,3\n72#1:186\n72#1:185\n93#1:187\n*E\n"})
public final class OrionGeniePlusV2PurchaseRoutingFragment extends OrionFragment {

    @NotNull
    private static final String ARG_ELIGIBILITY_CONFIG = "ARG_ELIGIBILITY_CONFIG";

    @Inject
    public OrionGenieIntroAnalyticsHelper analyticsHelper;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;

    @Inject
    public MADefaultImageLoader imageLoader;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    @Inject
    public MAHeaderHelper snowballHeader;

    @Inject
    public SomethingWentWrongDebugHelper somethingWentWrongDebugHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.b
        public final Object invoke() {
            return OrionGeniePlusV2PurchaseRoutingFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingFragment$Companion;", "", "<init>", "()V", OrionGeniePlusV2PurchaseRoutingFragment.ARG_ELIGIBILITY_CONFIG, "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusV2PurchaseRoutingFragmentNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionGeniePlusV2PurchaseRoutingFragment createNewInstance(@NotNull OrionGeniePlusV2PurchaseRoutingFragmentNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment = new OrionGeniePlusV2PurchaseRoutingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionGeniePlusV2PurchaseRoutingFragment.ARG_ELIGIBILITY_CONFIG, config);
            orionGeniePlusV2PurchaseRoutingFragment.setArguments(bundle);
            return orionGeniePlusV2PurchaseRoutingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void HandleStates(final OrionGeniePlusV2PurchaseRoutingViewModel.UIState uIState, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-2079446609);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(uIState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(this) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-2079446609, i2, -1, "com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingFragment.HandleStates (OrionGeniePlusV2PurchaseRoutingFragment.kt:100)");
            }
            if (uIState instanceof OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Loading) {
                mVarA.s(1814447770);
                OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Loading loading = (OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Loading) uIState;
                OrionLoaderComposableKt.OrionLoaderComposable(p2.r(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, h.h(100), 0.0f, 0.0f, 13, (Object) null), new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), TextWithAccessibility.Companion.toAccessibilityText(loading.getLoaderConfig().getMessage(), loading.getLoaderConfig().getMessage()), (MALoaderTextStyleConfiguration) null, mVarA, 6, 8);
                mVarA.q();
            } else if (Intrinsics.areEqual(uIState, OrionGeniePlusV2PurchaseRoutingViewModel.UIState.DismissLoader.INSTANCE)) {
                mVarA.s(1814933788);
                BlankScreenComposableKt.BlankScreenComposable(mVarA, 0);
                mVarA.q();
            } else if (uIState instanceof OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Failure) {
                mVarA.s(1815046628);
                getSnowballHeader().setTitle(new TextWithAccessibility("Purchase Genie+", (String) null, 2, (DefaultConstructorMarker) null));
                OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Failure failure = (OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Failure) uIState;
                getAnalyticsHelper$orion_ui_release().trackStateSomethingWentWrongScreenLoad(failure.getContent().getTitle().getText(), failure.getContent().getDescription().getText(), failure.getContent().getLink().getText());
                OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig = new OrionSomethingWentWrongScreenConfig(failure.getContent().getTitle(), failure.getContent().getDescription(), failure.getContent().getLink(), (MAAssetType) null, 8, (DefaultConstructorMarker) null);
                boolean zP = mVarA.P(this) | ((i2 & 14) == 4);
                Object objN = mVarA.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.c
                        public final Object invoke() {
                            return OrionGeniePlusV2PurchaseRoutingFragment.HandleStates$lambda$0$0(this.a, uIState);
                        }
                    };
                    mVarA.G(objN);
                }
                Function0 function0 = (Function0) objN;
                boolean zP2 = mVarA.P(this);
                Object objN2 = mVarA.N();
                if (zP2 || objN2 == m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.d
                        public final Object invoke() {
                            return OrionGeniePlusV2PurchaseRoutingFragment.HandleStates$lambda$1$0(this.a);
                        }
                    };
                    mVarA.G(objN2);
                }
                OrionSomethingWentWrongScreenComposableKt.OrionSomethingWentWrongScreenComposable((androidx.compose.ui.e) null, orionSomethingWentWrongScreenConfig, function0, (Function0) objN2, mVarA, OrionSomethingWentWrongScreenConfig.$stable << 3, 1);
                mVarA.q();
            } else {
                if (uIState != null) {
                    mVarA.s(-1188395336);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1816100938);
                getSnowballHeader().setTitle(new TextWithAccessibility("Purchase Genie+", (String) null, 2, (DefaultConstructorMarker) null));
                BlankScreenComposableKt.BlankScreenComposable(mVarA, 0);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGeniePlusV2PurchaseRoutingFragment.HandleStates$lambda$2(this.a, uIState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleStates$lambda$0$0(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, OrionGeniePlusV2PurchaseRoutingViewModel.UIState uIState) {
        orionGeniePlusV2PurchaseRoutingFragment.getSomethingWentWrongDebugHelper$orion_ui_release().log(new SomethingWentWrongDebugHelper.DebugInfo(((OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Failure) uIState).getThrowable()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleStates$lambda$1$0(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment) {
        orionGeniePlusV2PurchaseRoutingFragment.getAnalyticsHelper$orion_ui_release().trackActionSomethingWentWrongReload();
        orionGeniePlusV2PurchaseRoutingFragment.startFlow();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit HandleStates$lambda$2(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, OrionGeniePlusV2PurchaseRoutingViewModel.UIState uIState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        orionGeniePlusV2PurchaseRoutingFragment.HandleStates(uIState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private final OrionGeniePlusV2PurchaseRoutingViewModel getViewModel() {
        return (OrionGeniePlusV2PurchaseRoutingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$0(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(897789072, i, -1, "com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingFragment.onCreateView.<anonymous> (OrionGeniePlusV2PurchaseRoutingFragment.kt:92)");
            }
            OrionGeniePlusV2PurchaseRoutingViewModel.UIState uIStateOnCreateView$lambda$0$0 = onCreateView$lambda$0$0(ExtensionsKt.collectAsStateLifecycleAware(orionGeniePlusV2PurchaseRoutingFragment.getViewModel().getState(), null, mVar, 0, 1));
            if (uIStateOnCreateView$lambda$0$0 == null) {
                mVar.s(1272998029);
            } else {
                mVar.s(1272998030);
                orionGeniePlusV2PurchaseRoutingFragment.HandleStates(uIStateOnCreateView$lambda$0$0, mVar, 0);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final OrionGeniePlusV2PurchaseRoutingViewModel.UIState onCreateView$lambda$0$0(v4<? extends OrionGeniePlusV2PurchaseRoutingViewModel.UIState> v4Var) {
        return (OrionGeniePlusV2PurchaseRoutingViewModel.UIState) v4Var.getValue();
    }

    private final void startFlow() {
        Parcelable parcelable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_ELIGIBILITY_CONFIG, OrionGeniePlusV2PurchaseRoutingFragmentNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_ELIGIBILITY_CONFIG);
                if (!(parcelable2 instanceof OrionGeniePlusV2PurchaseRoutingFragmentNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) parcelable2;
            }
            OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) parcelable;
            if (orionGeniePlusV2PurchaseRoutingFragmentNavData != null) {
                getViewModel().initFlow(orionGeniePlusV2PurchaseRoutingFragmentNavData);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseRoutingViewModel viewModel_delegate$lambda$0(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment) {
        return (OrionGeniePlusV2PurchaseRoutingViewModel) v1.d(orionGeniePlusV2PurchaseRoutingFragment, orionGeniePlusV2PurchaseRoutingFragment.getViewModelFactory()).a(OrionGeniePlusV2PurchaseRoutingViewModel.class);
    }

    @NotNull
    public final OrionGenieIntroAnalyticsHelper getAnalyticsHelper$orion_ui_release() {
        OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper = this.analyticsHelper;
        if (orionGenieIntroAnalyticsHelper != null) {
            return orionGenieIntroAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getAssetRendererFactory$orion_ui_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.assetRendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetRendererFactory");
        return null;
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MAPeptasiaHexToPeptasiaIconMapper getPeptasiaIconMapper() {
        MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper = this.peptasiaIconMapper;
        if (mAPeptasiaHexToPeptasiaIconMapper != null) {
            return mAPeptasiaHexToPeptasiaIconMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peptasiaIconMapper");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getPixelDimensionTransformer() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.pixelDimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pixelDimensionTransformer");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getSnowballHeader() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeader;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @NotNull
    public final SomethingWentWrongDebugHelper getSomethingWentWrongDebugHelper$orion_ui_release() {
        SomethingWentWrongDebugHelper somethingWentWrongDebugHelper = this.somethingWentWrongDebugHelper;
        if (somethingWentWrongDebugHelper != null) {
            return somethingWentWrongDebugHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("somethingWentWrongDebugHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OrionGeniePlusV2PurchaseActivitySubcomponentProvider orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider");
        orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity.getGeniePlusPurchaseActivitySubComponent().getGeniePlusV2PurchaseRoutingSubcomponentBuilder().geniePlusPurchaseRoutingModule(new OrionGeniePlusV2PurchaseRoutingModule(this)).build().inject(this);
        startFlow();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getSnowballHeader().setTitle(new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null));
        return MAFragmentComposeExtensionsKt.setContent(this, v.c(897789072, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.a
            public final Object invoke(Object obj, Object obj2) {
                return OrionGeniePlusV2PurchaseRoutingFragment.onCreateView$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public final void setAnalyticsHelper$orion_ui_release(@NotNull OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGenieIntroAnalyticsHelper, "<set-?>");
        this.analyticsHelper = orionGenieIntroAnalyticsHelper;
    }

    public final void setAssetRendererFactory$orion_ui_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setImageLoader(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setPeptasiaIconMapper(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setPixelDimensionTransformer(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public final void setSnowballHeader(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeader = mAHeaderHelper;
    }

    public final void setSomethingWentWrongDebugHelper$orion_ui_release(@NotNull SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        Intrinsics.checkNotNullParameter(somethingWentWrongDebugHelper, "<set-?>");
        this.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
