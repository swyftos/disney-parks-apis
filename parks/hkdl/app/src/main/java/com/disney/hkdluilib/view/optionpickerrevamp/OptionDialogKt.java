package com.disney.hkdluilib.view.optionpickerrevamp;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.a;
import androidx.compose.ui.window.j;
import androidx.compose.ui.window.k;
import com.disney.hkdlprofile.analytics.AnalyticsConstants;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogKt;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g3.z2;
import j70.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q0;
import k1.q3;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import s1.v;
import u2.d0;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009a\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032K\u0010\u0004\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u000526\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u000e\u001a@\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"OptionDialog", "", "optionDialogDisplayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;", "onClickOption", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "pickerId", "dialogId", "optionId", "onClickConfirm", "Lkotlin/Function2;", "(Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "OptionDialogOptionList", "modifier", "Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", NotificationCenterActivity.NOTIFICATION_ID, "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OptionCustomDialogP", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOptionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionDialog.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,207:1\n1282#2,6:208\n1282#2,6:253\n1282#2,6:264\n1282#2,6:270\n1282#2,6:277\n1282#2,6:283\n1282#2,6:289\n1282#2,6:333\n1282#2,6:339\n1282#2,6:421\n1282#2,6:428\n1282#2,6:436\n87#3:214\n84#3,9:215\n94#3:263\n87#3:383\n84#3,9:384\n94#3:445\n80#4,6:224\n87#4,3:239\n90#4,2:248\n94#4:262\n80#4,6:304\n87#4,3:319\n90#4,2:328\n80#4,6:355\n87#4,3:370\n90#4,2:379\n80#4,6:393\n87#4,3:408\n90#4,2:417\n94#4:444\n94#4:448\n94#4:452\n391#5,9:230\n400#5:250\n401#5,2:260\n391#5,9:310\n400#5:330\n391#5,9:361\n400#5:381\n391#5,9:399\n400#5:419\n401#5,2:442\n401#5,2:446\n401#5,2:450\n4360#6,6:242\n4360#6,6:322\n4360#6,6:373\n4360#6,6:411\n1869#7:251\n1870#7:259\n113#8:252\n113#8:331\n113#8:332\n113#8:382\n113#8:420\n113#8:427\n113#8:434\n113#8:435\n75#9:276\n70#10:295\n68#10,8:296\n70#10:345\n67#10,9:346\n77#10:449\n77#10:453\n*S KotlinDebug\n*F\n+ 1 OptionDialog.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogKt\n*L\n47#1:208,6\n161#1:253,6\n196#1:264,6\n202#1:270,6\n60#1:277,6\n75#1:283,6\n77#1:289,6\n89#1:333,6\n91#1:339,6\n104#1:421,6\n120#1:428,6\n139#1:436,6\n156#1:214\n156#1:215,9\n156#1:263\n96#1:383\n96#1:384,9\n96#1:445\n156#1:224,6\n156#1:239,3\n156#1:248,2\n156#1:262\n71#1:304,6\n71#1:319,3\n71#1:328,2\n82#1:355,6\n82#1:370,3\n82#1:379,2\n96#1:393,6\n96#1:408,3\n96#1:417,2\n96#1:444\n82#1:448\n71#1:452\n156#1:230,9\n156#1:250\n156#1:260,2\n71#1:310,9\n71#1:330\n82#1:361,9\n82#1:381\n96#1:399,9\n96#1:419\n96#1:442,2\n82#1:446,2\n71#1:450,2\n156#1:242,6\n71#1:322,6\n82#1:373,6\n96#1:411,6\n157#1:251\n157#1:259\n159#1:252\n84#1:331\n86#1:332\n97#1:382\n102#1:420\n118#1:427\n132#1:434\n133#1:435\n57#1:276\n71#1:295\n71#1:296,8\n82#1:345\n82#1:346,9\n82#1:449\n71#1:453\n*E\n"})
public final class OptionDialogKt {
    public static final void OptionCustomDialogP(Composer composer, final int i) {
        Composer composerD = composer.D(-1198296087);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1198296087, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionCustomDialogP (OptionDialog.kt:169)");
            }
            OptionDialogDisplayModel optionDialogDisplayModel = new OptionDialogDisplayModel(true, "a", HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR, "Ice", AnalyticsConstants.action.DONE, CollectionsKt.listOf(new OptionDialogItemDisplayModel[]{new OptionDialogItemDisplayModel(HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR, "option 1", null, false, null, 20, null), new OptionDialogItemDisplayModel("2", "option 2", null, false, null, 20, null), new OptionDialogItemDisplayModel("3", "option 3", null, true, null, 20, null)}), null, 64, null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function3() { // from class: dm.c0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OptionDialogKt.OptionCustomDialogP$lambda$0$0((String) obj, (String) obj2, (String) obj3);
                    }
                };
                composerD.I(objO);
            }
            Function3 function3 = (Function3) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function2() { // from class: dm.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return OptionDialogKt.OptionCustomDialogP$lambda$1$0((String) obj, (String) obj2);
                    }
                };
                composerD.I(objO2);
            }
            OptionDialog(optionDialogDisplayModel, function3, (Function2) objO2, composerD, 432);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.e0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionDialogKt.OptionCustomDialogP$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCustomDialogP$lambda$0$0(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "pickerId");
        Intrinsics.checkNotNullParameter(str2, "dialogId");
        Intrinsics.checkNotNullParameter(str3, "optionId");
        LogInstrumentation.d("denny", "onClickOption: pickerId = " + str + ", dialogId = " + str2 + ", optionId = " + str3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCustomDialogP$lambda$1$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "pickerId");
        Intrinsics.checkNotNullParameter(str2, "dialogId");
        LogInstrumentation.d("denny", "onClickConfirm: pickerId = " + str + ", dialogId " + str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCustomDialogP$lambda$2(int i, Composer composer, int i2) {
        OptionCustomDialogP(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OptionDialog(final OptionDialogDisplayModel optionDialogDisplayModel, final Function3<? super String, ? super String, ? super String, Unit> function3, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(optionDialogDisplayModel, "optionDialogDisplayModel");
        Intrinsics.checkNotNullParameter(function3, "onClickOption");
        Intrinsics.checkNotNullParameter(function2, "onClickConfirm");
        Composer composerD = composer.D(-1564865569);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(optionDialogDisplayModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? 256 : Barcode.ITF;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(-1564865569, i2, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionDialog (OptionDialog.kt:43)");
            }
            if (optionDialogDisplayModel.isVisible()) {
                composerD.v(-1334669301);
                boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
                Object objO = composerD.O();
                if (z || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: dm.f0
                        public final Object invoke() {
                            return OptionDialogKt.OptionDialog$lambda$0$0(function2, optionDialogDisplayModel);
                        }
                    };
                    composerD.I(objO);
                }
                final Function0 function0 = (Function0) objO;
                a.a(function0, new j(false, false, false, 3, (DefaultConstructorMarker) null), v.e(1667751277, true, new Function2() { // from class: dm.t
                    public final Object invoke(Object obj, Object obj2) {
                        return OptionDialogKt.OptionDialog$lambda$1(function0, optionDialogDisplayModel, function3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, 432, 0);
            } else {
                composerD.v(-1336773085);
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.u
                public final Object invoke(Object obj, Object obj2) {
                    return OptionDialogKt.OptionDialog$lambda$2(optionDialogDisplayModel, function3, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$0$0(Function2 function2, OptionDialogDisplayModel optionDialogDisplayModel) {
        function2.invoke(optionDialogDisplayModel.getPickerId(), optionDialogDisplayModel.getDialogId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$1(final Function0 function0, final OptionDialogDisplayModel optionDialogDisplayModel, final Function3 function3, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1667751277, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionDialog.<anonymous> (OptionDialog.kt:56)");
            }
            View view = (View) composer.p(AndroidCompositionLocals_androidKt.k());
            final Context context = view.getContext();
            k parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.compose.ui.window.DialogWindowProvider");
            final Window window = parent.getWindow();
            boolean zR = composer.R(window) | composer.R(context);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: dm.s
                    public final Object invoke() {
                        return OptionDialogKt.OptionDialog$lambda$1$0$0(window, context);
                    }
                };
                composer.I(objO);
            }
            q0.i((Function0) objO, composer, 0);
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            Object objO2 = composer.O();
            Composer.a aVar2 = Composer.a;
            if (objO2 == aVar2.a()) {
                objO2 = l.a();
                composer.I(objO2);
            }
            m mVar = (m) objO2;
            boolean zChanged = composer.changed(function0);
            Object objO3 = composer.O();
            if (zChanged || objO3 == aVar2.a()) {
                objO3 = new Function0() { // from class: dm.x
                    public final Object invoke() {
                        return OptionDialogKt.OptionDialog$lambda$1$2$0(function0);
                    }
                };
                composer.I(objO3);
            }
            Modifier modifierF2 = z.f(modifierF, mVar, (e1) null, false, (String) null, (d3.j) null, (Function0) objO3, 28, (Object) null);
            e.a aVar3 = e.a;
            d0 d0VarI = p.i(aVar3.e(), false);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierF2);
            w2.g.a aVar4 = w2.g.y0;
            Function0 function0A = aVar4.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar4.e());
            q3.b(composerA, c0VarI, aVar4.g());
            Function2 function2B = aVar4.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar4.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            float f = 12;
            Modifier modifierD = h.d(c2.e.a(g3.h(o2.p(aVar, u3.h.h(32), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null), n0.h.d(u3.h.h(f))), b3.a.a(j70.c.white, composer, 0), (x1) null, 2, (Object) null);
            Object objO4 = composer.O();
            if (objO4 == aVar2.a()) {
                objO4 = l.a();
                composer.I(objO4);
            }
            m mVar2 = (m) objO4;
            Object objO5 = composer.O();
            if (objO5 == aVar2.a()) {
                objO5 = new Function0() { // from class: dm.y
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.I(objO5);
            }
            Modifier modifierF3 = z.f(modifierD, mVar2, (e1) null, false, (String) null, (d3.j) null, (Function0) objO5, 28, (Object) null);
            d0 d0VarI2 = p.i(aVar3.o(), false);
            int iHashCode2 = Long.hashCode(g.b(composer, 0));
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = c.e(composer, modifierF3);
            Function0 function0A2 = aVar4.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarI2, aVar4.e());
            q3.b(composerA2, c0VarI2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar4.f());
            float f2 = 24;
            Modifier modifierO = o2.o(aVar, u3.h.h(f2), u3.h.h(16));
            d0 d0VarA = b0.a(i.a.k(), aVar3.k(), composer, 0);
            int iHashCode3 = Long.hashCode(g.b(composer, 0));
            c0 c0VarI3 = composer.i();
            Modifier modifierE3 = c.e(composer, modifierO);
            Function0 function0A3 = aVar4.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A3);
            } else {
                composer.j();
            }
            Composer composerA3 = q3.a(composer);
            q3.b(composerA3, d0VarA, aVar4.e());
            q3.b(composerA3, c0VarI3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar4.f());
            Modifier modifierB = f0.a.b(o2.r(g3.h(aVar, 0.0f, 1, (Object) null), 0.0f, u3.h.h(f), 0.0f, 0.0f, 13, (Object) null), aVar3.g());
            boolean zChanged2 = composer.changed(optionDialogDisplayModel);
            Object objO6 = composer.O();
            if (zChanged2 || objO6 == aVar2.a()) {
                objO6 = new Function1() { // from class: dm.z
                    public final Object invoke(Object obj) {
                        return OptionDialogKt.OptionDialog$lambda$1$3$2$0$0$0(optionDialogDisplayModel, (d3.f0) obj);
                    }
                };
                composer.I(objO6);
            }
            af.g(optionDialogDisplayModel.getTitle(), u.f(modifierB, false, (Function1) objO6, 1, (Object) null), b3.a.a(j70.c.hyperion_slate_900, composer, 0), (i3) null, w.f(20), (y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), w.f(30), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
            Modifier modifierR = o2.r(aVar, 0.0f, u3.h.h(f), 0.0f, 0.0f, 13, (Object) null);
            boolean zChanged3 = composer.changed(function3) | composer.changed(optionDialogDisplayModel);
            Object objO7 = composer.O();
            if (zChanged3 || objO7 == aVar2.a()) {
                objO7 = new Function1() { // from class: dm.a0
                    public final Object invoke(Object obj) {
                        return OptionDialogKt.OptionDialog$lambda$1$3$2$0$1$0(function3, optionDialogDisplayModel, (String) obj);
                    }
                };
                composer.I(objO7);
            }
            OptionDialogOptionList(modifierR, optionDialogDisplayModel, (Function1) objO7, composer, 6);
            Modifier modifierR2 = o2.r(g3.h(aVar, 0.0f, 1, (Object) null), 0.0f, u3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
            Modifier modifierO2 = o2.o(aVar, u3.h.h(20), u3.h.h(f));
            String confirmButtonLabel = optionDialogDisplayModel.getConfirmButtonLabel();
            OptionDialogAccessibility accessibility = optionDialogDisplayModel.getAccessibility();
            String buttonContentDescriptions = accessibility != null ? accessibility.getButtonContentDescriptions() : null;
            if (buttonContentDescriptions == null) {
                buttonContentDescriptions = "";
            }
            long jA = b3.a.a(j70.c.hyperion_blue_700, composer, 0);
            long jF = w.f(14);
            long jF2 = w.f(14);
            i0 i0VarL = i0.l(jA);
            boolean zChanged4 = composer.changed(function0);
            Object objO8 = composer.O();
            if (zChanged4 || objO8 == aVar2.a()) {
                objO8 = new Function0() { // from class: dm.b0
                    public final Object invoke() {
                        return OptionDialogKt.OptionDialog$lambda$1$3$2$0$2$0(function0);
                    }
                };
                composer.I(objO8);
            }
            CustomButtonKt.m102CustomButtonAru_TVg(modifierR2, confirmButtonLabel, buttonContentDescriptions, i0VarL, jF, jF2, null, null, 0, modifierO2, null, (Function0) objO8, composer, 221190, 0, 1472);
            composer.l();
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
    public static final Unit OptionDialog$lambda$1$0$0(Window window, Context context) {
        window.clearFlags(2);
        window.setDimAmount(0.0f);
        window.setBackgroundDrawable(new ColorDrawable(androidx.core.content.a.getColor(context, R.color.dialog_background_color_80_opacity)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$1$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$1$3$2$0$0$0(OptionDialogDisplayModel optionDialogDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionDialogAccessibility accessibility = optionDialogDisplayModel.getAccessibility();
        String titleContentDescription = accessibility != null ? accessibility.getTitleContentDescription() : null;
        if (titleContentDescription == null) {
            titleContentDescription = "";
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$1$3$2$0$1$0(Function3 function3, OptionDialogDisplayModel optionDialogDisplayModel, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function3.invoke(optionDialogDisplayModel.getPickerId(), optionDialogDisplayModel.getDialogId(), str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$1$3$2$0$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialog$lambda$2(OptionDialogDisplayModel optionDialogDisplayModel, Function3 function3, Function2 function2, int i, Composer composer, int i2) {
        OptionDialog(optionDialogDisplayModel, function3, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OptionDialogOptionList(final Modifier modifier, final OptionDialogDisplayModel optionDialogDisplayModel, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(optionDialogDisplayModel, "optionDialogDisplayModel");
        Intrinsics.checkNotNullParameter(function1, "onClickOption");
        Composer composerD = composer.D(312897185);
        int i2 = (i & 6) == 0 ? (composerD.changed(modifier) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerD.changed(optionDialogDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : Barcode.ITF;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(312897185, i2, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogOptionList (OptionDialog.kt:154)");
            }
            d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            composerD.v(1439824765);
            for (OptionDialogItemDisplayModel optionDialogItemDisplayModel : optionDialogDisplayModel.getOptionItemList()) {
                Modifier modifierP = o2.p(Modifier.a, 0.0f, u3.h.h(8), 1, (Object) null);
                boolean z = (i2 & 896) == 256;
                Object objO = composerD.O();
                if (z || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: dm.v
                        public final Object invoke(Object obj) {
                            return OptionDialogKt.OptionDialogOptionList$lambda$0$0$0$0(function1, (String) obj);
                        }
                    };
                    composerD.I(objO);
                }
                OptionDialogItemKt.OptionDialogItem(modifierP, optionDialogItemDisplayModel, (Function1) objO, composerD, 6);
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.w
                public final Object invoke(Object obj, Object obj2) {
                    return OptionDialogKt.OptionDialogOptionList$lambda$1(modifier, optionDialogDisplayModel, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogOptionList$lambda$0$0$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogOptionList$lambda$1(Modifier modifier, OptionDialogDisplayModel optionDialogDisplayModel, Function1 function1, int i, Composer composer, int i2) {
        OptionDialogOptionList(modifier, optionDialogDisplayModel, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
