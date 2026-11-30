package k1;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.a;
import d.e;
import d.x;
import h.h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aN\u0010\n\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "permission", "Lkotlin/Function0;", "", "onDenied", "onGranted", "Lkotlin/Function1;", "Lnj0/v1;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "", "isPermissionGranted", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionGate.kt\ncom/salesforce/android/smi/ui/internal/common/component/PermissionGateKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,52:1\n75#2:53\n1282#3,6:54\n1282#3,6:60\n1282#3,6:66\n85#4:72\n117#4,2:73\n*S KotlinDebug\n*F\n+ 1 PermissionGate.kt\ncom/salesforce/android/smi/ui/internal/common/component/PermissionGateKt\n*L\n23#1:53\n25#1:54,6\n34#1:60,6\n38#1:66,6\n25#1:72\n25#1:73,2\n*E\n"})
public final class u1 {
    public static final void d(final String str, final Function0<Unit> function0, final Function0<Unit> function1, final Function3<? super PermissionGateScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onDenied");
        Intrinsics.checkNotNullParameter(function1, "onGranted");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerD = composer.D(817988310);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function3) ? 2048 : 1024;
        }
        int i3 = i2;
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            if (d.P()) {
                d.Y(817988310, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.PermissionGate (PermissionGate.kt:21)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.valueOf(str == null || a.checkSelfPermission(context, str) == 0), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            h hVar = new h();
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: nj0.r1
                    public final Object invoke(Object obj) {
                        return u1.g(o1Var, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO2);
            }
            final x xVarD = e.d(hVar, (Function1) objO2, composerD, 48);
            boolean zR = ((i3 & 14) == 4) | composerD.R(xVarD) | ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objO3 = composerD.O();
            if (zR || objO3 == aVar.a()) {
                Function0 function2 = new Function0() { // from class: nj0.s1
                    public final Object invoke() {
                        return u1.h(str, xVarD, function1, function0, o1Var);
                    }
                };
                composerD.I(function2);
                objO3 = function2;
            }
            function3.invoke(new PermissionGateScope((Function0) objO3), composerD, Integer.valueOf((i3 >> 6) & 112));
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.t1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.i(str, function0, function1, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean e(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void f(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(o1 o1Var, boolean z) {
        f(o1Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(String str, x xVar, Function0 function0, Function0 function1, o1 o1Var) throws NoWhenBranchMatchedException {
        if (str != null) {
            xVar.a(str);
        }
        boolean zE = e(o1Var);
        if (zE) {
            function0.invoke();
        } else {
            if (zE) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, Function0 function0, Function0 function1, Function3 function3, int i, Composer composer, int i2) {
        d(str, function0, function1, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
