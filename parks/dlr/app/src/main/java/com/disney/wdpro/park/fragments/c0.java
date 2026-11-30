package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001PB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\tJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R+\u0010G\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\tR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u0004\u0018\u00010K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006U²\u0006\f\u0010R\u001a\u00020Q8\nX\u008a\u0084\u0002²\u0006\f\u0010T\u001a\u00020S8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/park/fragments/c0;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/bottombar/b;", "<init>", "()V", "", "index", "", "m0", "(I)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lcom/disney/wdpro/support/bottombar/b$a;", "listener", "y", "(Lcom/disney/wdpro/support/bottombar/b$a;)V", "position", "g", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcl/c;", "themeBridge", "Lcl/c;", "f0", "()Lcl/c;", "setThemeBridge", "(Lcl/c;)V", "Lcom/disney/wdpro/support/bottombar/x;", "configSource", "Lcom/disney/wdpro/support/bottombar/x;", "b0", "()Lcom/disney/wdpro/support/bottombar/x;", "setConfigSource", "(Lcom/disney/wdpro/support/bottombar/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "tabSelectedListener", "Lcom/disney/wdpro/support/bottombar/b$a;", "Lcom/disney/wdpro/support/bottombar/a;", "viewModel", "Lcom/disney/wdpro/support/bottombar/a;", "<set-?>", "selectedIndex$delegate", "Ln1/z1;", "e0", "()I", "p0", "selectedIndex", "Lcom/disney/wdpro/support/util/gradient/a;", "gradientBehavior", "Lcom/disney/wdpro/support/util/gradient/a;", "Lcom/disney/wdpro/support/util/gradient/b;", "c0", "()Lcom/disney/wdpro/support/util/gradient/b;", "gradientVisibilityState", "Companion", "a", "Lcom/disney/wdpro/support/bottombar/w;", "config", "", "showGradient", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomNavigationVistaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigationVistaFragment.kt\ncom/disney/wdpro/park/fragments/BottomNavigationVistaFragment\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,257:1\n78#2:258\n111#2,2:259\n1#3:261\n1573#4:262\n1604#4,3:263\n1607#4:272\n1282#5,6:266\n85#6:273\n85#6:274\n*S KotlinDebug\n*F\n+ 1 BottomNavigationVistaFragment.kt\ncom/disney/wdpro/park/fragments/BottomNavigationVistaFragment\n*L\n57#1:258\n57#1:259,2\n130#1:262\n130#1:263,3\n130#1:272\n143#1:266,6\n117#1:273\n123#1:274\n*E\n"})
public final class c0 extends com.disney.wdpro.commons.f implements com.disney.wdpro.support.bottombar.b {

    @NotNull
    private static final String STATE_VIEWMODEL = "BottomBarViewModelState";
    public static final int TAB_HOME = 0;

    @NotNull
    public static final String TAB_POSITION = "TAB_POSITION";

    @NotNull
    private static final String TAG = "BottomNavigationVistaFragment";
    private static int currentTabPosition;

    @Inject
    public com.disney.wdpro.support.bottombar.x configSource;

    @Nullable
    private com.disney.wdpro.support.util.gradient.a gradientBehavior;

    /* JADX INFO: renamed from: selectedIndex$delegate, reason: from kotlin metadata */
    @NotNull
    private final n1.z1 selectedIndex = n1.e4.a(currentTabPosition);

    @Nullable
    private com.disney.wdpro.support.bottombar.b.a tabSelectedListener;

