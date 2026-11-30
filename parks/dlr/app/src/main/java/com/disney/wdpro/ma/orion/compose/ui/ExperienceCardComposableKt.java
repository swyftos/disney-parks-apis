package com.disney.wdpro.ma.orion.compose.ui;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import c1.k0;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconWithTextComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.MATextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.OrionExperienceDetailsContentConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.ExperienceCardComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusActionItemCtaConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusActionItemPeptasiaIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusActionItemTextConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposableKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import g3.d0;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\n²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;", "dataConfig", "", "ModifyExperienceCardComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;Ln1/m;I)V", "PreviewBookedExperienceComposable", "(Ln1/m;I)V", "PreviewTipBoardComposable", "", "lastClickTime", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperienceCardComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperienceCardComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/ExperienceCardComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,460:1\n1282#2,6:461\n1282#2,6:467\n1282#2,6:474\n1282#2,6:481\n1282#2,6:500\n1282#2,6:513\n1282#2,6:519\n1282#2,6:545\n1282#2,6:593\n1282#2,6:668\n1282#2,6:675\n1282#2,6:695\n1282#2,6:747\n1282#2,6:757\n1282#2,6:766\n113#3:473\n113#3:480\n113#3:592\n113#3:674\n113#3:685\n113#3:686\n113#3:687\n113#3:692\n113#3:693\n113#3:694\n113#3:701\n113#3:702\n113#3:703\n113#3:704\n113#3:705\n113#3:743\n113#3:744\n113#3:745\n113#3:746\n113#3:763\n113#3:764\n113#3:765\n113#3:772\n113#3:773\n113#3:774\n113#3:779\n113#3:780\n1574#4:487\n1394#4,6:488\n1394#4,6:494\n1574#4:506\n1394#4,6:507\n1574#4:525\n1394#4,6:526\n1394#4,6:532\n1574#4:538\n1394#4,6:539\n85#5:551\n117#5,2:552\n87#6:554\n83#6,10:555\n87#6:632\n85#6,8:633\n94#6:684\n94#6:778\n80#7,6:565\n87#7,3:580\n90#7,2:589\n80#7,6:605\n87#7,3:620\n90#7,2:629\n80#7,6:641\n87#7,3:656\n90#7,2:665\n94#7:683\n94#7:690\n80#7,6:716\n87#7,3:731\n90#7,2:740\n94#7:755\n94#7:777\n391#8,9:571\n400#8:591\n391#8,9:611\n400#8:631\n391#8,9:647\n400#8:667\n401#8,2:681\n401#8,2:688\n391#8,9:722\n400#8:742\n401#8,2:753\n401#8,2:775\n4360#9,6:583\n4360#9,6:623\n4360#9,6:659\n4360#9,6:734\n99#10,6:599\n106#10:691\n99#10:706\n96#10,9:707\n106#10:756\n*S KotlinDebug\n*F\n+ 1 ExperienceCardComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/ExperienceCardComposableKt\n*L\n136#1:461,6\n137#1:467,6\n148#1:474,6\n151#1:481,6\n348#1:500,6\n381#1:513,6\n396#1:519,6\n457#1:545,6\n163#1:593,6\n176#1:668,6\n187#1:675,6\n211#1:695,6\n257#1:747,6\n275#1:757,6\n302#1:766,6\n146#1:473\n152#1:480\n162#1:592\n186#1:674\n193#1:685\n197#1:686\n198#1:687\n207#1:692\n208#1:693\n209#1:694\n213#1:701\n214#1:702\n231#1:703\n232#1:704\n233#1:705\n240#1:743\n241#1:744\n242#1:745\n255#1:746\n279#1:763\n280#1:764\n281#1:765\n306#1:772\n307#1:773\n308#1:774\n248#1:779\n249#1:780\n351#1:487\n353#1:488,6\n359#1:494,6\n385#1:506\n387#1:507,6\n414#1:525\n416#1:526,6\n422#1:532,6\n446#1:538\n448#1:539,6\n136#1:551\n136#1:552,2\n154#1:554\n154#1:555,10\n167#1:632\n167#1:633,8\n167#1:684\n154#1:778\n154#1:565,6\n154#1:580,3\n154#1:589,2\n156#1:605,6\n156#1:620,3\n156#1:629,2\n167#1:641,6\n167#1:656,3\n167#1:665,2\n167#1:683\n156#1:690\n229#1:716,6\n229#1:731,3\n229#1:740,2\n229#1:755\n154#1:777\n154#1:571,9\n154#1:591\n156#1:611,9\n156#1:631\n167#1:647,9\n167#1:667\n167#1:681,2\n156#1:688,2\n229#1:722,9\n229#1:742\n229#1:753,2\n154#1:775,2\n154#1:583,6\n156#1:623,6\n167#1:659,6\n229#1:734,6\n156#1:599,6\n156#1:691\n229#1:706\n229#1:707,9\n229#1:756\n*E\n"})
public final class ExperienceCardComposableKt {
    public static final void ModifyExperienceCardComposable(@NotNull final OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionModifyExperienceCardDataConfig, "dataConfig");
        m mVarA = mVar.A(-1880374393);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionModifyExperienceCardDataConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1880374393, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.ModifyExperienceCardComposable (ExperienceCardComposable.kt:132)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(0L, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            boolean zP = mVarA.P(orionModifyExperienceCardDataConfig);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: lz.r
                    public final Object invoke() {
                        return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$3$0(orionModifyExperienceCardDataConfig, b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            final Function0 function0 = (Function0) objN2;
            e eVarH = i3.h(p2.r(e.a, 0.0f, 0.0f, 0.0f, h.h(16), 7, (Object) null), 0.0f, 1, (Object) null);
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: lz.s
                    public final Object invoke(Object obj) {
                        return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$4$0((g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            e eVarE = u.e(eVarH, false, (Function1) objN3);
            float fH = h.h(0);
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: lz.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN4);
            }
            k0.b((Function0) objN4, eVarE, false, (x1) null, 0L, 0L, (t) null, fH, (f0.m) null, v.e(799955224, true, new Function2() { // from class: lz.c
                public final Object invoke(Object obj, Object obj2) {
                    return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6(function0, orionModifyExperienceCardDataConfig, orionModifyExperienceCardDataConfig, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 817889286, 380);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: lz.d
                public final Object invoke(Object obj, Object obj2) {
                    return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$1(orionModifyExperienceCardDataConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long ModifyExperienceCardComposable$lambda$0$1(b2<Long> b2Var) {
        return ((Number) b2Var.getValue()).longValue();
    }

    private static final void ModifyExperienceCardComposable$lambda$0$2(b2<Long> b2Var, long j) {
        b2Var.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$3$0(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, b2 b2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ModifyExperienceCardComposable$lambda$0$1(b2Var) >= 1000) {
            ModifyExperienceCardComposable$lambda$0$2(b2Var, jCurrentTimeMillis);
            orionModifyExperienceCardDataConfig.getOnClick().invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$4$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, "");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    public static final Unit ModifyExperienceCardComposable$lambda$0$6(Function0 function0, OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig2, m mVar, int i) {
        e eVar;
        float f;
        int i2;
        m mVar2;
        e eVar2;
        m mVar3;
        e eVar3;
        boolean z;
        final OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig3;
        String str;
        ?? r0;
        e eVar4;
        String text;
        DefaultConstructorMarker defaultConstructorMarker;
        Triple triple;
        int i3;
        Triple triple2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(799955224, i, -1, "com.disney.wdpro.ma.orion.compose.ui.ModifyExperienceCardComposable.<anonymous>.<anonymous> (ExperienceCardComposable.kt:153)");
            }
            e eVar5 = e.a;
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = c0.a(mVarK, aVar.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVar5);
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
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            j.f fVarH = jVar.h();
            b2.e.c cVarL = aVar.l();
            float f2 = 16;
            e eVarR = p2.r(z.j(i3.h(eVar5, 0.0f, 1, (Object) null), false, (String) null, (g3.j) null, (f0.m) null, function0, 15, (Object) null), h.h(f2), h.h(f2), h.h(f2), 0.0f, 8, (Object) null);
            Object objN = mVar.N();
            m.a aVar3 = m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: lz.a
                    public final Object invoke(Object obj) {
                        return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6$0$0$0((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarE2 = u.e(eVarR, true, (Function1) objN);
            x2.d0 d0VarB = c3.b(fVarH, cVarL, mVar, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            e eVarE3 = c.e(mVar, eVarE2);
            Function0 function0A2 = aVar2.a();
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE3, aVar2.f());
            g3 g3Var = g3.a;
            j.f fVarE = jVar.e();
            e eVarD = f3.d(g3Var, eVar5, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA2 = c0.a(fVarE, aVar.k(), mVar, 6);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF3 = mVar.f();
            e eVarE4 = c.e(mVar, eVarD);
            Function0 function0A3 = aVar2.a();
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
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE4, aVar2.f());
            final String text2 = orionModifyExperienceCardDataConfig.getDetailsContent().getText();
            if (text2 == null) {
                mVar.s(-1649207964);
                mVar.q();
                i2 = 2;
                mVar2 = mVar;
                eVar = eVar5;
                f = f2;
            } else {
                mVar.s(-1649207963);
                j3.g3 textStyle = orionModifyExperienceCardDataConfig.getDetailsContent().getTextStyle();
                boolean zChanged = mVar.changed(text2);
                Object objN2 = mVar.N();
                if (zChanged || objN2 == aVar3.a()) {
                    objN2 = new Function1() { // from class: lz.k
                        public final Object invoke(Object obj) {
                            return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6$0$1$0$0$0$0(text2, (g0) obj);
                        }
                    };
                    mVar.G(objN2);
                }
                eVar = eVar5;
                f = f2;
                i2 = 2;
                oa.l(text2, u.c(eVar5, (Function1) objN2), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, mVar, 0, 0, 65532);
                mVar2 = mVar;
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            final TextWithAccessibility subText = orionModifyExperienceCardDataConfig.getDetailsContent().getSubText();
            if (subText == null) {
                mVar2.s(-1648785372);
                mVar2.q();
                mVar3 = mVar2;
                eVar2 = eVar;
            } else {
                mVar2.s(-1648785371);
                String text3 = subText.getText();
                j3.g3 subTextStyle = orionModifyExperienceCardDataConfig.getDetailsContent().getSubTextStyle();
                e eVar6 = eVar;
                e eVarR2 = p2.r(eVar6, 0.0f, h.h(i2), 0.0f, 0.0f, 13, (Object) null);
                boolean zP = mVar2.P(subText);
                Object objN3 = mVar2.N();
                if (zP || objN3 == aVar3.a()) {
                    objN3 = new Function1() { // from class: lz.l
                        public final Object invoke(Object obj) {
                            return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6$0$1$0$1$0$0(subText, (g0) obj);
                        }
                    };
                    mVar2.G(objN3);
                }
                eVar2 = eVar6;
                oa.l(text3, u.c(eVarR2, (Function1) objN3), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, subTextStyle, mVar, 0, 0, 65532);
                mVar3 = mVar;
                Unit unit2 = Unit.INSTANCE;
                mVar3.q();
            }
            mVar3.i();
            l3.a(i3.w(eVar2, h.h(5)), mVar3, 6);
            float f3 = 10;
            m mVar4 = mVar3;
            MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(eVar2, h.h(48)), o0.h.d(h.h(f3))), new MAAssetType.MAImageAsset(orionModifyExperienceCardDataConfig.getDetailsContent().getThumbnailAssetType(), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, (x2.h) null, mVar4, 0, 12);
            m mVar5 = mVar4;
            mVar5.i();
            if (orionModifyExperienceCardDataConfig.getBookedTime() != null) {
                mVar5.s(-31085176);
                eVar3 = eVar2;
                e eVarR3 = p2.r(eVar3, h.h(f), h.h(f3), h.h(f), 0.0f, 8, (Object) null);
                Object objN4 = mVar5.N();
                if (objN4 == aVar3.a()) {
                    objN4 = new Function1() { // from class: lz.m
                        public final Object invoke(Object obj) {
                            return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6$0$2$0((g0) obj);
                        }
                    };
                    mVar5.G(objN4);
                }
                z = true;
                MAIconWithTextComposableKt.MAIconWithTextComposable(u.e(eVarR3, true, (Function1) objN4), new MAIconConfiguration(h.h(14), orionModifyExperienceCardDataConfig.getBookedTime().getAssetType(), h.h(7), (DefaultConstructorMarker) null), new MATextContentConfiguration(TextWithAccessibility.copy$default(orionModifyExperienceCardDataConfig.getBookedTime().getText(), (String) null, "", 1, (Object) null), MAHyperionColors.INSTANCE.getGreen().getColor800-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, (n3.m) null, 16, (DefaultConstructorMarker) null), mVar5, (MAIconConfiguration.$stable << 3) | (MATextContentConfiguration.$stable << 6), 0);
            } else {
                eVar3 = eVar2;
                z = true;
                mVar5.s(-40016524);
            }
            mVar5.q();
            if (orionModifyExperienceCardDataConfig2.getErrorReason() == null) {
                mVar5.s(-29770994);
                mVar5.q();
                eVar4 = eVar3;
            } else {
                mVar5.s(-29770993);
                float f4 = 8;
                boolean z2 = z;
                e eVarR4 = p2.r(eVar3, h.h(f), h.h(f4), h.h(f), 0.0f, 8, (Object) null);
                e eVar7 = eVar3;
                x2.d0 d0VarB2 = c3.b(jVar.j(), aVar.i(), mVar5, 48);
                int iHashCode4 = Long.hashCode(n1.h.b(mVar5, 0));
                i0 i0VarF4 = mVar5.f();
                e eVarE5 = c.e(mVar5, eVarR4);
                Function0 function0A4 = aVar2.a();
                if (mVar5.B() == null) {
                    n1.h.d();
                }
                mVar5.k();
                if (mVar5.z()) {
                    mVar5.T(function0A4);
                } else {
                    mVar5.g();
                }
                m mVarA4 = z4.a(mVar5);
                z4.b(mVarA4, d0VarB2, aVar2.e());
                z4.b(mVarA4, i0VarF4, aVar2.g());
                Function2 function2B4 = aVar2.b();
                if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA4, eVarE5, aVar2.f());
                OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo assetInfo = orionModifyExperienceCardDataConfig2.getAssetInfo();
                androidx.compose.ui.graphics.i0 i0VarM = assetInfo != null ? androidx.compose.ui.graphics.i0.m(assetInfo.m260getBackgroundColor0d7_KjU()) : null;
                if (i0VarM == null) {
                    mVar5.s(-1652735027);
                    mVar5.q();
                    orionModifyExperienceCardDataConfig3 = orionModifyExperienceCardDataConfig2;
                    r0 = z2;
                    str = "";
                } else {
                    mVar5.s(-1652735026);
                    orionModifyExperienceCardDataConfig3 = orionModifyExperienceCardDataConfig2;
                    str = "";
                    r0 = z2;
                    v7.c(f2.e.a(i3.i(i3.w(eVar7, h.h(35)), h.h(24)), o0.h.d(h.h(12))), (x1) null, i0VarM.A(), 0L, (t) null, 0.0f, v.e(1400168130, z2, new Function2() { // from class: lz.n
                        public final Object invoke(Object obj, Object obj2) {
                            return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6$0$3$0$0$0(orionModifyExperienceCardDataConfig3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar5, 54), mVar, 1572864, 58);
                    mVar5 = mVar;
                    Unit unit3 = Unit.INSTANCE;
                    mVar5.q();
                }
                l3.a(i3.w(eVar7, h.h(f4)), mVar5, 6);
                boolean zP2 = mVar5.P(orionModifyExperienceCardDataConfig3);
                Object objN5 = mVar5.N();
                if (zP2 || objN5 == aVar3.a()) {
                    objN5 = new Function1() { // from class: lz.o
                        public final Object invoke(Object obj) {
                            return ExperienceCardComposableKt.ModifyExperienceCardComposable$lambda$0$6$0$3$0$1$0(orionModifyExperienceCardDataConfig3, (g0) obj);
                        }
                    };
                    mVar5.G(objN5);
                }
                e eVarF = u.f(eVar7, false, (Function1) objN5, (int) r0, (Object) null);
                j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null);
                TextWithAccessibility errorReason = orionModifyExperienceCardDataConfig3.getErrorReason();
                eVar4 = eVar7;
                oa.l((errorReason == null || (text = errorReason.getText()) == null) ? str : text, eVarF, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar, 0, 0, 65532);
                mVar5 = mVar;
                mVar5.i();
                Unit unit4 = Unit.INSTANCE;
                mVar5.q();
            }
            OrionExperienceStandByContentConfiguration standBy = orionModifyExperienceCardDataConfig.getStandBy();
            if (standBy == null) {
                mVar5.s(-27769727);
                mVar5.q();
                i3 = 12;
                defaultConstructorMarker = null;
            } else {
                mVar5.s(-27769726);
                if (standBy instanceof OrionExperienceStandByContentConfiguration.Enabled) {
                    mVar5.s(-1217284872);
                    mVar5.q();
                    OrionExperienceStandByContentConfiguration.Enabled enabled = (OrionExperienceStandByContentConfiguration.Enabled) standBy;
                    triple = new Triple(Boolean.TRUE, enabled.getClickHandler(), enabled.getCtaText());
                    defaultConstructorMarker = null;
                } else {
                    mVar5.s(-1217191159);
                    Boolean bool = Boolean.FALSE;
                    Object objN6 = mVar5.N();
                    if (objN6 == aVar3.a()) {
                        objN6 = new Function0() { // from class: lz.p
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVar5.G(objN6);
                    }
                    defaultConstructorMarker = null;
                    Triple triple3 = new Triple(bool, (Function0) objN6, (Object) null);
                    mVar5.q();
                    triple = triple3;
                }
                boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                Function0 function1 = (Function0) triple.component2();
                String str2 = (String) triple.component3();
                i3 = 12;
                OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable(p2.r(eVar4, h.h(f), h.h(12), h.h(f), 0.0f, 8, (Object) null), function1, new OrionGPlusActionItemTextConfiguration(standBy.getStandByText(), 0, null, 0, 14, null), standBy.getTimeInfoText(), null, str2 != null ? new OrionGPlusActionItemCtaConfiguration(str2, null, 0, null, 0, 30, null) : defaultConstructorMarker, zBooleanValue, standBy.getContentDescription(), mVar, MAHyperionColorSelectionStates.$stable << 15, 16);
                mVar5 = mVar;
                Unit unit5 = Unit.INSTANCE;
                mVar5.q();
            }
            OrionExperienceFlexContentConfiguration flex = orionModifyExperienceCardDataConfig.getFlex();
            if (flex == null) {
                mVar5.s(-26555798);
                mVar5.q();
            } else {
                mVar5.s(-26555797);
                if (flex instanceof OrionExperienceFlexContentConfiguration.Enabled) {
                    mVar5.s(821058371);
                    mVar5.q();
                    OrionExperienceFlexContentConfiguration.Enabled enabled2 = (OrionExperienceFlexContentConfiguration.Enabled) flex;
                    triple2 = new Triple(Boolean.TRUE, enabled2.getClickHandler(), enabled2.getCtaText());
                } else {
                    mVar5.s(821152084);
                    Boolean bool2 = Boolean.FALSE;
                    Object objN7 = mVar5.N();
                    if (objN7 == aVar3.a()) {
                        objN7 = new Function0() { // from class: lz.q
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVar5.G(objN7);
                    }
                    Triple triple4 = new Triple(bool2, (Function0) objN7, defaultConstructorMarker);
                    mVar5.q();
                    triple2 = triple4;
                }
                boolean zBooleanValue2 = ((Boolean) triple2.component1()).booleanValue();
                Function0 function2 = (Function0) triple2.component2();
                String str3 = (String) triple2.component3();
                OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable(p2.r(eVar4, h.h(f), h.h(i3), h.h(f), 0.0f, 8, (Object) null), function2, new OrionGPlusActionItemTextConfiguration(flex.getFlexText(), 0, null, 0, 14, null), flex.getTimeInfoText(), new OrionGPlusActionItemPeptasiaIconConfiguration(flex.getPeptasiaText(), 0.0f, 2, defaultConstructorMarker), str3 != null ? new OrionGPlusActionItemCtaConfiguration(str3, null, 0, null, 0, 30, null) : defaultConstructorMarker, zBooleanValue2, flex.getContentDescription(), mVar, MAHyperionColorSelectionStates.$stable << 15, 0);
                Unit unit6 = Unit.INSTANCE;
                mVar.q();
            }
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
    public static final Unit ModifyExperienceCardComposable$lambda$0$6$0$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$6$0$1$0$0$0$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$6$0$1$0$1$0$0(TextWithAccessibility textWithAccessibility, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$6$0$2$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$6$0$3$0$0$0(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1400168130, i, -1, "com.disney.wdpro.ma.orion.compose.ui.ModifyExperienceCardComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExperienceCardComposable.kt:244)");
            }
            OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo assetInfo = orionModifyExperienceCardDataConfig.getAssetInfo();
            MAAssetType assetType = assetInfo != null ? assetInfo.getAssetType() : null;
            if (assetType == null) {
                mVar.s(-313538623);
                mVar.q();
            } else {
                mVar.s(-313538622);
                MAAssetComposableKt.MAAssetComposable(p2.o(i3.r(e.a, h.h(16)), h.h(9), h.h(4)), assetType, (String) null, (x2.h) null, mVar, 0, 12);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$0$6$0$3$0$1$0(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, g0 g0Var) {
        String accessibilityText;
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        TextWithAccessibility errorReason = orionModifyExperienceCardDataConfig.getErrorReason();
        if (errorReason == null || (accessibilityText = errorReason.getAccessibilityText()) == null) {
            accessibilityText = "";
        }
        d0.f0(g0Var, accessibilityText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModifyExperienceCardComposable$lambda$1(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, int i, m mVar, int i2) {
        ModifyExperienceCardComposable(orionModifyExperienceCardDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewBookedExperienceComposable(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-2093801180);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-2093801180, i, -1, "com.disney.wdpro.ma.orion.compose.ui.PreviewBookedExperienceComposable (ExperienceCardComposable.kt:337)");
            }
            OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration = new OrionExperienceDetailsContentConfiguration(new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null), "Buzz Lightyear's Space Ranger Spin", new TextWithAccessibility("Today, Feb 15", (String) null, 2, (DefaultConstructorMarker) null), null, null, 24, null);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            OrionGPlusActionItemComposableDefaults orionGPlusActionItemComposableDefaults = OrionGPlusActionItemComposableDefaults.INSTANCE;
            int iW = bVar.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
            try {
                bVar.n("55");
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                int iW2 = bVar.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
                try {
                    bVar.n("Minutes");
                    bVar.s(iW2);
                    j3.e eVarX = bVar.x();
                    Object objN = mVarA.N();
                    m.a aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function0() { // from class: lz.e
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    OrionExperienceStandByContentConfiguration.Enabled enabled = new OrionExperienceStandByContentConfiguration.Enabled("Standby Line", eVarX, "", (Function0) objN, "View Details");
                    OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo orionBookedTimeAssetInfo = new OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo(androidx.compose.ui.graphics.k0.d(4294498815L), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue182", 18.0f, new MAColorType.MAResourceColor(R.color.hyperion_green_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null);
                    TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Temporarily Closed", (String) null, 2, (DefaultConstructorMarker) null);
                    j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                    int iW3 = bVar2.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
                    try {
                        bVar2.n("2:30 PM");
                        bVar2.s(iW3);
                        j3.e eVarX2 = bVar2.x();
                        Object objN2 = mVarA.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function0() { // from class: lz.f
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        OrionExperienceFlexContentConfiguration.Enabled enabled2 = new OrionExperienceFlexContentConfiguration.Enabled("Disney Genie+", "\ue55b", eVarX2, true, "", (Function0) objN2, "Swap for This Time");
                        Object objN3 = mVarA.N();
                        if (objN3 == aVar.a()) {
                            objN3 = new Function0() { // from class: lz.g
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN3);
                        }
                        ModifyExperienceCardComposable(new OrionModifyExperienceCardDataConfig(orionExperienceDetailsContentConfiguration, orionBookedTimeAssetInfo, textWithAccessibility, null, enabled, enabled2, (Function0) objN3), mVarA, 0);
                        if (w.P()) {
                            w.X();
                        }
                    } catch (Throwable th) {
                        bVar2.s(iW3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    bVar.s(iW2);
                    throw th2;
                }
            } catch (Throwable th3) {
                bVar.s(iW);
                throw th3;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: lz.h
                public final Object invoke(Object obj, Object obj2) {
                    return ExperienceCardComposableKt.PreviewBookedExperienceComposable$lambda$5(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBookedExperienceComposable$lambda$5(int i, m mVar, int i2) {
        PreviewBookedExperienceComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewTipBoardComposable(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(1010018333);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(1010018333, i, -1, "com.disney.wdpro.ma.orion.compose.ui.PreviewTipBoardComposable (ExperienceCardComposable.kt:402)");
            }
            OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration = new OrionExperienceDetailsContentConfiguration(new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null), "Seven Dwarfs My Train", new TextWithAccessibility("Any Height", (String) null, 2, (DefaultConstructorMarker) null), null, null, 24, null);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            OrionGPlusActionItemComposableDefaults orionGPlusActionItemComposableDefaults = OrionGPlusActionItemComposableDefaults.INSTANCE;
            int iW = bVar.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
            try {
                bVar.n("55");
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                int iW2 = bVar.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
                try {
                    bVar.n("Minutes");
                    bVar.s(iW2);
                    OrionExperienceStandByContentConfiguration.Disabled disabled = new OrionExperienceStandByContentConfiguration.Disabled("Standby Line", bVar.x(), "");
                    OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo orionBookedTimeAssetInfo = new OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo(androidx.compose.ui.graphics.k0.d(4294498815L), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue182", 18.0f, new MAColorType.MAResourceColor(R.color.hyperion_green_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null);
                    TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Temporarily Closed", (String) null, 2, (DefaultConstructorMarker) null);
                    j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                    int iW3 = bVar2.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
                    try {
                        bVar2.n("2:30 PM");
                        bVar2.s(iW3);
                        OrionExperienceFlexContentConfiguration.Disabled disabled2 = new OrionExperienceFlexContentConfiguration.Disabled("Disney Genie+", "\ue55b", bVar2.x(), false, "");
                        Object objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: lz.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN);
                        }
                        ModifyExperienceCardComposable(new OrionModifyExperienceCardDataConfig(orionExperienceDetailsContentConfiguration, orionBookedTimeAssetInfo, textWithAccessibility, null, disabled, disabled2, (Function0) objN), mVarA, 0);
                        if (w.P()) {
                            w.X();
                        }
                    } catch (Throwable th) {
                        bVar2.s(iW3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    bVar.s(iW2);
                    throw th2;
                }
            } catch (Throwable th3) {
                bVar.s(iW);
                throw th3;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: lz.j
                public final Object invoke(Object obj, Object obj2) {
                    return ExperienceCardComposableKt.PreviewTipBoardComposable$lambda$3(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewTipBoardComposable$lambda$3(int i, m mVar, int i2) {
        PreviewTipBoardComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
