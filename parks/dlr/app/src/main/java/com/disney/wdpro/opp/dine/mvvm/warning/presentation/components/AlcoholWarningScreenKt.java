package com.disney.wdpro.opp.dine.mvvm.warning.presentation.components;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u3;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.warning.presentation.components.AlcoholWarningScreenKt;
import g3.u;
import i1.f6;
import i1.jb;
import i1.jg;
import j3.o0;
import j3.u2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
import q3.d;
import u3.a;
import u3.k;
import u3.q;
import u3.s;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/components/AlcoholWarningScreenModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "AlcoholWarningScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/components/AlcoholWarningScreenModel;Ln1/m;I)V", "AlcoholWarningScreenPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlcoholWarningScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlcoholWarningScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/components/AlcoholWarningScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,208:1\n1282#2,6:209\n1282#2,6:292\n1282#2,6:342\n113#3:215\n113#3:291\n113#3:302\n113#3:303\n113#3:341\n113#3:352\n113#3:390\n113#3:395\n87#4:216\n84#4,9:217\n87#4:353\n84#4,9:354\n94#4:394\n94#4:399\n80#5,6:226\n87#5,3:241\n90#5,2:250\n80#5,6:264\n87#5,3:279\n90#5,2:288\n94#5:300\n80#5,6:314\n87#5,3:329\n90#5,2:338\n94#5:350\n80#5,6:363\n87#5,3:378\n90#5,2:387\n94#5:393\n94#5:398\n391#6,9:232\n400#6:252\n391#6,9:270\n400#6:290\n401#6,2:298\n391#6,9:320\n400#6:340\n401#6,2:348\n391#6,9:369\n400#6:389\n401#6,2:391\n401#6,2:396\n4360#7,6:244\n4360#7,6:282\n4360#7,6:332\n4360#7,6:381\n99#8:253\n95#8,10:254\n106#8:301\n99#8:304\n96#8,9:305\n106#8:351\n*S KotlinDebug\n*F\n+ 1 AlcoholWarningScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/components/AlcoholWarningScreenKt\n*L\n205#1:209,6\n103#1:292,6\n138#1:342,6\n90#1:215\n102#1:291\n117#1:302\n128#1:303\n137#1:341\n156#1:352\n163#1:390\n176#1:395\n78#1:216\n78#1:217,9\n152#1:353\n152#1:354,9\n152#1:394\n78#1:399\n78#1:226,6\n78#1:241,3\n78#1:250,2\n93#1:264,6\n93#1:279,3\n93#1:288,2\n93#1:300\n127#1:314,6\n127#1:329,3\n127#1:338,2\n127#1:350\n152#1:363,6\n152#1:378,3\n152#1:387,2\n152#1:393\n78#1:398\n78#1:232,9\n78#1:252\n93#1:270,9\n93#1:290\n93#1:298,2\n127#1:320,9\n127#1:340\n127#1:348,2\n152#1:369,9\n152#1:389\n152#1:391,2\n78#1:396,2\n78#1:244,6\n93#1:282,6\n127#1:332,6\n152#1:381,6\n93#1:253\n93#1:254,10\n93#1:301\n127#1:304\n127#1:305,9\n127#1:351\n*E\n"})
public final class AlcoholWarningScreenKt {
    public static final void AlcoholWarningScreen(@NotNull final AlcoholWarningScreenModel alcoholWarningScreenModel, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(alcoholWarningScreenModel, "model");
        m mVarA = mVar.A(-1427769273);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(alcoholWarningScreenModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1427769273, i2, -1, "com.disney.wdpro.opp.dine.mvvm.warning.presentation.components.AlcoholWarningScreen (AlcoholWarningScreen.kt:75)");
            }
            jb.f((e) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (u3) null, v.e(471303830, true, new Function3() { // from class: k30.e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AlcoholWarningScreenKt.AlcoholWarningScreen$lambda$0(alcoholWarningScreenModel, (s2) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 805306368, 511);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k30.f
                public final Object invoke(Object obj, Object obj2) {
                    return AlcoholWarningScreenKt.AlcoholWarningScreen$lambda$1(alcoholWarningScreenModel, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlcoholWarningScreen$lambda$0(AlcoholWarningScreenModel alcoholWarningScreenModel, s2 s2Var, m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s2Var, "contentPadding");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(471303830, i2, -1, "com.disney.wdpro.opp.dine.mvvm.warning.presentation.components.AlcoholWarningScreen.<anonymous> (AlcoholWarningScreen.kt:77)");
            }
            e.a aVar = e.a;
            float f = 20;
            e eVarR = p2.r(p2.l(h.b(i3.f(aVar, 0.0f, 1, (Object) null), a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.m(ThemeKt.getAlcoholWarningGradientStart()), i0.m(ThemeKt.getAlcoholWarningGradientEnd())}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null), s2Var), x3.h.h(f), 0.0f, x3.h.h(f), x3.h.h(f), 2, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            b2.e.b bVarG = aVar2.g();
            j jVar = j.a;
            d0 d0VarA = c0.a(jVar.k(), bVarG, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarR);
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
            d0 d0VarB = c3.b(jVar.j(), aVar2.i(), mVar, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            e eVarE2 = c.e(mVar, aVar);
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
            g3 g3Var = g3.a;
            i0.a aVar4 = i0.b;
            f6.c(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), 0.0f, aVar4.k(), mVar, 384, 2);
            float f2 = 10;
            e eVarP = p2.p(aVar, x3.h.h(f2), 0.0f, 2, (Object) null);
            Object objN = mVar.N();
            m.a aVar5 = m.a;
            if (objN == aVar5.a()) {
                objN = new Function1() { // from class: k30.c
                    public final Object invoke(Object obj) {
                        return AlcoholWarningScreenKt.AlcoholWarningScreen$lambda$0$0$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(u2.a(alcoholWarningScreenModel.getTopText(), d.b.a()), u.c(eVarP, (Function1) objN), aVar4.k(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(0L, x3.w.i(14), (e0) null, (z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777181, (DefaultConstructorMarker) null), mVar, 384, 0, 131064);
            f6.c(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), 0.0f, aVar4.k(), mVar, 384, 2);
            mVar.i();
            e eVarR2 = p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
            String title = alcoholWarningScreenModel.getTitle();
            long jK = aVar4.k();
            j3.g3 g3Var2 = new j3.g3(0L, x3.w.i(36), e0.b.b(), (z) null, (n3.a0) null, xp.c.f(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777177, (DefaultConstructorMarker) null);
            u3.j.a aVar6 = u3.j.b;
            jg.j(title, eVarR2, jK, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar6.a()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar, 432, 0, 130040);
            e eVarR3 = p2.r(aVar, 0.0f, x3.h.h(12), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarB2 = c3.b(jVar.j(), aVar2.i(), mVar, 48);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF3 = mVar.f();
            e eVarE3 = c.e(mVar, eVarR3);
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
            z4.b(mVarA3, d0VarB2, aVar3.e());
            z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            f6.c(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), 0.0f, aVar4.k(), mVar, 384, 2);
            e eVarR4 = p2.r(aVar, x3.h.h(f2), x3.h.h(f2), x3.h.h(f2), 0.0f, 8, (Object) null);
            Object objN2 = mVar.N();
            if (objN2 == aVar5.a()) {
                objN2 = new Function1() { // from class: k30.d
                    public final Object invoke(Object obj) {
                        return AlcoholWarningScreenKt.AlcoholWarningScreen$lambda$0$0$1$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            jg.j(alcoholWarningScreenModel.getPeptasiaIcon(), u.c(eVarR4, (Function1) objN2), aVar4.k(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar6.f()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(0L, x3.w.i(36), (e0) null, (z) null, (n3.a0) null, xp.c.a(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777181, (DefaultConstructorMarker) null), mVar, 384, 0, 130040);
            f6.c(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), 0.0f, aVar4.k(), mVar, 384, 2);
            mVar.i();
            b2.e.b bVarG2 = aVar2.g();
            e eVarR5 = p2.r(f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), 0.0f, x3.h.h(35), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarA2 = c0.a(jVar.k(), bVarG2, mVar, 48);
            int iHashCode4 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF4 = mVar.f();
            e eVarE4 = c.e(mVar, eVarR5);
            Function0 function0A4 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A4);
            } else {
                mVar.g();
            }
            m mVarA4 = z4.a(mVar);
            z4.b(mVarA4, d0VarA2, aVar3.e());
            z4.b(mVarA4, i0VarF4, aVar3.g());
            Function2 function2B4 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE4, aVar3.f());
            d1.c(e3.d.c(R.drawable.opp_dine_wine_and_spaghetti, mVar, 0), (String) null, (e) null, (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVar, 48, 124);
            jg.j(alcoholWarningScreenModel.getMessage(), p2.r(aVar, 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null), aVar4.k(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar6.a()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(0L, x3.w.i(24), (e0) null, (z) null, (n3.a0) null, xp.c.c(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777181, (DefaultConstructorMarker) null), mVar, 432, 0, 130040);
            mVar.i();
            pp.m.e(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(46)), (s2) null, alcoholWarningScreenModel.getCta(), 0L, false, alcoholWarningScreenModel.getOnCtaClick(), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar4.i())), TuplesKt.to("active", i0.m(aVar4.i())), TuplesKt.to("hover", i0.m(aVar4.i()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar4.k())), TuplesKt.to("active", i0.m(aVar4.k())), TuplesKt.to("hover", i0.m(aVar4.k()))}), (Map) null, false, (j3.g3) null, mVar, 14155782, 0, 1818);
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
    public static final Unit AlcoholWarningScreen$lambda$0$0$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlcoholWarningScreen$lambda$0$0$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlcoholWarningScreen$lambda$1(AlcoholWarningScreenModel alcoholWarningScreenModel, int i, m mVar, int i2) {
        AlcoholWarningScreen(alcoholWarningScreenModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AlcoholWarningScreenPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-2075274834);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-2075274834, i, -1, "com.disney.wdpro.opp.dine.mvvm.warning.presentation.components.AlcoholWarningScreenPreview (AlcoholWarningScreen.kt:196)");
            }
            String strA = e3.h.a(R.string.icon_mobile_order_food, mVarA, 0);
            String strA2 = e3.h.a(R.string.opp_dine_mobile_order_alcoholic_beverages_message, mVarA, 0);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function0() { // from class: k30.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            AlcoholWarningScreen(new AlcoholWarningScreenModel("MOBILE ORDER", "Ordering Alcoholic Beverages", strA, strA2, "Close", (Function0) objN), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k30.b
                public final Object invoke(Object obj, Object obj2) {
                    return AlcoholWarningScreenKt.AlcoholWarningScreenPreview$lambda$1(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlcoholWarningScreenPreview$lambda$1(int i, m mVar, int i2) {
        AlcoholWarningScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