    @Inject
    public cl.c themeBridge;
    private com.disney.wdpro.support.bottombar.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.c0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR(\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/fragments/c0$a;", "", "<init>", "()V", "", "position", "Lcom/disney/wdpro/park/fragments/c0;", "b", "(I)Lcom/disney/wdpro/park/fragments/c0;", "currentTabPosition", "I", "a", "()I", "setCurrentTabPosition", "(I)V", "getCurrentTabPosition$annotations", "", "TAG", "Ljava/lang/String;", "STATE_VIEWMODEL", "TAB_POSITION", "TAB_HOME", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomNavigationVistaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigationVistaFragment.kt\ncom/disney/wdpro/park/fragments/BottomNavigationVistaFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,257:1\n1#2:258\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c0 c(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = companion.a();
            }
            return companion.b(i);
        }

        public final int a() {
            return c0.currentTabPosition;
        }

        @JvmOverloads
        @NotNull
        public final c0 b(int position) {
            c0 c0Var = new c0();
            Bundle bundle = new Bundle();
            bundle.putInt("TAB_POSITION", position);
            c0Var.setArguments(bundle);
            return c0Var;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.BottomNavigationVistaFragment$onViewCreated$1$1$1", f = "BottomNavigationVistaFragment.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$position = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c0.this.new b(this.$position, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.support.util.gradient.b bVarC0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.i configuration = c0.this.b0().getConfiguration();
                this.label = 1;
                obj = zm0.k.B(configuration, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.disney.wdpro.support.bottombar.k0 k0Var = (com.disney.wdpro.support.bottombar.k0) CollectionsKt.getOrNull(((com.disney.wdpro.support.bottombar.w) obj).b(), this.$position);
            if (k0Var != null && (bVarC0 = c0.this.c0()) != null) {
                bVarC0.d(k0Var.e());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.BottomNavigationVistaFragment$onViewCreated$2$1$1", f = "BottomNavigationVistaFragment.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$position = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c0.this.new c(this.$position, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.i configuration = c0.this.b0().getConfiguration();
                this.label = 1;
                obj = zm0.k.B(configuration, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Function0 function0G = ((com.disney.wdpro.support.bottombar.k0) ((com.disney.wdpro.support.bottombar.w) obj).b().get(this.$position)).g();
            Intrinsics.checkNotNull(function0G);
            IntentNavigationEntry intentNavigationEntry = (NavigationEntry) function0G.invoke();
            if (intentNavigationEntry instanceof IntentNavigationEntry) {
                Object target = intentNavigationEntry.getTarget();
                Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
                ((Intent) target).putExtra("TAB_POSITION", this.$position);
            }
            im.b activity = c0.this.getActivity();
            im.b bVar = activity instanceof im.b ? activity : null;
            if (bVar != null) {
                bVar.navigate((String) null, intentNavigationEntry);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final com.disney.wdpro.support.util.gradient.b c0() {
        com.disney.wdpro.support.util.gradient.a aVar = this.gradientBehavior;
        if (aVar != null) {
            return aVar.getGradientVisibilityState();
        }
        return null;
    }

    private final int e0() {
        return this.selectedIndex.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.core.view.l1 g0(c0 c0Var, View view, androidx.core.view.l1 l1Var) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        int i = l1Var.g(androidx.core.view.l1.r.g()).d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = -i;
            view.setLayoutParams(marginLayoutParams);
        }
        androidx.fragment.app.r activity = c0Var.getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setNavigationBarContrastEnforced(false);
        }
        return l1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(final c0 c0Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1692685230, i, -1, "com.disney.wdpro.park.fragments.BottomNavigationVistaFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BottomNavigationVistaFragment.kt:114)");
            }
            dl.j.k(c0Var.f0(), v1.v.e(1376347955, true, new Function2() { // from class: com.disney.wdpro.park.fragments.a0
                public final Object invoke(Object obj, Object obj2) {
                    return c0.i0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, cl.c.i | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(final c0 c0Var, n1.m mVar, int i) {
        StateFlow stateFlowM;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1376347955, i, -1, "com.disney.wdpro.park.fragments.BottomNavigationVistaFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomNavigationVistaFragment.kt:116)");
            }
            v4 v4VarC = w5.a.c(c0Var.b0().getConfiguration(), new com.disney.wdpro.support.bottombar.w(CollectionsKt.emptyList()), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar, com.disney.wdpro.support.bottombar.w.$stable << 3, 14);
            com.disney.wdpro.support.util.gradient.b bVarC0 = c0Var.c0();
            if (bVarC0 == null || (stateFlowM = bVarC0.a()) == null) {
                stateFlowM = zm0.k.M(Boolean.TRUE);
            }
            v4 v4VarC2 = w5.a.c(stateFlowM, Boolean.TRUE, (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar, 48, 14);
            if (j0(v4VarC).b().isEmpty()) {
                mVar.s(-1276107089);
            } else {
                mVar.s(-1269951388);
                mVar.s(-179507965);
                List listB = j0(v4VarC).b();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                final int i2 = 0;
                for (Object obj : listB) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    com.disney.wdpro.support.bottombar.k0 k0Var = (com.disney.wdpro.support.bottombar.k0) obj;
                    mk.g.a aVar = mk.g.l;
                    String strF = k0Var.f();
                    mk.f fVar = new mk.f(k0Var.l(), k0Var.k());
                    mk.f fVar2 = new mk.f(k0Var.o(), k0Var.n());
                    boolean z = i2 == c0Var.e0();
                    boolean zP = mVar.P(c0Var) | mVar.w(i2);
                    Object objN = mVar.N();
                    if (zP || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.park.fragments.b0
                            public final Object invoke() {
                                return c0.l0(this.a, i2);
                            }
                        };
                        mVar.G(objN);
                    }
                    arrayList.add(mk.g.a.b(aVar, strF, fVar, fVar2, z, (Function0) objN, k0Var.m(), k0Var.h(), k0Var.j(), k0Var.i(), (Integer) null, (Integer) null, 1536, (Object) null));
                    i2 = i3;
                }
                mVar.q();
                ok.e.e(new ok.k(arrayList), androidx.compose.ui.e.a, k0(v4VarC2), mVar, ok.k.b | 48, 0);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final com.disney.wdpro.support.bottombar.w j0(v4<com.disney.wdpro.support.bottombar.w> v4Var) {
        return (com.disney.wdpro.support.bottombar.w) v4Var.getValue();
    }

    private static final boolean k0(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(c0 c0Var, int i) {
        c0Var.m0(i);
        return Unit.INSTANCE;
    }

    private final void m0(int index) {
        com.disney.wdpro.support.bottombar.a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.B(index, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(c0 c0Var, Pair pair) {
        if (pair != null) {
            int iIntValue = ((Number) pair.component1()).intValue();
            c0Var.p0(iIntValue);
            currentTabPosition = iIntValue;
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(c0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, c0Var.new b(iIntValue, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(c0 c0Var, Pair pair) {
        if (pair != null) {
            int iIntValue = ((Number) pair.component1()).intValue();
            com.disney.wdpro.support.bottombar.b.a aVar = c0Var.tabSelectedListener;
            if (aVar != null) {
                aVar.a(iIntValue);
            } else {
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(c0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, c0Var.new c(iIntValue, null), 3, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void p0(int i) {
        this.selectedIndex.f(i);
    }

    @NotNull
    public final com.disney.wdpro.support.bottombar.x b0() {
        com.disney.wdpro.support.bottombar.x xVar = this.configSource;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configSource");
        return null;
    }

    @NotNull
    public final cl.c f0() {
        cl.c cVar = this.themeBridge;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeBridge");
        return null;
    }

    public void g(int position) {
        p0(position);
        currentTabPosition = position;
        com.disney.wdpro.support.bottombar.a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.B(position, false);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        com.disney.wdpro.support.util.gradient.a aVar = context instanceof com.disney.wdpro.support.util.gradient.a ? (com.disney.wdpro.support.util.gradient.a) context : null;
        if (aVar == null) {
            String simpleName = context.getClass().getSimpleName();
            String name = com.disney.wdpro.support.util.gradient.a.class.getName();
            StringBuilder sb = new StringBuilder();
            sb.append("Host activity ");
            sb.append(simpleName);
            sb.append(" does not implement ");
            sb.append(name);
            sb.append(". Gradient visibility will be defaulted to true.");
        } else {
            com.disney.wdpro.support.util.gradient.b bVarC0 = c0();
            if (bVarC0 != null) {
                bVarC0.b(aVar.tabGradientDefaults());
            }
        }
        this.gradientBehavior = aVar;
        this.viewModel = androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.support.bottombar.a.class);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        int i;
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            i = savedInstanceState.getInt("TAB_POSITION", currentTabPosition);
        } else {
            Bundle arguments = getArguments();
            i = arguments != null ? arguments.getInt("TAB_POSITION", currentTabPosition) : currentTabPosition;
        }
        p0(i);
        currentTabPosition = i;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        androidx.core.view.r0.A0(frameLayout, new androidx.core.view.d0() { // from class: com.disney.wdpro.park.fragments.w
            public final androidx.core.view.l1 a(View view, androidx.core.view.l1 l1Var) {
                return c0.g0(this.a, view, l1Var);
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.f3.d.b);
        composeView.setContent(v1.v.c(1692685230, true, new Function2() { // from class: com.disney.wdpro.park.fragments.x
            public final Object invoke(Object obj, Object obj2) {
                return c0.h0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        frameLayout.addView((View) composeView, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -2));
        return frameLayout;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("TAB_POSITION", e0());
        com.disney.wdpro.support.bottombar.a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        outState.putBundle(STATE_VIEWMODEL, aVar.saveState());
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.support.bottombar.a aVar = this.viewModel;
        com.disney.wdpro.support.bottombar.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        manage(aVar.C()).observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.y
            public final Object invoke(Object obj) {
                return c0.n0(this.a, (Pair) obj);
            }
        }));
        com.disney.wdpro.support.bottombar.a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar3 = null;
        }
        manage(aVar3.z()).observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.z
            public final Object invoke(Object obj) {
                return c0.o0(this.a, (Pair) obj);
            }
        }));
        if (savedInstanceState == null) {
            com.disney.wdpro.support.bottombar.a aVar4 = this.viewModel;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar4;
            }
            Bundle arguments = getArguments();
            aVar2.B(arguments != null ? arguments.getInt("TAB_POSITION", 0) : currentTabPosition, false);
            return;
        }
        Bundle bundle = savedInstanceState.getBundle(STATE_VIEWMODEL);
        if (bundle != null) {
            com.disney.wdpro.support.bottombar.a aVar5 = this.viewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar5;
            }
            aVar2.A(bundle);
        }
    }

    public void y(@NotNull com.disney.wdpro.support.bottombar.b.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tabSelectedListener = listener;
    }
}
