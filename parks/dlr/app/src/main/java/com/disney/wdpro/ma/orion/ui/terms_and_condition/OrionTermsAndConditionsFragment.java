package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.OrionTermsAndConditionsComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.OrionTermsAndConditionsUiState;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.config.OrionTermsAndConditionsNavData;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsFragmentModule;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.helper.EventWrapper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.support.anim.d;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00105\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00069²\u0006\u000e\u00108\u001a\u0004\u0018\u0001078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initDependencyInjection", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "uiStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionTermsAndConditionsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTermsAndConditionsFragment.kt\ncom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n10#2,3:105\n13#2:109\n10#3:108\n85#4:110\n*S KotlinDebug\n*F\n+ 1 OrionTermsAndConditionsFragment.kt\ncom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsFragment\n*L\n42#1:105,3\n42#1:109\n42#1:108\n76#1:110\n*E\n"})
public final class OrionTermsAndConditionsFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String TERMS_AND_CONDITIONS_CONFIG_KEY = "termsAndConditionsConfigKey";
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    private OrionTermsAndConditionsNavData config;

    @Inject
    public o crashHelper;

    @Inject
    public MAHeaderHelper headerHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.terms_and_condition.c
        public final Object invoke() {
            return OrionTermsAndConditionsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionTermsAndConditionsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsFragment$Companion;", "", "<init>", "()V", "TERMS_AND_CONDITIONS_CONFIG_KEY", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsFragment;", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "navData", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry navigationEntry(@NotNull OrionTermsAndConditionsNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            OrionTermsAndConditionsFragment orionTermsAndConditionsFragment = new OrionTermsAndConditionsFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionTermsAndConditionsFragment.TERMS_AND_CONDITIONS_CONFIG_KEY, navData);
            orionTermsAndConditionsFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(orionTermsAndConditionsFragment).m().withAnimations(new d()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "let(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final OrionTermsAndConditionsFragment newInstance() {
            return new OrionTermsAndConditionsFragment();
        }

        private Companion() {
        }
    }

    private final OrionTermsAndConditionsViewModel getViewModel() {
        return (OrionTermsAndConditionsViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionTermsAndConditionsSubcomponentBuilderProvider orionTermsAndConditionsSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionTermsAndConditionsSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsSubcomponentBuilderProvider");
        orionTermsAndConditionsSubcomponentBuilderProviderRequireActivity.getTermsAndConditionsSubcomponentBuilder().paymentConfirmedModule(new OrionTermsAndConditionsFragmentModule(this)).build().inject(this);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry navigationEntry(@NotNull OrionTermsAndConditionsNavData orionTermsAndConditionsNavData) {
        return INSTANCE.navigationEntry(orionTermsAndConditionsNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment, EventWrapper eventWrapper) {
        if (((Unit) eventWrapper.getContentIfNotHandled()) != null) {
            OrionTermsAndConditionsBottomSheetActivity activity = orionTermsAndConditionsFragment.getActivity();
            OrionTermsAndConditionsBottomSheetActivity orionTermsAndConditionsBottomSheetActivity = activity instanceof OrionTermsAndConditionsBottomSheetActivity ? activity : null;
            if (orionTermsAndConditionsBottomSheetActivity != null) {
                orionTermsAndConditionsBottomSheetActivity.onModalDismissed();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1949891845, i, -1, "com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsFragment.onCreateView.<anonymous> (OrionTermsAndConditionsFragment.kt:75)");
            }
            OrionTermsAndConditionsUiState orionTermsAndConditionsUiStateOnCreateView$lambda$1$0 = onCreateView$lambda$1$0(ExtensionsKt.collectAsStateLifecycleAware(orionTermsAndConditionsFragment.getViewModel().getUiStateFlow(), null, mVar, 0, 1));
            if (orionTermsAndConditionsUiStateOnCreateView$lambda$1$0 == null) {
                mVar.s(204837125);
            } else {
                mVar.s(204837126);
                OrionTermsAndConditionsComposableKt.OrionTermsAndConditionsComposable(orionTermsAndConditionsUiStateOnCreateView$lambda$1$0, mVar, OrionTermsAndConditionsUiState.$stable);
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

    private static final OrionTermsAndConditionsUiState onCreateView$lambda$1$0(v4<? extends OrionTermsAndConditionsUiState> v4Var) {
        return (OrionTermsAndConditionsUiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionTermsAndConditionsViewModel viewModel_delegate$lambda$0(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment) {
        return (OrionTermsAndConditionsViewModel) v1.d(orionTermsAndConditionsFragment, orionTermsAndConditionsFragment.getViewModelFactory$orion_ui_release()).a(OrionTermsAndConditionsViewModel.class);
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
    public final MAViewModelFactory<OrionTermsAndConditionsViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionTermsAndConditionsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionTermsAndConditionsFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionTermsAndConditionsFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionTermsAndConditionsFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionTermsAndConditionsNavData orionTermsAndConditionsNavData = arguments != null ? (OrionTermsAndConditionsNavData) arguments.getParcelable(TERMS_AND_CONDITIONS_CONFIG_KEY) : null;
        if (orionTermsAndConditionsNavData != null) {
            this.config = orionTermsAndConditionsNavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        OrionTermsAndConditionsNavData orionTermsAndConditionsNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionTermsAndConditionsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionTermsAndConditionsFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initDependencyInjection();
        getHeaderHelper().removeNavigationCloseIcon();
        getHeaderHelper().setVisibility(8);
        OrionTermsAndConditionsViewModel viewModel = getViewModel();
        OrionTermsAndConditionsNavData orionTermsAndConditionsNavData2 = this.config;
        if (orionTermsAndConditionsNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionTermsAndConditionsNavData = orionTermsAndConditionsNavData2;
        }
        viewModel.initFlow(orionTermsAndConditionsNavData);
        getViewModel().getModalDismissed().observe(getViewLifecycleOwner(), new OrionTermsAndConditionsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.terms_and_condition.a
            public final Object invoke(Object obj) {
                return OrionTermsAndConditionsFragment.onCreateView$lambda$0(this.a, (EventWrapper) obj);
            }
        }));
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-1949891845, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.terms_and_condition.b
            public final Object invoke(Object obj, Object obj2) {
                return OrionTermsAndConditionsFragment.onCreateView$lambda$1(this.a, (m) obj, ((Integer) obj2).intValue());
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

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionTermsAndConditionsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
