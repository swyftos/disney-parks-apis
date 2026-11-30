package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAPaymentTransactionDetailModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAPaymentTransactionDetailsComposeKt;
import g3.u;
import j3.g3;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;", "data", "", "MAPaymentTransactionDetailsCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPaymentTransactionDetailsCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPaymentTransactionDetailsCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAPaymentTransactionDetailsComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,118:1\n113#2:119\n113#2:120\n113#2:121\n113#2:122\n113#2:198\n113#2:199\n113#2:237\n113#2:238\n113#2:239\n113#2:254\n87#3:123\n84#3,9:124\n87#3:160\n83#3,10:161\n94#3:253\n94#3:270\n80#4,6:133\n87#4,3:148\n90#4,2:157\n80#4,6:171\n87#4,3:186\n90#4,2:195\n80#4,6:210\n87#4,3:225\n90#4,2:234\n94#4:248\n94#4:252\n94#4:269\n391#5,9:139\n400#5:159\n391#5,9:177\n400#5:197\n391#5,9:216\n400#5:236\n401#5,2:246\n401#5,2:250\n401#5,2:267\n4360#6,6:151\n4360#6,6:189\n4360#6,6:228\n99#7:200\n96#7,9:201\n106#7:249\n1282#8,6:240\n1282#8,6:255\n1282#8,6:261\n*S KotlinDebug\n*F\n+ 1 MAPaymentTransactionDetailsCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAPaymentTransactionDetailsComposeKt\n*L\n34#1:119\n35#1:120\n36#1:121\n37#1:122\n55#1:198\n56#1:199\n63#1:237\n64#1:238\n71#1:239\n89#1:254\n31#1:123\n31#1:124,9\n41#1:160\n41#1:161,10\n41#1:253\n31#1:270\n31#1:133,6\n31#1:148,3\n31#1:157,2\n41#1:171,6\n41#1:186,3\n41#1:195,2\n52#1:210,6\n52#1:225,3\n52#1:234,2\n52#1:248\n41#1:252\n31#1:269\n31#1:139,9\n31#1:159\n41#1:177,9\n41#1:197\n52#1:216,9\n52#1:236\n52#1:246,2\n41#1:250,2\n31#1:267,2\n31#1:151,6\n41#1:189,6\n52#1:228,6\n52#1:200\n52#1:201,9\n52#1:249\n73#1:240,6\n90#1:255,6\n103#1:261,6\n*E\n"})
public final class MAPaymentTransactionDetailsComposeKt {
    public static final void MAPaymentTransactionDetailsCompose(@Nullable e eVar, @NotNull final MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, @Nullable m mVar, final int i, final int i2) {
        final e eVar2;
        int i3;
        m mVar2;
        Intrinsics.checkNotNullParameter(mAPaymentTransactionDetailModel, "data");
        m mVarA = mVar.A(1961596471);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mAPaymentTransactionDetailModel) : mVarA.P(mAPaymentTransactionDetailModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar3 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1961596471, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAPaymentTransactionDetailsCompose (MAPaymentTransactionDetailsCompose.kt:29)");
            }
            float f = 20;
            float f2 = 16;
            e eVarD = h.d(p2.q(eVar3, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), i0.b.k(), (x1) null, 2, (Object) null);
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarD);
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
            d0 d0VarA2 = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, aVar3);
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
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            String text = mAPaymentTransactionDetailModel.getPaidWith().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null);
            u3.j.a aVar4 = u3.j.b;
            oa.l(text, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var, mVarA, 0, 0, 65022);
            e eVarH = i3.h(p2.r(aVar3, 0.0f, x3.h.h(f2), 0.0f, x3.h.h(f), 5, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarB = c3.b(jVar.j(), aVar.l(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarH);
            Function0 function0A3 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarB, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            MAAssetComposableKt.MAAssetComposable(g3Var2.b(i3.t(aVar3, x3.h.h(45), x3.h.h(28)), aVar.i()), mAPaymentTransactionDetailModel.getCardAsset(), (String) null, (x2.h) null, mVarA, 0, 12);
            e eVarB = g3Var2.b(p2.r(aVar3, x3.h.h(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar.i());
            int i5 = i3 & 112;
            boolean z = i5 == 32 || ((i3 & 64) != 0 && mVarA.P(mAPaymentTransactionDetailModel));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: rz.b0
                    public final Object invoke(Object obj) {
                        return MAPaymentTransactionDetailsComposeKt.MAPaymentTransactionDetailsCompose$lambda$0$0$0$0$0(mAPaymentTransactionDetailModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarF = u.f(eVarB, false, (Function1) objN, 1, (Object) null);
            String text2 = mAPaymentTransactionDetailModel.getCardEndDescription().getText();
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            e eVar4 = eVar3;
            int i6 = i3;
            oa.l(text2, eVarF, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.c()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65020);
            mVarA.i();
            mVarA.i();
            e eVarR = p2.r(aVar3, 0.0f, 0.0f, 0.0f, x3.h.h(4), 7, (Object) null);
            boolean z2 = i5 == 32 || ((i6 & 64) != 0 && mVarA.P(mAPaymentTransactionDetailModel));
            Object objN2 = mVarA.N();
            if (z2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: rz.c0
                    public final Object invoke(Object obj) {
                        return MAPaymentTransactionDetailsComposeKt.MAPaymentTransactionDetailsCompose$lambda$0$1$0(mAPaymentTransactionDetailModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(mAPaymentTransactionDetailModel.getAuthorizationNumber().getText(), u.f(eVarR, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65020);
            boolean z3 = i5 == 32 || ((i6 & 64) != 0 && mVarA.P(mAPaymentTransactionDetailModel));
            Object objN3 = mVarA.N();
            if (z3 || objN3 == m.a.a()) {
                objN3 = new Function1() { // from class: rz.d0
                    public final Object invoke(Object obj) {
                        return MAPaymentTransactionDetailsComposeKt.MAPaymentTransactionDetailsCompose$lambda$0$2$0(mAPaymentTransactionDetailModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            mVar2 = mVarA;
            oa.l(mAPaymentTransactionDetailModel.getReferenceRetrievalNumber().getText(), u.f(aVar3, false, (Function1) objN3, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65020);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.e0
                public final Object invoke(Object obj, Object obj2) {
                    return MAPaymentTransactionDetailsComposeKt.MAPaymentTransactionDetailsCompose$lambda$1(eVar2, mAPaymentTransactionDetailModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPaymentTransactionDetailsCompose$lambda$0$0$0$0$0(MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAPaymentTransactionDetailModel.getCardEndDescription().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPaymentTransactionDetailsCompose$lambda$0$1$0(MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAPaymentTransactionDetailModel.getAuthorizationNumber().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPaymentTransactionDetailsCompose$lambda$0$2$0(MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAPaymentTransactionDetailModel.getReferenceRetrievalNumber().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPaymentTransactionDetailsCompose$lambda$1(e eVar, MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, int i, int i2, m mVar, int i3) {
        MAPaymentTransactionDetailsCompose(eVar, mAPaymentTransactionDetailModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
