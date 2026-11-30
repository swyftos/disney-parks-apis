package com.disney.wdpro.hawkeye.ui.hub.magicbands;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.contract.AssignAdmissionResult;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 m2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001nB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u001d\u0010\u0014\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J+\u0010-\u001a\u00020,2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u0006J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\t2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R(\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\"\u0010k\u001a\u0010\u0012\f\u0012\n j*\u0004\u0018\u000104040i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006p²\u0006\u000e\u0010\u0013\u001a\u0004\u0018\u00010o8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/h;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lmv/b;", "Lgu/f;", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$b;", t.CONFIG_PROPERTY, "", "t0", "(Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c$b;)V", "Lpu/a;", "headerIcon", "a0", "(Lpu/a;)V", "initViewModel", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$c;", "screenState", "o0", "(Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$b;", "screenEvent", "l0", "Landroidx/appcompat/app/d;", "activity", "initDependencyInjection", "(Landroidx/appcompat/app/d;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "g0", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "h0", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onStop", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "params", "d", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "i0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "f0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "e0", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "c0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "k0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "j0", "()Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k;", "viewModel", "Lg/c;", "kotlin.jvm.PlatformType", "assignAdmissionLauncher", "Lg/c;", "Companion", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusListFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/HawkeyeMagicBandPlusListFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,258:1\n10#2,3:259\n13#2:263\n10#3:262\n85#4:264\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusListFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/HawkeyeMagicBandPlusListFragment\n*L\n84#1:259,3\n84#1:263\n84#1:262\n93#1:264\n*E\n"})
public final class h extends Fragment implements MALoaderExtensions, mv.b, gu.f, TraceFieldInterface {

    @NotNull
    private static final String TAG = "magic_bands_selection";
    public Trace _nr_trace;

    @NotNull
    private final g.c<HawkeyeAssignAdmissionActivity.AssignAdmissionParams> assignAdmissionLauncher;

    @Inject
    public MABannerFactory bannerFactory;

    @Inject
    public o crashHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.b
        public final Object invoke() {
            return h.u0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<k> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.magicbands.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/h$a;", "", "<init>", "()V", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "()Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "TAG", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new h()).m().withAnimations(new com.disney.wdpro.support.anim.e()).p(h.TAG).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public h() {
        g.c<HawkeyeAssignAdmissionActivity.AssignAdmissionParams> cVarRegisterForActivityResult = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.link.assignAdmission.contract.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.c
            public final void a(Object obj) {
                h.b0(this.a, (AssignAdmissionResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.assignAdmissionLauncher = cVarRegisterForActivityResult;
    }

    private final void a0(pu.a headerIcon) {
        HawkeyeContainerActivity activity = getActivity();
        if (activity != null) {
            activity.a0(headerIcon);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(h hVar, AssignAdmissionResult assignAdmissionResult) {
        Intrinsics.checkNotNullParameter(assignAdmissionResult, "it");
        hVar.j0().W(assignAdmissionResult);
    }

    private final MAFullScreenLoaderConfig g0(TextWithAccessibility loadingDescription) {
        return new MAFullScreenLoaderConfig(h0(loadingDescription), new MAColorType.MAIntColor(-1), new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, e0(), 8, (DefaultConstructorMarker) null);
    }

    private final MALoaderLayout.Config h0(TextWithAccessibility loaderText) {
        MALoaderLayout.Config.DescriptionConfig descriptionConfig = new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null);
        return new MALoaderLayout.Config(f0(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), i0(), new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), descriptionConfig);
    }

    private final void initDependencyInjection(androidx.appcompat.app.d activity) {
        if (getContext() != null) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
            ((com.disney.wdpro.hawkeye.ui.di.c) activity).v().f().a(new kv.g(activity, getViewLifecycleOwner().getLifecycle(), this)).build().a(this);
        }
    }

    private final void initViewModel() {
        j0().initialize();
        j0().Q().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.d
            public final Object invoke(Object obj) {
                return h.p0(this.a, (MAConsumeOnceEvent) obj);
            }
        }));
        j0().getScreenState().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.e
            public final Object invoke(Object obj) {
                return h.q0(this.a, (MAConsumeOnceEvent) obj);
            }
        }));
    }

    private final k j0() {
        return (k) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void l0(MAConsumeOnceEvent<k.b> screenEvent) throws NoWhenBranchMatchedException {
        final k.b bVar = (k.b) screenEvent.getPayloadIfNotHandled();
        if (bVar != null) {
            if (bVar instanceof k.b.a) {
                dismissMAFullScreenLoader(this);
                c0().showBanner(new MABannerConfig("NEED TO USE CMS FOR ERROR MESSAGES", "Something went wrong", new MABannerConfig.CtaConfig(false, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.f
                    public final Object invoke(Object obj) {
                        return h.m0(this.a, (MABannerAction) obj);
                    }
                }, 1, (DefaultConstructorMarker) null), (Throwable) null, 8, (DefaultConstructorMarker) null));
                return;
            }
            if (bVar instanceof k.b.ErrorEvent) {
                dismissMAFullScreenLoader(this);
                k.b.ErrorEvent c0043b = (k.b.ErrorEvent) bVar;
                c0().showBanner(new MABannerConfig(c0043b.getMessage().getText(), c0043b.getTitle().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.g
                    public final Object invoke(Object obj) {
                        return h.n0(bVar, (MABannerAction) obj);
                    }
                }), (Throwable) null, 8, (DefaultConstructorMarker) null));
                return;
            }
            if (bVar instanceof k.b.LoadingEvent) {
                showMAFullScreenLoader(this, g0(((k.b.LoadingEvent) bVar).getLoadingDescription()));
            } else {
                if (!Intrinsics.areEqual(bVar, k.b.d.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                dismissMAFullScreenLoader(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(h hVar, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        r activity = hVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(k.b bVar, MABannerAction mABannerAction) {
        Function0<Unit> function0A;
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if ((mABannerAction instanceof MABannerAction.Retry) && (function0A = ((k.b.ErrorEvent) bVar).a()) != null) {
            function0A.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o0(MAConsumeOnceEvent<k.c> screenState) throws NoWhenBranchMatchedException {
        k.c cVar = (k.c) screenState.getPayloadIfNotHandled();
        if (cVar != null) {
            if (cVar instanceof k.c.NavBarState) {
                t0((k.c.NavBarState) cVar);
                return;
            }
            if (cVar instanceof k.c.AddHeader) {
                a0(((k.c.AddHeader) cVar).getHeaderIcon());
            } else {
                if (!Intrinsics.areEqual(cVar, k.c.C0044c.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                gv.a activity = getActivity();
                if (activity != null) {
                    activity.removeRightView();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p0(h hVar, MAConsumeOnceEvent mAConsumeOnceEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(mAConsumeOnceEvent);
        hVar.l0(mAConsumeOnceEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q0(h hVar, MAConsumeOnceEvent mAConsumeOnceEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(mAConsumeOnceEvent);
        hVar.o0(mAConsumeOnceEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(h hVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(2082389833, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.HawkeyeMagicBandPlusListFragment.onCreateView.<anonymous> (HawkeyeMagicBandPlusListFragment.kt:92)");
            }
            com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.m.b(null, s0(w1.c.c(hVar.j0().K(), (Object) null, mVar, 48)), mVar, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final k.a s0(v4<? extends k.a> v4Var) {
        return (k.a) v4Var.getValue();
    }

    private final void t0(k.c.NavBarState config) {
        getHeaderHelper().setTitle(config.getTitle());
        a0(config.getHeaderIcon());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k u0(h hVar) {
        return (k) v1.d(hVar, hVar.k0()).a(k.class);
    }

    @NotNull
    public final MABannerFactory c0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @Override // mv.b
    public void d(@NotNull HawkeyeAssignAdmissionActivity.AssignAdmissionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        com.disney.wdpro.support.anim.e eVar = params.getFlowType() == HawkeyeAssignAdmissionActivity.b.LINKING ? new com.disney.wdpro.support.anim.e() : new com.disney.wdpro.support.anim.d();
        this.assignAdmissionLauncher.b(params, ActivityOptionsCompat.makeCustomAnimation(requireContext(), ((NavigationEntry.b) eVar).enter, ((NavigationEntry.b) eVar).exit));
    }

    @NotNull
    public final o e0() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> f0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory i0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<k> k0() {
        MAViewModelFactory<k> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        j0().onBackPressed();
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeMagicBandPlusListFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeMagicBandPlusListFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r rVarRequireActivity = requireActivity();
        androidx.appcompat.app.d dVar = rVarRequireActivity instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) rVarRequireActivity : null;
        if (dVar != null) {
            initDependencyInjection(dVar);
            initViewModel();
        }
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(2082389833, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.a
            public final Object invoke(Object obj, Object obj2) {
                return h.r0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return content;
    }

    public void onResume() {
        super.onResume();
        j0().onResume();
    }

    protected void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
        j0().Z();
    }
}
