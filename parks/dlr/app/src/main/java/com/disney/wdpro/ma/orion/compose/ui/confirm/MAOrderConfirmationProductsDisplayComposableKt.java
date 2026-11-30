package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmationProductsDisplayComposableKt;
import com.looksery.sdk.touch.Gestures;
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
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;", "data", "Lkotlin/Function0;", "", "onSeeImportantDetailsClicked", "MAOrderConfirmationProductsDisplayComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAOrderConfirmationProductsDisplayComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAOrderConfirmationProductsDisplayComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductsDisplayComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,138:1\n113#2:139\n113#2:140\n113#2:184\n113#2:191\n113#2:228\n113#2:233\n87#3:141\n84#3,9:142\n94#3:255\n80#4,6:151\n87#4,3:166\n90#4,2:175\n80#4,6:201\n87#4,3:216\n90#4,2:225\n94#4:231\n94#4:254\n391#5,9:157\n400#5:177\n391#5,9:207\n400#5:227\n401#5,2:229\n401#5,2:252\n4360#6,6:169\n4360#6,6:219\n1282#7,6:178\n1282#7,6:185\n1282#7,6:234\n1282#7,6:240\n1282#7,6:246\n99#8:192\n97#8,8:193\n106#8:232\n*S KotlinDebug\n*F\n+ 1 MAOrderConfirmationProductsDisplayComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductsDisplayComposableKt\n*L\n41#1:139\n42#1:140\n59#1:184\n74#1:191\n90#1:228\n105#1:233\n37#1:141\n37#1:142,9\n37#1:255\n37#1:151,6\n37#1:166,3\n37#1:175,2\n71#1:201,6\n71#1:216,3\n71#1:225,2\n71#1:231\n37#1:254\n37#1:157,9\n37#1:177\n71#1:207,9\n71#1:227\n71#1:229,2\n37#1:252,2\n37#1:169,6\n71#1:219,6\n45#1:178,6\n60#1:185,6\n109#1:234,6\n107#1:240,6\n112#1:246,6\n71#1:192\n71#1:193,8\n71#1:232\n*E\n"})
public final class MAOrderConfirmationProductsDisplayComposableKt {
    public static final void MAOrderConfirmationProductsDisplayComposable(@Nullable e eVar, @NotNull final MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, @NotNull final Function0<Unit> function0, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        Intrinsics.checkNotNullParameter(mAOrderConfirmationProductDisplayData, "data");
        Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
        m mVarA = mVar.A(636326347);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAOrderConfirmationProductDisplayData) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(636326347, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmationProductsDisplayComposable (MAOrderConfirmationProductsDisplayComposable.kt:35)");
            }
            float f = 16;
            e eVarP = p2.p(p2.r(h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), 0.0f, x3.h.h(20), 0.0f, 0.0f, 13, (Object) null), x3.h.h(f), 0.0f, 2, (Object) null);
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarP);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            e.a aVar3 = e.a;
            boolean zP = mVarA.P(mAOrderConfirmationProductDisplayData);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: rz.m
                    public final Object invoke(Object obj) {
                        return MAOrderConfirmationProductsDisplayComposableKt.MAOrderConfirmationProductsDisplayComposable$lambda$0$0$0(mAOrderConfirmationProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarF = u.f(aVar3, false, (Function1) objN, 1, (Object) null);
            String text = mAOrderConfirmationProductDisplayData.getProductOptionsText().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, eVarF, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 0, 0, 65532);
            e eVarR = p2.r(aVar3, 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null);
            boolean zP2 = mVarA.P(mAOrderConfirmationProductDisplayData);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: rz.n
                    public final Object invoke(Object obj) {
                        return MAOrderConfirmationProductsDisplayComposableKt.MAOrderConfirmationProductsDisplayComposable$lambda$0$1$0(mAOrderConfirmationProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarF2 = u.f(eVarR, false, (Function1) objN2, 1, (Object) null);
            String text2 = mAOrderConfirmationProductDisplayData.getValidDateLabel().getText();
            e eVar5 = eVar4;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            int i5 = i3;
            oa.l(text2, eVarF2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65532);
            float f2 = 6;
            e eVarR2 = p2.r(i3.h(aVar3, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarB = c3.b(jVar.h(), aVar.l(), mVarA, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarR2);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            e eVarD = f3.d(g3Var, aVar3, 4.0f, false, 2, (Object) null);
            String guestNames = mAOrderConfirmationProductDisplayData.getGuestNames();
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
            u3.j.a aVar4 = u3.j.b;
            oa.l(guestNames, eVarD, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVarA, 0, 0, 65020);
            oa.l(mAOrderConfirmationProductDisplayData.getSubTotalPrice(), f3.d(g3Var, g3Var.b(p2.r(aVar3, x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar.a()), 1.0f, false, 2, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65020);
            mVarA.i();
            e eVarP2 = p2.p(aVar3, 0.0f, x3.h.h(f2), 1, (Object) null);
            int iA = g3.j.b.a();
            Object objN3 = mVarA.N();
            m.a aVar5 = m.a;
            if (objN3 == aVar5.a()) {
                objN3 = l.a();
                mVarA.G(objN3);
            }
            f0.m mVar3 = (f0.m) objN3;
            g3.j jVarJ = g3.j.j(iA);
            boolean z = (i5 & 896) == 256;
            Object objN4 = mVarA.N();
            if (z || objN4 == aVar5.a()) {
                objN4 = new Function0() { // from class: rz.o
                    public final Object invoke() {
                        return MAOrderConfirmationProductsDisplayComposableKt.MAOrderConfirmationProductsDisplayComposable$lambda$0$4$0(function0);
                    }
                };
                mVarA.G(objN4);
            }
            e eVarF3 = androidx.compose.foundation.z.f(eVarP2, mVar3, (e1) null, false, (String) null, jVarJ, (Function0) objN4, 12, (Object) null);
            boolean zP3 = mVarA.P(mAOrderConfirmationProductDisplayData);
            Object objN5 = mVarA.N();
            if (zP3 || objN5 == aVar5.a()) {
                objN5 = new Function1() { // from class: rz.p
                    public final Object invoke(Object obj) {
                        return MAOrderConfirmationProductsDisplayComposableKt.MAOrderConfirmationProductsDisplayComposable$lambda$0$5$0(mAOrderConfirmationProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN5);
            }
            mVar2 = mVarA;
            oa.l(mAOrderConfirmationProductDisplayData.getImportantDetailsCTA().getText(), u.c(eVarF3, (Function1) objN5), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65020);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.q
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrderConfirmationProductsDisplayComposableKt.MAOrderConfirmationProductsDisplayComposable$lambda$1(eVar3, mAOrderConfirmationProductDisplayData, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmationProductsDisplayComposable$lambda$0$0$0(MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        g3.d0.f0(g0Var, mAOrderConfirmationProductDisplayData.getProductOptionsText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmationProductsDisplayComposable$lambda$0$1$0(MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAOrderConfirmationProductDisplayData.getValidDateLabel().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmationProductsDisplayComposable$lambda$0$4$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmationProductsDisplayComposable$lambda$0$5$0(MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, mAOrderConfirmationProductDisplayData.getImportantDetailsCTA().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmationProductsDisplayComposable$lambda$1(e eVar, MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, Function0 function0, int i, int i2, m mVar, int i3) {
        MAOrderConfirmationProductsDisplayComposable(eVar, mAOrderConfirmationProductDisplayData, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
