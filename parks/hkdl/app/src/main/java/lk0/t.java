package lk0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import d3.f0;
import g1.af;
import g1.u7;
import k1.d3;
import k1.k2;
import k3.d0;
import k3.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkk0/q;", "viewMode", "", "c", "(Lkk0/q;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatTitle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatTitle.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/PreChatTitleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,32:1\n1282#2,6:33\n*S KotlinDebug\n*F\n+ 1 PreChatTitle.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/PreChatTitleKt\n*L\n25#1:33,6\n*E\n"})
public final class t {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(final kk0.q qVar, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(qVar, "viewMode");
        Composer composerD = composer.D(-1578967174);
        if ((i & 6) == 0) {
            i2 = (composerD.z(qVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1578967174, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.PreChatTitle (PreChatTitle.kt:18)");
            }
            Modifier modifierN = o2.n(g3.h(Modifier.a, 0.0f, 1, (Object) null), pk0.a.c.a.a());
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: lk0.r
                    public final Object invoke(Object obj) {
                        return t.d((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierN, false, (Function1) objO, 1, (Object) null);
            int iA = r3.j.b.a();
            String strF = nk0.a.f(qVar, composerD, i2 & 14);
            u7 u7Var = u7.a;
            int i3 = u7.b;
            composer2 = composerD;
            af.g(strF, modifierF, pk0.k.j(u7Var, composerD, i3).getPreChat().getPrechatText(), (i3) null, 0L, (y) null, (d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composerD, i3).y(), composer2, 0, 0, 130040);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: lk0.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(qVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(kk0.q qVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        c(qVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
