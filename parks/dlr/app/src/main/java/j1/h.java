package j1;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.v4;
import p008n1.w3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "listenToTouchExplorationState", "listenToSwitchAccessState", "listenToVoiceAccessState", "Ln1/v4;", "n", "(ZZZLn1/m;II)Ln1/v4;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lkotlin/Function1;", "Landroidx/lifecycle/u$a;", "", "handleEvent", "Lkotlin/Function0;", "onDispose", "h", "(Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityServiceStateProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,208:1\n75#2:209\n75#2:216\n1282#3,6:210\n1282#3,6:217\n1282#3,6:223\n1282#3,6:229\n1282#3,6:235\n1282#3,6:241\n66#4,5:247\n*S KotlinDebug\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n48#1:209\n66#1:216\n53#1:210,6\n67#1:217,6\n72#1:223,6\n81#1:229,6\n82#1:235,6\n84#1:241,6\n87#1:247,5\n*E\n"})
public final class h {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"j1/h$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n1#1,69:1\n88#2,3:70\n*E\n"})
    public static final class a implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f16518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.e0 f16519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.b0 f16520c;

        public a(Function0 function0, androidx.lifecycle.e0 e0Var, androidx.lifecycle.b0 b0Var) {
            this.f16518a = function0;
            this.f16519b = e0Var;
            this.f16520c = b0Var;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f16518a.invoke();
            this.f16519b.getLifecycle().d(this.f16520c);
        }
    }

    private static final void h(final androidx.lifecycle.e0 e0Var, final Function1<? super androidx.lifecycle.u.a, Unit> function1, final Function0<Unit> function0, p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(-1868327245);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(e0Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function1) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function0) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                Object objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: j1.c
                        public final Object invoke(Object obj) {
                            return h.l((androidx.lifecycle.u.a) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                function1 = (Function1) objN;
            }
            if (i10 != 0) {
                Object objN2 = mVarA.N();
                if (objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = new Function0() { // from class: j1.d
                        public final Object invoke() {
                            return h.m();
                        }
                    };
                    mVarA.G(objN2);
                }
                function0 = (Function0) objN2;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1868327245, i8, -1, "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)");
            }
            boolean zP = ((i8 & 112) == 32) | mVarA.P(e0Var) | ((i8 & 896) == 256);
            Object objN3 = mVarA.N();
            if (zP || objN3 == p008n1.m.INSTANCE.a()) {
                objN3 = new Function1() { // from class: j1.e
                    public final Object invoke(Object obj) {
                        return h.i(e0Var, function1, function0, (p008n1.w0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            p008n1.Function0.c(e0Var, (Function1) objN3, mVarA, i8 & 14);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        final Function1<? super androidx.lifecycle.u.a, Unit> function2 = function1;
        final Function0<Unit> function3 = function0;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j1.f
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(e0Var, function2, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 i(androidx.lifecycle.e0 e0Var, final Function1 function1, Function0 function0, p008n1.w0 w0Var) {
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0() { // from class: j1.g
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                h.j(function1, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new a(function0, e0Var, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Function1 function1, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        function1.invoke(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.lifecycle.e0 e0Var, Function1 function1, Function0 function0, int i6, int i7, p008n1.m mVar, int i8) {
        h(e0Var, function1, function0, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.lifecycle.u.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m() {
        return Unit.INSTANCE;
    }

    @NotNull
    public static final v4<Boolean> n(boolean z5, boolean z6, boolean z7, @Nullable p008n1.m mVar, int i6, int i7) {
        boolean z8 = true;
        if ((i7 & 1) != 0) {
            z5 = true;
        }
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        if ((i7 & 4) != 0) {
            z7 = true;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(432241692, i6, -1, "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)");
        }
        Object systemService = ((Context) mVar.l(AndroidCompositionLocals_androidKt.g())).getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        final AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        boolean z9 = ((((i6 & 14) ^ 6) > 4 && mVar.t(z5)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && mVar.t(z6)) || (i6 & 48) == 32);
        if ((((i6 & 896) ^ 384) <= 256 || !mVar.t(z7)) && (i6 & 384) != 256) {
            z8 = false;
        }
        boolean z10 = z9 | z8;
        Object objN = mVar.N();
        if (z10 || objN == p008n1.m.INSTANCE.a()) {
            objN = new q1(z5, z6, z7);
            mVar.G(objN);
        }
        final q1 q1Var = (q1) objN;
        androidx.lifecycle.e0 e0Var = (androidx.lifecycle.e0) mVar.l(w5.s.c());
        boolean zChanged = mVar.changed(q1Var) | mVar.P(accessibilityManager);
        Object objN2 = mVar.N();
        if (zChanged || objN2 == p008n1.m.INSTANCE.a()) {
            objN2 = new Function1() { // from class: j1.a
                public final Object invoke(Object obj) {
                    return h.o(q1Var, accessibilityManager, (androidx.lifecycle.u.a) obj);
                }
            };
            mVar.G(objN2);
        }
        Function1 function1 = (Function1) objN2;
        boolean zChanged2 = mVar.changed(q1Var) | mVar.P(accessibilityManager);
        Object objN3 = mVar.N();
        if (zChanged2 || objN3 == p008n1.m.INSTANCE.a()) {
            objN3 = new Function0() { // from class: j1.b
                public final Object invoke() {
                    return h.p(q1Var, accessibilityManager);
                }
            };
            mVar.G(objN3);
        }
        h(e0Var, function1, (Function0) objN3, mVar, 0, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return q1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(q1 q1Var, AccessibilityManager accessibilityManager, androidx.lifecycle.u.a aVar) {
        if (aVar == androidx.lifecycle.u.a.ON_RESUME) {
            q1Var.B(accessibilityManager);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(q1 q1Var, AccessibilityManager accessibilityManager) {
        q1Var.D(accessibilityManager);
        return Unit.INSTANCE;
    }
}
