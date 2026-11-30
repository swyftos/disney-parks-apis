package com.disney.wdpro.ma.orion.compose.ui.pam.confirm;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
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
import com.disney.wdpro.ma.orion.compose.models.confirm.pam.MAPamOrderConfirmationProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.MAPamOrderConfirmationProductsDisplayComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.model.SeeImportantDetailsConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import f0.l;
import g3.u;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/pam/MAPamOrderConfirmationProductDisplayData;", "data", "", "orderSequence", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/SeeImportantDetailsConfig;", "", "onSeeImportantDetailsClicked", "MAPamOrderConfirmationProductsDisplayComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/confirm/pam/MAPamOrderConfirmationProductDisplayData;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPamOrderConfirmationProductsDisplayComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPamOrderConfirmationProductsDisplayComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/confirm/MAPamOrderConfirmationProductsDisplayComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,153:1\n113#2:154\n113#2:155\n113#2:238\n113#2:250\n113#2:257\n113#2:294\n113#2:295\n113#2:300\n87#3:156\n84#3,9:157\n87#3:199\n83#3,10:200\n94#3:249\n94#3:322\n80#4,6:166\n87#4,3:181\n90#4,2:190\n80#4,6:210\n87#4,3:225\n90#4,2:234\n94#4:248\n80#4,6:267\n87#4,3:282\n90#4,2:291\n94#4:298\n94#4:321\n391#5,9:172\n400#5:192\n391#5,9:216\n400#5:236\n401#5,2:246\n391#5,9:273\n400#5:293\n401#5,2:296\n401#5,2:319\n4360#6,6:184\n4360#6,6:228\n4360#6,6:285\n1282#7,6:193\n1282#7,6:239\n1282#7,6:251\n1282#7,6:301\n1282#7,6:307\n1282#7,6:313\n1869#8:237\n1870#8:245\n99#9:258\n97#9,8:259\n106#9:299\n*S KotlinDebug\n*F\n+ 1 MAPamOrderConfirmationProductsDisplayComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/confirm/MAPamOrderConfirmationProductsDisplayComposableKt\n*L\n44#1:154\n45#1:155\n64#1:238\n80#1:250\n95#1:257\n99#1:294\n111#1:295\n125#1:300\n40#1:156\n40#1:157,9\n60#1:199\n60#1:200,10\n60#1:249\n40#1:322\n40#1:166,6\n40#1:181,3\n40#1:190,2\n60#1:210,6\n60#1:225,3\n60#1:234,2\n60#1:248\n92#1:267,6\n92#1:282,3\n92#1:291,2\n92#1:298\n40#1:321\n40#1:172,9\n40#1:192\n60#1:216,9\n60#1:236\n60#1:246,2\n92#1:273,9\n92#1:293\n92#1:296,2\n40#1:319,2\n40#1:184,6\n60#1:228,6\n92#1:285,6\n48#1:193,6\n65#1:239,6\n81#1:251,6\n135#1:301,6\n127#1:307,6\n138#1:313,6\n61#1:237\n61#1:245\n92#1:258\n92#1:259,8\n92#1:299\n*E\n"})
public final class MAPamOrderConfirmationProductsDisplayComposableKt {
    public static final void MAPamOrderConfirmationProductsDisplayComposable(@Nullable e eVar, @NotNull final MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, @NotNull final String str, @NotNull final Function1<? super SeeImportantDetailsConfig, Unit> function1, @Nullable m mVar, final int i, final int i2) {
        int i3;
        m mVar2;
        final e eVar2;
        Intrinsics.checkNotNullParameter(mAPamOrderConfirmationProductDisplayData, "data");
        Intrinsics.checkNotNullParameter(str, "orderSequence");
        Intrinsics.checkNotNullParameter(function1, "onSeeImportantDetailsClicked");
        m mVarA = mVar.A(-1151792857);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(mAPamOrderConfirmationProductDisplayData) : mVarA.P(mAPamOrderConfirmationProductDisplayData) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            e eVar3 = i4 != 0 ? e.a : eVar;
            if (w.P()) {
                w.Y(-1151792857, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.confirm.MAPamOrderConfirmationProductsDisplayComposable (MAPamOrderConfirmationProductsDisplayComposable.kt:37)");
            }
            float f = 16;
            e eVarP = p2.p(p2.r(h.d(i3.h(eVar3, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), 0.0f, x3.h.h(20), 0.0f, 0.0f, 13, (Object) null), x3.h.h(f), 0.0f, 2, (Object) null);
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
            int i5 = i3 & 112;
            boolean z = ((i3 & 896) == 256) | (i5 == 32 || ((i3 & 64) != 0 && mVarA.P(mAPamOrderConfirmationProductDisplayData)));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: vz.a
                    public final Object invoke(Object obj) {
                        return MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable$lambda$0$0$0(str, mAPamOrderConfirmationProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            oa.l(mAPamOrderConfirmationProductDisplayData.getProductOptionsText().getText(), u.f(aVar3, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 0, 0, 65532);
            m mVar3 = mVarA;
            d0 d0VarA2 = c0.a(jVar.k(), aVar.k(), mVar3, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar3, 0));
            n1.i0 i0VarF2 = mVar3.f();
            e eVarE2 = c.e(mVar3, aVar3);
            Function0 function0A2 = aVar2.a();
            if (mVar3.B() == null) {
                n1.h.d();
            }
            mVar3.k();
            if (mVar3.z()) {
                mVar3.T(function0A2);
            } else {
                mVar3.g();
            }
            m mVarA3 = z4.a(mVar3);
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            mVar3.s(1909888321);
            Iterator it = mAPamOrderConfirmationProductDisplayData.getProductOptionAttractionTexts().iterator();
            while (it.hasNext()) {
                final TextWithAccessibility textWithAccessibility = (TextWithAccessibility) it.next();
                e eVarR = p2.r(e.a, 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null);
                boolean zP = mVar3.P(textWithAccessibility);
                Object objN2 = mVar3.N();
                if (zP || objN2 == m.a.a()) {
                    objN2 = new Function1() { // from class: vz.b
                        public final Object invoke(Object obj) {
                            return MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable$lambda$0$1$0$0$0(textWithAccessibility, (g3.g0) obj);
                        }
                    };
                    mVar3.G(objN2);
                }
                m mVar4 = mVar3;
                oa.l(textWithAccessibility.getText(), u.f(eVarR, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar4, 0, 0, 65532);
                i3 = i3;
                mVar3 = mVar4;
                it = it;
                eVar3 = eVar3;
                f = f;
                i5 = i5;
            }
            e eVar4 = eVar3;
            int i6 = i5;
            int i7 = i3;
            float f2 = f;
            mVar3.q();
            mVar3.i();
            e.a aVar4 = e.a;
            e eVarR2 = p2.r(aVar4, 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null);
            boolean z2 = i6 == 32 || ((i7 & 64) != 0 && mVar3.P(mAPamOrderConfirmationProductDisplayData));
            Object objN3 = mVar3.N();
            if (z2 || objN3 == m.a.a()) {
                objN3 = new Function1() { // from class: vz.c
                    public final Object invoke(Object obj) {
                        return MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable$lambda$0$2$0(mAPamOrderConfirmationProductDisplayData, (g3.g0) obj);
                    }
                };
                mVar3.G(objN3);
            }
            e eVarF = u.f(eVarR2, false, (Function1) objN3, 1, (Object) null);
            String text = mAPamOrderConfirmationProductDisplayData.getValidDateLabel().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            m mVar5 = mVar3;
            oa.l(text, eVarF, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar5, 0, 0, 65532);
            float f3 = 6;
            e eVarR3 = p2.r(i3.h(aVar4, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f3), 0.0f, 0.0f, 13, (Object) null);
            j.f fVarH = j.a.h();
            b2.e.a aVar5 = b2.e.a;
            d0 d0VarB = c3.b(fVarH, aVar5.l(), mVar5, 6);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar5, 0));
            n1.i0 i0VarF3 = mVar5.f();
            e eVarE3 = c.e(mVar5, eVarR3);
            g.a aVar6 = g.k0;
            Function0 function0A3 = aVar6.a();
            if (mVar5.B() == null) {
                n1.h.d();
            }
            mVar5.k();
            if (mVar5.z()) {
                mVar5.T(function0A3);
            } else {
                mVar5.g();
            }
            m mVarA4 = z4.a(mVar5);
            z4.b(mVarA4, d0VarB, aVar6.e());
            z4.b(mVarA4, i0VarF3, aVar6.g());
            Function2 function2B3 = aVar6.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar6.f());
            g3 g3Var = g3.a;
            float f4 = 14;
            e eVarR4 = p2.r(aVar4, 0.0f, x3.h.h(f4), 0.0f, 0.0f, 13, (Object) null);
            String text2 = mAPamOrderConfirmationProductDisplayData.getSubTotalLine().getText();
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
            u3.j.a aVar7 = u3.j.b;
            oa.l(text2, eVarR4, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar7.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar5, 48, 0, 65020);
            oa.l(mAPamOrderConfirmationProductDisplayData.getSubTotalPrice(), g3Var.b(p2.r(aVar4, x3.h.h(f2), x3.h.h(f4), 0.0f, 0.0f, 12, (Object) null), aVar5.a()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar7.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar5, 0, 0, 65020);
            mVar5.i();
            boolean z3 = true;
            e eVarP2 = p2.p(aVar4, 0.0f, x3.h.h(f3), 1, (Object) null);
            int iA = g3.j.b.a();
            Object objN4 = mVar5.N();
            m.a aVar8 = m.a;
            if (objN4 == aVar8.a()) {
                objN4 = l.a();
                mVar5.G(objN4);
            }
            f0.m mVar6 = (f0.m) objN4;
            g3.j jVarJ = g3.j.j(iA);
            boolean z4 = ((i7 & 7168) == 2048) | (i6 == 32 || ((i7 & 64) != 0 && mVar5.P(mAPamOrderConfirmationProductDisplayData)));
            Object objN5 = mVar5.N();
            if (z4 || objN5 == aVar8.a()) {
                objN5 = new Function0() { // from class: vz.d
                    public final Object invoke() {
                        return MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable$lambda$0$5$0(function1, mAPamOrderConfirmationProductDisplayData);
                    }
                };
                mVar5.G(objN5);
            }
            e eVarF2 = androidx.compose.foundation.z.f(eVarP2, mVar6, (e1) null, false, (String) null, jVarJ, (Function0) objN5, 12, (Object) null);
            if (i6 != 32 && ((i7 & 64) == 0 || !mVar5.P(mAPamOrderConfirmationProductDisplayData))) {
                z3 = false;
            }
            Object objN6 = mVar5.N();
            if (z3 || objN6 == aVar8.a()) {
                objN6 = new Function1() { // from class: vz.e
                    public final Object invoke(Object obj) {
                        return MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable$lambda$0$6$0(mAPamOrderConfirmationProductDisplayData, (g3.g0) obj);
                    }
                };
                mVar5.G(objN6);
            }
            mVar2 = mVar5;
            oa.l(mAPamOrderConfirmationProductDisplayData.getImportantDetailsCTA().getText(), u.c(eVarF2, (Function1) objN6), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar7.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65020);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vz.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable$lambda$1(eVar2, mAPamOrderConfirmationProductDisplayData, str, function1, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamOrderConfirmationProductsDisplayComposable$lambda$0$0$0(String str, MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        g3.d0.f0(g0Var, str + " " + mAPamOrderConfirmationProductDisplayData.getProductOptionsText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamOrderConfirmationProductsDisplayComposable$lambda$0$1$0$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamOrderConfirmationProductsDisplayComposable$lambda$0$2$0(MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAPamOrderConfirmationProductDisplayData.getValidDateLabel().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamOrderConfirmationProductsDisplayComposable$lambda$0$5$0(Function1 function1, MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData) {
        function1.invoke(new SeeImportantDetailsConfig(mAPamOrderConfirmationProductDisplayData.getProductOptionsText().getText()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamOrderConfirmationProductsDisplayComposable$lambda$0$6$0(MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, mAPamOrderConfirmationProductDisplayData.getImportantDetailsCTA().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamOrderConfirmationProductsDisplayComposable$lambda$1(e eVar, MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, String str, Function1 function1, int i, int i2, m mVar, int i3) {
        MAPamOrderConfirmationProductsDisplayComposable(eVar, mAPamOrderConfirmationProductDisplayData, str, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
