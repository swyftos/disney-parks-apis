package com.disney.hkdlcore.views.maintenance;

import android.content.Context;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.maintenance.entity.MaintenanceState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.k;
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
import u2.d0;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\f\u001a+\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"MaintenanceView", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "state", "Lcom/disney/hkdlcore/views/maintenance/entity/MaintenanceState;", "navigationTitle", C4Constants.LogDomain.DEFAULT, "close", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdlcore/views/maintenance/entity/MaintenanceState;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MaintenanceContentView", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdlcore/views/maintenance/entity/MaintenanceState;Landroidx/compose/runtime/Composer;I)V", "CloseToolBar", "title", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MaintenanceContentViewPreview", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMaintenanceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaintenanceView.kt\ncom/disney/hkdlcore/views/maintenance/MaintenanceViewKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,205:1\n87#2:206\n84#2,9:207\n94#2:252\n87#2:292\n85#2,8:293\n94#2:334\n87#2:384\n84#2,9:385\n94#2:424\n80#3,6:216\n87#3,3:231\n90#3,2:240\n94#3:251\n80#3,6:262\n87#3,3:277\n90#3,2:286\n80#3,6:301\n87#3,3:316\n90#3,2:325\n94#3:333\n94#3:337\n80#3,6:357\n87#3,3:372\n90#3,2:381\n80#3,6:394\n87#3,3:409\n90#3,2:418\n94#3:423\n94#3:427\n391#4,9:222\n400#4:242\n401#4,2:249\n391#4,9:268\n400#4:288\n391#4,9:307\n400#4:327\n401#4,2:331\n401#4,2:335\n391#4,9:363\n400#4:383\n391#4,9:400\n400#4,3:420\n401#4,2:425\n4360#5,6:234\n4360#5,6:280\n4360#5,6:319\n4360#5,6:375\n4360#5,6:412\n1282#6,6:243\n1282#6,6:339\n70#7:253\n68#7,8:254\n77#7:338\n70#7:347\n67#7,9:348\n77#7:428\n113#8:289\n113#8:290\n113#8:291\n113#8:328\n113#8:329\n113#8:330\n113#8:345\n113#8:346\n*S KotlinDebug\n*F\n+ 1 MaintenanceView.kt\ncom/disney/hkdlcore/views/maintenance/MaintenanceViewKt\n*L\n45#1:206\n45#1:207,9\n45#1:252\n74#1:292\n74#1:293,8\n74#1:334\n187#1:384\n187#1:385,9\n187#1:424\n45#1:216,6\n45#1:231,3\n45#1:240,2\n45#1:251\n70#1:262,6\n70#1:277,3\n70#1:286,2\n74#1:301,6\n74#1:316,3\n74#1:325,2\n74#1:333\n70#1:337\n181#1:357,6\n181#1:372,3\n181#1:381,2\n187#1:394,6\n187#1:409,3\n187#1:418,2\n187#1:423\n181#1:427\n45#1:222,9\n45#1:242\n45#1:249,2\n70#1:268,9\n70#1:288\n74#1:307,9\n74#1:327\n74#1:331,2\n70#1:335,2\n181#1:363,9\n181#1:383\n187#1:400,9\n187#1:420,3\n181#1:425,2\n45#1:234,6\n70#1:280,6\n74#1:319,6\n181#1:375,6\n187#1:412,6\n53#1:243,6\n165#1:339,6\n70#1:253\n70#1:254,8\n70#1:338\n181#1:347\n181#1:348,9\n181#1:428\n81#1:289\n82#1:290\n85#1:291\n92#1:328\n93#1:329\n110#1:330\n184#1:345\n185#1:346\n*E\n"})
public final class MaintenanceViewKt {
    public static final void CloseToolBar(final Modifier modifier, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "close");
        Composer composerD = composer.D(-124234241);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function0) ? 256 : 128;
        }
        int i3 = i2;
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-124234241, i3, -1, "com.disney.hkdlcore.views.maintenance.CloseToolBar (MaintenanceView.kt:161)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(modifier, i0.b.j(), (x1) null, 2, (Object) null);
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.maintenance.h
                    public final Object invoke(Object obj) {
                        return MaintenanceViewKt.CloseToolBar$lambda$0$0(str, function0, (Context) obj);
                    }
                };
                composerD.I(objO);
            }
            androidx.compose.ui.viewinterop.d.a((Function1) objO, modifierD, (Function1) null, composerD, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.maintenance.i
                public final Object invoke(Object obj, Object obj2) {
                    return MaintenanceViewKt.CloseToolBar$lambda$1(modifier, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HKDLToolbar CloseToolBar$lambda$0$0(String str, final Function0 function0, Context context) {
        Intrinsics.checkNotNullParameter(context, "it");
        HKDLToolbar hKDLToolbar = new HKDLToolbar(context, null, 0, 6, null);
        hKDLToolbar.setNavbarType(new NavbarType.Close(str, new Function0() { // from class: com.disney.hkdlcore.views.maintenance.g
            public final Object invoke() {
                return MaintenanceViewKt.CloseToolBar$lambda$0$0$0$0(function0);
            }
        }));
        return hKDLToolbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseToolBar$lambda$0$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseToolBar$lambda$1(Modifier modifier, String str, Function0 function0, int i, Composer composer, int i2) {
        CloseToolBar(modifier, str, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MaintenanceContentView(final Modifier modifier, final MaintenanceState maintenanceState, Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(maintenanceState, "state");
        Composer composerD = composer.D(-1468654570);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(maintenanceState) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1468654570, i2, -1, "com.disney.hkdlcore.views.maintenance.MaintenanceContentView (MaintenanceView.kt:68)");
            }
            i0.a aVar = i0.b;
            Modifier modifierD = androidx.compose.foundation.h.d(modifier, aVar.j(), (x1) null, 2, (Object) null);
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarI = p.i(aVar2.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            v vVar = v.a;
            Modifier.a aVar4 = Modifier.a;
            float f = 16;
            Modifier modifierO = o2.o(vVar.k(g3.C(aVar4, (y1.e) null, false, 3, (Object) null), aVar2.e()), u3.h.h(f), u3.h.h(24));
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.r(u3.h.h(f)), aVar2.k(), composerD, 6);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f0 f0Var = f0.a;
            Integer imageResourceId = maintenanceState.getImageResourceId();
            if (imageResourceId == null) {
                composerD.v(-930881996);
                composerD.t();
                i3 = 24;
                i5 = 1;
                i4 = 16;
            } else {
                composerD.v(-930881995);
                int iIntValue = imageResourceId.intValue();
                float f2 = 240;
                Modifier modifierB = f0Var.b(g3.v(androidx.compose.foundation.h.d(aVar4, aVar.j(), (x1) null, 2, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(f2), u3.h.h(f2), 3, (Object) null), aVar2.g());
                i2.d dVarC = b3.d.c(iIntValue, composerD, 0);
                i3 = 24;
                i4 = 16;
                i5 = 1;
                d1.c(dVarC, (String) null, modifierB, (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 48, 120);
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            String title = maintenanceState.getTitle();
            if (title == null) {
                composerD.v(-930278364);
                composerD.t();
                i6 = 0;
            } else {
                composerD.v(-930278363);
                Modifier modifierB2 = f0Var.b(g3.y(aVar4, BitmapDescriptorFactory.HUE_RED, u3.h.h(311), i5, (Object) null), aVar2.g());
                long jA = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                long jF = w.f(i3);
                y yVarC = y.c(y.b.b());
                k3.d0 d0VarC = k3.d0.b.c();
                k[] kVarArr = new k[i5];
                kVarArr[0] = s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null);
                i6 = 0;
                af.g(title, modifierB2, jA, (i3) null, jF, yVarC, d0VarC, m.b(kVarArr), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(36), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258824);
                composerD = composerD;
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            }
            String desc = maintenanceState.getDesc();
            if (desc == null) {
                composerD.v(-929356114);
            } else {
                composerD.v(-929356113);
                Modifier modifierB3 = f0Var.b(aVar4, aVar2.g());
                long jA2 = b3.a.a(j70.c.hyperion_slate_900, composerD, i6);
                long jF2 = w.f(i4);
                y yVarC2 = y.c(y.b.b());
                k3.d0 d0VarF = k3.d0.b.f();
                k[] kVarArr2 = new k[i5];
                kVarArr2[i6] = s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                Composer composer2 = composerD;
                af.g(desc, modifierB3, jA2, (i3) null, jF2, yVarC2, d0VarF, m.b(kVarArr2), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(i3), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258824);
                composerD = composer2;
                Unit unit3 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.maintenance.f
                public final Object invoke(Object obj, Object obj2) {
                    return MaintenanceViewKt.MaintenanceContentView$lambda$1(modifier, maintenanceState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaintenanceContentView$lambda$1(Modifier modifier, MaintenanceState maintenanceState, int i, Composer composer, int i2) {
        MaintenanceContentView(modifier, maintenanceState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MaintenanceContentViewPreview(Composer composer, final int i) {
        Composer composerD = composer.D(347819265);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(347819265, i, -1, "com.disney.hkdlcore.views.maintenance.MaintenanceContentViewPreview (MaintenanceView.kt:179)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierI = g3.i(g3.w(androidx.compose.foundation.h.d(aVar, i0.b.j(), (x1) null, 2, (Object) null), u3.h.h(375)), u3.h.h(812));
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarI = p.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierI);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            v vVar = v.a;
            Modifier modifierF = g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), aVar2.k(), composerD, 0);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f0 f0Var = f0.a;
            MaintenanceContentView(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), new MaintenanceState("We’re a Little Busy Renovating!", "Hoo-hoo-hoo-hoo!\n\nWe’re currently making improvements to our site,\nand will be back online shortly.\n\nPlease check back again with us soon for exciting updates.", Integer.valueOf(R.drawable.maintenance)), composerD, 6);
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.maintenance.e
                public final Object invoke(Object obj, Object obj2) {
                    return MaintenanceViewKt.MaintenanceContentViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaintenanceContentViewPreview$lambda$1(int i, Composer composer, int i2) {
        MaintenanceContentViewPreview(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MaintenanceView(final Modifier modifier, final MaintenanceState maintenanceState, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(maintenanceState, "state");
        Intrinsics.checkNotNullParameter(function0, "close");
        Composer composerD = composer.D(-2051223962);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(maintenanceState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function0) ? 2048 : 1024;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2051223962, i2, -1, "com.disney.hkdlcore.views.maintenance.MaintenanceView (MaintenanceView.kt:43)");
            }
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierC = g3.C(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), (y1.e) null, false, 3, (Object) null);
            String str2 = str == null ? C4Constants.LogDomain.DEFAULT : str;
            boolean z = (i2 & 7168) == 2048;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.maintenance.c
                    public final Object invoke() {
                        return MaintenanceViewKt.MaintenanceView$lambda$0$0$0(function0);
                    }
                };
                composerD.I(objO);
            }
            CloseToolBar(modifierC, str2, (Function0) objO, composerD, 6);
            MaintenanceContentView(g3.f(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), maintenanceState, composerD, (i2 & 112) | 6);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.maintenance.d
                public final Object invoke(Object obj, Object obj2) {
                    return MaintenanceViewKt.MaintenanceView$lambda$1(modifier, maintenanceState, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaintenanceView$lambda$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MaintenanceView$lambda$1(Modifier modifier, MaintenanceState maintenanceState, String str, Function0 function0, int i, Composer composer, int i2) {
        MaintenanceView(modifier, maintenanceState, str, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
