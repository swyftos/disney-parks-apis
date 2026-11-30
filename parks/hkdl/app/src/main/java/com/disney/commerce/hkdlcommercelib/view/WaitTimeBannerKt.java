package com.disney.commerce.hkdlcommercelib.view;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g1.k7;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import u2.d0;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"WaitTimeBanner", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "waitTimeBannerDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/view/WaitTimeBannerDisplayModel;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/view/WaitTimeBannerDisplayModel;Landroidx/compose/runtime/Composer;II)V", "previewCompose", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nWaitTimeBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeBanner.kt\ncom/disney/commerce/hkdlcommercelib/view/WaitTimeBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,98:1\n113#2:99\n113#2:100\n113#2:213\n113#2:252\n113#2:261\n113#2:262\n70#3:101\n67#3,9:102\n77#3:270\n80#4,6:111\n87#4,3:126\n90#4,2:135\n80#4,6:149\n87#4,3:164\n90#4,2:173\n80#4,6:186\n87#4,3:201\n90#4,2:210\n80#4,6:225\n87#4,3:240\n90#4,2:249\n94#4:255\n94#4:259\n94#4:265\n94#4:269\n391#5,9:117\n400#5:137\n391#5,9:155\n400#5:175\n391#5,9:192\n400#5:212\n391#5,9:231\n400#5:251\n401#5,2:253\n401#5,2:257\n401#5,2:263\n401#5,2:267\n4360#6,6:129\n4360#6,6:167\n4360#6,6:204\n4360#6,6:243\n99#7:138\n95#7,10:139\n99#7:214\n95#7,10:215\n106#7:256\n106#7:266\n87#8:176\n84#8,9:177\n94#8:260\n*S KotlinDebug\n*F\n+ 1 WaitTimeBanner.kt\ncom/disney/commerce/hkdlcommercelib/view/WaitTimeBannerKt\n*L\n39#1:99\n41#1:100\n54#1:213\n62#1:252\n75#1:261\n78#1:262\n35#1:101\n35#1:102,9\n35#1:270\n35#1:111,6\n35#1:126,3\n35#1:135,2\n43#1:149,6\n43#1:164,3\n43#1:173,2\n44#1:186,6\n44#1:201,3\n44#1:210,2\n55#1:225,6\n55#1:240,3\n55#1:249,2\n55#1:255\n44#1:259\n43#1:265\n35#1:269\n35#1:117,9\n35#1:137\n43#1:155,9\n43#1:175\n44#1:192,9\n44#1:212\n55#1:231,9\n55#1:251\n55#1:253,2\n44#1:257,2\n43#1:263,2\n35#1:267,2\n35#1:129,6\n43#1:167,6\n44#1:204,6\n55#1:243,6\n43#1:138\n43#1:139,10\n55#1:214\n55#1:215,10\n55#1:256\n43#1:266\n44#1:176\n44#1:177,9\n44#1:260\n*E\n"})
public final class WaitTimeBannerKt {
    public static final void WaitTimeBanner(Modifier modifier, final WaitTimeBannerDisplayModel waitTimeBannerDisplayModel, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(waitTimeBannerDisplayModel, "waitTimeBannerDisplayModel");
        Composer composerD = composer.D(-660800084);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = i | (composerD.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(waitTimeBannerDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-660800084, i3, -1, "com.disney.commerce.hkdlcommercelib.view.WaitTimeBanner (WaitTimeBanner.kt:33)");
            }
            float f = 16;
            Modifier modifierN = o2.n(h.c(modifier3, b3.a.a(j70.c.hyperion_blue_000, composerD, 0), n0.h.d(u3.h.h(f))), u3.h.h(f));
            y1.e.a aVar = y1.e.a;
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierN);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            y1.e.c cVarI = aVar.i();
            Modifier.a aVar3 = Modifier.a;
            i iVar = i.a;
            d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar3);
            Function0 function0A2 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            f3 f3Var = f3.a;
            Modifier modifierC = e3.c(f3Var, aVar3, 1.0f, false, 2, (Object) null);
            d0 d0VarA = b0.a(iVar.k(), aVar.k(), composerD, 0);
            int iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierC);
            Function0 function0A3 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA, aVar2.e());
            q3.b(composerA3, c0VarI3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar2.f());
            f0 f0Var = f0.a;
            Modifier modifier4 = modifier3;
            String messageLabel = waitTimeBannerDisplayModel.getMessageLabel();
            j.a aVar4 = j.b;
            int iF = aVar4.f();
            long jA = b3.a.a(R.color.hyperion_slate_900, composerD, 0);
            l lVarB = m.b(new k[]{s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF = w.f(16);
            k3.d0.a aVar5 = k3.d0.b;
            af.g(messageLabel, (Modifier) null, jA, (i3) null, jF, (y) null, aVar5.b(), lVarB, 0L, (r3.k) null, j.h(iF), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258858);
            Composer composer3 = composerD;
            j3.a(g3.i(aVar3, u3.h.h(8)), composer3, 6);
            d0 d0VarB2 = b3.b(iVar.j(), aVar.l(), composer3, 48);
            int iHashCode4 = Long.hashCode(g.b(composer3, 0));
            c0 c0VarI4 = composer3.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composer3, aVar3);
            Function0 function0A4 = aVar2.a();
            if (composer3.E() == null) {
                g.d();
            }
            composer3.n();
            if (composer3.C()) {
                composer3.V(function0A4);
            } else {
                composer3.j();
            }
            Composer composerA4 = q3.a(composer3);
            q3.b(composerA4, d0VarB2, aVar2.e());
            q3.b(composerA4, c0VarI4, aVar2.g());
            Function2 function2B4 = aVar2.b();
            if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE4, aVar2.f());
            if (waitTimeBannerDisplayModel.getWaitTimeLabel() == null) {
                composer3.v(-664514663);
                composer3.t();
            } else {
                composer3.v(-664514662);
                k7.d(b3.d.c(R.drawable.icon_wait_time, composer3, 0), "Wait time", (Modifier) null, b3.a.a(R.color.hyperion_slate_900, composer3, 0), composer3, 48, 4);
                j3.a(g3.w(aVar3, u3.h.h(4)), composer3, 6);
                af.g(waitTimeBannerDisplayModel.getWaitTimeLabel(), (Modifier) null, b3.a.a(R.color.hyperion_slate_900, composer3, 0), (i3) null, w.f(16), (y) null, aVar5.f(), m.b(new k[]{s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(aVar4.f()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 258858);
                composer3 = composer3;
                Unit unit = Unit.INSTANCE;
                composer3.t();
            }
            composer3.l();
            composer3.l();
            j3.a(g3.w(aVar3, u3.h.h(f)), composer3, 6);
            float f2 = 80;
            d1.c(b3.d.c(waitTimeBannerDisplayModel.getImageRes(), composer3, 0), "Wait time", f3Var.b(g3.t(aVar3, u3.h.h(f2), u3.h.h(f2)), aVar.i()), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composer3, 48, 120);
            composer2 = composer3;
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier4;
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.e
                public final Object invoke(Object obj, Object obj2) {
                    return WaitTimeBannerKt.WaitTimeBanner$lambda$1(modifier2, waitTimeBannerDisplayModel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WaitTimeBanner$lambda$1(Modifier modifier, WaitTimeBannerDisplayModel waitTimeBannerDisplayModel, int i, int i2, Composer composer, int i3) {
        WaitTimeBanner(modifier, waitTimeBannerDisplayModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void previewCompose(Composer composer, final int i) {
        Composer composerD = composer.D(-1184679302);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1184679302, i, -1, "com.disney.commerce.hkdlcommercelib.view.previewCompose (WaitTimeBanner.kt:89)");
            }
            WaitTimeBanner(Modifier.a, new WaitTimeBannerDisplayModel("Remember to let us know to start preparing your food after Purchaseow to start preparing your food after Purchase", null, R.drawable.preparing_food_res, 2, null), composerD, 6, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.d
                public final Object invoke(Object obj, Object obj2) {
                    return WaitTimeBannerKt.previewCompose$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewCompose$lambda$0(int i, Composer composer, int i2) {
        previewCompose(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
