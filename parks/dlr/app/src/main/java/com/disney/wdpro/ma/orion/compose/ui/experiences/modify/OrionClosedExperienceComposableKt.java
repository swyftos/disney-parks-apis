package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.k0;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.OrionExperienceDetailsContentConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n²\u0006\u000e\u0010\t\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig;", "dataConfig", "", "debounceDelay", "", "OrionClosedExperienceComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig;JLn1/m;II)V", "PreviewBookedExperienceComposable", "(Ln1/m;I)V", "lastClickTime", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionClosedExperienceComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionClosedExperienceComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,188:1\n1282#2,6:189\n1282#2,6:195\n1282#2,6:203\n1282#2,6:320\n1282#2,6:381\n113#3:201\n113#3:202\n113#3:250\n113#3:330\n113#3:331\n113#3:332\n113#3:337\n113#3:338\n113#3:339\n113#3:377\n113#3:378\n113#3:379\n113#3:380\n113#3:395\n113#3:396\n85#4:209\n117#4,2:210\n87#5:212\n83#5,10:213\n87#5:284\n85#5,8:285\n94#5:329\n94#5:394\n80#6,6:223\n87#6,3:238\n90#6,2:247\n80#6,6:257\n87#6,3:272\n90#6,2:281\n80#6,6:293\n87#6,3:308\n90#6,2:317\n94#6:328\n94#6:335\n80#6,6:350\n87#6,3:365\n90#6,2:374\n94#6:389\n94#6:393\n391#7,9:229\n400#7:249\n391#7,9:263\n400#7:283\n391#7,9:299\n400#7:319\n401#7,2:326\n401#7,2:333\n391#7,9:356\n400#7:376\n401#7,2:387\n401#7,2:391\n4360#8,6:241\n4360#8,6:275\n4360#8,6:311\n4360#8,6:368\n99#9,6:251\n106#9:336\n99#9:340\n96#9,9:341\n106#9:390\n*S KotlinDebug\n*F\n+ 1 OrionClosedExperienceComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceComposableKt\n*L\n63#1:189,6\n64#1:195,6\n185#1:203,6\n103#1:320,6\n144#1:381,6\n73#1:201\n76#1:202\n85#1:250\n109#1:330\n113#1:331\n114#1:332\n122#1:337\n123#1:338\n124#1:339\n130#1:377\n131#1:378\n132#1:379\n142#1:380\n137#1:395\n138#1:396\n63#1:209\n63#1:210,2\n78#1:212\n78#1:213,10\n88#1:284\n88#1:285,8\n88#1:329\n78#1:394\n78#1:223,6\n78#1:238,3\n78#1:247,2\n80#1:257,6\n80#1:272,3\n80#1:281,2\n88#1:293,6\n88#1:308,3\n88#1:317,2\n88#1:328\n80#1:335\n120#1:350,6\n120#1:365,3\n120#1:374,2\n120#1:389\n78#1:393\n78#1:229,9\n78#1:249\n80#1:263,9\n80#1:283\n88#1:299,9\n88#1:319\n88#1:326,2\n80#1:333,2\n120#1:356,9\n120#1:376\n120#1:387,2\n78#1:391,2\n78#1:241,6\n80#1:275,6\n88#1:311,6\n120#1:368,6\n80#1:251,6\n80#1:336\n120#1:340\n120#1:341,9\n120#1:390\n*E\n"})
public final class OrionClosedExperienceComposableKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void OrionClosedExperienceComposable(@NotNull final OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, long j, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        long j2;
        boolean z;
        final long j3;
        w3 w3VarC;
        final long j4;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var;
        boolean z2;
        boolean zP;
        Object objN2;
        Intrinsics.checkNotNullParameter(orionClosedExperienceDataConfig, "dataConfig");
        n1.m mVarA = mVar.A(-1911668812);
        if ((i & 6) == 0) {
            i3 = i | (mVarA.P(orionClosedExperienceDataConfig) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                j2 = j;
                i3 |= mVarA.x(j2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    j2 = 1000;
                }
                j4 = j2;
                if (n1.w.P()) {
                    n1.w.Y(-1911668812, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceComposable (OrionClosedExperienceComposable.kt:59)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(0L, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zP = z2 | mVarA.P(orionClosedExperienceDataConfig);
                objN2 = mVarA.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.g
                        public final Object invoke() {
                            return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$3$0(j4, orionClosedExperienceDataConfig, b2Var);
                        }
                    };
                    mVarA.G(objN2);
                }
                k0.a(androidx.compose.foundation.z.j(i3.h(p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, x3.h.h(16), 7, (Object) null), 0.0f, 1, (Object) null), false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null), (x1) null, 0L, 0L, (androidx.compose.foundation.t) null, x3.h.h(0), v1.v.e(-984444284, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.h
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$4(orionClosedExperienceDataConfig, orionClosedExperienceDataConfig, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 1769472, 30);
                if (n1.w.P()) {
                    n1.w.X();
                }
                j3 = j4;
            } else {
                mVarA.n();
                j3 = j2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.i
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$1(orionClosedExperienceDataConfig, j3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        j2 = j;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                j2 = 1000;
            }
            j4 = j2;
            if (n1.w.P()) {
                n1.w.Y(-1911668812, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceComposable (OrionClosedExperienceComposable.kt:59)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(0L, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            zP = z2 | mVarA.P(orionClosedExperienceDataConfig);
            objN2 = mVarA.N();
            if (zP) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.g
                    public final Object invoke() {
                        return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$3$0(j4, orionClosedExperienceDataConfig, b2Var);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.g
                    public final Object invoke() {
                        return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$3$0(j4, orionClosedExperienceDataConfig, b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            k0.a(androidx.compose.foundation.z.j(i3.h(p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, x3.h.h(16), 7, (Object) null), 0.0f, 1, (Object) null), false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null), (x1) null, 0L, 0L, (androidx.compose.foundation.t) null, x3.h.h(0), v1.v.e(-984444284, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.h
                public final Object invoke(Object obj, Object obj2) {
                    return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$4(orionClosedExperienceDataConfig, orionClosedExperienceDataConfig, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1769472, 30);
            if (n1.w.P()) {
                n1.w.X();
            }
            j3 = j4;
        } else {
            mVarA.n();
            j3 = j2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.i
                public final Object invoke(Object obj, Object obj2) {
                    return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$1(orionClosedExperienceDataConfig, j3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long OrionClosedExperienceComposable$lambda$0$1(b2<Long> b2Var) {
        return ((Number) b2Var.getValue()).longValue();
    }

    private static final void OrionClosedExperienceComposable$lambda$0$2(b2<Long> b2Var, long j) {
        b2Var.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionClosedExperienceComposable$lambda$0$3$0(long j, OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, b2 b2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - OrionClosedExperienceComposable$lambda$0$1(b2Var) >= j) {
            OrionClosedExperienceComposable$lambda$0$2(b2Var, jCurrentTimeMillis);
            orionClosedExperienceDataConfig.getClickHandler().invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionClosedExperienceComposable$lambda$0$4(OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, final OrionClosedExperienceDataConfig orionClosedExperienceDataConfig2, n1.m mVar, int i) {
        float f;
        androidx.compose.ui.e eVar;
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-984444284, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceComposable.<anonymous>.<anonymous> (OrionClosedExperienceComposable.kt:77)");
            }
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVar2);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.foundation.layout.j.f fVarH = jVar.h();
            b2.e.c cVarL = aVar.l();
            float f2 = 16;
            androidx.compose.ui.e eVarR = p2.r(i3.h(eVar2, 0.0f, 1, (Object) null), x3.h.h(f2), x3.h.h(f2), x3.h.h(f2), 0.0f, 8, (Object) null);
            x2.d0 d0VarB = c3.b(fVarH, cVarL, mVar2, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF2 = mVar2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarR);
            Function0 function0A2 = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A2);
            } else {
                mVar2.g();
            }
            n1.m mVarA2 = z4.a(mVar2);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.foundation.layout.j.f fVarE = jVar.e();
            androidx.compose.ui.e eVarD = f3.d(g3Var, eVar2, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(fVarE, aVar.k(), mVar2, 6);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF3 = mVar2.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar2, eVarD);
            Function0 function0A3 = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A3);
            } else {
                mVar2.g();
            }
            n1.m mVarA3 = z4.a(mVar2);
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar2.f());
            String text = orionClosedExperienceDataConfig.getDetailsContent().getText();
            if (text == null) {
                mVar2.s(-325996574);
                mVar2.q();
                f = f2;
                eVar = eVar2;
            } else {
                mVar2.s(-325996573);
                f = f2;
                eVar = eVar2;
                oa.l(text, (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionClosedExperienceDataConfig.getDetailsContent().getTextStyle(), mVar, 0, 0, 65534);
                mVar2 = mVar;
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            final TextWithAccessibility subText = orionClosedExperienceDataConfig.getDetailsContent().getSubText();
            if (subText == null) {
                mVar2.s(-325740855);
            } else {
                mVar2.s(-325740854);
                String text2 = subText.getText();
                j3.g3 subTextStyle = orionClosedExperienceDataConfig.getDetailsContent().getSubTextStyle();
                boolean zP = mVar2.P(subText);
                Object objN = mVar2.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.d
                        public final Object invoke(Object obj) {
                            return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$4$0$0$0$1$0$0(subText, (g3.g0) obj);
                        }
                    };
                    mVar2.G(objN);
                }
                oa.l(text2, g3.u.f(eVar, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, subTextStyle, mVar, 0, 0, 65532);
                mVar2 = mVar;
                Unit unit2 = Unit.INSTANCE;
            }
            mVar2.q();
            mVar2.i();
            l3.a(i3.w(eVar, x3.h.h(5)), mVar2, 6);
            MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(eVar, x3.h.h(48)), o0.h.d(x3.h.h(10))), new MAAssetType.MAImageAsset(orionClosedExperienceDataConfig.getDetailsContent().getThumbnailAssetType(), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, (x2.h) null, mVar2, 0, 12);
            mVar2.i();
            float f3 = 8;
            androidx.compose.ui.e eVar3 = eVar;
            androidx.compose.ui.e eVarR2 = p2.r(eVar3, x3.h.h(f), x3.h.h(f3), x3.h.h(f), 0.0f, 8, (Object) null);
            x2.d0 d0VarB2 = c3.b(jVar.j(), aVar.i(), mVar2, 48);
            int iHashCode4 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF4 = mVar2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar2, eVarR2);
            Function0 function0A4 = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A4);
            } else {
                mVar2.g();
            }
            n1.m mVarA4 = z4.a(mVar2);
            z4.b(mVarA4, d0VarB2, aVar2.e());
            z4.b(mVarA4, i0VarF4, aVar2.g());
            Function2 function2B4 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE4, aVar2.f());
            v7.c(f2.e.a(i3.i(i3.w(eVar3, x3.h.h(35)), x3.h.h(24)), o0.h.d(x3.h.h(12))), (x1) null, orionClosedExperienceDataConfig2.getAssetInfo().m290getBackgroundColor0d7_KjU(), 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(-685162415, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$4$0$1$0(orionClosedExperienceDataConfig2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), mVar, 1572864, 58);
            l3.a(i3.w(eVar3, x3.h.h(f3)), mVar, 6);
            boolean zP2 = mVar.P(orionClosedExperienceDataConfig2);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.f
                    public final Object invoke(Object obj) {
                        return OrionClosedExperienceComposableKt.OrionClosedExperienceComposable$lambda$0$4$0$1$1$0(orionClosedExperienceDataConfig2, (g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            oa.l(orionClosedExperienceDataConfig2.getClosedReason().getText(), g3.u.f(eVar3, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar, 0, 0, 65532);
            mVar.i();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionClosedExperienceComposable$lambda$0$4$0$0$0$1$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionClosedExperienceComposable$lambda$0$4$0$1$0(OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-685162415, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionClosedExperienceComposable.kt:134)");
            }
            MAAssetComposableKt.MAAssetComposable(p2.o(i3.r(androidx.compose.ui.e.a, x3.h.h(16)), x3.h.h(9), x3.h.h(4)), orionClosedExperienceDataConfig.getAssetInfo().getAssetType(), (String) null, (x2.h) null, mVar, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionClosedExperienceComposable$lambda$0$4$0$1$1$0(OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionClosedExperienceDataConfig.getClosedReason().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionClosedExperienceComposable$lambda$1(OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, long j, int i, int i2, n1.m mVar, int i3) {
        OrionClosedExperienceComposable(orionClosedExperienceDataConfig, j, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewBookedExperienceComposable(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1902655756);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1902655756, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.PreviewBookedExperienceComposable (OrionClosedExperienceComposable.kt:165)");
            }
            OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration = new OrionExperienceDetailsContentConfiguration(new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null), "Buzz Lightyear's Space Ranger Spin", new TextWithAccessibility("Today, Feb 15", (String) null, 2, (DefaultConstructorMarker) null), null, null, 24, null);
            OrionClosedExperienceDataConfig.OrionClosedExperienceAssetInfo orionClosedExperienceAssetInfo = new OrionClosedExperienceDataConfig.OrionClosedExperienceAssetInfo(androidx.compose.ui.graphics.k0.d(4294498815L), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue182", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null);
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Closed for Refurbishment", (String) null, 2, (DefaultConstructorMarker) null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.j
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            OrionClosedExperienceComposable(new OrionClosedExperienceDataConfig(orionExperienceDetailsContentConfiguration, orionClosedExperienceAssetInfo, textWithAccessibility, (Function0) objN), 0L, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.k
                public final Object invoke(Object obj, Object obj2) {
                    return OrionClosedExperienceComposableKt.PreviewBookedExperienceComposable$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBookedExperienceComposable$lambda$1(int i, n1.m mVar, int i2) {
        PreviewBookedExperienceComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
