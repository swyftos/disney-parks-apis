package h1;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "listenToTouchExplorationState", "listenToSwitchAccessState", "listenToVoiceAccessState", "Lk1/n3;", "n", "(ZZZLandroidx/compose/runtime/Composer;II)Lk1/n3;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lkotlin/Function1;", "Landroidx/lifecycle/u$a;", "", "handleEvent", "Lkotlin/Function0;", "onDispose", "h", "(Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityServiceStateProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,208:1\n75#2:209\n75#2:216\n1282#3,6:210\n1282#3,6:217\n1282#3,6:223\n1282#3,6:229\n1282#3,6:235\n1282#3,6:241\n66#4,5:247\n*S KotlinDebug\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n48#1:209\n66#1:216\n53#1:210,6\n67#1:217,6\n72#1:223,6\n81#1:229,6\n82#1:235,6\n84#1:241,6\n87#1:247,5\n*E\n"})
public final class h {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"h1/h$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n1#1,69:1\n88#2,3:70\n*E\n"})
    public static final class a implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f16158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.p001lifecycle.e0 f16159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.p001lifecycle.b0 f16160c;

        public a(Function0 function0, androidx.p001lifecycle.e0 e0Var, androidx.p001lifecycle.b0 b0Var) {
            this.f16158a = function0;
            this.f16159b = e0Var;
            this.f16160c = b0Var;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f16158a.invoke();
            this.f16159b.getLifecycle().d(this.f16160c);
        }
    }

    private static final void h(final androidx.p001lifecycle.e0 e0Var, final Function1<? super androidx.lifecycle.u.a, Unit> function1, final Function0<Unit> function0, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(-1868327245);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(e0Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function1) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(function0) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                Object objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: h1.a
                        public final Object invoke(Object obj) {
                            return h.l((androidx.lifecycle.u.a) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function1 = (Function1) objO;
            }
            if (i10 != 0) {
                Object objO2 = composerD.O();
                if (objO2 == Composer.INSTANCE.a()) {
                    objO2 = new Function0() { // from class: h1.b
                        public final Object invoke() {
                            return h.m();
                        }
                    };
                    composerD.I(objO2);
                }
                function0 = (Function0) objO2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1868327245, i8, -1, "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)");
            }
            boolean zR = ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | composerD.R(e0Var) | ((i8 & 896) == 256);
            Object objO3 = composerD.O();
            if (zR || objO3 == Composer.INSTANCE.a()) {
                objO3 = new Function1() { // from class: h1.c
                    public final Object invoke(Object obj) {
                        return h.i(e0Var, function1, function0, (p008k1.n0) obj);
                    }
                };
                composerD.I(objO3);
            }
            p008k1.Function0.c(e0Var, (Function1) objO3, composerD, i8 & 14);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final Function1<? super androidx.lifecycle.u.a, Unit> function2 = function1;
        final Function0<Unit> function3 = function0;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.d
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(e0Var, function2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 i(androidx.p001lifecycle.e0 e0Var, final Function1 function1, Function0 function0, p008k1.n0 n0Var) {
        androidx.p001lifecycle.b0 b0Var = new androidx.p001lifecycle.b0() { // from class: h1.e
            @Override // androidx.p001lifecycle.b0
            public final void onStateChanged(androidx.p001lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                h.j(function1, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new a(function0, e0Var, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Function1 function1, androidx.p001lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        function1.invoke(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.p001lifecycle.e0 e0Var, Function1 function1, Function0 function0, int i6, int i7, Composer composer, int i8) {
        h(e0Var, function1, function0, composer, p008k1.k2.a(i6 | 1), i7);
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

    public static final n3<Boolean> n(boolean z6, boolean z7, boolean z8, Composer composer, int i6, int i7) {
        boolean z9 = true;
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        if ((i7 & 2) != 0) {
            z7 = true;
        }
        if ((i7 & 4) != 0) {
            z8 = true;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(432241692, i6, -1, "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)");
        }
        Object systemService = ((Context) composer.p(AndroidCompositionLocals_androidKt.g())).getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        final AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        boolean z10 = ((((i6 & 14) ^ 6) > 4 && composer.w(z6)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.w(z7)) || (i6 & 48) == 32);
        if ((((i6 & 896) ^ 384) <= 256 || !composer.w(z8)) && (i6 & 384) != 256) {
            z9 = false;
        }
        boolean z11 = z10 | z9;
        Object objO = composer.O();
        if (z11 || objO == Composer.INSTANCE.a()) {
            objO = new q1(z6, z7, z8);
            composer.I(objO);
        }
        final q1 q1Var = (q1) objO;
        androidx.p001lifecycle.e0 e0Var = (androidx.p001lifecycle.e0) composer.p(q5.p.c());
        boolean zChanged = composer.changed(q1Var) | composer.R(accessibilityManager);
        Object objO2 = composer.O();
        if (zChanged || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function1() { // from class: h1.f
                public final Object invoke(Object obj) {
                    return h.o(q1Var, accessibilityManager, (androidx.lifecycle.u.a) obj);
                }
            };
            composer.I(objO2);
        }
        Function1 function1 = (Function1) objO2;
        boolean zChanged2 = composer.changed(q1Var) | composer.R(accessibilityManager);
        Object objO3 = composer.O();
        if (zChanged2 || objO3 == Composer.INSTANCE.a()) {
            objO3 = new Function0() { // from class: h1.g
                public final Object invoke() {
                    return h.p(q1Var, accessibilityManager);
                }
            };
            composer.I(objO3);
        }
        h(e0Var, function1, (Function0) objO3, composer, 0, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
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
