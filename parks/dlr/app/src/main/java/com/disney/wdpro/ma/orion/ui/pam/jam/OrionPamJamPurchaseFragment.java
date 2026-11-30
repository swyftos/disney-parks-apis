package com.disney.wdpro.ma.orion.ui.pam.jam;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.JamPurchaseUiState;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.OrionPamJamPurchaseScreenComposableKt;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseFragmentModule;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseSubcomponentBuilderProvider;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u00109\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006=²\u0006\u000e\u0010<\u001a\u0004\u0018\u00010;8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseFragment;", "Landroidx/fragment/app/Fragment;", "Lim/a;", "<init>", "()V", "", "initDependencyInjection", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "uiStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionPamJamPurchaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamJamPurchaseFragment.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,111:1\n10#2,3:112\n13#2:116\n10#3:115\n85#4:117\n*S KotlinDebug\n*F\n+ 1 OrionPamJamPurchaseFragment.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseFragment\n*L\n46#1:112,3\n46#1:116\n46#1:115\n83#1:117\n*E\n"})
public final class OrionPamJamPurchaseFragment extends Fragment implements im.a, TraceFieldInterface {

    @NotNull
    private static final String JAM_PURCHASE_CONFIG_KEY = "jamPurchaseConfigKey";
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    private OrionPamJamPurchaseNavData config;

    @Inject
    public o crashHelper;

    @Inject
    public MAHeaderHelper headerHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.jam.b
        public final Object invoke() {
            return OrionPamJamPurchaseFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionPamJamPurchaseViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseFragment$Companion;", "", "<init>", "()V", "JAM_PURCHASE_CONFIG_KEY", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseFragment;", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "navData", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry navigationEntry(@NotNull OrionPamJamPurchaseNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            OrionPamJamPurchaseFragment orionPamJamPurchaseFragment = new OrionPamJamPurchaseFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionPamJamPurchaseFragment.JAM_PURCHASE_CONFIG_KEY, navData);
            orionPamJamPurchaseFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(orionPamJamPurchaseFragment).m().withAnimations(new NavigationEntry.b(0, 0)).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "let(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final OrionPamJamPurchaseFragment newInstance() {
            return new OrionPamJamPurchaseFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseFragment$onCreateView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel$JamPurchaseTitleDisplayState;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseFragment$onCreateView$1", f = "OrionPamJamPurchaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<OrionPamJamPurchaseViewModel.JamPurchaseTitleDisplayState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment) {
            orionPamJamPurchaseFragment.requireActivity().finish();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OrionPamJamPurchaseFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(OrionPamJamPurchaseViewModel.JamPurchaseTitleDisplayState jamPurchaseTitleDisplayState, Continuation<? super Unit> continuation) {
            return create(jamPurchaseTitleDisplayState, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            OrionPamJamPurchaseViewModel.JamPurchaseTitleDisplayState jamPurchaseTitleDisplayState = (OrionPamJamPurchaseViewModel.JamPurchaseTitleDisplayState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionPamJamPurchaseFragment.this.getHeaderHelper().setTitle(jamPurchaseTitleDisplayState.getTitle());
            MAHeaderHelper headerHelper = OrionPamJamPurchaseFragment.this.getHeaderHelper();
            final OrionPamJamPurchaseFragment orionPamJamPurchaseFragment = OrionPamJamPurchaseFragment.this;
            headerHelper.setNavigationCloseIcon(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.jam.c
                public final Object invoke() {
                    return OrionPamJamPurchaseFragment.AnonymousClass1.invokeSuspend$lambda$0(orionPamJamPurchaseFragment);
                }
            });
            return Unit.INSTANCE;
        }
    }

    private final OrionPamJamPurchaseViewModel getViewModel() {
        return (OrionPamJamPurchaseViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionPamJamPurchaseSubcomponentBuilderProvider orionPamJamPurchaseSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPamJamPurchaseSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseSubcomponentBuilderProvider");
        orionPamJamPurchaseSubcomponentBuilderProviderRequireActivity.getJamPurchaseSubcomponentBuilder().jamPurchaseModule(new OrionPamJamPurchaseFragmentModule(this)).build().inject(this);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry navigationEntry(@NotNull OrionPamJamPurchaseNavData orionPamJamPurchaseNavData) {
        return INSTANCE.navigationEntry(orionPamJamPurchaseNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-2136173410, i, -1, "com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseFragment.onCreateView.<anonymous> (OrionPamJamPurchaseFragment.kt:82)");
            }
            JamPurchaseUiState jamPurchaseUiStateOnCreateView$lambda$0$0 = onCreateView$lambda$0$0(ExtensionsKt.collectAsStateLifecycleAware(orionPamJamPurchaseFragment.getViewModel().getUiStateFlow(), null, mVar, 0, 1));
            if (jamPurchaseUiStateOnCreateView$lambda$0$0 == null) {
                mVar.s(-211519296);
            } else {
                mVar.s(-211519295);
                OrionPamJamPurchaseScreenComposableKt.OrionPamJamPurchaseScreenComposable(jamPurchaseUiStateOnCreateView$lambda$0$0, mVar, JamPurchaseUiState.$stable);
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

    private static final JamPurchaseUiState onCreateView$lambda$0$0(v4<? extends JamPurchaseUiState> v4Var) {
        return (JamPurchaseUiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPamJamPurchaseViewModel viewModel_delegate$lambda$0(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment) {
        return (OrionPamJamPurchaseViewModel) v1.d(orionPamJamPurchaseFragment, orionPamJamPurchaseFragment.getViewModelFactory$orion_ui_release()).a(OrionPamJamPurchaseViewModel.class);
    }

    @NotNull
    public final MAAccessibilityManager getAccessibilityManager() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final o getCrashHelper() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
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
    public final MAViewModelFactory<OrionPamJamPurchaseViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionPamJamPurchaseViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionPamJamPurchaseFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPamJamPurchaseFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPamJamPurchaseFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = arguments != null ? (OrionPamJamPurchaseNavData) arguments.getParcelable(JAM_PURCHASE_CONFIG_KEY) : null;
        if (orionPamJamPurchaseNavData != null) {
            this.config = orionPamJamPurchaseNavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPamJamPurchaseFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPamJamPurchaseFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initDependencyInjection();
        getHeaderHelper().removeNavigationCloseIcon();
        k.P(k.U(getViewModel().getScreenTitleFlow(), new AnonymousClass1(null)), f0.a(this));
        OrionPamJamPurchaseViewModel viewModel = getViewModel();
        OrionPamJamPurchaseNavData orionPamJamPurchaseNavData2 = this.config;
        if (orionPamJamPurchaseNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionPamJamPurchaseNavData = orionPamJamPurchaseNavData2;
        }
        viewModel.initFlow(orionPamJamPurchaseNavData);
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-2136173410, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.pam.jam.a
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamJamPurchaseFragment.onCreateView$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return content;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setAccessibilityManager(@NotNull MAAccessibilityManager mAAccessibilityManager) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "<set-?>");
        this.accessibilityManager = mAAccessibilityManager;
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionPamJamPurchaseViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
