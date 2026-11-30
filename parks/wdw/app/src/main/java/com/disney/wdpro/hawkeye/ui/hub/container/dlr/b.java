package com.disney.wdpro.hawkeye.ui.hub.container.dlr;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import javax.inject.Inject;
import jv.o;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.k;
import tu.p;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001BB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010@\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/b;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "<init>", "()V", "", "initDependencyInjection", "r0", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "state", "q0", "(Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "p0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lbv/a;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "loaderConfigurationProvider", "Lbv/a;", "l0", "()Lbv/a;", "setLoaderConfigurationProvider$hawkeye_ui_release", "(Lbv/a;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "k0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "m0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Ljv/d;", "binding", "Ljv/d;", "Ljv/o;", "mergeBinding", "Ljv/o;", "viewModel$delegate", "Lkotlin/Lazy;", "o0", "()Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f;", "viewModel", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeDLRContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDLRContainerFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/container/dlr/HawkeyeDLRContainerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,145:1\n1#2:146\n10#3,3:147\n13#3:151\n10#4:150\n*S KotlinDebug\n*F\n+ 1 HawkeyeDLRContainerFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/container/dlr/HawkeyeDLRContainerFragment\n*L\n55#1:147,3\n55#1:151\n55#1:150\n*E\n"})
public final class b extends Fragment implements MATextViewExtensions, TraceFieldInterface {

    @NotNull
    private static final String TAG = "container_fragment";
    public Trace _nr_trace;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private jv.d binding;

    @Inject
    public bv.a<MALoaderLayout.Config> loaderConfigurationProvider;

    @Nullable
    private o mergeBinding;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.dlr.a
        public final Object invoke() {
            return b.s0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<f> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.dlr.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/b$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;", "navigationScreen", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "TAG", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull HawkeyeContainerActivity.a.a navigationScreen) {
            Intrinsics.checkNotNullParameter(navigationScreen, "navigationScreen");
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("NAVIGATION_PARAM", navigationScreen);
            bVar.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(bVar).m().p(b.TAG).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.dlr.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.container.dlr.HawkeyeDLRContainerFragment$initViewModels$1", f = "HawkeyeDLRContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0029b extends SuspendLambda implements Function2<f.a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C0029b(Continuation<? super C0029b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f.a aVar, Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0029b c0029b = b.this.new C0029b(continuation);
            c0029b.L$0 = obj;
            return c0029b;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            f.a aVar = (f.a) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b.this.q0(aVar);
            return Unit.INSTANCE;
        }
    }

    private final void initDependencyInjection() {
        if (getContext() != null) {
            com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
            vv.a.InterfaceC0206a interfaceC0206aB = activity.w0().b();
            FragmentManager fragmentManagerRequireFragmentManager = requireFragmentManager();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerRequireFragmentManager, "requireFragmentManager(...)");
            androidx.appcompat.app.d activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            interfaceC0206aB.a(new vv.b(fragmentManagerRequireFragmentManager, activity2, getViewLifecycleOwner().getLifecycle())).build().a(this);
        }
    }

    private final f o0() {
        return (f) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q0(f.a state) throws NoWhenBranchMatchedException {
        TextView textView;
        TextView textView2;
        MAAssetView mAAssetView;
        MAAssetView mAAssetView2;
        MAAssetView mAAssetView3;
        jv.d dVar = this.binding;
        if (dVar != null) {
            if (Intrinsics.areEqual(state, f.a.c.INSTANCE)) {
                dVar.fullScreenErrorViewGroup.setVisibility(8);
                dVar.loaderLayout.setConfiguration((MALoaderLayout.Config) l0().a(TextWithAccessibility.Companion.empty()));
                dVar.loaderLayout.setVisibility(0);
                return;
            }
            if (!(state instanceof f.a.ErrorWithRetry)) {
                if (!Intrinsics.areEqual(state, f.a.b.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar.fullScreenErrorViewGroup.setVisibility(8);
                dVar.loaderLayout.setVisibility(8);
                MABannerFactory mABannerFactoryK0 = k0();
                String string = getString(p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryK0.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
                return;
            }
            dVar.fullScreenErrorViewGroup.setVisibility(0);
            o oVar = this.mergeBinding;
            if (oVar != null && (mAAssetView3 = oVar.generalErrorAssetView) != null) {
                mAAssetView3.setVisibility(0);
            }
            o oVar2 = this.mergeBinding;
            if (oVar2 != null && (mAAssetView2 = oVar2.generalErrorAssetView) != null) {
                mAAssetView2.configure(new MAAssetView.MAAssetViewConfig(m0(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            }
            o oVar3 = this.mergeBinding;
            if (oVar3 != null && (mAAssetView = oVar3.generalErrorAssetView) != null) {
                mAAssetView.drawAsset(((f.a.ErrorWithRetry) state).getTextWithIcon().c());
            }
            o oVar4 = this.mergeBinding;
            if (oVar4 != null && (textView2 = oVar4.productDidNotLoadTv) != null) {
                textView2.setVisibility(0);
            }
            o oVar5 = this.mergeBinding;
            if (oVar5 != null && (textView = oVar5.productDidNotLoadTv) != null) {
                setTextAndContentDescription(textView, ((f.a.ErrorWithRetry) state).getTextWithIcon().d());
            }
            dVar.loaderLayout.setVisibility(8);
            k0().showBanner(((f.a.ErrorWithRetry) state).getBannerConfig());
        }
    }

    private final void r0() {
        k.P(k.U(o0().D(), new C0029b(null)), f0.a(this));
        f fVarO0 = o0();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("NAVIGATION_PARAM") : null;
        fVarO0.F(serializable instanceof HawkeyeContainerActivity.a.a ? (HawkeyeContainerActivity.a.a) serializable : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f s0(b bVar) {
        return (f) v1.d(bVar, bVar.p0()).a(f.class);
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
    public final MAAssetTypeRendererFactory m0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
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
        ConstraintLayout constraintLayoutB;
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeDLRContainerFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeDLRContainerFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        jv.d dVarC = jv.d.c(inflater, container, false);
        this.binding = dVarC;
        this.mergeBinding = (dVarC == null || (constraintLayoutB = dVarC.b()) == null) ? null : o.a(constraintLayoutB);
        jv.d dVar = this.binding;
        ConstraintLayout constraintLayoutB2 = dVar != null ? dVar.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB2;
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
