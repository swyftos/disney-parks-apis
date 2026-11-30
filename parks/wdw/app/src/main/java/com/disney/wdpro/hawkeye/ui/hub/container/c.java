package com.disney.wdpro.hawkeye.ui.hub.container;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.p;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\"\u0010\u0018\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010<\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/c;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "r0", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$b;", "viewContent", "q0", "(Lcom/disney/wdpro/hawkeye/ui/hub/container/f$b;)V", "initDependencyInjection", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Ltv/a;", "screenHeader", "Ltv/a;", "m0", "()Ltv/a;", "setScreenHeader$hawkeye_ui_release", "(Ltv/a;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "p0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lbv/a;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "loaderConfigurationProvider", "Lbv/a;", "l0", "()Lbv/a;", "setLoaderConfigurationProvider$hawkeye_ui_release", "(Lbv/a;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "k0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Ljv/d;", "binding", "Ljv/d;", "viewModel$delegate", "Lkotlin/Lazy;", "o0", "()Lcom/disney/wdpro/hawkeye/ui/hub/container/f;", "viewModel", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeContainerFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/container/HawkeyeContainerFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,119:1\n10#2,3:120\n13#2:124\n10#3:123\n*S KotlinDebug\n*F\n+ 1 HawkeyeContainerFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/container/HawkeyeContainerFragment\n*L\n48#1:120,3\n48#1:124\n48#1:123\n*E\n"})
public final class c extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String TAG = "container_fragment";
    public Trace _nr_trace;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private jv.d binding;

    @Inject
    public bv.a<MALoaderLayout.Config> loaderConfigurationProvider;

    @Inject
    public tv.a screenHeader;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.a
        public final Object invoke() {
            return c.t0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<f> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/c$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;", "manageParams", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;", "navigationScreen", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "TAG", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@Nullable HawkeyeContainerActivity.ManageParams manageParams, @NotNull HawkeyeContainerActivity.a.a navigationScreen) {
            Intrinsics.checkNotNullParameter(navigationScreen, "navigationScreen");
            c cVar = new c();
            Bundle bundle = new Bundle();
            bundle.putParcelable("MANAGE_PARAM", manageParams);
            bundle.putSerializable("NAVIGATION_PARAM", navigationScreen);
            cVar.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(cVar).m().p(c.TAG).k();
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

    private final void initDependencyInjection() {
        if (getContext() != null) {
            com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
            uv.a.InterfaceC0203a interfaceC0203aC = activity.w0().c();
            FragmentManager fragmentManagerRequireFragmentManager = requireFragmentManager();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerRequireFragmentManager, "requireFragmentManager(...)");
            androidx.appcompat.app.d activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            interfaceC0203aC.a(new uv.b(fragmentManagerRequireFragmentManager, activity2, getViewLifecycleOwner().getLifecycle())).build().a(this);
        }
    }

    private final f o0() {
        return (f) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void q0(f.ViewContent viewContent) throws NoWhenBranchMatchedException {
        MALoaderLayout mALoaderLayout;
        MALoaderLayout mALoaderLayout2;
        m0().z0(viewContent.getScreenTitle().getText());
        f.a contentState = viewContent.getContentState();
        if (!Intrinsics.areEqual(contentState, f.a.b.INSTANCE)) {
            if (!Intrinsics.areEqual(contentState, f.a.C0031a.INSTANCE)) {
                if (!(contentState instanceof f.a.ErrorRetry)) {
                    throw new NoWhenBranchMatchedException();
                }
                k0().showBanner(((f.a.ErrorRetry) viewContent.getContentState()).getBannerConfig());
                return;
            } else {
                MABannerFactory mABannerFactoryK0 = k0();
                String string = getString(p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryK0.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
                return;
            }
        }
        jv.d dVar = this.binding;
        if (dVar != null && (mALoaderLayout2 = dVar.loaderLayout) != null) {
            mALoaderLayout2.setConfiguration((MALoaderLayout.Config) l0().a(TextWithAccessibility.Companion.empty()));
        }
        jv.d dVar2 = this.binding;
        if (dVar2 != null && (mALoaderLayout = dVar2.loaderLayout) != null) {
            mALoaderLayout.setVisibility(0);
        }
        f fVarO0 = o0();
        Bundle arguments = getArguments();
        fVarO0.z(arguments != null ? (HawkeyeContainerActivity.ManageParams) arguments.getParcelable("MANAGE_PARAM") : null);
    }

    private final void r0() {
        o0().w().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.b
            public final Object invoke(Object obj) {
                return c.s0(this.a, (f.ViewContent) obj);
            }
        }));
        f fVarO0 = o0();
        Bundle arguments = getArguments();
        fVarO0.x((arguments != null ? arguments.getSerializable("NAVIGATION_PARAM") : null) == HawkeyeContainerActivity.a.a.NAVIGATE_TO_MAGIC_BAND_AND_MORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit s0(c cVar, f.ViewContent viewContent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(viewContent);
        cVar.q0(viewContent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f t0(c cVar) {
        return (f) v1.d(cVar, cVar.p0()).a(f.class);
    }

    @NotNull
    public final MABannerFactory k0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final bv.a<MALoaderLayout.Config> l0() {
        bv.a<MALoaderLayout.Config> aVar = this.loaderConfigurationProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderConfigurationProvider");
        return null;
    }

    @NotNull
    public final tv.a m0() {
        tv.a aVar = this.screenHeader;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenHeader");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initDependencyInjection();
        r0();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeContainerFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeContainerFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        jv.d dVarC = jv.d.c(inflater, container, false);
        this.binding = dVarC;
        ConstraintLayout constraintLayoutB = dVarC != null ? dVarC.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @NotNull
    public final MAViewModelFactory<f> p0() {
        MAViewModelFactory<f> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
