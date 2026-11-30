package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLimitReachedScreenKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.di.MobileOrderHomeListErrorFragmentSubComponent;
import com.disney.wdpro.opp.dine.ui.util.FadeTransitionAnimation;
import com.google.common.base.s;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/di/MobileOrderHomeListErrorFragmentSubComponent;", "subComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/di/MobileOrderHomeListErrorFragmentSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragmentViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragmentViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMobileOrderHomeListErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n*L\n1#1,98:1\n52#2:99\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment\n*L\n35#1:99\n*E\n"})
public final class MobileOrderHomeListErrorFragment extends Fragment implements TraceFieldInterface {
    public Trace _nr_trace;

    @Nullable
    private Listener listener;

    @Nullable
    private MobileOrderHomeListErrorFragmentSubComponent subComponent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.a
        public final Object invoke() {
            return MobileOrderHomeListErrorFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderHomeListErrorFragmentViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "createNavigationEntryNoPush", "noPush", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final FragmentNavigationEntry createNavigationEntry() {
            return createNavigationEntry(false);
        }

        @Nullable
        public final FragmentNavigationEntry createNavigationEntryNoPush() {
            return createNavigationEntry(true);
        }

        private Companion() {
        }

        private final FragmentNavigationEntry createNavigationEntry(boolean noPush) {
            FragmentNavigationEntry.b bVarWithAnimations = new FragmentNavigationEntry.b(new MobileOrderHomeListErrorFragment()).p(Reflection.getOrCreateKotlinClass(MobileOrderHomeListErrorFragment.class).getSimpleName()).withAnimations(new FadeTransitionAnimation());
            if (noPush) {
                bVarWithAnimations.m();
            }
            return bVarWithAnimations.k();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getListErrorFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/di/MobileOrderHomeListErrorFragmentSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderHomeListErrorFragmentSubComponent getListErrorFragmentSubComponent();
    }

    private final MobileOrderHomeListErrorFragmentViewModel getViewModel() {
        return (MobileOrderHomeListErrorFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(MobileOrderHomeListErrorFragment mobileOrderHomeListErrorFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-674630365, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.MobileOrderHomeListErrorFragment.onCreateView.<anonymous>.<anonymous> (MobileOrderHomeListErrorFragment.kt:61)");
            }
            MobileOrderHomeListErrorFragmentViewModel.ErrorFragmentState errorFragmentState = (MobileOrderHomeListErrorFragmentViewModel.ErrorFragmentState) mobileOrderHomeListErrorFragment.getViewModel().getState().getValue();
            MobileOrderLimitReachedScreenKt.MobileOrderLimitReachedScreen(errorFragmentState.getHeadingText(), errorFragmentState.getSubHeadingText(), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeListErrorFragmentViewModel viewModel_delegate$lambda$0(MobileOrderHomeListErrorFragment mobileOrderHomeListErrorFragment) {
        return (MobileOrderHomeListErrorFragmentViewModel) v1.f(mobileOrderHomeListErrorFragment.requireActivity(), mobileOrderHomeListErrorFragment.getViewModelFactory()).a(MobileOrderHomeListErrorFragmentViewModel.class);
    }

    @NotNull
    public final k<MobileOrderHomeListErrorFragmentViewModel> getViewModelFactory() {
        k<MobileOrderHomeListErrorFragmentViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("MobileOrderHomeListErrorFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "MobileOrderHomeListErrorFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MobileOrderHomeListErrorFragment#onCreate", (ArrayList) null);
        }
        Listener listener = this.listener;
        MobileOrderHomeListErrorFragmentSubComponent listErrorFragmentSubComponent = listener != null ? listener.getListErrorFragmentSubComponent() : null;
        this.subComponent = listErrorFragmentSubComponent;
        if (listErrorFragmentSubComponent != null) {
            listErrorFragmentSubComponent.inject(this);
        }
        super.onCreate(savedInstanceState);
        TraceMachine.exitMethod();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MobileOrderHomeListErrorFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MobileOrderHomeListErrorFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(v.c(-674630365, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.b
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderHomeListErrorFragment.onCreateView$lambda$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return composeView;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderHomeListErrorFragmentViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
