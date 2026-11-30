package com.disney.commerce.hkdlcommercelib.view.collectable;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.d3;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import androidx.navigation.n0;
import androidx.navigation.v1;
import androidx.navigation.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardState;
import com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import g1.a2;
import g1.xh;
import g1.z7;
import g1.zb;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardFragmentArgs;", "args", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nCollectableRewardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableRewardFragment.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,51:1\n42#2,3:52\n68#3:55\n57#3,10:56\n1282#4,6:66\n*S KotlinDebug\n*F\n+ 1 CollectableRewardFragment.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardFragment\n*L\n18#1:52,3\n30#1:55\n30#1:56,10\n43#1:66,6\n*E\n"})
public final class CollectableRewardFragment extends Fragment implements TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(CollectableRewardFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m246invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    private final CollectableRewardFragmentArgs getArgs() {
        return (CollectableRewardFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(final CollectableRewardFragment collectableRewardFragment, final n0 n0Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(962043844, i, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardFragment.onCreateView.<anonymous>.<anonymous> (CollectableRewardFragment.kt:28)");
            }
            z7.g((a2) null, (zb) null, (xh) null, v.e(918379928, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.b
                public final Object invoke(Object obj, Object obj2) {
                    return CollectableRewardFragment.onCreateView$lambda$0$0$0(this.a, n0Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 3072, 7);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0(CollectableRewardFragment collectableRewardFragment, final n0 n0Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(918379928, i, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (CollectableRewardFragment.kt:29)");
            }
            u1.c factory = CollectableRewardViewModel.INSTANCE.getFactory();
            s sVarC = u5.b.a.c(composer, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            CollectableRewardViewModel collectableRewardViewModel = (CollectableRewardViewModel) u5.d.c(Reflection.getOrCreateKotlinClass(CollectableRewardViewModel.class), sVarC, (String) null, factory, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composer, 0, 0);
            String collectableId = collectableRewardFragment.getArgs().getCollectableId();
            Intrinsics.checkNotNullExpressionValue(collectableId, "getCollectableId(...)");
            collectableRewardViewModel.setCollectable(collectableId, collectableRewardFragment.getArgs().getCreatedDatetime());
            CollectableRewardState collectableRewardState = (CollectableRewardState) d0.a(collectableRewardViewModel.getCollectableRewardState(), (CoroutineContext) null, composer, 0, 1).getValue();
            boolean zR = composer.R(n0Var);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.a
                    public final Object invoke() {
                        return CollectableRewardFragment.onCreateView$lambda$0$0$0$0$0(n0Var);
                    }
                };
                composer.I(objO);
            }
            CollectableRewardScreenKt.CollectableRewardScreen(collectableRewardState, (Function0) objO, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$0$0(n0 n0Var) {
        if (n0Var instanceof v1) {
            NavigationController.popBackStack((v1) n0Var);
        } else {
            n0Var.S();
        }
        return Unit.INSTANCE;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "CollectableRewardFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CollectableRewardFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final n0 n0VarA = androidx.navigation.fragment.c.a(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(d3.d.b);
        composeView.setContent(v.c(962043844, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.c
            public final Object invoke(Object obj, Object obj2) {
                return CollectableRewardFragment.onCreateView$lambda$0$0(this.a, n0VarA, (Composer) obj, ((Integer) obj2).intValue());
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
}
