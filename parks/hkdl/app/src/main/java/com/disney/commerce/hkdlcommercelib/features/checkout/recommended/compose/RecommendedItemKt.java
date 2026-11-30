package com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose;

import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedItemKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedItemDisplayModelAccessibility;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.d0;
import d3.f0;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g1.d1;
import g1.j1;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.g;
import n0.h;
import o0.i3;
import r3.j;
import rb.f;
import s1.v;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"RecommendedItem", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "recommendedItemDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModel;", "onClickRecommendedItem", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", MethodChannelParams.ID, "onClickPlusButton", "onClickSelectButton", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RecommendedItemPreview", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRecommendedItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendedItem.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/recommended/compose/RecommendedItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,222:1\n1282#2,6:223\n1282#2,6:229\n1282#2,6:239\n1282#2,6:245\n1282#2,6:251\n1282#2,6:340\n1282#2,6:382\n1282#2,6:391\n1282#2,6:397\n1282#2,6:403\n1282#2,6:410\n1282#2,6:416\n1282#2,6:422\n113#3:235\n113#3:236\n113#3:237\n113#3:238\n113#3:332\n113#3:337\n113#3:338\n113#3:339\n113#3:346\n113#3:347\n113#3:348\n113#3:388\n113#3:389\n113#3:390\n113#3:409\n87#4:257\n83#4,10:258\n94#4:435\n80#5,6:268\n87#5,3:283\n90#5,2:292\n80#5,6:304\n87#5,3:319\n90#5,2:328\n94#5:335\n80#5,6:355\n87#5,3:370\n90#5,2:379\n94#5:430\n94#5:434\n391#6,9:274\n400#6:294\n391#6,9:310\n400#6:330\n401#6,2:333\n391#6,9:361\n400#6:381\n401#6,2:428\n401#6,2:432\n4360#7,6:286\n4360#7,6:322\n4360#7,6:373\n70#8:295\n68#8,8:296\n77#8:336\n75#9:331\n99#10,6:349\n106#10:431\n*S KotlinDebug\n*F\n+ 1 RecommendedItem.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/recommended/compose/RecommendedItemKt\n*L\n58#1:223,6\n59#1:229,6\n215#1:239,6\n217#1:245,6\n219#1:251,6\n102#1:340,6\n128#1:382,6\n151#1:391,6\n153#1:397,6\n154#1:403,6\n181#1:410,6\n183#1:416,6\n184#1:422,6\n65#1:235\n68#1:236\n69#1:237\n205#1:238\n90#1:332\n95#1:337\n99#1:338\n101#1:339\n116#1:346\n122#1:347\n123#1:348\n146#1:388\n148#1:389\n149#1:390\n178#1:409\n72#1:257\n72#1:258,10\n72#1:435\n72#1:268,6\n72#1:283,3\n72#1:292,2\n73#1:304,6\n73#1:319,3\n73#1:328,2\n73#1:335\n119#1:355,6\n119#1:370,3\n119#1:379,2\n119#1:430\n72#1:434\n72#1:274,9\n72#1:294\n73#1:310,9\n73#1:330\n73#1:333,2\n119#1:361,9\n119#1:381\n119#1:428,2\n72#1:432,2\n72#1:286,6\n73#1:322,6\n119#1:373,6\n73#1:295\n73#1:296,8\n73#1:336\n80#1:331\n119#1:349,6\n119#1:431\n*E\n"})
public final class RecommendedItemKt {
    public static final void RecommendedItem(final Modifier modifier, final RecommendedItemDisplayModel recommendedItemDisplayModel, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(recommendedItemDisplayModel, "recommendedItemDisplayModel");
        Intrinsics.checkNotNullParameter(function1, "onClickRecommendedItem");
        Intrinsics.checkNotNullParameter(function2, "onClickPlusButton");
        Intrinsics.checkNotNullParameter(function3, "onClickSelectButton");
        Composer composerD = composer.D(-428703412);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(recommendedItemDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function3) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (d.P()) {
                d.Y(-428703412, i2, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedItem (RecommendedItem.kt:55)");
            }
            boolean z = (i2 & 896) == 256;
            int i3 = i2 & 112;
            boolean z2 = z | (i3 == 32);
            Object objO = composerD.O();
            if (z2 || objO == Composer.a.a()) {
                objO = new Function0() { // from class: ok.k
                    public final Object invoke() {
                        return RecommendedItemKt.RecommendedItem$lambda$0$0(function1, recommendedItemDisplayModel);
                    }
                };
                composerD.I(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z3 = i3 == 32;
            Object objO2 = composerD.O();
            if (z3 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: ok.l
                    public final Object invoke(Object obj) {
                        return RecommendedItemKt.RecommendedItem$lambda$1$0(recommendedItemDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = u.f(modifier, false, (Function1) objO2, 1, (Object) null);
            g gVarD = h.d(u3.h.h(16));
            d1 d1Var = d1.a;
            long j = i0.b.j();
            int i4 = d1.b;
            composer2 = composerD;
            j1.f(function0, modifierF, false, gVarD, d1Var.b(j, 0L, 0L, 0L, composerD, (i4 << 12) | 6, 14), d1Var.c(u3.h.h(8), u3.h.h(12), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, composerD, (i4 << 18) | 54, 60), (t) null, (m) null, v.e(-703154623, true, new Function3() { // from class: ok.m
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RecommendedItemKt.RecommendedItem$lambda$2(recommendedItemDisplayModel, function3, function2, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composer2, 100663296, 196);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok.n
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedItemKt.RecommendedItem$lambda$3(modifier, recommendedItemDisplayModel, function1, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$0$0(Function1 function1, RecommendedItemDisplayModel recommendedItemDisplayModel) {
        function1.invoke(recommendedItemDisplayModel.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$1$0(RecommendedItemDisplayModel recommendedItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        RecommendedItemDisplayModelAccessibility accessibility = recommendedItemDisplayModel.getAccessibility();
        String containerContentDescription = accessibility != null ? accessibility.getContainerContentDescription() : null;
        if (containerContentDescription == null) {
            containerContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2(final RecommendedItemDisplayModel recommendedItemDisplayModel, final Function1 function1, final Function1 function2, e0 e0Var, Composer composer, int i) {
        float f;
        Object obj;
        Object obj2;
        j0 j0VarB;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(e0Var, "$this$Card");
        if (composer2.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-703154623, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedItem.<anonymous> (RecommendedItem.kt:71)");
            }
            Modifier.a aVar = Modifier.a;
            i.m mVarK = i.a.k();
            e.a aVar2 = e.a;
            u2.d0 d0VarA = b0.a(mVarK, aVar2.k(), composer2, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer2, 0));
            c0 c0VarI = composer2.i();
            Modifier modifierE = c.e(composer2, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composer2.E() == null) {
                k1.g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A);
            } else {
                composer2.j();
            }
            Composer composerA = q3.a(composer2);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            u2.d0 d0VarI = p.i(aVar2.e(), false);
            int iHashCode2 = Long.hashCode(k1.g.b(composer2, 0));
            c0 c0VarI2 = composer2.i();
            Modifier modifierE2 = c.e(composer2, modifierH);
            Function0 function0A2 = aVar3.a();
            if (composer2.E() == null) {
                k1.g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A2);
            } else {
                composer2.j();
            }
            Composer composerA2 = q3.a(composer2);
            q3.b(composerA2, d0VarI, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            composer2.v(-2035528473);
            try {
                Result.Companion companion = Result.Companion;
                f fVarA = rb.g.a(new f.a((Context) composer2.p(AndroidCompositionLocals_androidKt.g())).c(recommendedItemDisplayModel.getImageUrl()), true).a();
                i2.d dVarC = b3.d.c(R.drawable.card_placeholder, composer2, 0);
                i2.d dVarC2 = b3.d.c(R.drawable.close_dark_blue_shadows, composer2, 0);
                RecommendedItemDisplayModelAccessibility accessibility = recommendedItemDisplayModel.getAccessibility();
                f = 0.0f;
                obj = null;
                try {
                    bb.t.b(fVarA, accessibility != null ? accessibility.getImageContentDescription() : null, g3.i(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(93)), dVarC, dVarC2, (i2.d) null, (Function1) null, (Function1) null, (Function1) null, (e) null, u2.h.a.a(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, false, composer, 384, 6, 31712);
                    composer2 = composer;
                    try {
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    composer2 = composer;
                }
            } catch (Throwable th3) {
                th = th3;
                f = 0.0f;
                obj = null;
            }
            composer2.t();
            Result.isFailure-impl(obj2);
            composer2.l();
            Modifier.a aVar4 = Modifier.a;
            float f2 = 8;
            j3.a(g3.i(aVar4, u3.h.h(f2)), composer2, 6);
            Modifier modifierB = g3.b(g3.h(o2.p(aVar4, u3.h.h(f2), f, 2, obj), f, 1, obj), f, u3.h.h(54), 1, obj);
            boolean zChanged = composer2.changed(recommendedItemDisplayModel);
            Object objO = composer2.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ok.a
                    public final Object invoke(Object obj3) {
                        return RecommendedItemKt.RecommendedItem$lambda$2$0$1$0(recommendedItemDisplayModel, (f0) obj3);
                    }
                };
                composer2.I(objO);
            }
            Modifier modifierF = u.f(modifierB, false, (Function1) objO, 1, obj);
            int iB = r3.v.a.b();
            String title = recommendedItemDisplayModel.getTitle();
            j.a aVar5 = j.b;
            af.g(title, modifierF, a.a(j70.c.hyperion_slate_900, composer2, 0), (i3) null, w.f(12), (y) null, (k3.d0) null, k3.m.b(new k[]{s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(aVar5.f()), w.f(18), iB, false, 3, 0, (Function1) null, (z2) null, composer, 24576, 25008, 238440);
            j3.a(g3.i(aVar4, u3.h.h(10)), composer, 6);
            Modifier modifierR = o2.r(o2.p(g3.h(aVar4, f, 1, (Object) null), u3.h.h(f2), f, 2, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(f2), 7, (Object) null);
            e.a aVar6 = e.a;
            u2.d0 d0VarB = b3.b(i.a.h(), aVar6.i(), composer, 54);
            int iHashCode3 = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI3 = composer.i();
            Modifier modifierE3 = c.e(composer, modifierR);
            w2.g.a aVar7 = w2.g.y0;
            Function0 function0A3 = aVar7.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A3);
            } else {
                composer.j();
            }
            Composer composerA3 = q3.a(composer);
            q3.b(composerA3, d0VarB, aVar7.e());
            q3.b(composerA3, c0VarI3, aVar7.g());
            Function2 function2B3 = aVar7.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar7.f());
            f3 f3Var = f3.a;
            boolean zChanged2 = composer.changed(recommendedItemDisplayModel);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: ok.f
                    public final Object invoke(Object obj3) {
                        return RecommendedItemKt.RecommendedItem$lambda$2$0$2$0$0(recommendedItemDisplayModel, (f0) obj3);
                    }
                };
                composer.I(objO2);
            }
            af.g(recommendedItemDisplayModel.getContent(), u.f(aVar4, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_slate_900, composer, 0), (i3) null, w.f(12), (y) null, (k3.d0) null, k3.m.b(new k[]{s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(aVar5.f()), w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer, 24576, 48, 258920);
            Composer composer3 = composer;
            if (recommendedItemDisplayModel.getSelectButtonLabel() == null) {
                composer3.v(2137623989);
            } else {
                composer3.v(2137623990);
                Modifier modifierA = c2.e.a(o2.p(androidx.compose.foundation.h.c(aVar4, a.a(j70.c.hyperion_blue_700, composer3, 0), h.d(u3.h.h(f2))), u3.h.h(f2), f, 2, (Object) null), h.d(u3.h.h(f2)));
                Object objO3 = composer3.O();
                Composer.a aVar8 = Composer.a;
                if (objO3 == aVar8.a()) {
                    objO3 = l.a();
                    composer3.I(objO3);
                }
                m mVar = (m) objO3;
                boolean zChanged3 = composer3.changed(function1) | composer3.changed(recommendedItemDisplayModel);
                Object objO4 = composer3.O();
                if (zChanged3 || objO4 == aVar8.a()) {
                    objO4 = new Function0() { // from class: ok.g
                        public final Object invoke() {
                            return RecommendedItemKt.RecommendedItem$lambda$2$0$2$1$1$0(function1, recommendedItemDisplayModel);
                        }
                    };
                    composer3.I(objO4);
                }
                Modifier modifierF2 = z.f(modifierA, mVar, (e1) null, false, (String) null, (d3.j) null, (Function0) objO4, 28, (Object) null);
                boolean zChanged4 = composer3.changed(recommendedItemDisplayModel);
                Object objO5 = composer3.O();
                if (zChanged4 || objO5 == aVar8.a()) {
                    objO5 = new Function1() { // from class: ok.h
                        public final Object invoke(Object obj3) {
                            return RecommendedItemKt.RecommendedItem$lambda$2$0$2$1$2$0(recommendedItemDisplayModel, (f0) obj3);
                        }
                    };
                    composer3.I(objO5);
                }
                af.g(recommendedItemDisplayModel.getSelectButtonLabel(), u.f(modifierF2, false, (Function1) objO5, 1, (Object) null), a.a(R.color.white, composer3, 0), (i3) null, w.f(12), (y) null, (k3.d0) null, k3.m.b(new k[]{s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(aVar5.b()), w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer, 24576, 48, 258920);
                composer3 = composer;
                Unit unit = Unit.INSTANCE;
            }
            composer3.t();
            Integer plusButtonRes = recommendedItemDisplayModel.getPlusButtonRes();
            if (plusButtonRes == null) {
                composer3.v(2139124296);
                composer3.t();
            } else {
                composer3.v(2139124297);
                int iIntValue = plusButtonRes.intValue();
                e eVarF = aVar6.f();
                if (recommendedItemDisplayModel.isButtonDimmed()) {
                    composer3.v(1157325492);
                    j0VarB = j0.a.b(j0.b, a.a(R.color.hyperion_blue_300, composer3, 0), 0, 2, (Object) null);
                    composer3.t();
                } else {
                    composer3.v(1157444532);
                    j0VarB = j0.a.b(j0.b, a.a(R.color.hyperion_blue_700, composer3, 0), 0, 2, (Object) null);
                    composer3.t();
                }
                j0 j0Var = j0VarB;
                Modifier modifierA2 = c2.e.a(g3.r(aVar4, u3.h.h(18)), h.g());
                Object objO6 = composer3.O();
                Composer.a aVar9 = Composer.a;
                if (objO6 == aVar9.a()) {
                    objO6 = l.a();
                    composer3.I(objO6);
                }
                m mVar2 = (m) objO6;
                boolean zChanged5 = composer3.changed(function2) | composer3.changed(recommendedItemDisplayModel);
                Object objO7 = composer3.O();
                if (zChanged5 || objO7 == aVar9.a()) {
                    objO7 = new Function0() { // from class: ok.i
                        public final Object invoke() {
                            return RecommendedItemKt.RecommendedItem$lambda$2$0$2$2$1$0(function2, recommendedItemDisplayModel);
                        }
                    };
                    composer3.I(objO7);
                }
                Modifier modifierF3 = z.f(modifierA2, mVar2, (e1) null, false, (String) null, (d3.j) null, (Function0) objO7, 28, (Object) null);
                boolean zChanged6 = composer3.changed(recommendedItemDisplayModel);
                Object objO8 = composer3.O();
                if (zChanged6 || objO8 == aVar9.a()) {
                    objO8 = new Function1() { // from class: ok.j
                        public final Object invoke(Object obj3) {
                            return RecommendedItemKt.RecommendedItem$lambda$2$0$2$2$2$0(recommendedItemDisplayModel, (f0) obj3);
                        }
                    };
                    composer3.I(objO8);
                }
                androidx.compose.foundation.d1.c(b3.d.c(iIntValue, composer3, 0), (String) null, u.f(modifierF3, false, (Function1) objO8, 1, (Object) null), eVarF, (u2.h) null, BitmapDescriptorFactory.HUE_RED, j0Var, composer3, 3120, 48);
                Unit unit2 = Unit.INSTANCE;
                composer.t();
            }
            composer.l();
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2$0$1$0(RecommendedItemDisplayModel recommendedItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        RecommendedItemDisplayModelAccessibility accessibility = recommendedItemDisplayModel.getAccessibility();
        String productNameContentDescription = accessibility != null ? accessibility.getProductNameContentDescription() : null;
        if (productNameContentDescription == null) {
            productNameContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d0.d0(f0Var, productNameContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2$0$2$0$0(RecommendedItemDisplayModel recommendedItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        RecommendedItemDisplayModelAccessibility accessibility = recommendedItemDisplayModel.getAccessibility();
        String priceContentDescription = accessibility != null ? accessibility.getPriceContentDescription() : null;
        if (priceContentDescription == null) {
            priceContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d0.d0(f0Var, priceContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2$0$2$1$1$0(Function1 function1, RecommendedItemDisplayModel recommendedItemDisplayModel) {
        function1.invoke(recommendedItemDisplayModel.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2$0$2$1$2$0(RecommendedItemDisplayModel recommendedItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        RecommendedItemDisplayModelAccessibility accessibility = recommendedItemDisplayModel.getAccessibility();
        String ctaContentDescription = accessibility != null ? accessibility.getCtaContentDescription() : null;
        if (ctaContentDescription == null) {
            ctaContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d0.d0(f0Var, ctaContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2$0$2$2$1$0(Function1 function1, RecommendedItemDisplayModel recommendedItemDisplayModel) {
        function1.invoke(recommendedItemDisplayModel.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$2$0$2$2$2$0(RecommendedItemDisplayModel recommendedItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        RecommendedItemDisplayModelAccessibility accessibility = recommendedItemDisplayModel.getAccessibility();
        String ctaContentDescription = accessibility != null ? accessibility.getCtaContentDescription() : null;
        if (ctaContentDescription == null) {
            ctaContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d0.d0(f0Var, ctaContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItem$lambda$3(Modifier modifier, RecommendedItemDisplayModel recommendedItemDisplayModel, Function1 function1, Function1 function2, Function1 function3, int i, Composer composer, int i2) {
        RecommendedItem(modifier, recommendedItemDisplayModel, function1, function2, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RecommendedItemPreview(Composer composer, final int i) {
        Composer composerD = composer.D(1888314459);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1888314459, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedItemPreview (RecommendedItem.kt:202)");
            }
            Modifier modifierW = g3.w(Modifier.a, u3.h.h(120));
            RecommendedItemDisplayModel recommendedItemDisplayModel = new RecommendedItemDisplayModel("Recommended preview", "chart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaea", "HK$129.00", "https://placehold.co/100x140", null, "select", false, null, 64, null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: ok.b
                    public final Object invoke(Object obj) {
                        return RecommendedItemKt.RecommendedItemPreview$lambda$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: ok.c
                    public final Object invoke(Object obj) {
                        return RecommendedItemKt.RecommendedItemPreview$lambda$1$0((String) obj);
                    }
                };
                composerD.I(objO2);
            }
            Function1 function2 = (Function1) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: ok.d
                    public final Object invoke(Object obj) {
                        return RecommendedItemKt.RecommendedItemPreview$lambda$2$0((String) obj);
                    }
                };
                composerD.I(objO3);
            }
            RecommendedItem(modifierW, recommendedItemDisplayModel, function1, function2, (Function1) objO3, composerD, 28038);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok.e
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedItemKt.RecommendedItemPreview$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItemPreview$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItemPreview$lambda$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItemPreview$lambda$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedItemPreview$lambda$3(int i, Composer composer, int i2) {
        RecommendedItemPreview(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
