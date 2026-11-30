package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconWithTextComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.MATextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "data", "", "j", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Ln1/m;II)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", com.disney.wdpro.dash.dao.p.SECONDARY_CTA, "q", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;Ln1/m;I)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMediaDetailsSectionRowComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMediaDetailsSectionRowComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMediaDetailsSectionRowComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n113#2:371\n113#2:452\n113#2:497\n113#2:535\n113#2:536\n113#2:537\n113#2:538\n113#2:553\n113#2:554\n113#2:555\n113#2:556\n113#2:594\n113#2:595\n113#2:596\n113#2:597\n113#2:598\n113#2:607\n113#2:618\n113#2:655\n113#2:656\n87#3:372\n84#3,9:373\n87#3:453\n84#3,9:454\n94#3:552\n87#3:557\n84#3,9:558\n94#3:602\n94#3:617\n80#4,6:382\n87#4,3:397\n90#4,2:406\n80#4,6:419\n87#4,3:434\n90#4,2:443\n80#4,6:463\n87#4,3:478\n90#4,2:487\n80#4,6:508\n87#4,3:523\n90#4,2:532\n94#4:547\n94#4:551\n80#4,6:567\n87#4,3:582\n90#4,2:591\n94#4:601\n94#4:605\n94#4:616\n391#5,9:388\n400#5:408\n391#5,9:425\n400#5:445\n391#5,9:469\n400#5:489\n391#5,9:514\n400#5:534\n401#5,2:545\n401#5,2:549\n391#5,9:573\n400#5:593\n401#5,2:599\n401#5,2:603\n401#5,2:614\n4360#6,6:400\n4360#6,6:437\n4360#6,6:481\n4360#6,6:526\n4360#6,6:585\n99#7:409\n96#7,9:410\n99#7:498\n96#7,9:499\n106#7:548\n106#7:606\n1282#8,6:446\n1282#8,6:490\n1282#8,6:539\n1282#8,6:608\n1282#8,6:619\n1282#8,6:625\n1282#8,6:631\n1282#8,6:637\n1282#8,6:643\n1282#8,6:649\n1#9:496\n*S KotlinDebug\n*F\n+ 1 HawkeyeMediaDetailsSectionRowComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMediaDetailsSectionRowComposableKt\n*L\n56#1:371\n63#1:452\n83#1:497\n89#1:535\n90#1:536\n91#1:537\n101#1:538\n125#1:553\n126#1:554\n127#1:555\n136#1:556\n155#1:594\n156#1:595\n161#1:596\n170#1:597\n171#1:598\n185#1:607\n211#1:618\n96#1:655\n97#1:656\n53#1:372\n53#1:373,9\n59#1:453\n59#1:454,9\n59#1:552\n142#1:557\n142#1:558,9\n142#1:602\n53#1:617\n53#1:382,6\n53#1:397,3\n53#1:406,2\n58#1:419,6\n58#1:434,3\n58#1:443,2\n59#1:463,6\n59#1:478,3\n59#1:487,2\n82#1:508,6\n82#1:523,3\n82#1:532,2\n82#1:547\n59#1:551\n142#1:567,6\n142#1:582,3\n142#1:591,2\n142#1:601\n58#1:605\n53#1:616\n53#1:388,9\n53#1:408\n58#1:425,9\n58#1:445\n59#1:469,9\n59#1:489\n82#1:514,9\n82#1:534\n82#1:545,2\n59#1:549,2\n142#1:573,9\n142#1:593\n142#1:599,2\n58#1:603,2\n53#1:614,2\n53#1:400,6\n58#1:437,6\n59#1:481,6\n82#1:526,6\n142#1:585,6\n58#1:409\n58#1:410,9\n82#1:498\n82#1:499,9\n82#1:548\n58#1:606\n61#1:446,6\n67#1:490,6\n105#1:539,6\n186#1:608,6\n212#1:619,6\n213#1:625,6\n273#1:631,6\n298#1:637,6\n316#1:643,6\n322#1:649,6\n*E\n"})
public final class w0 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r3v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    public static final void j(@Nullable androidx.compose.ui.e eVar, @NotNull y0 y0Var, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        final androidx.compose.ui.e eVar2;
        int i3;
        androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVar4;
        float f;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        androidx.compose.ui.e eVar5;
        final HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle;
        ?? r3;
        boolean z2;
        androidx.compose.ui.e eVar6;
        final y0 y0Var2 = y0Var;
        Intrinsics.checkNotNullParameter(y0Var2, "data");
        n1.m mVarA = mVar.A(-402786874);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(y0Var2) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar7 = i8 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-402786874, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowComposable (HawkeyeMediaDetailsSectionRowComposable.kt:51)");
            }
            float f2 = 16;
            float f3 = 24;
            androidx.compose.ui.e eVarO = p2.o(i3.h(eVar7, 0.0f, 1, (Object) null), x3.h.h(f2), x3.h.h(f3));
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarO);
            z2.g.a aVar2 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVar8 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(eVar8, 0.0f, 1, (Object) null);
            x2.d0 d0VarB = c3.b(jVar.j(), aVar.l(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarH);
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
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVarB = g3Var.b(eVar8, aVar.i());
            Object objN = mVarA.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.n0
                    public final Object invoke(Object obj) {
                        return w0.k((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarR = p2.r(f3.d(g3Var, g3.u.e(eVarB, true, (Function1) objN), 1.0f, false, 2, (Object) null), 0.0f, 0.0f, x3.h.h(f2), 0.0f, 11, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarR);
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
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA2, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar2.f());
            if (StringsKt.isBlank(y0Var2.getTitle().getText())) {
                eVar3 = eVar7;
                eVar4 = eVar8;
                f = f3;
                i4 = 2;
                mVarA.s(1328475180);
            } else {
                mVarA.s(1332060702);
                boolean zP = mVarA.P(y0Var2);
                Object objN2 = mVarA.N();
                if (zP || objN2 == aVar3.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.o0
                        public final Object invoke(Object obj) {
                            return w0.l(y0Var2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                eVar4 = eVar8;
                f = f3;
                eVar3 = eVar7;
                i4 = 2;
                oa.l(y0Var2.getTitle().getText(), g3.u.f(eVar8, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
                mVarA = mVarA;
            }
            mVarA.q();
            HawkeyeMediaDetailsRowSubtitle subTitle = y0Var2.getSubTitle();
            if (subTitle == null || (StringsKt.isBlank(subTitle.getText().getText()) && subTitle.getAssetType() == null)) {
                subTitle = null;
            }
            if (subTitle == null) {
                mVarA.s(1332807212);
                mVarA.q();
                eVar3 = eVar3;
                i6 = 12;
                i5 = 6;
                eVar5 = eVar4;
                g3Var = g3Var;
                r3 = 0;
            } else {
                mVarA.s(1332807213);
                androidx.compose.ui.e eVar9 = eVar4;
                androidx.compose.ui.e eVarR2 = p2.r(eVar9, 0.0f, x3.h.h(i4), 0.0f, 0.0f, 13, (Object) null);
                x2.d0 d0VarB2 = c3.b(jVar.j(), aVar.i(), mVarA, 48);
                int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF4 = mVarA.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarR2);
                Function0 function0A4 = aVar2.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A4);
                } else {
                    mVarA.g();
                }
                n1.m mVarA5 = z4.a(mVarA);
                z4.b(mVarA5, d0VarB2, aVar2.e());
                z4.b(mVarA5, i0VarF4, aVar2.g());
                Function2 function2B4 = aVar2.b();
                if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                    mVarA5.G(Integer.valueOf(iHashCode4));
                    mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA5, eVarE4, aVar2.f());
                final MAAssetType assetType = subTitle.getAssetType();
                if (assetType == null) {
                    mVarA.s(1644342563);
                    mVarA.q();
                    i6 = 12;
                    i5 = 6;
                    z = false;
                    eVar5 = eVar9;
                    i7 = 1;
                } else {
                    mVarA.s(1644342564);
                    androidx.compose.ui.e eVarA = f2.e.a(i3.i(i3.w(eVar3, x3.h.h(35)), x3.h.h(f)), o0.h.d(x3.h.h(12)));
                    long jD = androidx.compose.ui.graphics.k0.d(4294498815L);
                    v1.b bVarE = v1.v.e(-1943538810, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return w0.m(assetType, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54);
                    n1.m mVar2 = mVarA;
                    i5 = 6;
                    i6 = 12;
                    z = false;
                    i7 = 1;
                    eVar5 = eVar9;
                    v7.c(eVarA, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, bVarE, mVar2, 1573248, 58);
                    mVarA = mVar2;
                    l3.a(i3.w(eVar5, x3.h.h(6)), mVarA, 6);
                    Unit unit = Unit.INSTANCE;
                    mVarA.q();
                }
                if (StringsKt.isBlank(subTitle.getText().getText())) {
                    mVarA.s(1639812751);
                } else {
                    mVarA.s(1645224824);
                    boolean zP2 = mVarA.P(hawkeyeMediaDetailsRowSubtitle);
                    Object objN3 = mVarA.N();
                    if (zP2 || objN3 == aVar3.a()) {
                        hawkeyeMediaDetailsRowSubtitle = subTitle;
                        hawkeyeMediaDetailsRowSubtitle = subTitle;
                        objN3 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.q0
                            public final Object invoke(Object obj) {
                                return w0.n(hawkeyeMediaDetailsRowSubtitle, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    hawkeyeMediaDetailsRowSubtitle = subTitle;
                    n1.m mVar3 = mVarA;
                    oa.l(hawkeyeMediaDetailsRowSubtitle.getText().getText(), g3.u.f(eVar5, z, (Function1) objN3, i7, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar3, 0, 0, 65532);
                    mVarA = mVar3;
                }
                mVarA.q();
                mVarA.i();
                Unit unit2 = Unit.INSTANCE;
                mVarA.q();
                r3 = z;
            }
            mVarA.i();
            boolean z3 = y0Var instanceof y0.SectionWithCta;
            if (z3) {
                mVarA.s(-1475100049);
                y0.SectionWithCta sectionWithCta = (y0.SectionWithCta) y0Var;
                float f4 = (float) r3;
                n1.m mVar4 = mVarA;
                z2 = z3;
                y0Var2 = y0Var;
                MAHyperionButtonComposableKt.MAHyperionButtonComposable(i3.i(p2.r(i3.w(i3.E(eVar5, (b2.e.b) null, (boolean) r3, 3, (Object) null), x3.h.h(Uuid.SIZE_BITS)), 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null), x3.h.h(30)), MAHyperionButtonType.SECONDARY.INSTANCE, sectionWithCta.getCta().a(), sectionWithCta.getCta().getIsEnabled(), new MAHyperionButtonConfiguration(p2.h(x3.h.h(f4), x3.h.h(f4), x3.h.h(f4), x3.h.h(f4)), (x1) null, 0.0f, 6, (DefaultConstructorMarker) null), sectionWithCta.getCta().getText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(sectionWithCta.getCta().getText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 14, (n3.m) null, 10, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVar4, (MAHyperionButtonType.SECONDARY.$stable << 3) | 6 | (MAHyperionButtonConfiguration.$stable << 12) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 896);
                mVarA = mVar4;
                mVarA.q();
                eVar6 = eVar5;
            } else {
                int i9 = i5;
                y0Var2 = y0Var;
                z2 = z3;
                if (!(y0Var2 instanceof y0.SectionWithStatus)) {
                    mVarA.s(-463226212);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-1474104949);
                androidx.compose.ui.e eVarB2 = g3Var.b(eVar5, aVar.i());
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.j(), mVarA, 48);
                int iHashCode5 = Long.hashCode(n1.h.b(mVarA, (int) r3));
                n1.i0 i0VarF5 = mVarA.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA, eVarB2);
                Function0 function0A5 = aVar2.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A5);
                } else {
                    mVarA.g();
                }
                n1.m mVarA6 = z4.a(mVarA);
                z4.b(mVarA6, d0VarA3, aVar2.e());
                z4.b(mVarA6, i0VarF5, aVar2.g());
                Function2 function2B5 = aVar2.b();
                if (mVarA6.z() || !Intrinsics.areEqual(mVarA6.N(), Integer.valueOf(iHashCode5))) {
                    mVarA6.G(Integer.valueOf(iHashCode5));
                    mVarA6.c(Integer.valueOf(iHashCode5), function2B5);
                }
                z4.b(mVarA6, eVarE5, aVar2.f());
                y0.SectionWithStatus sectionWithStatus = (y0.SectionWithStatus) y0Var2;
                TextWithAccessibility text = sectionWithStatus.getStatus().getText();
                MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                MATextContentConfiguration mATextContentConfiguration = new MATextContentConfiguration(text, mAHyperionColors.getSlate().getColor900-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, (n3.m) null, 16, (DefaultConstructorMarker) null);
                MAIconConfiguration mAIconConfiguration = new MAIconConfiguration(x3.h.h(14), sectionWithStatus.getStatus().getAssetType(), x3.h.h(i9), (DefaultConstructorMarker) null);
                int i10 = MAIconConfiguration.$stable;
                int i11 = MATextContentConfiguration.$stable;
                MAIconWithTextComposableKt.MAIconWithTextComposable((androidx.compose.ui.e) null, mAIconConfiguration, mATextContentConfiguration, mVarA, (i10 << 3) | (i11 << 6), 1);
                HawkeyeMediaDetailsStatusModel secondaryStatus = sectionWithStatus.getSecondaryStatus();
                if (secondaryStatus == null) {
                    mVarA.s(-187511256);
                    mVarA.q();
                    eVar6 = eVar5;
                } else {
                    mVarA.s(-187511255);
                    float f5 = 4;
                    eVar6 = eVar5;
                    MAIconWithTextComposableKt.MAIconWithTextComposable(p2.r(eVar6, 0.0f, x3.h.h(f5), 0.0f, 0.0f, 13, (Object) null), new MAIconConfiguration(x3.h.h(i6), secondaryStatus.getAssetType(), x3.h.h(f5), (DefaultConstructorMarker) null), new MATextContentConfiguration(secondaryStatus.getText(), mAHyperionColors.getSlate().getColor900-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.ROMAN_400, 12, (n3.m) null, 16, (DefaultConstructorMarker) null), mVarA, (i10 << 3) | 6 | (i11 << 6), 0);
                    Unit unit3 = Unit.INSTANCE;
                    mVarA.q();
                }
                mVarA.i();
                mVarA.q();
            }
            mVarA.i();
            if (z2) {
                mVarA.s(66168456);
                y0.SectionWithCta sectionWithCta2 = (y0.SectionWithCta) y0Var2;
                final TextWithAccessibility valuePropText = sectionWithCta2.getValuePropText();
                if (valuePropText == null) {
                    mVarA.s(66198959);
                } else {
                    mVarA.s(66198960);
                    if (StringsKt.isBlank(valuePropText.getText())) {
                        mVarA.s(-1592914603);
                    } else {
                        mVarA.s(-1583791303);
                        androidx.compose.ui.e eVarR3 = p2.r(eVar6, 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null);
                        boolean zP3 = mVarA.P(valuePropText);
                        Object objN4 = mVarA.N();
                        if (zP3 || objN4 == aVar3.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.r0
                                public final Object invoke(Object obj) {
                                    return w0.o(valuePropText, (g3.g0) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        n1.m mVar5 = mVarA;
                        oa.l(valuePropText.getText(), g3.u.f(eVarR3, (boolean) r3, (Function1) objN4, 1, (Object) null), 0L, 0L, n3.z.c(n3.z.b.a()), (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar5, 0, 0, 65516);
                        mVarA = mVar5;
                    }
                    mVarA.q();
                    Unit unit4 = Unit.INSTANCE;
                }
                mVarA.q();
                HawkeyeMediaDetailsSectionRowCtaConfiguration secondaryCta = sectionWithCta2.getSecondaryCta();
                if (secondaryCta == null) {
                    mVarA.s(66898505);
                } else {
                    mVarA.s(66898506);
                    q(secondaryCta, mVarA, r3);
                    Unit unit5 = Unit.INSTANCE;
                }
                mVarA.q();
            } else {
                mVarA.s(57161158);
            }
            mVarA.q();
            if (y0Var2 instanceof y0.SectionWithStatus) {
                mVarA.s(-274933064);
                HawkeyeMediaDetailsSectionRowCtaConfiguration secondaryCta2 = ((y0.SectionWithStatus) y0Var2).getSecondaryCta();
                if (secondaryCta2 == null) {
                    mVarA.s(67009609);
                } else {
                    mVarA.s(67009610);
                    q(secondaryCta2, mVarA, r3);
                    Unit unit6 = Unit.INSTANCE;
                }
                mVarA.q();
            } else {
                mVarA.s(57161158);
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.s0
                public final Object invoke(Object obj, Object obj2) {
                    return w0.p(eVar2, y0Var2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(y0 y0Var, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, y0Var.getTitle().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(MAAssetType mAAssetType, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1943538810, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HawkeyeMediaDetailsSectionRowComposable.kt:93)");
            }
            MAAssetComposableKt.MAAssetComposable(p2.o(i3.r(androidx.compose.ui.e.a, x3.h.h(16)), x3.h.h(9), x3.h.h(4)), mAAssetType, (String) null, (x2.h) null, mVar, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, hawkeyeMediaDetailsRowSubtitle.getText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(androidx.compose.ui.e eVar, y0 y0Var, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        j(eVar, y0Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void q(final HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(1187883434);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(hawkeyeMediaDetailsSectionRowCtaConfiguration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1187883434, i2, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.SecondaryCtaLink (HawkeyeMediaDetailsSectionRowComposable.kt:206)");
            }
            if (StringsKt.isBlank(hawkeyeMediaDetailsSectionRowCtaConfiguration.getText().getText())) {
                mVar2 = mVarA;
                mVar2.s(1989915512);
            } else {
                mVarA.s(1999983165);
                androidx.compose.ui.e eVarR = p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null);
                boolean zP = mVarA.P(hawkeyeMediaDetailsSectionRowCtaConfiguration);
                Object objN = mVarA.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.t0
                        public final Object invoke() {
                            return w0.r(hawkeyeMediaDetailsSectionRowCtaConfiguration);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarR, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                boolean zP2 = mVarA.P(hawkeyeMediaDetailsSectionRowCtaConfiguration);
                Object objN2 = mVarA.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.u0
                        public final Object invoke(Object obj) {
                            return w0.s(hawkeyeMediaDetailsSectionRowCtaConfiguration, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                oa.l(hawkeyeMediaDetailsSectionRowCtaConfiguration.getText().getText(), g3.u.f(eVarJ, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
                mVar2 = mVarA;
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.v0
                public final Object invoke(Object obj, Object obj2) {
                    return w0.t(hawkeyeMediaDetailsSectionRowCtaConfiguration, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration) {
        hawkeyeMediaDetailsSectionRowCtaConfiguration.a().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, hawkeyeMediaDetailsSectionRowCtaConfiguration.getText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, int i, n1.m mVar, int i2) {
        q(hawkeyeMediaDetailsSectionRowCtaConfiguration, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
