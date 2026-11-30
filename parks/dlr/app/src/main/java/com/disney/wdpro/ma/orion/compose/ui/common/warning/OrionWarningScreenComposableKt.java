package com.disney.wdpro.ma.orion.compose.ui.common.warning;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningScreenComposableKt;
import com.looksery.sdk.touch.Gestures;
import e3.a;
import f0.l;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionWarningScreenConfig;", "config", "Lkotlin/Function0;", "", "onLinkClicked", "OrionWarningScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionWarningScreenConfig;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "data", "OrionWarningScreenComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionWarningScreenConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionWarningScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionWarningScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionWarningScreenComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,148:1\n113#2:149\n113#2:193\n113#2:194\n113#2:236\n113#2:286\n113#2:293\n1282#3,6:150\n1282#3,6:274\n1282#3,6:280\n1282#3,6:287\n1282#3,6:294\n99#4:156\n96#4,9:157\n106#4:307\n80#5,6:166\n87#5,3:181\n90#5,2:190\n80#5,6:205\n87#5,3:220\n90#5,2:229\n94#5:234\n80#5,6:247\n87#5,3:262\n90#5,2:271\n94#5:302\n94#5:306\n391#6,9:172\n400#6:192\n391#6,9:211\n400#6,3:231\n391#6,9:253\n400#6:273\n401#6,2:300\n401#6,2:304\n4360#7,6:184\n4360#7,6:223\n4360#7,6:265\n87#8:195\n84#8,9:196\n94#8:235\n87#8:237\n84#8,9:238\n94#8:303\n*S KotlinDebug\n*F\n+ 1 OrionWarningScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionWarningScreenComposableKt\n*L\n55#1:149\n66#1:193\n68#1:194\n79#1:236\n106#1:286\n123#1:293\n144#1:150,6\n90#1:274,6\n102#1:280,6\n118#1:287,6\n125#1:294,6\n57#1:156\n57#1:157,9\n57#1:307\n57#1:166,6\n57#1:181,3\n57#1:190,2\n60#1:205,6\n60#1:220,3\n60#1:229,2\n60#1:234\n76#1:247,6\n76#1:262,3\n76#1:271,2\n76#1:302\n57#1:306\n57#1:172,9\n57#1:192\n60#1:211,9\n60#1:231,3\n76#1:253,9\n76#1:273\n76#1:300,2\n57#1:304,2\n57#1:184,6\n60#1:223,6\n76#1:265,6\n60#1:195\n60#1:196,9\n60#1:235\n76#1:237\n76#1:238,9\n76#1:303\n*E\n"})
public final class OrionWarningScreenComposableKt {
    public static final void OrionWarningScreenComposable(@Nullable e eVar, @NotNull final OrionWarningScreenConfig orionWarningScreenConfig, @NotNull final Function0<Unit> function0, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final e eVar2;
        Intrinsics.checkNotNullParameter(orionWarningScreenConfig, "config");
        Intrinsics.checkNotNullParameter(function0, "onLinkClicked");
        m mVarA = mVar.A(1984600309);
        if ((i & 48) == 0) {
            i3 = (mVarA.P(orionWarningScreenConfig) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 145) != 144, i3 & 1)) {
            e eVar3 = (i2 & 1) != 0 ? e.a : eVar;
            if (w.P()) {
                w.Y(1984600309, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningScreenComposable (OrionWarningScreenComposable.kt:47)");
            }
            v7.c(p2.n(h.d(i3.f(e.a, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(16)), (x1) null, 0L, 0L, (t) null, 0.0f, v.e(154658361, true, new Function2() { // from class: qz.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionWarningScreenComposableKt.OrionWarningScreenComposable$lambda$0(orionWarningScreenConfig, function0, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1572870, 62);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qz.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionWarningScreenComposableKt.OrionWarningScreenComposable$lambda$1(eVar2, orionWarningScreenConfig, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionWarningScreenComposable$lambda$0(final OrionWarningScreenConfig orionWarningScreenConfig, Function0 function0, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(154658361, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningScreenComposable.<anonymous> (OrionWarningScreenComposable.kt:56)");
            }
            e.a aVar = e.a;
            j jVar = j.a;
            j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(eVarJ, aVar2.l(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, aVar);
            g.a aVar3 = g.k0;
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
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            float f = 4;
            e eVarW = i3.w(p2.r(g3Var.b(aVar, aVar2.l()), 0.0f, 0.0f, x3.h.h(f), 0.0f, 11, (Object) null), x3.h.h(39));
            d0 d0VarA = c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            e eVarE2 = c.e(mVar, eVarW);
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
            m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g0 g0Var = g0.a;
            OrionWarningMessageIconKt.m276OrionAssetWithBackgroundComposable3JVO9M(a.a(R.color.hyperion_violet_200, mVar, 0), orionWarningScreenConfig.getIcon(), new OrionAssetWithBackgroundConfig(0.0f, 0.0f, 0.0f, 0.0f, null, 31, null), mVar, 0);
            mVar.i();
            e eVarB = g3Var.b(p2.r(aVar, x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar2.l());
            d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF3 = mVar.f();
            e eVarE3 = c.e(mVar, eVarB);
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
            m mVarA3 = z4.a(mVar);
            z4.b(mVarA3, d0VarA2, aVar3.e());
            z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            long jA = a.a(R.color.hyperion_color_slate_900, mVar, 0);
            long jI = x3.w.i(16);
            long jI2 = x3.w.i(24);
            boolean zP = mVar.P(orionWarningScreenConfig);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: qz.f
                    public final Object invoke(Object obj) {
                        return OrionWarningScreenComposableKt.OrionWarningScreenComposable$lambda$0$0$1$0$0(orionWarningScreenConfig, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarF = u.f(aVar, false, (Function1) objN, 1, (Object) null);
            MAHyperionTheme mAHyperionTheme = MAHyperionTheme.INSTANCE;
            int i2 = MAHyperionTheme.$stable;
            MAHyperionTypography typography = mAHyperionTheme.getTypography(mVar, i2);
            int i3 = MAHyperionTypography.$stable;
            j3.g3 avenirBlack900 = typography.getAvenirBlack900(mVar, i3);
            String text = orionWarningScreenConfig.getMessageTitle().getText();
            u3.j.a aVar4 = u3.j.b;
            oa.l(text, eVarF, jA, jI, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), jI2, 0, false, 0, 0, (Function1) null, avenirBlack900, mVar, 3072, 6, 63984);
            long jA2 = a.a(R.color.black, mVar, 0);
            long jI3 = x3.w.i(14);
            long jI4 = x3.w.i(21);
            boolean zP2 = mVar.P(orionWarningScreenConfig);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: qz.g
                    public final Object invoke(Object obj) {
                        return OrionWarningScreenComposableKt.OrionWarningScreenComposable$lambda$0$0$1$1$0(orionWarningScreenConfig, (g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            oa.l(orionWarningScreenConfig.getMessageDescription().getText(), p2.r(u.f(aVar, false, (Function1) objN2, 1, (Object) null), 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null), jA2, jI3, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), jI4, 0, false, 0, 0, (Function1) null, mAHyperionTheme.getTypography(mVar, i2).getAvenirRoman400(mVar, i3), mVar, 3072, 6, 63984);
            long jA3 = a.a(R.color.hyperion_color_blue_700, mVar, 0);
            long jI5 = x3.w.i(14);
            long jI6 = x3.w.i(21);
            Object objN3 = mVar.N();
            m.a aVar5 = m.a;
            if (objN3 == aVar5.a()) {
                objN3 = l.a();
                mVar.G(objN3);
            }
            e eVarR = p2.r(androidx.compose.foundation.z.f(aVar, (f0.m) objN3, (e1) null, false, (String) null, (g3.j) null, function0, 28, (Object) null), 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null);
            boolean zP3 = mVar.P(orionWarningScreenConfig);
            Object objN4 = mVar.N();
            if (zP3 || objN4 == aVar5.a()) {
                objN4 = new Function1() { // from class: qz.h
                    public final Object invoke(Object obj) {
                        return OrionWarningScreenComposableKt.OrionWarningScreenComposable$lambda$0$0$1$3$0(orionWarningScreenConfig, (g3.g0) obj);
                    }
                };
                mVar.G(objN4);
            }
            oa.l(orionWarningScreenConfig.getLink().getText(), u.f(eVarR, false, (Function1) objN4, 1, (Object) null), jA3, jI5, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), jI6, 0, false, 0, 0, (Function1) null, mAHyperionTheme.getTypography(mVar, i2).getAvenirHeavy700(mVar, i3), mVar, 3072, 6, 63984);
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
    public static final Unit OrionWarningScreenComposable$lambda$0$0$1$0$0(OrionWarningScreenConfig orionWarningScreenConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionWarningScreenConfig.getMessageTitle().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionWarningScreenComposable$lambda$0$0$1$1$0(OrionWarningScreenConfig orionWarningScreenConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionWarningScreenConfig.getMessageDescription().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionWarningScreenComposable$lambda$0$0$1$3$0(OrionWarningScreenConfig orionWarningScreenConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionWarningScreenConfig.getLink().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionWarningScreenComposable$lambda$1(e eVar, OrionWarningScreenConfig orionWarningScreenConfig, Function0 function0, int i, int i2, m mVar, int i3) {
        OrionWarningScreenComposable(eVar, orionWarningScreenConfig, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void OrionWarningScreenComposablePreview(@NotNull OrionWarningScreenConfig orionWarningScreenConfig, @Nullable m mVar, final int i) {
        int i2;
        final OrionWarningScreenConfig orionWarningScreenConfig2;
        Intrinsics.checkNotNullParameter(orionWarningScreenConfig, "data");
        m mVarA = mVar.A(-296309316);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionWarningScreenConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-296309316, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningScreenComposablePreview (OrionWarningScreenComposable.kt:140)");
            }
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function0() { // from class: qz.i
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            orionWarningScreenConfig2 = orionWarningScreenConfig;
            OrionWarningScreenComposable(null, orionWarningScreenConfig2, (Function0) objN, mVarA, ((i2 << 3) & 112) | 384, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            orionWarningScreenConfig2 = orionWarningScreenConfig;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qz.j
                public final Object invoke(Object obj, Object obj2) {
                    return OrionWarningScreenComposableKt.OrionWarningScreenComposablePreview$lambda$1(orionWarningScreenConfig2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionWarningScreenComposablePreview$lambda$1(OrionWarningScreenConfig orionWarningScreenConfig, int i, m mVar, int i2) {
        OrionWarningScreenComposablePreview(orionWarningScreenConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
