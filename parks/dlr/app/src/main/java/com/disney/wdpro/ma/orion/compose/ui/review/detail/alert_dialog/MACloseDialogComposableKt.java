package com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.window.a;
import androidx.compose.ui.window.j;
import c1.h1;
import c1.k0;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogComposableKt;
import f0.l;
import g3.u;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.b;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogConfig;", "config", "", "MACloseDialogComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogConfig;Ln1/m;II)V", "CloseDialogComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMACloseDialogComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACloseDialogComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,229:1\n1282#2,6:230\n1282#2,6:236\n1282#2,6:242\n1282#2,6:248\n1282#2,6:329\n1282#2,6:335\n1282#2,6:380\n1282#2,6:386\n1282#2,6:392\n1282#2,6:400\n1282#2,6:406\n1282#2,6:412\n70#3:254\n68#3,8:255\n77#3:295\n80#4,6:263\n87#4,3:278\n90#4,2:287\n94#4:294\n80#4,6:302\n87#4,3:317\n90#4,2:326\n80#4,6:353\n87#4,3:368\n90#4,2:377\n94#4:420\n94#4:424\n391#5,9:269\n400#5:289\n401#5,2:292\n391#5,9:308\n400#5:328\n391#5,9:359\n400#5:379\n401#5,2:418\n401#5,2:422\n4360#6,6:281\n4360#6,6:320\n4360#6,6:371\n113#7:290\n113#7:291\n113#7:341\n113#7:342\n113#7:398\n113#7:399\n87#8,6:296\n94#8:425\n99#9:343\n96#9,9:344\n106#9:421\n*S KotlinDebug\n*F\n+ 1 MACloseDialogComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogComposableKt\n*L\n57#1:230,6\n184#1:236,6\n66#1:242,6\n64#1:248,6\n94#1:329,6\n110#1:335,6\n131#1:380,6\n142#1:386,6\n138#1:392,6\n160#1:400,6\n171#1:406,6\n167#1:412,6\n59#1:254\n59#1:255,8\n59#1:295\n59#1:263,6\n59#1:278,3\n59#1:287,2\n59#1:294\n78#1:302,6\n78#1:317,3\n78#1:326,2\n125#1:353,6\n125#1:368,3\n125#1:377,2\n125#1:420\n78#1:424\n59#1:269,9\n59#1:289\n59#1:292,2\n78#1:308,9\n78#1:328\n125#1:359,9\n125#1:379\n125#1:418,2\n78#1:422,2\n59#1:281,6\n78#1:320,6\n125#1:371,6\n74#1:290\n76#1:291\n120#1:341\n123#1:342\n153#1:398\n155#1:399\n78#1:296,6\n78#1:425\n125#1:343\n125#1:344,9\n125#1:421\n*E\n"})
public final class MACloseDialogComposableKt {
    public static final void CloseDialogComposablePreview(@NotNull final MACloseDialogConfig mACloseDialogConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mACloseDialogConfig, "config");
        m mVarA = mVar.A(-1898301738);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(mACloseDialogConfig) : mVarA.P(mACloseDialogConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1898301738, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.CloseDialogComposablePreview (MACloseDialogComposable.kt:223)");
            }
            MACloseDialogComposable(null, mACloseDialogConfig, mVarA, (MATextStyleConfig.$stable << 3) | ((i2 << 3) & 112), 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j00.j
                public final Object invoke(Object obj, Object obj2) {
                    return MACloseDialogComposableKt.CloseDialogComposablePreview$lambda$0(mACloseDialogConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseDialogComposablePreview$lambda$0(MACloseDialogConfig mACloseDialogConfig, int i, m mVar, int i2) {
        CloseDialogComposablePreview(mACloseDialogConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MACloseDialogComposable(@Nullable e eVar, @NotNull final MACloseDialogConfig mACloseDialogConfig, @Nullable m mVar, final int i, final int i2) {
        final e eVar2;
        int i3;
        final MACloseDialogConfig mACloseDialogConfig2;
        m mVar2;
        Intrinsics.checkNotNullParameter(mACloseDialogConfig, "config");
        m mVarA = mVar.A(-101320081);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mACloseDialogConfig) : mVarA.P(mACloseDialogConfig) ? 32 : 16;
        }
        int i5 = i3;
        boolean z = true;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            if (i4 != 0) {
                eVar2 = e.a;
            }
            if (w.P()) {
                w.Y(-101320081, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogComposable (MACloseDialogComposable.kt:46)");
            }
            final MATextStyleConfig titleConfig = mACloseDialogConfig.getTitleConfig();
            final MATextStyleConfig msgConfig = mACloseDialogConfig.getMsgConfig();
            final MATextStyleConfig leftBtnConfig = mACloseDialogConfig.getLeftBtnConfig();
            final MATextStyleConfig rightBtnConfig = mACloseDialogConfig.getRightBtnConfig();
            final MABackgroundStyleConfig backgroundConfig = mACloseDialogConfig.getBackgroundConfig();
            if (mACloseDialogConfig.isVisible().getValue()) {
                mVarA.s(936026145);
                j jVar = new j(false, false, false, 3, (DefaultConstructorMarker) null);
                Object objN = mVarA.N();
                m.a aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function0() { // from class: j00.m
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                Function0 function0 = (Function0) objN;
                mACloseDialogConfig2 = mACloseDialogConfig;
                b bVarE = v.e(-648977247, true, new Function2() { // from class: j00.b
                    public final Object invoke(Object obj, Object obj2) {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1(backgroundConfig, eVar2, titleConfig, msgConfig, leftBtnConfig, mACloseDialogConfig, rightBtnConfig, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                mVar2 = mVarA;
                a.a(function0, jVar, bVarE, mVar2, 438, 0);
                boolean value = mACloseDialogConfig2.isVisible().getValue();
                if ((i5 & 112) != 32 && ((i5 & 64) == 0 || !mVar2.P(mACloseDialogConfig2))) {
                    z = false;
                }
                Object objN2 = mVar2.N();
                if (z || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: j00.c
                        public final Object invoke() {
                            return MACloseDialogComposableKt.MACloseDialogComposable$lambda$2$0(mACloseDialogConfig2);
                        }
                    };
                    mVar2.G(objN2);
                }
                d.m.g(value, (Function0) objN2, mVar2, 0, 0);
            } else {
                mACloseDialogConfig2 = mACloseDialogConfig;
                mVar2 = mVarA;
                mVar2.s(933407699);
            }
            mVar2.q();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar2;
        } else {
            mACloseDialogConfig2 = mACloseDialogConfig;
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j00.d
                public final Object invoke(Object obj, Object obj2) {
                    return MACloseDialogComposableKt.MACloseDialogComposable$lambda$3(eVar2, mACloseDialogConfig2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$1(MABackgroundStyleConfig mABackgroundStyleConfig, e eVar, final MATextStyleConfig mATextStyleConfig, final MATextStyleConfig mATextStyleConfig2, final MATextStyleConfig mATextStyleConfig3, final MACloseDialogConfig mACloseDialogConfig, final MATextStyleConfig mATextStyleConfig4, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-648977247, i, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogComposable.<anonymous> (MACloseDialogComposable.kt:58)");
            }
            e eVarD = h.d(i3.f(e.a, 0.0f, 1, (Object) null), i0.q(mABackgroundStyleConfig.m336getColor0d7_KjU(), mABackgroundStyleConfig.getAlpha().getValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null), (x1) null, 2, (Object) null);
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = l.a();
                mVar.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: j00.k
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            e eVarF = z.f(eVarD, mVar2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN2, 28, (Object) null);
            d0 d0VarI = q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarF);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            k0.a(eVar, o0.h.d(x3.h.h(12)), MAHyperionColors.INSTANCE.getCoolGrey().getColor000-0d7_KjU(), 0L, (t) null, x3.h.h(8), v.e(-1932659062, true, new Function2() { // from class: j00.l
                public final Object invoke(Object obj, Object obj2) {
                    return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0(mATextStyleConfig, mATextStyleConfig2, mATextStyleConfig3, mACloseDialogConfig, mATextStyleConfig4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1769472, 24);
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
    public static final Unit MACloseDialogComposable$lambda$1$2$0(final MATextStyleConfig mATextStyleConfig, final MATextStyleConfig mATextStyleConfig2, final MATextStyleConfig mATextStyleConfig3, final MACloseDialogConfig mACloseDialogConfig, final MATextStyleConfig mATextStyleConfig4, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1932659062, i, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogComposable.<anonymous>.<anonymous>.<anonymous> (MACloseDialogComposable.kt:77)");
            }
            e.a aVar = e.a;
            e eVarP = p2.p(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, 0.0f, 3, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.f fVarE = jVar.e();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(fVarE, aVar2.g(), mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarP);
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
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            e eVarQ = p2.q(aVar, mATextStyleConfig.getPadding().getStart-D9Ej5fM(), mATextStyleConfig.getPadding().getTop-D9Ej5fM(), mATextStyleConfig.getPadding().getEnd-D9Ej5fM(), mATextStyleConfig.getPadding().getBottom-D9Ej5fM());
            boolean zP = mVar.P(mATextStyleConfig);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: j00.a
                    public final Object invoke(Object obj) {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0$0$0$0(mATextStyleConfig, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarF = u.f(eVarQ, false, (Function1) objN, 1, (Object) null);
            String text = mATextStyleConfig.getTextWithAccessibility().getText();
            g3 fontStyle = mATextStyleConfig.getFontStyle();
            u3.j.a aVar4 = u3.j.b;
            oa.l(text, eVarF, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, fontStyle, mVar, 0, 0, 65020);
            e eVarQ2 = p2.q(aVar, mATextStyleConfig2.getPadding().getStart-D9Ej5fM(), mATextStyleConfig2.getPadding().getTop-D9Ej5fM(), mATextStyleConfig2.getPadding().getEnd-D9Ej5fM(), mATextStyleConfig2.getPadding().getBottom-D9Ej5fM());
            boolean zP2 = mVar.P(mATextStyleConfig2);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: j00.e
                    public final Object invoke(Object obj) {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0$0$1$0(mATextStyleConfig2, (g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            oa.l(mATextStyleConfig2.getTextWithAccessibility().getText(), u.f(eVarQ2, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, mATextStyleConfig2.getFontStyle(), mVar, 0, 0, 65020);
            e eVarR = p2.r(aVar, 0.0f, x3.h.h(18), 0.0f, 0.0f, 13, (Object) null);
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            float f = 1;
            h1.b(eVarR, mAHyperionColors.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(f), 0.0f, mVar, 390, 8);
            e eVarF2 = i3.f(aVar, 0.0f, 1, (Object) null);
            d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            e eVarE2 = c.e(mVar, eVarF2);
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            boolean zP3 = mVar.P(mATextStyleConfig3);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == m.a.a()) {
                objN3 = new Function1() { // from class: j00.f
                    public final Object invoke(Object obj) {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0$0$2$0$0(mATextStyleConfig3, (g3.g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            e eVarA = i3.A(f3.d(g3Var, i3.f(u.f(aVar, false, (Function1) objN3, 1, (Object) null), 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (b2.e.c) null, false, 3, (Object) null);
            Object objN4 = mVar.N();
            m.a aVar5 = m.a;
            if (objN4 == aVar5.a()) {
                objN4 = l.a();
                mVar.G(objN4);
            }
            f0.m mVar2 = (f0.m) objN4;
            boolean zP4 = mVar.P(mACloseDialogConfig);
            Object objN5 = mVar.N();
            if (zP4 || objN5 == aVar5.a()) {
                objN5 = new Function0() { // from class: j00.g
                    public final Object invoke() {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0$0$2$2$0(mACloseDialogConfig);
                    }
                };
                mVar.G(objN5);
            }
            oa.l(mATextStyleConfig3.getTextWithAccessibility().getText(), z.f(eVarA, mVar2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN5, 28, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, mATextStyleConfig3.getFontStyle(), mVar, 0, 0, 65020);
            h1.b(i3.w(i3.d(aVar, 0.0f, 1, (Object) null), x3.h.h(f)), mAHyperionColors.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(f), 0.0f, mVar, 390, 8);
            boolean zP5 = mVar.P(mATextStyleConfig4);
            Object objN6 = mVar.N();
            if (zP5 || objN6 == aVar5.a()) {
                objN6 = new Function1() { // from class: j00.h
                    public final Object invoke(Object obj) {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0$0$2$3$0(mATextStyleConfig4, (g3.g0) obj);
                    }
                };
                mVar.G(objN6);
            }
            e eVarA2 = i3.A(f3.d(g3Var, i3.f(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (b2.e.c) null, false, 3, (Object) null);
            Object objN7 = mVar.N();
            if (objN7 == aVar5.a()) {
                objN7 = l.a();
                mVar.G(objN7);
            }
            f0.m mVar3 = (f0.m) objN7;
            boolean zP6 = mVar.P(mACloseDialogConfig);
            Object objN8 = mVar.N();
            if (zP6 || objN8 == aVar5.a()) {
                objN8 = new Function0() { // from class: j00.i
                    public final Object invoke() {
                        return MACloseDialogComposableKt.MACloseDialogComposable$lambda$1$2$0$0$2$5$0(mACloseDialogConfig);
                    }
                };
                mVar.G(objN8);
            }
            oa.l(mATextStyleConfig4.getTextWithAccessibility().getText(), z.f(eVarA2, mVar3, (e1) null, false, (String) null, (g3.j) null, (Function0) objN8, 28, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, mATextStyleConfig4.getFontStyle(), mVar, 0, 0, 65020);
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
    public static final Unit MACloseDialogComposable$lambda$1$2$0$0$0$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$1$2$0$0$1$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$1$2$0$0$2$0$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$1$2$0$0$2$2$0(MACloseDialogConfig mACloseDialogConfig) {
        mACloseDialogConfig.isVisible().setValue(!mACloseDialogConfig.isVisible().getValue());
        mACloseDialogConfig.getOnLeftBtnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$1$2$0$0$2$3$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$1$2$0$0$2$5$0(MACloseDialogConfig mACloseDialogConfig) {
        mACloseDialogConfig.isVisible().setValue(!mACloseDialogConfig.isVisible().getValue());
        mACloseDialogConfig.getOnRightBtnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$2$0(MACloseDialogConfig mACloseDialogConfig) {
        mACloseDialogConfig.isVisible().setValue(!mACloseDialogConfig.isVisible().getValue());
        mACloseDialogConfig.getOnBackPress().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MACloseDialogComposable$lambda$3(e eVar, MACloseDialogConfig mACloseDialogConfig, int i, int i2, m mVar, int i3) {
        MACloseDialogComposable(eVar, mACloseDialogConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
