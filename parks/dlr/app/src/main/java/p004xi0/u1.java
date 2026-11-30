package p004xi0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.a;
import d.e;
import d.v;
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
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aN\u0010\n\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "permission", "Lkotlin/Function0;", "", "onDenied", "onGranted", "Lkotlin/Function1;", "Lxi0/v1;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "", "isPermissionGranted", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionGate.kt\ncom/salesforce/android/smi/ui/internal/common/component/PermissionGateKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,52:1\n75#2:53\n1282#3,6:54\n1282#3,6:60\n1282#3,6:66\n85#4:72\n117#4,2:73\n*S KotlinDebug\n*F\n+ 1 PermissionGate.kt\ncom/salesforce/android/smi/ui/internal/common/component/PermissionGateKt\n*L\n23#1:53\n25#1:54,6\n34#1:60,6\n38#1:66,6\n25#1:72\n25#1:73,2\n*E\n"})
public final class u1 {
    public static final void d(@Nullable final String str, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function3<? super PermissionGateScope, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onDenied");
        Intrinsics.checkNotNullParameter(function1, "onGranted");
        Intrinsics.checkNotNullParameter(function3, "content");
        m mVarA = mVar.A(817988310);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function3) ? NewHope.SENDB_BYTES : 1024;
        }
        int i3 = i2;
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            if (w.P()) {
                w.Y(817988310, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.PermissionGate (PermissionGate.kt:21)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.valueOf(str == null || a.checkSelfPermission(context, str) == 0), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            h hVar = new h();
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: xi0.r1
                    public final Object invoke(Object obj) {
                        return u1.g(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN2);
            }
            final v vVarD = e.d(hVar, (Function1) objN2, mVarA, 48);
            boolean zP = ((i3 & 14) == 4) | mVarA.P(vVarD) | ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar.a()) {
                Function0 function2 = new Function0() { // from class: xi0.s1
                    public final Object invoke() {
                        return u1.h(str, vVarD, function1, function0, b2Var);
                    }
                };
                mVarA.G(function2);
                objN3 = function2;
            }
            function3.invoke(new PermissionGateScope((Function0) objN3), mVarA, Integer.valueOf((i3 >> 6) & 112));
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.t1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.i(str, function0, function1, function3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean e(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void f(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(b2 b2Var, boolean z) {
        f(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(String str, v vVar, Function0 function0, Function0 function1, b2 b2Var) throws NoWhenBranchMatchedException {
        if (str != null) {
            vVar.a(str);
        }
        boolean zE = e(b2Var);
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
    public static final Unit i(String str, Function0 function0, Function0 function1, Function3 function3, int i, m mVar, int i2) {
        d(str, function0, function1, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
