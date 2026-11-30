package com.disney.wdpro.ma.orion.ui.genie_intro.v2;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.i3;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.screen.BlankScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenConfig;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithDateModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithDateSelectionScreenStateComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateModel;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailableDates;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.OrionGenieIntroAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.di.OrionGeniePlusV2IntroModule;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseSharedViewModel;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADrawableSpecButtonDelegateAdapter;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0002^]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001b\u0010W\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010[¨\u0006a²\u0006\f\u0010`\u001a\u00020_8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "startFlow", "initDependencyInjection", "Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "getSomethingWentWrongConfig", "(Ln1/m;I)Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader$orion_ui_release", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader$orion_ui_release", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper$orion_ui_release", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper$orion_ui_release", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "snowballHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeaderHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeaderHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter;", "maDrawableSpecButtonDelegateAdapter", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter;", "getMaDrawableSpecButtonDelegateAdapter$orion_ui_release", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter;", "setMaDrawableSpecButtonDelegateAdapter$orion_ui_release", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "somethingWentWrongDebugHelper", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "getSomethingWentWrongDebugHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "setSomethingWentWrongDebugHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "getAnalyticsHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "setAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "sharedViewModel$delegate", "getSharedViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "sharedViewModel", "Companion", "GenieIntroV2WithDateSelectionConfig", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "uiStateObserver", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2IntroFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2IntroFragment.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,262:1\n9#2,4:263\n10#3,3:267\n13#3:271\n10#4:270\n1282#5,6:272\n1282#5,6:278\n1282#5,6:284\n1282#5,6:290\n85#6:296\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2IntroFragment.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment\n*L\n96#1:263,4\n88#1:267,3\n88#1:271\n88#1:270\n169#1:272,6\n172#1:278,6\n190#1:284,6\n195#1:290,6\n133#1:296\n*E\n"})
public final class OrionGeniePlusV2IntroFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String ARG_GENIE_INTRO_CONFIG = "ARG_GENIE_INTRO_CONFIG";
    public Trace _nr_trace;

    @Inject
    public OrionGenieIntroAnalyticsHelper analyticsHelper;

    @Inject
    public o crashHelper;

    @Inject
    public MADefaultImageLoader imageLoader;

    @Inject
    public MADrawableSpecButtonDelegateAdapter maDrawableSpecButtonDelegateAdapter;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public MAHeaderHelper snowballHeaderHelper;

    @Inject
    public SomethingWentWrongDebugHelper somethingWentWrongDebugHelper;

    @Inject
    public MAViewModelFactory<OrionGeniePlusV2IntroViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.f
        public final Object invoke() {
            return OrionGeniePlusV2IntroFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.g
        public final Object invoke() {
            return OrionGeniePlusV2IntroFragment.sharedViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$Companion;", "", "<init>", "()V", OrionGeniePlusV2IntroFragment.ARG_GENIE_INTRO_CONFIG, "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionGeniePlusV2IntroFragment createNewInstance(@NotNull GenieIntroV2WithDateSelectionConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment = new OrionGeniePlusV2IntroFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionGeniePlusV2IntroFragment.ARG_GENIE_INTRO_CONFIG, config);
            orionGeniePlusV2IntroFragment.setArguments(bundle);
            return orionGeniePlusV2IntroFragment;
        }

        private Companion() {
        }
    }

    private final OrionGeniePlusV2PurchaseSharedViewModel getSharedViewModel() {
        return (OrionGeniePlusV2PurchaseSharedViewModel) this.sharedViewModel.getValue();
    }

    private final OrionSomethingWentWrongScreenConfig getSomethingWentWrongConfig(m mVar, int i) {
        if (w.P()) {
            w.Y(-62177296, i, -1, "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroFragment.getSomethingWentWrongConfig (OrionGeniePlusV2IntroFragment.kt:221)");
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig = new OrionSomethingWentWrongScreenConfig(companion.toAccessibilityText(getResources().getString(R.string.orion_purchase_genie_plus_content_error_title), getResources().getString(R.string.orion_purchase_genie_plus_content_error_title_accessibility)), companion.toAccessibilityText(getResources().getString(R.string.orion_purchase_genie_plus_content_error_description), getResources().getString(R.string.orion_purchase_genie_plus_content_error_description_accessibility)), companion.toAccessibilityText(getResources().getString(R.string.orion_purchase_genie_plus_content_error_link), getResources().getString(R.string.orion_purchase_genie_plus_content_error_link_accessibility)), (MAAssetType) null, 8, (DefaultConstructorMarker) null);
        if (w.P()) {
            w.X();
        }
        return orionSomethingWentWrongScreenConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionGeniePlusV2IntroViewModel getViewModel() {
        return (OrionGeniePlusV2IntroViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionGeniePlusV2PurchaseActivitySubcomponentProvider orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider");
        orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity.getGeniePlusPurchaseActivitySubComponent().getGeniePlusV2IntroSubcomponentBuilder().genieIntroModule(new OrionGeniePlusV2IntroModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$0(final OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, OrionExperiencesPtrHeader orionExperiencesPtrHeader, PtrDisneyContainer ptrDisneyContainer, final Ref.BooleanRef booleanRef, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1680308869, i, -1, "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroFragment.onCreateView.<anonymous> (OrionGeniePlusV2IntroFragment.kt:132)");
            }
            final OrionGeniePlusV2IntroViewModel.UiState uiStateOnCreateView$lambda$0$0 = onCreateView$lambda$0$0(j4.a(orionGeniePlusV2IntroFragment.getViewModel().getUiStateFlow(), (CoroutineContext) null, mVar, 0, 1));
            if (uiStateOnCreateView$lambda$0$0 instanceof OrionGeniePlusV2IntroViewModel.UiState.Loading) {
                mVar.s(-1869736319);
                OrionGeniePlusV2IntroViewModel.UiState.Loading loading = (OrionGeniePlusV2IntroViewModel.UiState.Loading) uiStateOnCreateView$lambda$0$0;
                orionGeniePlusV2IntroFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(loading.getScreenTitle());
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable("OrionGeniePlusV2IntroLoader", "OrionGeniePlusV2IntroFragment", i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), loading.getLoaderText(), loading.getElapsedLoaderText(), loading.getElapsedThresholdSeconds(), (com.disney.wdpro.support.radial_spinner.h) null, (t.b) null, mVar, 438, 192);
                mVar.q();
            } else if (uiStateOnCreateView$lambda$0$0 instanceof OrionGeniePlusV2IntroViewModel.UiState.ScreenContentReceived) {
                mVar.s(-1869126332);
                mVar.q();
                orionGeniePlusV2IntroFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(((OrionGeniePlusV2IntroViewModel.UiState.ScreenContentReceived) uiStateOnCreateView$lambda$0$0).getScreenTitle());
            } else if (uiStateOnCreateView$lambda$0$0 instanceof OrionGeniePlusV2IntroViewModel.UiState.NonDayPriorState) {
                mVar.s(-1868976943);
                OrionGeniePlusV2IntroViewModel.UiState.NonDayPriorState nonDayPriorState = (OrionGeniePlusV2IntroViewModel.UiState.NonDayPriorState) uiStateOnCreateView$lambda$0$0;
                orionGeniePlusV2IntroFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(nonDayPriorState.getScreenTitle());
                MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable((androidx.compose.ui.e) null, nonDayPriorState.getModel(), nonDayPriorState.getCtaClickListener(), mVar, MAGenieIntroWithoutDateModel.$stable << 3, 1);
                orionGeniePlusV2IntroFragment.getSharedViewModel().setDayPriorState(OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.TODAY_ONLY);
                mVar.q();
            } else if (uiStateOnCreateView$lambda$0$0 instanceof OrionGeniePlusV2IntroViewModel.UiState.DayPriorState) {
                mVar.s(-1868546818);
                OrionGeniePlusV2IntroViewModel.UiState.DayPriorState dayPriorState = (OrionGeniePlusV2IntroViewModel.UiState.DayPriorState) uiStateOnCreateView$lambda$0$0;
                orionGeniePlusV2IntroFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(dayPriorState.getScreenTitle());
                orionExperiencesPtrHeader.setScreenContent(dayPriorState.getPtrStates());
                MAGenieIntroWithDateModel model = dayPriorState.getModel();
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.a
                    public final Object invoke(Object obj) {
                        return OrionGeniePlusV2IntroFragment.onCreateView$lambda$0$1$0(booleanRef, ((Boolean) obj).booleanValue());
                    }
                };
                boolean zIsRefreshing = dayPriorState.isRefreshing();
                boolean zP = mVar.P(orionGeniePlusV2IntroFragment);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.b
                        public final Object invoke() {
                            return OrionGeniePlusV2IntroFragment.onCreateView$lambda$0$1$1$0(this.a);
                        }
                    };
                    mVar.G(objN);
                }
                Function0 function0 = (Function0) objN;
                boolean zP2 = mVar.P(orionGeniePlusV2IntroFragment);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.c
                        public final Object invoke(Object obj) {
                            return OrionGeniePlusV2IntroFragment.onCreateView$lambda$0$1$2$0(this.a, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVar.G(objN2);
                }
                MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable((androidx.compose.ui.e) null, model, function1, zIsRefreshing, function0, (Function1) objN2, mVar, MAGenieIntroWithDateModel.$stable << 3, 1);
                ptrDisneyContainer.setEnablePtr(true);
                ptrDisneyContainer.refreshComplete();
                orionGeniePlusV2IntroFragment.getSharedViewModel().setDayPriorState(OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.DAY_PRIOR);
                mVar.q();
            } else if (uiStateOnCreateView$lambda$0$0 instanceof OrionGeniePlusV2IntroViewModel.UiState.Failure) {
                mVar.s(-1867515975);
                OrionGeniePlusV2IntroViewModel.UiState.Failure failure = (OrionGeniePlusV2IntroViewModel.UiState.Failure) uiStateOnCreateView$lambda$0$0;
                orionGeniePlusV2IntroFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(failure.getScreenTitle());
                OrionSomethingWentWrongScreenConfig somethingWentWrongConfig = orionGeniePlusV2IntroFragment.getSomethingWentWrongConfig(mVar, 0);
                OrionGenieIntroAnalyticsHelper analyticsHelper$orion_ui_release = orionGeniePlusV2IntroFragment.getAnalyticsHelper$orion_ui_release();
                String message = failure.getThrowable().getMessage();
                if (message == null) {
                    message = "";
                }
                analyticsHelper$orion_ui_release.trackStateSomethingWentWrongScreenLoad(message, somethingWentWrongConfig.getMessageDescription().getText(), somethingWentWrongConfig.getMessageTitle().getText());
                OrionSomethingWentWrongScreenConfig config = failure.getConfig();
                if (config == null) {
                    mVar.s(-198770439);
                    config = orionGeniePlusV2IntroFragment.getSomethingWentWrongConfig(mVar, 0);
                } else {
                    mVar.s(-198770997);
                }
                mVar.q();
                boolean zP3 = mVar.P(orionGeniePlusV2IntroFragment) | mVar.changed(uiStateOnCreateView$lambda$0$0);
                Object objN3 = mVar.N();
                if (zP3 || objN3 == m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.d
                        public final Object invoke() {
                            return OrionGeniePlusV2IntroFragment.onCreateView$lambda$0$1$3$0(this.a, uiStateOnCreateView$lambda$0$0);
                        }
                    };
                    mVar.G(objN3);
                }
                Function0 function2 = (Function0) objN3;
                boolean zP4 = mVar.P(orionGeniePlusV2IntroFragment);
                Object objN4 = mVar.N();
                if (zP4 || objN4 == m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.e
                        public final Object invoke() {
                            return OrionGeniePlusV2IntroFragment.onCreateView$lambda$0$1$4$0(this.a);
                        }
                    };
                    mVar.G(objN4);
                }
                OrionSomethingWentWrongScreenComposableKt.OrionSomethingWentWrongScreenComposable((androidx.compose.ui.e) null, config, function2, (Function0) objN4, mVar, OrionSomethingWentWrongScreenConfig.$stable << 3, 1);
                mVar.q();
            } else {
                if (!Intrinsics.areEqual(uiStateOnCreateView$lambda$0$0, OrionGeniePlusV2IntroViewModel.UiState.NoContentRetrieved.INSTANCE)) {
                    mVar.s(-198860131);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-198753261);
                BlankScreenComposableKt.BlankScreenComposable(mVar, 0);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final OrionGeniePlusV2IntroViewModel.UiState onCreateView$lambda$0$0(v4<? extends OrionGeniePlusV2IntroViewModel.UiState> v4Var) {
        return (OrionGeniePlusV2IntroViewModel.UiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$0(Ref.BooleanRef booleanRef, boolean z) {
        booleanRef.element = z;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$1$0(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment) {
        orionGeniePlusV2IntroFragment.getViewModel().refresh();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$2$0(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, boolean z) {
        orionGeniePlusV2IntroFragment.getViewModel().trackActionLearnAboutGeniePlus(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$3$0(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment, OrionGeniePlusV2IntroViewModel.UiState uiState) {
        orionGeniePlusV2IntroFragment.getSomethingWentWrongDebugHelper$orion_ui_release().log(new SomethingWentWrongDebugHelper.DebugInfo(((OrionGeniePlusV2IntroViewModel.UiState.Failure) uiState).getThrowable()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$4$0(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment) {
        orionGeniePlusV2IntroFragment.getAnalyticsHelper$orion_ui_release().trackActionSomethingWentWrongReload();
        orionGeniePlusV2IntroFragment.startFlow();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseSharedViewModel sharedViewModel_delegate$lambda$0(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment) {
        return (OrionGeniePlusV2PurchaseSharedViewModel) v1.e(orionGeniePlusV2IntroFragment.requireActivity()).a(OrionGeniePlusV2PurchaseSharedViewModel.class);
    }

    private final void startFlow() {
        Parcelable parcelable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_GENIE_INTRO_CONFIG, GenieIntroV2WithDateSelectionConfig.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_GENIE_INTRO_CONFIG);
                if (!(parcelable2 instanceof GenieIntroV2WithDateSelectionConfig)) {
                    parcelable2 = null;
                }
                parcelable = (GenieIntroV2WithDateSelectionConfig) parcelable2;
            }
            GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig = (GenieIntroV2WithDateSelectionConfig) parcelable;
            if (genieIntroV2WithDateSelectionConfig != null) {
                getViewModel().init(genieIntroV2WithDateSelectionConfig);
                if (getSharedViewModel().getCloseNavigationIcon()) {
                    return;
                }
                getSnowballHeaderHelper$orion_ui_release().removeNavigationCloseIcon();
                getSharedViewModel().setCloseNavigation(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2IntroViewModel viewModel_delegate$lambda$0(OrionGeniePlusV2IntroFragment orionGeniePlusV2IntroFragment) {
        return (OrionGeniePlusV2IntroViewModel) v1.d(orionGeniePlusV2IntroFragment, orionGeniePlusV2IntroFragment.getViewModelFactory$orion_ui_release()).a(OrionGeniePlusV2IntroViewModel.class);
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
    public final o getCrashHelper$orion_ui_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader$orion_ui_release() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MADrawableSpecButtonDelegateAdapter getMaDrawableSpecButtonDelegateAdapter$orion_ui_release() {
        MADrawableSpecButtonDelegateAdapter mADrawableSpecButtonDelegateAdapter = this.maDrawableSpecButtonDelegateAdapter;
        if (mADrawableSpecButtonDelegateAdapter != null) {
            return mADrawableSpecButtonDelegateAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("maDrawableSpecButtonDelegateAdapter");
        return null;
    }

    @NotNull
    public final MAPeptasiaHexToPeptasiaIconMapper getPeptasiaIconMapper$orion_ui_release() {
        MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper = this.peptasiaIconMapper;
        if (mAPeptasiaHexToPeptasiaIconMapper != null) {
            return mAPeptasiaHexToPeptasiaIconMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peptasiaIconMapper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory$orion_ui_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getSnowballHeaderHelper$orion_ui_release() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeaderHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderHelper");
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
    public final MAViewModelFactory<OrionGeniePlusV2IntroViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionGeniePlusV2IntroViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionGeniePlusV2IntroFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionGeniePlusV2IntroFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initDependencyInjection();
        View viewInflate = inflater.inflate(R.layout.fragment_orion_ptr_compose_layout, container, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        final PtrDisneyContainer ptrDisneyContainerFindViewById = viewGroup.findViewById(R.id.ptrContainer);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final OrionExperiencesPtrHeader orionExperiencesPtrHeader = new OrionExperiencesPtrHeader(contextRequireContext);
        ptrDisneyContainerFindViewById.addPtrUIHandler(orionExperiencesPtrHeader);
        ptrDisneyContainerFindViewById.setHeaderView(orionExperiencesPtrHeader);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ptrDisneyContainerFindViewById.setPtrHandler(new e80.b() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroFragment.onCreateView.1
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                return booleanRef.element;
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                ptrDisneyContainerFindViewById.setEnabled(false);
                ptrDisneyContainerFindViewById.showLoadingHeader();
                this.getViewModel().refresh();
            }

            public void onRefreshFinish() {
                ptrDisneyContainerFindViewById.setEnabled(true);
            }
        });
        ((ViewGroup) viewGroup.findViewById(R.id.composeViewContainer)).addView(MAFragmentComposeExtensionsKt.setContent(this, v.c(1680308869, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.h
            public final Object invoke(Object obj, Object obj2) {
                return OrionGeniePlusV2IntroFragment.onCreateView$lambda$0(this.a, orionExperiencesPtrHeader, ptrDisneyContainerFindViewById, booleanRef, (m) obj, ((Integer) obj2).intValue());
            }
        })));
        startFlow();
        TraceMachine.exitMethod();
        return viewGroup;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setAnalyticsHelper$orion_ui_release(@NotNull OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGenieIntroAnalyticsHelper, "<set-?>");
        this.analyticsHelper = orionGenieIntroAnalyticsHelper;
    }

    public final void setCrashHelper$orion_ui_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setImageLoader$orion_ui_release(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setMaDrawableSpecButtonDelegateAdapter$orion_ui_release(@NotNull MADrawableSpecButtonDelegateAdapter mADrawableSpecButtonDelegateAdapter) {
        Intrinsics.checkNotNullParameter(mADrawableSpecButtonDelegateAdapter, "<set-?>");
        this.maDrawableSpecButtonDelegateAdapter = mADrawableSpecButtonDelegateAdapter;
    }

    public final void setPeptasiaIconMapper$orion_ui_release(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setRendererFactory$orion_ui_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setSnowballHeaderHelper$orion_ui_release(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeaderHelper = mAHeaderHelper;
    }

    public final void setSomethingWentWrongDebugHelper$orion_ui_release(@NotNull SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        Intrinsics.checkNotNullParameter(somethingWentWrongDebugHelper, "<set-?>");
        this.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionGeniePlusV2IntroViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\"HÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\"R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;", "Landroid/os/Parcelable;", "onboardedIds", "", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.ORDER_ID_KEY, "date", "Ljava/time/LocalDate;", "flexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "shouldCollapseInfoSection", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;Z)V", "getOnboardedIds", "()Ljava/util/List;", "getCompletionDeepLink", "()Ljava/lang/String;", "getOrderId", "getDate", "()Ljava/time/LocalDate;", "getFlexBookingFlowConfig", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "getShouldCollapseInfoSection", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GenieIntroV2WithDateSelectionConfig implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<GenieIntroV2WithDateSelectionConfig> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final LocalDate date;

        @Nullable
        private final OrionFlexBookingFlowConfig flexBookingFlowConfig;

        @NotNull
        private final List<String> onboardedIds;

        @Nullable
        private final String orderId;
        private final boolean shouldCollapseInfoSection;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GenieIntroV2WithDateSelectionConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieIntroV2WithDateSelectionConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GenieIntroV2WithDateSelectionConfig(parcel.createStringArrayList(), parcel.readString(), parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readInt() == 0 ? null : OrionFlexBookingFlowConfig.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieIntroV2WithDateSelectionConfig[] newArray(int i) {
                return new GenieIntroV2WithDateSelectionConfig[i];
            }
        }

        public GenieIntroV2WithDateSelectionConfig(@NotNull List<String> list, @Nullable String str, @Nullable String str2, @Nullable LocalDate localDate, @Nullable OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, boolean z) {
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            this.onboardedIds = list;
            this.completionDeepLink = str;
            this.orderId = str2;
            this.date = localDate;
            this.flexBookingFlowConfig = orionFlexBookingFlowConfig;
            this.shouldCollapseInfoSection = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GenieIntroV2WithDateSelectionConfig copy$default(GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig, List list, String str, String str2, LocalDate localDate, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = genieIntroV2WithDateSelectionConfig.onboardedIds;
            }
            if ((i & 2) != 0) {
                str = genieIntroV2WithDateSelectionConfig.completionDeepLink;
            }
            if ((i & 4) != 0) {
                str2 = genieIntroV2WithDateSelectionConfig.orderId;
            }
            if ((i & 8) != 0) {
                localDate = genieIntroV2WithDateSelectionConfig.date;
            }
            if ((i & 16) != 0) {
                orionFlexBookingFlowConfig = genieIntroV2WithDateSelectionConfig.flexBookingFlowConfig;
            }
            if ((i & 32) != 0) {
                z = genieIntroV2WithDateSelectionConfig.shouldCollapseInfoSection;
            }
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig2 = orionFlexBookingFlowConfig;
            boolean z2 = z;
            return genieIntroV2WithDateSelectionConfig.copy(list, str, str2, localDate, orionFlexBookingFlowConfig2, z2);
        }

        @NotNull
        public final List<String> component1() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getShouldCollapseInfoSection() {
            return this.shouldCollapseInfoSection;
        }

        @NotNull
        public final GenieIntroV2WithDateSelectionConfig copy(@NotNull List<String> onboardedIds, @Nullable String completionDeepLink, @Nullable String orderId, @Nullable LocalDate date, @Nullable OrionFlexBookingFlowConfig flexBookingFlowConfig, boolean shouldCollapseInfoSection) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new GenieIntroV2WithDateSelectionConfig(onboardedIds, completionDeepLink, orderId, date, flexBookingFlowConfig, shouldCollapseInfoSection);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenieIntroV2WithDateSelectionConfig)) {
                return false;
            }
            GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig = (GenieIntroV2WithDateSelectionConfig) other;
            return Intrinsics.areEqual(this.onboardedIds, genieIntroV2WithDateSelectionConfig.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, genieIntroV2WithDateSelectionConfig.completionDeepLink) && Intrinsics.areEqual(this.orderId, genieIntroV2WithDateSelectionConfig.orderId) && Intrinsics.areEqual(this.date, genieIntroV2WithDateSelectionConfig.date) && Intrinsics.areEqual(this.flexBookingFlowConfig, genieIntroV2WithDateSelectionConfig.flexBookingFlowConfig) && this.shouldCollapseInfoSection == genieIntroV2WithDateSelectionConfig.shouldCollapseInfoSection;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public final boolean getShouldCollapseInfoSection() {
            return this.shouldCollapseInfoSection;
        }

        public int hashCode() {
            int iHashCode = this.onboardedIds.hashCode() * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.orderId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            LocalDate localDate = this.date;
            int iHashCode4 = (iHashCode3 + (localDate == null ? 0 : localDate.hashCode())) * 31;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            return ((iHashCode4 + (orionFlexBookingFlowConfig != null ? orionFlexBookingFlowConfig.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldCollapseInfoSection);
        }

        @NotNull
        public String toString() {
            return "GenieIntroV2WithDateSelectionConfig(onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", orderId=" + this.orderId + ", date=" + this.date + ", flexBookingFlowConfig=" + this.flexBookingFlowConfig + ", shouldCollapseInfoSection=" + this.shouldCollapseInfoSection + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.onboardedIds);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.orderId);
            dest.writeSerializable(this.date);
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            if (orionFlexBookingFlowConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFlexBookingFlowConfig.writeToParcel(dest, flags);
            }
            dest.writeInt(this.shouldCollapseInfoSection ? 1 : 0);
        }

        public /* synthetic */ GenieIntroV2WithDateSelectionConfig(List list, String str, String str2, LocalDate localDate, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, str, str2, localDate, (i & 16) != 0 ? null : orionFlexBookingFlowConfig, z);
        }
    }
}
