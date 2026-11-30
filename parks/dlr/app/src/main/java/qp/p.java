package qp;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.v1;
import c1.k0;
import c1.oa;
import com.disney.wdpro.fnb.commons.util.y;
import g3.u;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.g3;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.s;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lqp/q;", "model", StringUtils.EMPTY, "e", "(Lqp/q;Ln1/m;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnbConfirmationDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnbConfirmationDialog.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/dialog/FnbConfirmationDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,120:1\n1282#2,6:121\n1282#2,6:127\n1282#2,6:133\n1282#2,6:215\n113#3:139\n113#3:140\n113#3:225\n113#3:264\n113#3:265\n113#3:266\n87#4:141\n84#4,9:142\n94#4:274\n80#5,6:151\n87#5,3:166\n90#5,2:175\n80#5,6:188\n87#5,3:203\n90#5,2:212\n94#5:223\n80#5,6:237\n87#5,3:252\n90#5,2:261\n94#5:269\n94#5:273\n391#6,9:157\n400#6:177\n391#6,9:194\n400#6:214\n401#6,2:221\n391#6,9:243\n400#6:263\n401#6,2:267\n401#6,2:271\n4360#7,6:169\n4360#7,6:206\n4360#7,6:255\n70#8:178\n67#8,9:179\n77#8:224\n99#9:226\n95#9,10:227\n106#9:270\n*S KotlinDebug\n*F\n+ 1 FnbConfirmationDialog.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/dialog/FnbConfirmationDialogKt\n*L\n107#1:121,6\n111#1:127,6\n114#1:133,6\n65#1:215,6\n54#1:139\n57#1:140\n77#1:225\n83#1:264\n87#1:265\n89#1:266\n56#1:141\n56#1:142,9\n56#1:274\n56#1:151,6\n56#1:166,3\n56#1:175,2\n60#1:188,6\n60#1:203,3\n60#1:212,2\n60#1:223\n81#1:237,6\n81#1:252,3\n81#1:261,2\n81#1:269\n56#1:273\n56#1:157,9\n56#1:177\n60#1:194,9\n60#1:214\n60#1:221,2\n81#1:243,9\n81#1:263\n81#1:267,2\n56#1:271,2\n56#1:169,6\n60#1:206,6\n81#1:255,6\n60#1:178\n60#1:179,9\n60#1:224\n81#1:226\n81#1:227,10\n81#1:270\n*E\n"})
public final class p {
    public static final void e(@NotNull final FnbConfirmationDialogModel fnbConfirmationDialogModel, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(fnbConfirmationDialogModel, "model");
        n1.m mVarA = mVar.A(-1202136251);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(fnbConfirmationDialogModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1202136251, i2, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnbConfirmationDialog (FnbConfirmationDialog.kt:50)");
            }
            androidx.compose.ui.window.a.a(fnbConfirmationDialogModel.d(), (androidx.compose.ui.window.j) null, v.e(-1503142692, true, new Function2() { // from class: qp.l
                public final Object invoke(Object obj, Object obj2) {
                    return p.f(fnbConfirmationDialogModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 384, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qp.m
                public final Object invoke(Object obj, Object obj2) {
                    return p.i(fnbConfirmationDialogModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(final FnbConfirmationDialogModel fnbConfirmationDialogModel, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1503142692, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnbConfirmationDialog.<anonymous> (FnbConfirmationDialog.kt:52)");
            }
            k0.a((androidx.compose.ui.e) null, o0.h.d(x3.h.h(8)), 0L, 0L, (t) null, 0.0f, v.e(796055231, true, new Function2() { // from class: qp.n
                public final Object invoke(Object obj, Object obj2) {
                    return p.g(fnbConfirmationDialogModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1572864, 61);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final FnbConfirmationDialogModel fnbConfirmationDialogModel, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(796055231, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnbConfirmationDialog.<anonymous>.<anonymous> (FnbConfirmationDialog.kt:55)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarN = p2.n(aVar, x3.h.h(f));
            b2.e.a aVar2 = b2.e.a;
            b2.e.b bVarG = aVar2.g();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            d0 d0VarA = c0.a(jVar.k(), bVarG, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarN);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarH);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.ui.e eVarJ = z.j(androidx.compose.foundation.layout.w.a.h(aVar, aVar2.f()), false, (String) null, (g3.j) null, (f0.m) null, fnbConfirmationDialogModel.d(), 15, (Object) null);
            boolean zChanged = mVar.changed(fnbConfirmationDialogModel);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: qp.o
                    public final Object invoke(Object obj) {
                        return p.h(fnbConfirmationDialogModel, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(eVarJ, false, (Function1) objN, 1, (Object) null);
            int iN = y.n(fnbConfirmationDialogModel.getPeptasiaDismissIcon(), "E001");
            if (iN < 0 || iN > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + iN);
            }
            oa.l(String.valueOf((char) iN), eVarF, n3.a.C(), x3.w.i(18), (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, g3.a(), mVar, 3456, 1572864, 65008);
            mVar.i();
            oa.l(fnbConfirmationDialogModel.getMessage(), p2.r(aVar, 0.0f, x3.h.h(4), 0.0f, x3.h.h(f), 5, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(g3.m(), n3.a.C(), 0L, (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVar, 48, 0, 65532);
            d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVar, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF3 = mVar.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar, aVar);
            Function0 function0A3 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A3);
            } else {
                mVar.g();
            }
            n1.m mVarA3 = z4.a(mVar);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            float f2 = 35;
            float f3 = 13;
            kotlin.u.c(null, p2.f(x3.h.h(f2), x3.h.h(f3)), fnbConfirmationDialogModel.getNegativeCta(), 0L, fnbConfirmationDialogModel.d(), false, false, mVar, 48, 105);
            l3.a(i3.w(aVar, x3.h.h(f)), mVar, 6);
            r.c(null, p2.f(x3.h.h(f2), x3.h.h(f3)), fnbConfirmationDialogModel.getPositiveCta(), 0L, fnbConfirmationDialogModel.e(), false, false, null, mVar, 48, 233);
            mVar.i();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(FnbConfirmationDialogModel fnbConfirmationDialogModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, fnbConfirmationDialogModel.getAccessibilityDismiss());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(FnbConfirmationDialogModel fnbConfirmationDialogModel, int i, n1.m mVar, int i2) {
        e(fnbConfirmationDialogModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
