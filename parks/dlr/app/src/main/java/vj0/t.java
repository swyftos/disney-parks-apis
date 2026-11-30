package vj0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import g3.d0;
import g3.g0;
import i1.jg;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Luj0/q;", "viewMode", "", "c", "(Luj0/q;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatTitle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatTitle.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/PreChatTitleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,32:1\n1282#2,6:33\n*S KotlinDebug\n*F\n+ 1 PreChatTitle.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/PreChatTitleKt\n*L\n25#1:33,6\n*E\n"})
public final class t {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(@NotNull final uj0.q qVar, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(qVar, "viewMode");
        n1.m mVarA = mVar.A(-1578967174);
        if ((i & 6) == 0) {
            i2 = (mVarA.w(qVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1578967174, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.PreChatTitle (PreChatTitle.kt:18)");
            }
            androidx.compose.ui.e eVarN = p2.n(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), zj0.a.c.a.a());
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: vj0.r
                    public final Object invoke(Object obj) {
                        return t.d((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarN, false, (Function1) objN, 1, (Object) null);
            int iA = u3.j.b.a();
            String strF = xj0.a.f(qVar, mVarA, i2 & 14);
            z7 z7Var = z7.a;
            int i3 = z7.b;
            mVar2 = mVarA;
            jg.j(strF, eVarF, zj0.k.j(z7Var, mVarA, i3).getPreChat().getPrechatText(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVarA, i3).A(), mVar2, 0, 0, 130040);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vj0.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(qVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.l0(g0Var, g3.g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(uj0.q qVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        c(qVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
